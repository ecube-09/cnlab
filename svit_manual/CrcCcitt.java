import java.util.Scanner;

public class CrcCcitt {
    private static final int[] GENERATOR = {
        1, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 1
    };

    private static int[] divide(int[] bits, int steps) {
        for (int i = 0; i < steps; i++) {
            if (bits[i] == 1) {
                for (int j = 0; j < GENERATOR.length; j++) {
                    bits[i + j] ^= GENERATOR[j];
                }
            }
        }
        return bits;
    }

    private static int[] codeword(int[] data) {
        int[] work = new int[data.length + GENERATOR.length - 1];
        System.arraycopy(data, 0, work, 0, data.length);
        divide(work, data.length); // CRC GENERATION

        int[] code = new int[work.length];
        System.arraycopy(data, 0, code, 0, data.length);
        System.arraycopy(work, data.length, code, data.length, GENERATOR.length - 1);
        return code; // Append the dividend and remainder.
    }

    private static int[] readBits(Scanner in, int length) {
        int[] bits = new int[length];
        for (int i = 0; i < length; i++) {
            bits[i] = in.nextInt();
            if (bits[i] != 0 && bits[i] != 1) {
                throw new IllegalArgumentException("Bits must be 0 or 1.");
            }
        }
        return bits;
    }

    private static String bitsToString(int[] bits) {
        StringBuilder result = new StringBuilder(bits.length);
        for (int bit : bits) result.append(bit);
        return result.toString();
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter number of data bits: ");
        int length = in.nextInt();
        System.out.print("Enter data bits: ");
        int[] data = readBits(in, length);

        int[] code = codeword(data);
        System.out.println("CRC code: " + bitsToString(code));
        System.out.print("Enter received codeword: ");
        // Check the received codeword for errors.
        int[] received = readBits(in, code.length);
        int[] remainder = divide(received, received.length - GENERATOR.length + 1);
        boolean error = false;
        for (int i = data.length; i < remainder.length; i++) {
            if (remainder[i] != 0) error = true;
        }
        System.out.println(error ? "Error in data" : "No error");
        in.close();
    }
}
