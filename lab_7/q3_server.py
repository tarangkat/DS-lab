import zmq
import time

context = zmq.Context()
socket = context.socket(zmq.REP)
socket.bind("tcp://*:5557")

print("Multi-client Server started...")
while True:
    msg = socket.recv_string()
    time.sleep(1) # Simulate work to show blocking
    socket.send_string(f"Reply to {msg}")