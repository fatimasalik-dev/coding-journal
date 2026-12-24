
import socket

new_socket = socket.socket(socket.AF_INET, socket.SOCK_STREAM)
new_socket.connect(('data.pr4e.org', 80))
cmd = 'GET http://data.pr4e.org/romeo.txt HTTP/1.0\r\n\r\n'
new_socket.send(cmd)

all_data=b''
while True:
    data = new_socket.recv(200)
    if len(data) < 1:
        break
    all_data += data
decoded= all_data.decode()
print(decoded[:200])          # print only 200 characters

new_socket.close()

