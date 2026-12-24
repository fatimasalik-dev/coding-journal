"""This counts the number of iterations of loop"""
count = 0
print('Before', count)
for num in (3, 4, 5, 6, 7, 66, 7, 8):
    count = count +1
    #print(count)    
print('After', count)
#########

while True:
    sval = input("Enter numbers: ")
    if sval is "done":
         break
min_num = min(sval)
print(min_num)
