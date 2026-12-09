import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class UDPClient {
    public static void main(String[] args) throws Exception {
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter message: ");
        byte[] message = keyboard.nextLine().getBytes(StandardCharsets.UTF_8);

        try (DatagramSocket client = new DatagramSocket()) {
            InetAddress server = InetAddress.getByName("127.0.0.1");
            client.send(new DatagramPacket(message, message.length, server, 6788));

            byte[] buffer = new byte[1024];
            DatagramPacket reply = new DatagramPacket(buffer, buffer.length);
            client.receive(reply);
            System.out.println("Client received: " + new String(
                    reply.getData(), reply.getOffset(), reply.getLength(),
                    StandardCharsets.UTF_8));
        }
        keyboard.close();
    }
}
