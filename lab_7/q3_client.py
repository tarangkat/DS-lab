import zmq
import sys

client_id = sys.argv[1] if len(sys.argv) > 1 else "Client_X"
context = zmq.Context()
socket = context.socket(zmq.REQ)
socket.connect("tcp://localhost:5557")

print(f"{client_id} starting...")

# DEMONSTRATION OF LIMITATION:
# Uncommenting the next two lines will crash the client because it breaks the strict REQ-REP lockstep.
# socket.send_string("Message 1")
# socket.send_string("Message 2") 

for i in range(3):
    print(f"{client_id} sending request {i}...")
    socket.send_string(f"{client_id} - Req {i}")
    reply = socket.recv_string()
    print(f"{client_id} received: {reply}")