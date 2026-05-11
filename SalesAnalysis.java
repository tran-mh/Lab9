import java.util.Scanner;
import java.io.*;

/**
 * This is Lab 9. It takes the data from an input file, and calculates 
 * the average sales for each week and an overall summary of the data.
 * @author Megan Tran
 * @since 5/10/26
 * @version v1.0
 */
public class SalesAnalysis
{
    private double[] weeklyTotal;
    private int lineNumber = 0;
    private String inputFile;
    public static final int WEEKS_IN_MONTH = 4;

    /**
     * This is the constructor for objects of SalesAnalysis.
     * @param inputFile path to given input file
     */
    public SalesAnalysis(String inputFile)
    {
        weeklyTotal = new double[WEEKS_IN_MONTH];
        this.inputFile = inputFile;
    }

    /**
     * This processes the input file.
     * @throws IOException if the file is inaccessible
     */
    public void processFile() throws IOException
    {
        File file = new File(inputFile);
        Scanner input = new Scanner(file);

        while(input.hasNextLine())
        {
            String[] days = input.nextLine().split(",");
            setArrayElement(days);
        }
        input.close();
    }

    /**
     * This calculates the total sales of each week.
     * @param inArray the data for each week
     */
    private void setArrayElement(String[] inArray)
    {
        double total = 0;
        for(String value:inArray)
        {
            total+=Double.parseDouble(value);
        }
        weeklyTotal[lineNumber] = total;
        lineNumber++;
    }

    /**
     * This displays weeklyTotal, average daily sales, totalSales, 
     * average weekly sales, and the weeks with highest and 
     * lowest amount of sales.
     */
    public void writeOutput()
    {
        double sales, min, max, dailySales, totalSales = 0;
        int minWeek = 0, maxWeek = 0;
        min = max = weeklyTotal[0];
        System.out.println();
        for(int i = 0;i<weeklyTotal.length;i++)
        {
            sales = weeklyTotal[i];
            totalSales+=sales;
            if(sales<min)
            {
                min = sales;
                minWeek = i+1;
            }
            if(sales>max)
            {
                max = sales;
                maxWeek = i+1;
            }
            System.out.println("Week" + (i+1) + " Info");
            System.out.printf("Total Sales: $%,.2f\n", sales);
            System.out.printf("Avg Daily Sales for Week: $%,.2f\n\n", (sales/7));
        }

        System.out.printf("Total Sales for all Weeks: $%,.2f\n", totalSales);
        System.out.printf("Avg Weekly Sales: $%,.2f\n", totalSales/WEEKS_IN_MONTH);
        System.out.println("Week" + maxWeek + " had the highest amount of sales");
        System.out.println("Week" + minWeek + " had the lowest amount of sales");
    }
}