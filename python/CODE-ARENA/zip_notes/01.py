
# custom_separtor
# print("2025","06", "03", sep ="-")

# # custom_end
# print("loading...", end='   ')
# print("100%")

# print("Fatima jaaaaaaaaaaaaaaa........", end= '     ')
# print("\n n")   #okk \n at start is same as c

#without flush = True

# import time

# print("loading...", end=" ")
# time.sleep(4)
# print("Done!")


# import time
# print("Loading...", end=" ", flush = 'True')
# time.sleep(2)
# print("Done!")

# types:

# print(type(3))

# numbers = [2, 4, [5, 6], 'Hi', {"name": "Ali"}, 6]
# print(type(numbers))

# a, b, c = 5, 'red', 1.67

# a =5; b = 'red'; c = '1.67'
# print(a, b, c)


# #litrals:

# a = 30    # 30 is a literal

# name = "Fatima"    # Fatima is a string literal here
# str = '''
# multiline string 
# here
# daa watan afghanistan di
# daa zemozh di kor di soli
# daaa da har bachi afgha di
# '''
# print(str)

# import keyword

# print(keyword.kwlist)

# def drink(name):
#     print(f"drinking {name}")
# drink("tea")
# drink("milk")
# drink("water")
# drink("coffee")

# x = 5
# print(type(x))

# x = chr(x)        # khaa char in python bazam str mesha
# print(type(x))

# x = 'Hello'
# print(list(x[2]))

# by default python stores all inputs as str:

# Num_1 = input("enter your name: ")
# print(Num_1)
# age = input("enter your age: ")
# print(type(age)) 

# #so must change to int

# agge = int(input("enter your age: "))
# print(type(agge))

# a = 2
# b = 3
# if a is not b:
#     c = ~a
#     print("not a in bit level: ", c)
# else:
#     c = a | b
#     print("a | b in bit level: ", c)


# var = 'cat'
# if 'b' in var:
#     print('b exists in cat')
# else:
#     print(f'b is not {var}')


# login sys:

# email = input("enter your email: ")
# password = int(input("enter your password: "))
# if email == 'debottamghosh361@gmail.com' and password == 1234:
#     print("WELCOME! ")
# elif email == 'debottamghosh361@gmail.com' and password != 1234:
#     print("INCORRECT PASSWORD! ")
#     password = int(input("enter your password: "))
#     if password == 1234:
#         print("IT'S CORRECT PASSWORD")
#     else:
#         print("WRONG PASSWORD")
# else:
#     print("INCORRECT REDENTIALS")


# num = int(input("Enter a number: "))
# result = "Even" if num % 2 == 0 else "odd"
# print(result)

# string parsing more works: 

# import re
# str = '''

# Copilot Search Branding
# Like Dislike
# Python provides several ways to parse strings, 
# including split(), partition(), slicing, and regular
#  expressions via the re module, allowing extraction of 
#  structured data such as 
# key‑value pairs or delimited text.

# '''
# # print(str.split('\n'))

# # print(str.partition(","))
# res = re.split(r"[(),]", "including split(), partition(), slicing,")
# print(res)


info = "name:Fatima,age:22,city:Kedah"
for item in info.split(","):
    key, value = item.split(":")
    print(key, value)
