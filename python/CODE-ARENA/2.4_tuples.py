

# tupples are ordered collections that cannto be modified after creation, aha about dictionary, it could be modified you see cos i added the cgpa later

student = ("Fatima", 22, 4)
name, age, cgpa = student

print(cgpa)
print(age)
print(name)

carpet= ("temo", 42, 18)
app, price, delivery_date= carpet

print(carpet)
print(delivery_date)
print(app)
print(price)

# tuple can be used to sort record 

students = [
    ("Sara", 90), 
    ("Ali", 85), 
    ("Amina", 90)
]
students.sort(key=lambda item: (-item[1], item[0]))

print(students)