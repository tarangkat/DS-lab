import java.net.*;
import java.io.*;

public class Server {
    public static void main(String[] args) {
        // Initialize socket and streams
        ServerSocket serverSocket = null;
        Socket socket = null;
        BufferedReader in = null;
        PrintWriter out = null;

        try {
          
            serverSocket = new ServerSocket(5000);
            System.out.println("Server started. Waiting for a client...");

           
            socket = serverSocket.accept();
            System.out.println("Client connected!");
 
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
              
            out = new PrintWriter(socket.getOutputStream(), true);

            String line = "";
 
            while (!line.equals("Over")) {
                try {
                    
                    line = in.readLine();
                    System.out.println("Client: " + line);

                   
                    out.println("Server Received: " + line);
                    
                } catch (IOException i) {
                    System.out.println(i);
                    break;  
                }
            }

            System.out.println("Closing connection...");

          
            socket.close();
            in.close();
            out.close();
            serverSocket.close();

        } catch (IOException i) {
            System.out.println(i);
        }
    }
}