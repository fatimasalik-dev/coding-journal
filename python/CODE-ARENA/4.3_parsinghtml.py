

from html.parser import HTMLParser

class MyParser(HTMLParser):
    def handle_data(self, data):
        # def handle_data(self, data):
        text = data.strip()
        if text:
            print(text)
parser = MyParser()
parser.feed("<h1>Hello</h1><p>Python data this is me!</p> <h2> all is well </h2>")