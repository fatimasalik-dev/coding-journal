


#The urllib module can retrieve a web page.
import urllib.request
url = "https://www.example.com"
with urllib.request.urlopen(url) as response:
    html = response.read().decode("utf-8")
print(html[:200])

