

#1.3 Conditional statements

score = int(input("enter score: "))

if score >= 80:
    print("A")
elif score >=60:
    print("B")
else:
    print("F")


    #another if one:

age = int(input("enter your age: "))

if age >= 18 or score >=90:
    print("you can work!")
elif age >=65:
    print("you are not required to work, just enjoy life!")
else:
    print("you cannot work")


logged_in = str(input(print("type logged_in OR no ")))
if logged_in == 1:
    print("Please log in first.")
else:
    print("you are already logged in")

    # okaaaaaaay, something like this just,..
    # i was tempering to compare the input srings, but no worries i'll come later to this
