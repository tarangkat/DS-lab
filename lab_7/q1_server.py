import zmq

context = zmq.Context()
socket = context.socket(zmq.REP)
socket.bind("tcp://*:5555")

print("Transformative Server started...")

while True:
    message = socket.recv_string()
    print(f"Received request: {message}")
    
    # Transformation logic
    if message.isdigit():
        response = str(int(message) ** 2)
    else:
        response = message.upper()
        
    socket.send_string(response)