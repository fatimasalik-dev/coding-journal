
def DoArithmatic(a, b):
    """this function calculates the food prices in 'Afghan Cousine' restaurant"""

    mul = a * b # this variable stores the a times b in memory
    return mul  # this returns the task done by function

# these call the faunction with different arguments, and stores the value in result variables so that we can use
result1 = DoArithmatic(8, 15.46)   
result2 = DoArithmatic(5, 15.46)
result3 = DoArithmatic(3.5, 15.46)

#  here using the vairbales, we print our calls of function
print("the Qabuli Palaw cost", result1, "Afs\n")
print("The Chicken Qurma cost", result2," Afs\n")
print("The Plain Naan cost", result3," Afs\n")