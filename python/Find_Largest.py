
"""gives the largest number"""
largest_so_far = -1
for the_num in (3, 6, 8, 14, 41, 74, 5, 66, 55, 76, 8,7, 45, 34, 544, 6):
    if largest_so_far < the_num:
        largest_so_far = the_num
    print (largest_so_far, the_num)
print('After', largest_so_far)    


"""give the smallest number """
  # setting this to -1 is actually a fallacy because it is not the smallest number of all, but just for now
# should be set to None
smallest_so_far = -1
for the_num in (3, 6, 8, 14, 41, 74, 5, 66, 55, 76, 8,7, 45, 34, 544, 6):
    if smallest_so_far > the_num:
        smallest_so_far = the_num
    print (smallest_so_far, the_num)
print('After', smallest_so_far)    

"""Set 'smallest' to None"""
smallest = None
print('Before')
for value in [9, 41, 12, 3, 74, 15]:
    if smallest is None:
        smallest = value
    elif value < smallest:
        smallest = value
    print(smallest, value)
print('After', smallest)

