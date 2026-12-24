

a = [5, 2, 3, 1, 4]
print(a)
print(sorted(a))


# or:
a = [3, 5, 6, 4, 98, 1]
a.sort()
print(a)

#can sort using custom rule using a function also:
strs =['ccc', 'aaaa', 'd', 'bb']
print(sorted(strs, key =len))

# using reverse = True:

print(sorted([5, 1, 4], reverse = True))
# bu it reversed only one of them

