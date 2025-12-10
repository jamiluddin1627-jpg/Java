package question;
 
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Probability {
    public static void main(String[] args) {
        File inputFile = new File("numbers.txt");
        File outputFile = new File("output.txt");
        try {
            Scanner scanner = new Scanner(inputFile);
            PrintWriter writer = new PrintWriter(outputFile);
            int count = 0;
            int total = 0;
            while (scanner.hasNextDouble()) {
                double number = scanner.nextDouble();
                if (number == 10.0) {
                    count++;
                }
                total++;
            }
            double probability = (double) count / total;
            writer.println("Probability of 10.0: " + probability);
            writer.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        }
    }
}