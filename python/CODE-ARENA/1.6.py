
# 1.6 Error handling
try: 
    # for i in range(4):
    i = 6       # it repeats asking 5 times
    while i <= 10:
        i = i+1

        number = int(input("enter an integer: "))
        print(number * 2)
except ValueError:
    print("please enter a valid integer. ")

