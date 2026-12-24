

fname = input('Enter file name: ')

fhand = fname.read()
fp = fhand.toupper()
print(fp)
#A:\python\\words.txt




xfile = open('A:\python\\mbox.txt' )
count = 0                    # opening file
#print(xfile)
#for cheese in xfile:          # counting 
 #   count = count + 1
    #print('cheese count:', count)
fhand = open('A:\python\\mbox.txt')
inp = fhand.read()
print(len(inp))            # read
print(inp[:10])

fhand = open('A:\python\\mbox.txt')
for line1 in fhand:                         #check if lines start with a certain word
    if line1.startswith('From:'):             #this prints empty lines because there is one \n 
                                             #line itself, and one is added by print statement
        line1

fhand = open('A:\python\\mbox.txt')
for line2 in fhand:
    line2 = line2.rstrip()
    if line2.startswith('From:') :
        line2

fname = input('Enter the file name: ')
fhand = open(fname)
count = 0
for line in fhand:
    if line.startswith('Subject:') :
        count = count + 1 
#print('There were', count, 'subject lines in', fname)

fname = input('Enter the file name: ')
try:
    fhand = open(fname)            # try\except for bad input
except:
    print('File cannot be opened:', fname)
    quit()

count = 0
for line in fhand:
    if line.startswith('Subject:') :
        count = count +1
print('There were', count, 'subject lines in', fname)

