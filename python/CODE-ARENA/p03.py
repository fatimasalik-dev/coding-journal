# Challenge 1 — Count the even numbers
# You are given N integers. Write a Python program that 
# counts how many of them are even.

# numbers = [3, 4, 6, 7, 8, 9, 10]

inp = int(input("how many numbers you wanna enter? "))
numbers = list(map(int, input().split()))


# for num in range(inp):
#     item = int(input("enter the item: "))
#     numbers.append(item) 
# print("list: ", numbers) 

count = 0
for i in numbers:
    if i % 2 == 0:
        count = count + 1
    
print("the number of even numbers: ", count)