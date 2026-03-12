import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.Socket;
import java.io.PrintWriter;
public class Client{
    public static void main(String[] args) {
        try {
            Socket socket= new Socket("localhost",6000);
            System.out.println("Connected to the Server");
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            BufferedReader in =new  BufferedReader( new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(),true);
            String message ;
            while (true) {
                System.out.println("Enter  a message");
                message= br.readLine();
                if ("exit".equalsIgnoreCase(message)){
                    System.out.println("Exting the the cleint");
                    break;
                }
                out.println(message);
                String response=in.readLine();
                System.out.println("Server says: " + response);  
                 String serverResponse = in.readLine();
                System.out.println("Server says: " + serverResponse); 

            }
            socket.close();
             

        } catch (Exception e) {
            System.out.println("an error occured "+ e);
        }

    }
}
