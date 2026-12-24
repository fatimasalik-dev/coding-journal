
# Count the frequency of a value

n = int(input())

numbers = list(map(int, input().split()))
target = 2
count = 0

for i in numbers:
    if i == target:
        count = count+1
        # count = numbers.count(target)
print("frequecy of 2 in the list: ", count)
