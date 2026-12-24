

#2.2 Lists
#Lists are ordered, mutable collections.

scores = [78, 92, 65, 88]

scores.append(95)
scores.append(98)

print(scores)
scores.remove(78)
print(scores)

scores.sort() # ya sorts from smallest to largest
print(scores)


print(len(scores))
print(max(scores))
print(min(scores))
print(sum(scores))

#list traversal:
numbers = [4, 7, 2, 9, 5]
for n in numbers:
    print(numbers)
print("list ocmprehension start from her:" \
"")
#List comprehension:

numbers = [1, 2, 3, 4, 5, 6, 7, 8]

squares = [n * n for n in numbers]
evens = [n for n in numbers if n % 2 == 0]

print(squares)
print(evens)
 # here was trying to have the user enter the numebrs in the list and use for loop, but wasnt working properly
# find the largest number without using max():

# for i in range(4):
    # numbers = (input("enter some numbers: "))

numbers = [1, 3, 5, 8, 90, -3]

largest = numbers[0]

for number in numbers:
    if number > largest:
        largest = number
print('the largest is: ',largest) 


smallest = numbers[0]
for number in numbers:
    if number <smallest:
        smallest = number
print("the smallest is: ", smallest)