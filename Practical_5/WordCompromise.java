import java.util.Scanner;


public class WordCompromise {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("");

        System.out.print("Enter the first word: ");
        String word1st = input.nextLine();

        System.out.print("Enter the second word: ");
        String word2nd = input.nextLine();

        System.out.println("Are both words the same? " + word1st.equalsIgnoreCase(word2nd));

        System.out.println("");
        
    }
    
}
