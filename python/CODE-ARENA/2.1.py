

# 2. Strings, files, and data structures
# 2.1 Strings

text = "Python For Everybody"

print(text.lower())
print(text.upper())

print(text.find("Everybody"))
print(text.replace("Python For Everybody", "Fatima is able to communicate with everybody"))

print(text.startswith("P"))
print(text.split())
print(text.split('o'))

#string indexing and slicing:

word = "COMPUTER"
print(word[0])
print(word[-1])  # khoa the last one
print(word[0:3]) # exclusive end
print(word[::-1]) # means start from last and print all


# count vowel in stirng:

text = "Artificial Intelligence"
count = 0

for character in text.lower():
    if character in "aeiou":
        count += 1
print(count)

