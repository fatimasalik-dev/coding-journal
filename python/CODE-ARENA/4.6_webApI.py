
import urllib.request
import json

url = "https://jsonplaceholder.typicode.com/todos/1"

with urllib.request.urlopen(url)as response:
    data = json.loads(response.read().decode("utf-8"))

print(data["title"])
print(data["completed"])
