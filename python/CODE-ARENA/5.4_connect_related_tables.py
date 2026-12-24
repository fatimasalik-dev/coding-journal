# 5.4 Connect related tables

import sqlite3

with sqlite3.connect("university.db") as connection:
    cursor = connection.cursor()

    cursor.execute("""
        CREATE TABLE IF NOT EXISTS courses(
            id INTEGER PRIMARY KEY,
            title TEXT
        )
    """)

    cursor.execute ("""
        CREATE TABLE IF NOT EXISTS enrollments (
            student_id INTEGER,
            course_id INTEGER,
            PRIMARY KEY(student_id, course_id), 
            FOREIGN KEY(student_id) REFERENCES students(id),
            FOREIGN KEY (course_id) REFERENCES courses(id)
)
""")