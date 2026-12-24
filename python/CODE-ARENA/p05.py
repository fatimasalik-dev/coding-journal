
# Array manipulation
# Beginner → Intermediate

# You are given \(N\) integers. Write a Python 
# program to find and print the largest number without using 
# Python's built-in max() function or sorting the list.

# n = int(input())
# numbers = list(map(int, input().split()))
# largest = None

# for i in numbers:
#     if largest is None or i > largest:
#         largest = i
# print("largest: ", largest)


#  or:
n = int(input())
numbers = list(map(int, input().split()))
largest = numbers[0]

for i in numbers:
    if i > largest:
        largest = i   # the order is very important here, largest khaana dar
print("largest: ", largest)