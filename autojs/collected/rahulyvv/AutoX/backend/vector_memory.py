"""
AutoX Vector Memory — Semantic retrieval for tasks, code, and errors.

Uses ChromaDB as the local vector store and Ollama's embedding endpoint
(nomic-embed-text or mxbai-embed-large) to produce embeddings.
Falls back gracefully if Chroma is not installed.

Key capabilities:
  - Embed and store task descriptions, code snippets, error traces
  - Semantic search: "find similar tasks to X"
  - Feed retrieved context directly into LLM prompts
  - No cloud dependency — 100% local

Install deps:
    pip install chromadb
    ollama pull nomic-embed-text
"""

import json
import logging
import time
import uuid
from typing import Any, Dict, List, Optional

import requests

logger = logging.getLogger(__name__)

OLLAMA_BASE = "http://localhost:11434"
EMBED_MODEL = "nomic-embed-text"          # pull with: ollama pull nomic-embed-text
CHROMA_PERSIST_DIR = "memory/chroma_db"
COLLECTION_TASKS   = "autox_tasks"
COLLECTION_CODE    = "autox_code"
COLLECTION_ERRORS  = "autox_errors"


# ─────────────────────────────────────────────
#  Embedding via Ollama
# ─────────────────────────────────────────────

def embed_text(text: str, model: str = EMBED_MODEL) -> Optional[List[float]]:
    """
    Call Ollama /api/embeddings to produce a local embedding vector.
    Returns None if Ollama is unreachable or the model is not available.
    """
    try:
        resp = requests.post(
            f"{OLLAMA_BASE}/api/embeddings",
            json={"model": model, "prompt": text},
            timeout=30
        )
        resp.raise_for_status()
        data = resp.json()
        return data.get("embedding")
    except requests.exceptions.ConnectionError:
        logger.warning("[VectorMemory] Ollama not reachable for embeddings.")
        return None
    except Exception as e:
        logger.error(f"[VectorMemory] Embedding error: {e}")
        return None


# ─────────────────────────────────────────────
#  ChromaDB wrapper
# ─────────────────────────────────────────────

