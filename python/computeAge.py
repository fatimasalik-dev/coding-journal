import datetime

def calculateYearsLive(age, total):
    """ this function calculates my remaining years to live on Earth"""
    return total - age
age = float(input("Enter how much you already lived on Earth: "))
total = float(input("Enter your total allocated life span :"))

a = calculateYearsLive(age, total)
#print(a)

def comp_SevenPython(days, courses):
    """ this function calculats how should I allocated my time to study python
    within my remaining days"""
    return  days / courses
days = int(input("Enter number of days you have to study python :"))
courses = int(input("Enter number of courses you have to master :"))
    
print("you have to study one course per", comp_SevenPython(days, courses), "days")

