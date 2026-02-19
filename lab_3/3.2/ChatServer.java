import java.io.*;
import java.net.*;
import java.util.*;

public class ChatServer {
    // Thread-safe set to keep track of all active client handlers
    private static Set<ClientHandler> clientHandlers = Collections.synchronizedSet(new HashSet<>());

    public static void main(String[] args) throws IOException {
        
        ServerSocket serverSocket = new ServerSocket(1234);
        System.out.println("Server started. Waiting for clients...");

        while (!serverSocket.isClosed()) {
           
            
            Socket socket = serverSocket.accept();
            System.out.println("A new client has connected!");

            
            ClientHandler clientHandler = new ClientHandler(socket);
            clientHandlers.add(clientHandler);

            
            Thread thread = new Thread(clientHandler);
            thread.start();
        }
    }


    public static void broadcastMessage(String message, ClientHandler sender) {
        synchronized (clientHandlers) {
            for (ClientHandler client : clientHandlers) {
                try {
         
                    if (client != sender) {
                        client.sendMessage(message);
                    }
                } catch (Exception e) {
                    closeClient(client);
                }
            }
        }
    }

    
    public static void removeClient(ClientHandler clientHandler) {
        clientHandlers.remove(clientHandler);
        System.out.println("A client disconnected.");
    }
    

    
    public static void closeClient(ClientHandler client) {
        removeClient(client);
        try {
            if (client.socket != null) client.socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}



class ClientHandler implements Runnable {
    Socket socket;
    private BufferedReader bufferedReader;
    private BufferedWriter bufferedWriter;
    private String clientUsername;

    public ClientHandler(Socket socket) {
        try {
            this.socket = socket;
            this.bufferedWriter = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
            this.bufferedReader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            
          
            
            this.clientUsername = bufferedReader.readLine();
            ChatServer.broadcastMessage("SERVER: " + clientUsername + " has entered the chat!", this);
            
        } catch (IOException e) {
            ChatServer.closeClient(this);
        }
    }

    @Override
    public void run() {
        String messageFromClient;
        while (socket.isConnected()) {
            try {
             
                
                messageFromClient = bufferedReader.readLine();
                if (messageFromClient == null) break; 
                
                ChatServer.broadcastMessage(clientUsername + ": " + messageFromClient, this);
            } catch (IOException e) {
                ChatServer.closeClient(this);
                break;
            }
        }
    }

    public void sendMessage(String message) {
        try {
            bufferedWriter.write(message);
            bufferedWriter.newLine();
            
            bufferedWriter.flush();
        } catch (IOException e) {
            ChatServer.closeClient(this);
        }
    }
}

