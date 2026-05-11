import java.util.Scanner;
import java.io.*;

/**
 * This provides the user with a console input and asks the 
 * user to provide the path to the SalesData.txt file.
 * @author Megan Tran
 * @since 5/10/26
 * @version v1.0
 */
public class SalesAnalysisDemo
{
    public static void main (String[] args) throws IOException
    {
        Scanner keyboard = new Scanner(System.in);
        String input;
        File file;
        System.out.print("Enter the path to the SalesData.txt file: ");
        input = keyboard.nextLine();
        file = new File(input);
        while(!file.exists())
        {
            System.out.print("File not found");
            System.out.print("Please enter path to SalesData.txt");
            input = keyboard.nextLine();
        }
        SalesAnalysis numbers = new SalesAnalysis(input);
        numbers.processFile();
        numbers.writeOutput();
    }
}