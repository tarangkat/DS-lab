import zmq
import time

context = zmq.Context()
socket = context.socket(zmq.PUSH)
socket.bind("tcp://*:5560")

print("Farmer: Press Enter when workers are ready...")
input()

print("Farmer: Sending tasks...")
for i in range(10):
    workload = f"Task_{i}"
    socket.send_string(workload)

print("Farmer: Finished sending tasks.")