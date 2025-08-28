import java.util.Scanner;

public class Reverse5Letters {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("");

        System.out.print("Enter the 5 letters words: ");
        String reverse = input.nextLine();

        if (reverse.length() == 5 ){
            String combine = "" + reverse.charAt(4) + reverse.charAt(3) + reverse.charAt(2) + reverse.charAt(1) + reverse.charAt(0);
            System.out.println("The reverse of the words " + reverse + " is " + combine);
        }

        System.out.println("");
    }
    
}
