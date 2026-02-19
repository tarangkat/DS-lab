import java.io.*;
import java.net.*;
import java.util.Scanner;

public class client {

    public static void main(String[] args) {
        String host = "localhost";
        int port = 5000;

        try (
            Socket socket = new Socket(host, port);
            BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );
            PrintWriter out = new PrintWriter(
                socket.getOutputStream(), true
            );
            Scanner sc = new Scanner(System.in)
        ) {
            System.out.println("Connected to server.");

            while (true) {
                System.out.print("You: ");
                String msg = sc.nextLine();
                out.println(msg);

                String response = in.readLine();
                System.out.println("Server: " + response);

                if (msg.equalsIgnoreCase("exit")) {
                    break;
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
