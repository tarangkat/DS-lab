import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class CatClient {
    public static void main(String[] args) {
        try {
            // Connect to the RMI registry on the local machine
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            
            // Look up the remote object
            ICatService stub = (ICatService) registry.lookup("CatService");

            String filename = "test.txt";
            System.out.println("Requesting the server to open: " + filename);

            if (stub.openFile(filename)) {
                System.out.println("File opened successfully.\n--- File Contents ---");

                String line;
                // Read line-by-line until the server returns null (EOF)
                while ((line = stub.nextLine()) != null) {
                    System.out.println(line);
                }

                if (stub.closeFile()) {
                    System.out.println("--- End of File ---\nFile closed successfully on the server.");
                } else {
                    System.out.println("Failed to close the file.");
                }
            } else {
                System.out.println("Failed to open file. Please ensure '" + filename + "' exists in the server's working directory.");
            }
        } catch (Exception e) {
            System.err.println("CatClient encountered an error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}