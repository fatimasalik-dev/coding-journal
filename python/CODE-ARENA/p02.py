
# Given a list of integers, find the second-largest
#  distinct value. If no such value exists, print -1.
numbers = [2, -2, 6, 4, 10, 32, 44]
second_largest = None
largest = None
# numbers = int(input("how many numbers you wanna enter? "))
for n in numbers:
    if largest is None or n > largest:
        second_largest = largest
        largest = n
    elif n < largest:
      if second_largest is None or n > second_largest:
          second_largest = n

if second_largest is None:
    print(-1)
else:
    print(second_largest)



#     Input = int(input("please enter a number: "))
#     if Input >= 1 and Input <= 10**5:
#         if Input >= largest:
#             Input == largest
#         # else:
#         #     print("largest is not: ", Input)
#     else:
#         print(-1)


# print("largest is", Input)


# wrote but it does not update the largest,so second largest is also left

# lllllater 

lst = [2, -2, 6, 4, 10, 32, 44]

numbers = sorted(set(lst)) # set makes it unique numbrs

if len(numbers) < 2:
    print(-1)
else:
    print(numbers[-2])
    # aha -2 prints the last second








