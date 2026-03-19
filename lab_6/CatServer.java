import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class CatServer extends UnicastRemoteObject implements ICatService {
    private BufferedReader reader;

    protected CatServer() throws RemoteException {
        super();
    }

    @Override
    public boolean openFile(String filename) throws RemoteException {
        try {
            // Close any previously opened file to prevent resource leaks
            if (reader != null) {
                reader.close();
            }
            reader = new BufferedReader(new FileReader(filename));
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    @Override
    public String nextLine() throws RemoteException {
        if (reader == null) {
            return null; // No file has been opened
        }
        try {
            return reader.readLine(); // Naturally returns null when EOF is reached
        } catch (IOException e) {
            return null;
        }
    }

    @Override
    public boolean closeFile() throws RemoteException {
        if (reader != null) {
            try {
                reader.close();
                reader = null;
                return true;
            } catch (IOException e) {
                return false;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        try {
            CatServer server = new CatServer();
            
            // Create the RMI registry on the default port (1099)
            Registry registry = LocateRegistry.createRegistry(1099);
            
            // Bind the server instance to the registry with the name "CatService"
            registry.rebind("CatService", server);
            
            System.out.println("CatServer is running and listening for client requests...");
        } catch (Exception e) {
            System.err.println("CatServer encountered an error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}