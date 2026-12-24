
#6.1 Calculate statistics from a dataset

scores = [78, 85, 92, 67, 88, -2, 33, 44, 95, 73]

average = sum(scores) / len(scores)
highest = max(scores)
lowest = min(scores)

failed = 0

for score in scores:
    if score <= 60:
        failed += 1
print("Average:", round(average, 2))
print("highest:", highest)
print("Lowest:", lowest)
print("failed:", failed)
