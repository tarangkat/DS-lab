import zmq

context = zmq.Context()
socket = context.socket(zmq.REQ)
socket.connect("tcp://localhost:5555")

messages_to_send = ["hello", "5", "distributed", "12", "systems"]

for msg in messages_to_send:
    print(f"Sending: {msg}")
    socket.send_string(msg)
    reply = socket.recv_string()
    print(f"Received reply: {reply}\n")