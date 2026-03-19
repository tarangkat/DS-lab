import zmq
import time
import os

worker_id = f"Worker-{os.getpid()}"

context = zmq.Context()
receiver = context.socket(zmq.PULL)
receiver.connect("tcp://localhost:5560") # Connect to Farmer

sender = context.socket(zmq.PUSH)
sender.connect("tcp://localhost:5561") # Connect to Collector

print(f"{worker_id} ready.")

while True:
    task = receiver.recv_string()
    print(f"{worker_id} processing {task}...")
    time.sleep(0.5) # Simulate work
    sender.send_string(f"{worker_id} finished {task}")