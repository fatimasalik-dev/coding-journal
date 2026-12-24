
#Regular expressions, or regex, help find patterns in text.

import re
text = "Contact us at help@example.com or info@example.org"

emails = re.findall(
    r'[\w.-]+@[\w.-]+\.\w+',
    text
)

print(emails)

#extract all numbers from string:

import re
text = "Scores: 85, 92, and 78"
numbers = re.findall(r'\d+', text)
print(numbers)
