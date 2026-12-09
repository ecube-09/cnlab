import java.util.Scanner;

public class CrcCcitt {
    private static final int[] GENERATOR = {
        1, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 1
    };

    private static int[] divide(int[] bits, int steps) {
        for (int i = 0; i < steps; i++) {
            if (bits[i] == 1) {
                for (int j = 0; j < GENERATOR.length; j++) bits[i + j] ^= GENERATOR[j];
            }
        }
        return bits;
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
        System.out.print("Enter data length: ");
        int length = in.nextInt();
        System.out.print("Enter message bits: ");
        int[] data = readBits(in, length);

        int[] work = new int[length + GENERATOR.length - 1];
        System.arraycopy(data, 0, work, 0, length);
        divide(work, length);
        int[] code = new int[work.length];
        System.arraycopy(data, 0, code, 0, length);
        System.arraycopy(work, length, code, length, GENERATOR.length - 1);
        System.out.println("Data to be transmitted: " + bitsToString(code));

        System.out.print("Enter received data: ");
        int[] received = readBits(in, code.length);
        divide(received, length);
        boolean error = false;
        for (int bit : received) error |= bit != 0;
        System.out.println(error ? "Error in data" : "No error");
        in.close();
    }
}
