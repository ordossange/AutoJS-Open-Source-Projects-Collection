import chromadb

CHROMA_PATH = r"C:\Users\91949\Downloads\AutoXLab_Project\exports\chromadb"

client = chromadb.PersistentClient(path=CHROMA_PATH)

print("\n=== CHROMA COLLECTIONS ===")

collections = client.list_collections()

if not collections:
    print("No collections found.")
else:
    for collection in collections:
        print(f"\nCollection: {collection.name}")
        print(f"Number of records: {collection.count()}")

        results = collection.get(
            limit=20,
            include=["documents", "metadatas"]
        )

        print("\n--- Documents ---")
        for i, doc in enumerate(results.get("documents", [])):
            print(f"\n[{i}] {doc}")

        print("\n--- Metadata ---")
        for i, metadata in enumerate(results.get("metadatas", [])):
            print(f"[{i}] {metadata}")