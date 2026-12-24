# json is a commmon format for exchanging structured data between applications.

import json

data = {
"name": "Fatima",
"skills": ["Python", "SQL"],
"active": True

}

json_text = json.dumps(data) #converts a python object into a json string
print(json_text)

restored = json.loads(json_text) # converts a json string into a python object
print(restored["skills"])