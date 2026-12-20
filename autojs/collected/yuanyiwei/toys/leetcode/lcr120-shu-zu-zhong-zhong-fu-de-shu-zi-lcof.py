class Solution:
    def findRepeatDocument(self, documents: List[int]) -> int:
        ids = set()
        for doc in documents:
            if doc not in ids:
                ids.add(doc)
            else:
                return doc