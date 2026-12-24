
#5.3 Update and delete

import sqlite3

with sqlite3.connect("university.db") as connection: # uses a database
    cursor = connection.cursor()

    cursor.execute(
        "UPDATE students SET score = ? WHERE name = ?",
        (98, "Fatima")
    )
    # cursor.execute(
    #     "DELETE FROM students WHERE score < ?", 
    #     (40,)
    # )