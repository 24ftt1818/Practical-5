import java.io.IOException;
import java.io.FileWriter;

public class ModulusQuestion {
    public static void main(String[] args) throws IOException {

        System.out.println("");

        String filename = "C:/Practical 5/Modulus Questions.txt";
          
        FileWriter fw = new FileWriter(filename, true); 
        int limit=100;
        limit = limit + 1;
        
        int randomLimit = (int) (Math.random()*limit);
        int randomLimit2 = (int) (Math.random()*limit);
        fw.write(randomLimit + " % " + randomLimit2 + " = ?\r\n");
        fw.close();

        System.out.println("A new question added");

        System.out.println("");
    }

}
