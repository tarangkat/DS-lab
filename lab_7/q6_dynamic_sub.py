import zmq
import time

context = zmq.Context()
socket = context.socket(zmq.SUB)
socket.connect("tcp://localhost:5559") # Assuming publisher is on 5559

# Initially subscribe to SPORTS
socket.setsockopt_string(zmq.SUBSCRIBE, "SPORTS")
print("Subscribed to SPORTS")

for _ in range(3):
    print(socket.recv_string())

# Dynamically change subscription
print("Switching to WEATHER...")
socket.setsockopt_string(zmq.UNSUBSCRIBE, "SPORTS")
socket.setsockopt_string(zmq.SUBSCRIBE, "WEATHER")

for _ in range(3):
    print(socket.recv_string())