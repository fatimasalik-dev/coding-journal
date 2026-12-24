

# 3.2 Sorting

numbers = [8, 2, 9, 1, 5]

numbers.sort()
print(numbers)

numbers.sort(reverse=True)
print(numbers)

#custom sorting:

words = ["pear", "fig", "banana", "kiwi"]

words.sort(key = len)
print(words)

names = ["Jamaluddin", "jawad", "Feroza", 
         "Kamaluddin", "hafiz", "Mahmoud", "Masoud", "Ahmad", "Zahra", "Fatima",
         "Sughra", "Mustafa"]
names.sort(key = len)
print(names)
