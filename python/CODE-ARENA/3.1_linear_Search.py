
#3.1 linear search
#find a target in a list:

numbers = [10, 25, 7, 33, 42, 18]

target  = 18

position = -1
for i in range(len(numbers)):
    if numbers[i] == target:
        position = i
        break
print(position)


# Time complexity: O(n)
