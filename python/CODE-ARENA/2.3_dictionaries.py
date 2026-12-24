
student = {
    "name": "Fatima",
    "age": 22,
    "course": "Computer Science"

}
print(student["name"])
print(student.get("CGPA", "Not available"))
student["CGPA"] = 3.8  # aha added this to the dic
print(student)


#frequency counting:

text = "Aaalll is weeeeelllllllll!, Allllll is weeellll"
frequency = {}

for character in text:
    frequency[character] = frequency.get(character, 0) + 1
print(frequency)

#another free dictionry:

movie = {
    "name" : "three idiots",
    "date watched" : "17 Oct 2026",
    "venue": "AIU Auditorium",
    "status": "enjoyed",
    "lesson": "All is well",
    "energy": "permenant",
    "impact": "learned to go for excellence and be careless of status and success, they chase you"

}
print(movie["energy"])

movie["recommend" ] = "yes"
print(movie)