import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Scanner;

public class RSA {
    private final BigInteger n;
    private final BigInteger e;
    private final BigInteger d;

    public RSA() {
        SecureRandom random = new SecureRandom();
        BigInteger p, q, phi;
        do {
            p = BigInteger.probablePrime(1024, random);
            q = BigInteger.probablePrime(1024, random);
            phi = p.subtract(BigInteger.ONE).multiply(q.subtract(BigInteger.ONE));
        } while (p.equals(q) || !phi.gcd(BigInteger.valueOf(65537)).equals(BigInteger.ONE));

        n = p.multiply(q);
        e = BigInteger.valueOf(65537);
        d = e.modInverse(phi);
    }

    // Encrypt message.
    public byte[] encrypt(byte[] message) {
        BigInteger value = new BigInteger(1, message);
        if (value.compareTo(n) >= 0) {
            throw new IllegalArgumentException("Use a shorter message for this RSA demo.");
        }
        return value.modPow(e, n).toByteArray();
    }

    // Decrypt message.
    public byte[] decrypt(byte[] ciphertext) {
        byte[] value = new BigInteger(1, ciphertext).modPow(d, n).toByteArray();
        return value.length > 1 && value[0] == 0
                ? Arrays.copyOfRange(value, 1, value.length) : value;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter plain text: ");
        byte[] plain = in.nextLine().getBytes(StandardCharsets.UTF_8);
        RSA rsa = new RSA();

        byte[] encrypted = rsa.encrypt(plain);
        System.out.println("Encrypted bytes: " + Arrays.toString(encrypted));
        System.out.println("Decrypted text: "
                + new String(rsa.decrypt(encrypted), StandardCharsets.UTF_8));
        in.close();
    }
}
