import java.util.Scanner;

public class DecimaltoBinary {
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);
        System.out.println("Enter an integer: ");
        int num = input.nextInt();

        int orignal = num;
        String binary = "";

        while(num > 0){
            int remainder = num % 2;
            binary = remainder + binary;
            num = num / 2;
        }

        System.out.println("Binary of " + orignal + " = " + binary);
    }
}

