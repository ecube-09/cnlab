import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.nio.charset.StandardCharsets;

public class UDPServer {
    public static void main(String[] args) throws Exception {
        try (DatagramSocket server = new DatagramSocket(9876);
             BufferedReader keyboard = new BufferedReader(new InputStreamReader(System.in))) {
            byte[] buffer = new byte[1024];
            DatagramPacket request = new DatagramPacket(buffer, buffer.length);
            server.receive(request);
            System.out.println("Received: " + new String(
                    request.getData(), request.getOffset(), request.getLength(),
                    StandardCharsets.UTF_8));

            System.out.print("Enter the message: ");
            byte[] data = keyboard.readLine().getBytes(StandardCharsets.UTF_8);
            server.send(new DatagramPacket(
                    data, data.length, request.getAddress(), request.getPort()));
        }
    }
}
