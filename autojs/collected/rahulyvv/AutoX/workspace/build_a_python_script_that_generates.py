import random

def generate_sorted_random_numbers():
    numbers = [random.randint(1, 10) for _ in range(5)]
    sorted_numbers = sorted(numbers)
    print(sorted_numbers)

if __name__ == "__main__":
    pass