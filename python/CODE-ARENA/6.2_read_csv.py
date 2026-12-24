
#6.2 Read CSV data

import csv

with open("students.csv", "r", newline = "") as file:
    reader = csv.DictReader(file)

    for row in reader:
        name = row["name"]
        score = int(row["score"])

        print(name, score)