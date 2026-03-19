import zmq

context = zmq.Context()
receiver = context.socket(zmq.PULL)
receiver.bind("tcp://*:5561")

print("Collector waiting for results...")

completed_tasks = 0
for _ in range(10): # Expecting 10 tasks
    result = receiver.recv_string()
    completed_tasks += 1
    print(f"Collector received: {result}")

print(f"Total tasks completed: {completed_tasks}")