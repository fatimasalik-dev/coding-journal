#6.3 Create a visualization
# Using Matplotlib, you can turn processed data into a chart.

from importlib import import_module

# names = ["Ali", "Fatima", "Amina"]
# scores = [78, 100, 85]

# try:
# 	plt = import_module("matplotlib.pyplot")
# except ModuleNotFoundError:
# 	print("Matplotlib is unavailable. Install it with: pip install matplotlib")
# else:
# 	plt.bar(names, scores)
# 	plt.title("Student Scores")
# 	plt.xlabel("Name")
# 	plt.ylabel("Score")
# 	plt.show()

plt = import_module("matplotlib.pyplot")

ages = [2, 12, 16, 18, 22, 25, 26, 28, 45, 65]
persons = ["Zahra", "Ahmad", "Mahmoud", "Masoud", "Fatima", "Hafiz", "Kamal", "Jamal", "Mammy", "Dady"]

plt.bar(persons, ages)
plt.xlabel("Persons")
plt.ylabel("Ages")
plt.title("My family's ages")
plt.show()
