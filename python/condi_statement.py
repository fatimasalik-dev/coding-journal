
try:
    score = float(input("Enter score ranging from 0.0 to 1.0:"))
except:
    print("Enter enter number, not text!")
    quit()
    
if score < 0.0 or score > 1.0:
    print("Error: score should be between 1 and 0: ")
elif score >= 0.9:
    print("A")
elif score >= 0.8:
    print("B")
elif score >= 0.7:
    print("C")
elif score >= 0.6:
    print("D")
else:
    print("F")