class VectorMemory:
    """
    Semantic vector memory for AutoX.

    Maintains three collections:
      autox_tasks  — embedded task descriptions + outcomes
      autox_code   — embedded code snippets for retrieval-augmented generation
      autox_errors — embedded error traces + fixes for pattern matching

    All vectors are produced locally via Ollama; no cloud calls.

    Usage:
        vm = VectorMemory()
        vm.store_task("build a REST API in Flask", success=True, code="...")
        results = vm.search_tasks("flask web server")
    """

    def __init__(
            self,
            persist_dir: str = CHROMA_PERSIST_DIR,
            embed_model: str = EMBED_MODEL
    ):
        self.embed_model = embed_model
        self._client = None
        self._collections: Dict[str, Any] = {}
        self._available = False

        try:
            import chromadb
            from chromadb.config import Settings

            self._client = chromadb.PersistentClient(
                path=persist_dir,
                settings=Settings(anonymized_telemetry=False)
            )
            self._collections[COLLECTION_TASKS]  = self._get_or_create(COLLECTION_TASKS)
            self._collections[COLLECTION_CODE]   = self._get_or_create(COLLECTION_CODE)
            self._collections[COLLECTION_ERRORS] = self._get_or_create(COLLECTION_ERRORS)
            self._available = True
            logger.info(f"[VectorMemory] ChromaDB ready at '{persist_dir}'")
        except ImportError:
            logger.warning(
                "[VectorMemory] ChromaDB not installed. "
                "Run: pip install chromadb   — falling back to no-op mode."
            )
        except Exception as e:
            logger.error(f"[VectorMemory] Init failed: {e}")

    def _get_or_create(self, name: str):
        return self._client.get_or_create_collection(
            name=name,
            metadata={"hnsw:space": "cosine"}
        )

    @property
    def available(self) -> bool:
        return self._available

    # ── Store ─────────────────────────────────

    def store_task(
            self,
            task: str,
            record_id: str,
            session_id: str = "",
            success: bool = False,
            code: str = "",
            error: str = "",
    ) -> bool:
        """Embed and store a task description for future semantic retrieval."""
        if not self._available:
            return False

        embedding = embed_text(task, self.embed_model)
        if not embedding:
            return False

        doc_id = record_id or str(uuid.uuid4())
        metadata = {
            "session_id": session_id,
            "success": str(success),
            "has_code": str(bool(code)),
            "timestamp": str(time.time()),
        }
        document = task
        if code:
            document += f"\n\nCODE:\n{code[:1000]}"  # cap to avoid huge docs

        try:
            self._collections[COLLECTION_TASKS].upsert(
                ids=[doc_id],
                embeddings=[embedding],
                documents=[document],
                metadatas=[metadata],
            )
            return True
        except Exception as e:
            logger.error(f"[VectorMemory] store_task failed: {e}")
            return False

    def store_code(
            self,
            filename: str,
            code: str,
            record_id: str,
            language: str = "python",
            description: str = "",
    ) -> bool:
        """Embed and store a code artifact for retrieval-augmented code generation."""
        if not self._available:
            return False

        text_to_embed = description or f"{filename}\n{code[:800]}"
        embedding = embed_text(text_to_embed, self.embed_model)
        if not embedding:
            return False

        doc_id = f"code_{record_id}_{filename}"
        metadata = {
            "filename": filename,
            "language": language,
            "record_id": record_id,
            "timestamp": str(time.time()),
        }

        try:
            self._collections[COLLECTION_CODE].upsert(
                ids=[doc_id],
                embeddings=[embedding],
                documents=[f"FILE: {filename}\n{code[:2000]}"],
                metadatas=[metadata],
            )
            return True
        except Exception as e:
            logger.error(f"[VectorMemory] store_code failed: {e}")
            return False

    def store_error(
            self,
            error_trace: str,
            fix_applied: str,
            succeeded: bool,
            record_id: str,
    ) -> bool:
        """Store error→fix pairs for semantic error pattern matching."""
        if not self._available:
            return False

        embedding = embed_text(error_trace[:600], self.embed_model)
        if not embedding:
            return False

        doc_id = f"err_{record_id}"
        metadata = {
            "fix_applied": fix_applied[:500],
            "succeeded": str(succeeded),
            "record_id": record_id,
            "timestamp": str(time.time()),
        }

        try:
            self._collections[COLLECTION_ERRORS].upsert(
                ids=[doc_id],
                embeddings=[embedding],
                documents=[error_trace[:1000]],
                metadatas=[metadata],
            )
            return True
        except Exception as e:
            logger.error(f"[VectorMemory] store_error failed: {e}")
            return False

    # ── Search ────────────────────────────────

    def search_tasks(
            self,
            query: str,
            n_results: int = 5,
            success_only: bool = False
    ) -> List[Dict[str, Any]]:
        """Find semantically similar past tasks."""
        return self._search(
            collection_name=COLLECTION_TASKS,
            query=query,
            n_results=n_results,
            where={"success": "True"} if success_only else None,
        )

    def search_code(self, query: str, n_results: int = 3) -> List[Dict[str, Any]]:
        """Find code snippets semantically similar to the query."""
        return self._search(
            collection_name=COLLECTION_CODE,
            query=query,
            n_results=n_results,
        )

    def search_errors(self, error_trace: str, n_results: int = 3) -> List[Dict[str, Any]]:
        """Find past errors + their fixes for the self-heal engine."""
        return self._search(
            collection_name=COLLECTION_ERRORS,
            query=error_trace[:600],
            n_results=n_results,
        )

    def _search(
            self,
            collection_name: str,
            query: str,
            n_results: int = 5,
            where: Optional[Dict] = None,
    ) -> List[Dict[str, Any]]:
        if not self._available:
            return []

        embedding = embed_text(query, self.embed_model)
        if not embedding:
            return []

        try:
            col = self._collections[collection_name]
            kwargs: Dict[str, Any] = {
                "query_embeddings": [embedding],
                "n_results": min(n_results, col.count() or 1),
                "include": ["documents", "metadatas", "distances"],
            }
            if where:
                kwargs["where"] = where

            results = col.query(**kwargs)

            output = []
            for i, doc in enumerate(results["documents"][0]):
                output.append({
                    "document": doc,
                    "metadata": results["metadatas"][0][i],
                    "distance": results["distances"][0][i],
                    "relevance": round(1 - results["distances"][0][i], 4),
                })
            return output
        except Exception as e:
            logger.error(f"[VectorMemory] search in '{collection_name}' failed: {e}")
            return []

    # ── Context Injection ─────────────────────

    def build_rag_context(self, query: str, max_chars: int = 2000) -> str:
        """
        Retrieve semantically relevant past tasks + code for RAG injection.
        Feeds into the LLM prompt to give the agent prior knowledge.
        """
        task_results = self.search_tasks(query, n_results=3, success_only=True)
        code_results = self.search_code(query, n_results=2)

        sections = []

        if task_results:
            sections.append("=== Relevant Past Tasks ===")
            for r in task_results:
                relevance = r["relevance"]
                if relevance < 0.3:
                    continue
                sections.append(f"[relevance={relevance:.2f}] {r['document'][:400]}")

        if code_results:
            sections.append("\n=== Relevant Code Examples ===")
            for r in code_results:
                sections.append(f"[{r['metadata'].get('filename', 'unknown')}]\n{r['document'][:500]}")

        context = "\n".join(sections)
        if len(context) > max_chars:
            context = context[:max_chars] + "\n...[truncated]"
        return context or "No relevant prior context found."

    def build_error_context(self, error_trace: str) -> str:
        """
        Retrieve similar past errors and their fixes for self-heal prompting.
        """
        results = self.search_errors(error_trace, n_results=3)
        if not results:
            return ""

        lines = ["=== Similar Past Errors & Fixes ==="]
        for r in results:
            if r["relevance"] < 0.4:
                continue
            fix = r["metadata"].get("fix_applied", "unknown fix")
            succeeded = r["metadata"].get("succeeded", "unknown")
            lines.append(
                f"[relevance={r['relevance']:.2f}, succeeded={succeeded}]\n"
                f"Error: {r['document'][:200]}\n"
                f"Fix: {fix[:200]}"
            )
        return "\n".join(lines)

    # ── Stats ─────────────────────────────────

    def get_stats(self) -> Dict[str, int]:
        if not self._available:
            return {"available": False}
        return {
            "available": True,
            "tasks": self._collections[COLLECTION_TASKS].count(),
            "code_artifacts": self._collections[COLLECTION_CODE].count(),
            "error_patterns": self._collections[COLLECTION_ERRORS].count(),
        }