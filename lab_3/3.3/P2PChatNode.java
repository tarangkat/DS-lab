import java.io.*;
import java.net.*;
import java.util.Scanner;
import java.util.concurrent.atomic.AtomicBoolean;

public class P2PChatNode {
    private static Socket activeSocket = null;
    private static PrintWriter out = null;
    private static final AtomicBoolean isChatting = new AtomicBoolean(false);
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("### Persistent P2P Chat Node ###");
        System.out.print("Enter local port to listen on: ");
        int localPort = Integer.parseInt(scanner.nextLine());
      
        Thread listenerThread = new Thread(() -> startListener(localPort));
        listenerThread.setDaemon(true); 
        listenerThread.start();

        System.out.println("------------------------------------------------");
        System.out.println("Node started on port " + localPort);
        System.out.println("Commands:");
        System.out.println("1. To connect: type '<IP_ADDRESS> <PORT>' (e.g., 127.0.0.1 9000)");
        System.out.println("2. To chat: just type your message when connected.");
        System.out.println("3. To end chat: type 'exit'.");
        System.out.println("------------------------------------------------");
        
        while (true) {
            String input = scanner.nextLine();
            
            if (input.equalsIgnoreCase("exit")) {
                if (isChatting.get()) {
                    closeSession();
                } else {
                    System.out.println("No active chat to exit.");
                }
                continue;
            }
            
            if (isChatting.get()) {
                if (out != null) {
                    out.println(input); 
                }
            } 
            
            else {
                String[] parts = input.split(" ");
                if (parts.length == 2) {
                    String targetIp = parts[0];
                    try {
                        int targetPort = Integer.parseInt(parts[1]);
                        initiateConnection(targetIp, targetPort);
                    } catch (NumberFormatException e) {
                        System.out.println("[System] Invalid port format.");
                    }
                } else {
                    System.out.println("[System] Not connected. Enter '<IP> <PORT>' to connect.");
                }
            }
        }
    }

    
    private static void startListener(int port) {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            while (true) {
                
                Socket incomingSocket = serverSocket.accept();
               
                if (isChatting.get()) {
                    PrintWriter tempOut = new PrintWriter(incomingSocket.getOutputStream(), true);
                    tempOut.println("User is busy.");
                    incomingSocket.close();
                } else {
                    System.out.println("\n[System] Incoming connection accepted from " + incomingSocket.getInetAddress());
                    setupChatSession(incomingSocket);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    private static void initiateConnection(String ip, int port) {
        try {
            System.out.println("[System] Attempting to connect to " + ip + ":" + port + "...");
            Socket socket = new Socket(ip, port);
            setupChatSession(socket);
        } catch (IOException e) {
            System.out.println("[System] Connection failed: " + e.getMessage());
        }
    }
  
    private static synchronized void setupChatSession(Socket socket) {
        try {
            activeSocket = socket;
            out = new PrintWriter(activeSocket.getOutputStream(), true);
            isChatting.set(true);
            
            Thread receiverThread = new Thread(new MessageReceiver(socket));
            receiverThread.start();

            System.out.println("[System] Session started! Type messages below (type 'exit' to quit):");
            System.out.print("> "); 

        } catch (IOException e) {
            System.out.println("[System] Error setting up streams.");
        }
    }
   
    private static synchronized void closeSession() {
        if (!isChatting.get()) return;

        System.out.println("[System] Closing chat session...");
        try {
            
            if (activeSocket != null && !activeSocket.isClosed()) {
                activeSocket.close();
            }
        } catch (IOException e) {
            
        } finally {
            isChatting.set(false);
            activeSocket = null;
            out = null;
            System.out.println("[System] Session closed. Listener is still active.");
            System.out.println("Enter '<IP> <PORT>' to start a new connection.");
        }
    }
   
    static class MessageReceiver implements Runnable {
        private Socket socket;

        public MessageReceiver(Socket socket) {
            this.socket = socket;
        }

        @Override
        public void run() {
            try (BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
                String message;
                
                while ((message = in.readLine()) != null) {
                    
                    System.out.println("\n[Peer]: " + message);
                    System.out.print("> "); 
                }
            } catch (IOException e) {
                
            } finally {
                
                if (isChatting.get()) {
                    System.out.println("\n[System] Peer disconnected.");
                    closeSession();
                }
            }
        }
    }
}