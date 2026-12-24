

# counting with a dic
# find the most ferquent num

numbers = [2, 4, 3, 3, 5, 6, 3, 5, 7, 2, 8]
frequency = {} #in ra bari shomordan

for number in numbers:
    frequency[number] = frequency.get(number, 0) + 1
most_common = max(frequency, key=frequency.get)

print(most_common)