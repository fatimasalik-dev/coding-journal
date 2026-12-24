
import xml.etree.ElementTree as ET

xml_data = """
<students>
    <student>
        <name>Ali</name>
        <score>85</score>
    </student>
    <student>
        <name>Sara</name>
        <score>92</score>
    </student>
</students>

"""
root = ET.fromstring(xml_data)

for student in root.findall("student"):
    name = student.find("name").text
    score = int(student.find("score").text)
    print(name, score) 