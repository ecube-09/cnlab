import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class RsaDemo {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter a lowercase message: ");
        String message = in.nextLine().toLowerCase(Locale.ROOT);
        System.out.print("Enter primes p and q: ");
        BigInteger p = in.nextBigInteger();
        BigInteger q = in.nextBigInteger();

        BigInteger n = p.multiply(q);
        BigInteger phi = p.subtract(BigInteger.ONE).multiply(q.subtract(BigInteger.ONE));
        BigInteger e = BigInteger.valueOf(2);
        while (!e.gcd(phi).equals(BigInteger.ONE)) e = e.add(BigInteger.ONE);
        BigInteger d = e.modInverse(phi);
        if (n.compareTo(BigInteger.valueOf(26)) <= 0) {
            throw new IllegalArgumentException("Choose primes whose product is greater than 26.");
        }

        List<BigInteger> encrypted = new ArrayList<>();
        for (char letter : message.toCharArray()) {
            if (letter < 'a' || letter > 'z') {
                throw new IllegalArgumentException("Use letters a-z only.");
            }
            BigInteger value = BigInteger.valueOf(letter - 'a' + 1);
            encrypted.add(value.modPow(e, n));
        }
        System.out.println("Encrypted values: " + encrypted);

        StringBuilder decrypted = new StringBuilder();
        for (BigInteger value : encrypted) {
            int letter = value.modPow(d, n).intValue();
            decrypted.append((char) ('a' + letter - 1));
        }
        System.out.println("Decrypted message: " + decrypted);
        in.close();
    }
}
