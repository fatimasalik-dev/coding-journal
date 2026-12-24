
with open("scores.txt", "r") as file:
    for line in file:
        print(line.strip())


with open("results.txt", "w") as file:
    file.write("Python revision completed\n")
    file.write("ready for practice\n")

    file.write("Khabari Nist, hamachi khoband (:\n")

#processing numbers from a file:

total = 0
count = 0

with open("numbers.txt", "r") as file:
    for line in file:
        number = float(line.strip())
        total += number
        count += 1

if count > 0:
    print(("Average:", total / count))
else:
    print("No numbers found")












