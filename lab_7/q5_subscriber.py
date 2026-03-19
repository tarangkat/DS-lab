import zmq
import sys

topic = sys.argv[1] if len(sys.argv) > 1 else "TIME"

context = zmq.Context()
socket = context.socket(zmq.SUB)
socket.connect("tcp://localhost:5558")
socket.setsockopt_string(zmq.SUBSCRIBE, topic)

print(f"Subscribed to topic: {topic}")

for _ in range(5):
    msg = socket.recv_string()
    print(f"Received: {msg}")