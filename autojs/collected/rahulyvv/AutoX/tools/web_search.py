"""
AutoX Web Search Tool — Internet search for the agent.

Uses DuckDuckGo Instant Answer API (free, no API key needed).
Falls back to scraping DuckDuckGo HTML results.

Gives AutoX ability to:
  - Search for documentation
  - Find code examples
  - Look up error solutions
  - Research libraries and APIs
  - Get current information
"""

import json
import logging
import re
import urllib.parse
import urllib.request
from dataclasses import dataclass, field
from typing import List, Optional

logger = logging.getLogger(__name__)

DDGO_API = "https://api.duckduckgo.com/"
DDGO_HTML = "https://html.duckduckgo.com/html/"
USER_AGENT = "AutoX/0.3 (autonomous AI engineer)"
DEFAULT_RESULTS = 5
TIMEOUT = 10


@dataclass
class SearchResult:
    title: str
    url: str
    snippet: str
    source: str = ""

    def to_dict(self):
        return {
            "title": self.title,
            "url": self.url,
            "snippet": self.snippet,
            "source": self.source,
        }

    def to_context(self) -> str:
        return "[" + self.title + "]\n" + self.snippet + "\nURL: " + self.url


@dataclass
class SearchResponse:
    query: str
    results: List[SearchResult] = field(default_factory=list)
    answer: str = ""
    error: str = ""

    @property
    def success(self) -> bool:
        return bool(self.results or self.answer) and not self.error

    def to_context(self, max_results: int = 5) -> str:
        """Build LLM-ready context string from search results."""
        lines = ["=== WEB SEARCH: " + self.query + " ==="]
        if self.answer:
            lines.append("DIRECT ANSWER: " + self.answer)
        for i, r in enumerate(self.results[:max_results], 1):
            lines.append("\n[" + str(i) + "] " + r.title)
            lines.append(r.snippet[:300])
            lines.append("Source: " + r.url)
        lines.append("=== END SEARCH RESULTS ===")
        return "\n".join(lines)

    def to_dict(self):
        return {
            "query": self.query,
            "answer": self.answer,
            "results": [r.to_dict() for r in self.results],
            "success": self.success,
            "result_count": len(self.results),
        }


