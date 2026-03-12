import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
public class Server {
    public static void main(String[] args) {
        System.out.println("Server is running...");
        try {
            ServerSocket serverSocket= new ServerSocket(6000);
            System.out.println("Server started waiting for the cleints ");
            Socket socket=serverSocket.accept();
            System.out.println("Client connected");
            BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            String message;
            while ( true) {
                message= in.readLine();
                if ("exit".equalsIgnoreCase(message)){
                    System.out.println("Exiting the server");
                    break;
                }
                System.out.println("Client Says: " + message);
                out.println("Server received: " + message);
                System.out.println("Enter a message to send to the cleint");
                String response = br.readLine();
                out.println(response);
            }
            socket.close();
            serverSocket.close();
        } catch (Exception e) {
             System.out.println("an Errror occured while connection the clients");
        }
    }
    
}