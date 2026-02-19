import java.net.*;
import java.io.*;

public class Client {
    public static void main(String[] args) {
       
        Socket socket = null;
        BufferedReader input = null;  
        PrintWriter out = null;                 
        BufferedReader in = null;    

        try {
  
            socket = new Socket("127.0.0.1", 5000);
            System.out.println("Connected to Server. Type 'Over' to stop.");

          
            input = new BufferedReader(new InputStreamReader(System.in));
            out = new PrintWriter(socket.getOutputStream(), true);
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            String line = "";

          
            while (!line.equals("Over")) {
                try {
                    System.out.print("You: ");
               
                    line = input.readLine();
                    out.println(line);

                       
                    String response = in.readLine();
                    System.out.println("Server: " + response);

                } catch (IOException i) {
                    System.out.println(i);
                }
            }
 
            input.close();
            out.close();
            in.close();
            socket.close();

        } catch (IOException i) {
            System.out.println(i);
        }
    }
}