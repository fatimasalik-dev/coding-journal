
## 6.5 Write code using find() and string slicing (see section 6.10) 
##to extract the number at the end of the line below. Convert the extracted value
# to a floating point number and print it out.

#xfile = open ('mbox.txt')
#for cheese in xfile:
 #   print (cheese)


count =0
text = "X-DSPAM-Confidence:    0.8475"
#text.find('0')
all = float(text[23:])
for line in text:

    count = count +1
    print(count)
average = (29*0.8475)/count
print(average)
stuff = 'Hello World'
#print(type(stuff))
#print(dir(stuff))

#print(stuff.count('l'))
#print(stuff.count('o'))

#help(str.count)
# Formatted String Litterals:
camels = 42
#print(f'I have spotted {camels} camels.')

name = "Fatima Salik"
age = 21
purpose = "High"
country = "Afghanistan"
feeling = "proud"

#print(f'{name} {age} years old, she is from {country}, her purpose is {purpose}, and she is {feeling} of her country')
