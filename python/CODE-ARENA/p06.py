

#second largest distinct number:

n = int(input())
numbers = list(map(int, input().split()))

largest = None
second_largest = None

for i in numbers:
    if largest is None or i > largest:
        second_largest = largest
        largest = i
    # print("largest: ", largest)
    elif i > largest:
        if second_largest is None or n > second_largest:
            second_largest = n
if second_largest is None:
    print(-1)
else:
    print("second largest: ", second_largest)
