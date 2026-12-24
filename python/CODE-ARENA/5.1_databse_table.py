
#5.1 - create a database and table

import sqlite3

connection = sqlite3.connect("university.db")
cursor = connection.cursor()
cursor.execute("""
    CREATE TABLE IF NOT EXISTS students (
        id INTEGER PRIMARY KEY,
        name TEXT,
        score INTEGER
    )
""")

connection.commit()
connection.close()