class WebSearch:
    """
    Web search tool for AutoX.

    Uses DuckDuckGo — no API key, no rate limits for reasonable use.

    Usage:
        search = WebSearch()
        response = search.search("flask SQLAlchemy tutorial")
        context = response.to_context()
        # inject context into LLM prompt
    """

    def __init__(self, timeout: int = TIMEOUT, max_results: int = DEFAULT_RESULTS):
        self.timeout = timeout
        self.max_results = max_results

    def search(self, query: str, max_results: Optional[int] = None) -> SearchResponse:
        """
        Search the web and return structured results.
        Tries DuckDuckGo API first, falls back to HTML scraping.
        """
        max_results = max_results or self.max_results
        logger.info("[WebSearch] Query: " + query)

        response = SearchResponse(query=query)

        # Try instant answer API first
        answer = self._get_instant_answer(query)
        if answer:
            response.answer = answer

        # Get web results
        results = self._search_html(query, max_results)
        response.results = results

        if not response.success:
            response.error = "No results found"
            logger.warning("[WebSearch] No results for: " + query)
        else:
            logger.info("[WebSearch] Got " + str(len(results)) + " results")

        return response

    def search_for_code(self, query: str, language: str = "python") -> SearchResponse:
        """Search specifically for code examples."""
        enhanced = query + " " + language + " example code"
        return self.search(enhanced)

    def search_for_error(self, error: str) -> SearchResponse:
        """Search for solutions to a specific error."""
        # Extract key part of error
        lines = error.strip().splitlines()
        key_line = lines[-1] if lines else error
        query = key_line[:120] + " solution fix python"
        return self.search(query)

    def search_docs(self, library: str, topic: str) -> SearchResponse:
        """Search official documentation for a library."""
        query = "site:docs.python.org OR site:flask.palletsprojects.com " + library + " " + topic
        return self.search(query)

    # ── DuckDuckGo API ────────────────────────

    def _get_instant_answer(self, query: str) -> str:
        """Get DuckDuckGo instant answer (definitions, calculations, etc.)"""
        try:
            params = urllib.parse.urlencode({
                "q": query,
                "format": "json",
                "no_html": "1",
                "skip_disambig": "1",
            })
            url = DDGO_API + "?" + params
            req = urllib.request.Request(url, headers={"User-Agent": USER_AGENT})
            with urllib.request.urlopen(req, timeout=self.timeout) as resp:
                data = json.loads(resp.read().decode("utf-8"))
            answer = data.get("AbstractText", "") or data.get("Answer", "")
            return answer[:500] if answer else ""
        except Exception as e:
            logger.debug("[WebSearch] Instant answer failed: " + str(e))
            return ""

    def _search_html(self, query: str, max_results: int) -> List[SearchResult]:
        """Scrape DuckDuckGo HTML search results."""
        try:
            params = urllib.parse.urlencode({"q": query, "kl": "us-en"})
            url = DDGO_HTML + "?" + params
            req = urllib.request.Request(
                url,
                headers={
                    "User-Agent": USER_AGENT,
                    "Accept": "text/html",
                }
            )
            with urllib.request.urlopen(req, timeout=self.timeout) as resp:
                html = resp.read().decode("utf-8", errors="ignore")

            return self._parse_html_results(html, max_results)
        except Exception as e:
            logger.error("[WebSearch] HTML search failed: " + str(e))
            return []

    def _parse_html_results(self, html: str, max_results: int) -> List[SearchResult]:
        """Parse DuckDuckGo HTML results."""
        results = []

        # Extract result blocks
        result_pattern = r'class="result__body".*?class="result__snippet"[^>]*>(.*?)</a>'

        # Simpler approach — extract links and snippets
        # Find result titles
        title_pattern = r'class="result__a"[^>]*href="([^"]+)"[^>]*>(.*?)</a>'
        snippet_pattern = r'class="result__snippet"[^>]*>(.*?)</a>'

        titles = re.findall(title_pattern, html, re.DOTALL)
        snippets = re.findall(snippet_pattern, html, re.DOTALL)

        for i, (url, title) in enumerate(titles[:max_results]):
            snippet = snippets[i] if i < len(snippets) else ""
            title_clean = re.sub(r"<[^>]+>", "", title).strip()
            snippet_clean = re.sub(r"<[^>]+>", "", snippet).strip()
            snippet_clean = re.sub(r"\s+", " ", snippet_clean)

            if title_clean and url and not url.startswith("//duckduckgo"):
                # Decode DuckDuckGo redirect URLs
                if "uddg=" in url:
                    try:
                        url = urllib.parse.unquote(url.split("uddg=")[1].split("&")[0])
                    except Exception:
                        pass

                results.append(SearchResult(
                    title=title_clean[:100],
                    url=url[:200],
                    snippet=snippet_clean[:400],
                    source=self._extract_domain(url),
                ))

        return results

    @staticmethod
    def _extract_domain(url: str) -> str:
        try:
            return urllib.parse.urlparse(url).netloc
        except Exception:
            return ""


# ── Convenience functions ─────────────────────

_search_instance: Optional[WebSearch] = None

def search(query: str, max_results: int = 5) -> SearchResponse:
    """Quick search function."""
    global _search_instance
    if _search_instance is None:
        _search_instance = WebSearch()
    return _search_instance.search(query, max_results)


def search_error(error: str) -> SearchResponse:
    """Search for a fix to an error."""
    global _search_instance
    if _search_instance is None:
        _search_instance = WebSearch()
    return _search_instance.search_for_error(error)


def search_context(query: str) -> str:
    """Search and return LLM-ready context string."""
    response = search(query)
    return response.to_context()
