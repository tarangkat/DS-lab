import zmq
import time
import random

context = zmq.Context()
socket = context.socket(zmq.PUB)
socket.bind("tcp://*:5558")

print("Publisher started...")
while True:
    time_msg = f"TIME {time.ctime()}"
    rand_msg = f"RANDOM {random.randint(1, 100)}"
    
    socket.send_string(time_msg)
    socket.send_string(rand_msg)
    time.sleep(1)