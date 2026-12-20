import math

def sort_strings(my_list):
    return sorted(my_list, key=str.lower)

# Test the sort_strings() function
my_list = ["apple", "banana", "cherry"]
sorted_list = sort_strings(my_list)