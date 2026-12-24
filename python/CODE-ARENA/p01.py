
#You are given \(N\) integers. Count how many of them are divisible by 3.


# n = [3, 8, 12, 5, 9, 10, 6]
count = 0

for num in range(7):
    n =  int(input("enter a number: "))
    if n >=1 and n <= 10**5:

# for num in range(7):
        if num %3 == 0:
         count = count+1
    else:
       print("Input out of range!, please enter a number between 1 and 10^5")
print(count)