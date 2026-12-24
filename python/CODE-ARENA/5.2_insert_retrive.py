
# 5.2 Insert and retrieve records

import sqlite3

with sqlite3.connect("university.db") as connection:
    cursor = connection.cursor()

    cursor.execute(
"INSERT INTO students(name, score) VALUES (?, ?)", 
("Fatima", 95))
    cursor.execute(
        "SELECT name, score FROM students WHERE score >= ?",
        (80,)
    )
    for row in cursor.fetchall():
        print(row)

        