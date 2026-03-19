import zmq

context = zmq.Context()
socket = context.socket(zmq.REP)
socket.bind("tcp://*:5556")

print("Counting Server started...")
counter = 0

while True:
    message = socket.recv_string()
    counter += 1
    
    if message == "TERMINATE":
        print("Termination message received. Shutting down gracefully...")
        socket.send_string(f"ACK_TERMINATE. Total requests processed: {counter}")
        break
        
    response = f"Processed '{message}' (Request #{counter})"
    socket.send_string(response)

socket.close()
context.term()