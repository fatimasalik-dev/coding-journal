
"""function in python"""

h = float(input("Enter hours: "))
r = float(input("enter rate: "))
pay = 40 * r + (h - 40) * 1.5 * r
def computepay(h, r):
    if h <= 40:
        pay = h*r
    else:
       return 40 * r + (h - 40) * 1.5 * r
print("Pay:", pay)


