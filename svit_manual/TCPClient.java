import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class TCPClient {
    public static void main(String[] args) throws Exception {
        try (Socket socket = new Socket("127.0.0.1", 4000);
             BufferedReader keyboard = new BufferedReader(new InputStreamReader(System.in));
             PrintWriter request = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader reply = new BufferedReader(
                     new InputStreamReader(socket.getInputStream()))) {
            // Read the requested file name from the keyboard.
            System.out.print("Enter the file name: ");
            // Send the file name to the server.
            request.println(keyboard.readLine());

            // Receive the file contents from the server.
            String line;
            while ((line = reply.readLine()) != null) System.out.println(line);
        }
    }
}
