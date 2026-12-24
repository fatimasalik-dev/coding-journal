

# totals the costs
total =0
for costs in(1, 2, 3, 4, 5, 6, 7, 8, 9, 10 ):
    total = total + costs
    print(total)

# average
count = 0
total = 0
print('Before', count, total)

for costs in (3.5, 5, 8, 8):
    count = count +1
    total = total + costs
    average = total / count
print('After', count, total, average)