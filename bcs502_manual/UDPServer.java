import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.nio.charset.StandardCharsets;

public class UDPServer {
    public static void main(String[] args) throws Exception {
        try (DatagramSocket server = new DatagramSocket(6788)) {
            byte[] buffer = new byte[1024];
            while (true) {
                DatagramPacket request = new DatagramPacket(buffer, buffer.length);
                server.receive(request);
                String message = new String(request.getData(), request.getOffset(),
                        request.getLength(), StandardCharsets.UTF_8);
                byte[] response = (message + " server processed").getBytes(StandardCharsets.UTF_8);
                server.send(new DatagramPacket(
                        response, response.length, request.getAddress(), request.getPort()));
            }
        }
    }
}
