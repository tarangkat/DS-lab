import zmq

context = zmq.Context()
socket = context.socket(zmq.REQ)
socket.connect("tcp://localhost:5556")

for i in range(3):
    socket.send_string(f"Data {i}")
    print(socket.recv_string())

# Trigger graceful shutdown
socket.send_string("TERMINATE")
print(socket.recv_string())