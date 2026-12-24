

# l_one = [10, 20, 40, 60]
# l_two = ['crunkey frog', 'ram bladder', 'lark vomit']

# print(l_one)
# print(l_two)

# print(l_one[2-2] + l_one[1])
# print(len(l_one))

# print(len(l_two)) 

# empty = []

# print("I am an empty list:", empty)

# cheeses = ['33', '55', '65']
# print(cheeses[0])

# cheeses[1] = 4
# print(cheeses)

# print('65' in cheeses)

# inp = input("enter anything: ").split()

# print("you entered: ", inp)

# #or:

# n = int(input("how many you wan? "))

# user_list = []

# for i in range(n):
#     element = input("Enter a number: ")
#     user_list.append(element)
# print("list: ", user_list)


# another one: 

# inp = int(input("how many items you wanna enter? "))
# my_list = []

# for i in range(inp):
#     item = input("enter the item: ")
#     my_list.append(item)
# print("list: ", my_list)



# numbers = []; 
# for i in range(6):numbers.append(int(input()))
# print(numbers)

# n = int(input())
# numbers = list(map(int, input().split()))

# n = int(input())
# numbers = []

# for i in range(n):
#     value = int(input())
#     numbers.append(value)

# checking if exists or not:
numbers = [4, 70, 9]

if 70 not in numbers:
    print(" not Found")
else:
    print("found")

# looping through a list:

for numebr in numbers:
    print(numbers)

# Use this when you only need each value.
for i in range(len(numbers)):
    print(i, numbers[i])


# Use this when you need the index as well.

for i, number in enumerate(numbers):
    print(i, number)
    
