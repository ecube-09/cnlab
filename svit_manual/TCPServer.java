import java.io.BufferedReader;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class TCPServer {
    public static void main(String[] args) throws Exception {
        // Establish the connection with the client.
        try (ServerSocket server = new ServerSocket(4000);
             Socket socket = server.accept();
             BufferedReader request = new BufferedReader(
                     new InputStreamReader(socket.getInputStream()));
             PrintWriter reply = new PrintWriter(socket.getOutputStream(), true)) {
            System.out.println("Server ready for connection");

            // Read the file name from the client.
            String filename = request.readLine();
            // Read the file and keep the output stream ready for its contents.
            try (BufferedReader file = new BufferedReader(new FileReader(filename))) {
                String line;
                while ((line = file.readLine()) != null) {
                    reply.println(line); // Send each line to the client.
                }
            } catch (Exception e) {
                reply.println("File not found: " + filename);
            }
        }
    }
}
