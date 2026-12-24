
# useful upgrade: prefix sums:

numbers = [2, 4, 1, 7, 3]
prefix = [0]

for number in numbers:
    prefix.append(prefix[-1] + number)

left = 1
right = 3

answer = prefix[right + 1] - prefix[left]

print(answer)