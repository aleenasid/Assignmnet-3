import java.util.Scanner;

public class BinaryArrayFunction {

    public static int[] toBinaryArray(int num) {
        int temp = num;
        int count = 0;

        // Count number of bits
        while (temp > 0) {
            temp = temp / 2;
            count++;
        }

        int[] binary = new int[count];

        // Fill array
        for (int i = count - 1; i >= 0; i--) {
            binary[i] = num % 2;
            num = num / 2;
        }

        return binary;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int num = input.nextInt();

        int[] result = toBinaryArray(num);

        System.out.print("Binary array: ");
        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i]);
        }
    }
}