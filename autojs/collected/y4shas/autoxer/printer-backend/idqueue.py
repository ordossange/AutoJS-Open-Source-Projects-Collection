from typing import TypeVar, Generic, Iterator
from collections import OrderedDict

T = TypeVar('T')


class IDQueue(Generic[T]):
    def __init__(self):
        self.queue = OrderedDict()

    def put(self, key, item: T):
        self.queue[key] = item

    def peek(self) -> list[str, T]:
        return list(self.queue.items())[-1]

    def remove(self, key) -> T:
        if key in self.queue:
            item = self.queue.pop(key)
            return item
        else:
            return False

    def get(self) -> T:
        return self.queue.popitem(last = False)

    def __getitem__(self, item) -> T:
        return self.queue.get(item, None)

    def __len__(self):
        return len(self.queue)

    def __str__(self):
        return self.queue

    def __bool__(self):
        return not not self.queue

    def __iter__(self) -> Iterator[T]:
        yield from list(self.queue.values())


def main():
    q = IDQueue()
    q.put(1, {})
    q.put(2, {})
    q.put(3, {})
    print(q.get())
    print(q.get())
    print(q.get())


if __name__ == '__main__':
    main()
