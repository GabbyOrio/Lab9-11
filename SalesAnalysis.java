import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
/**
 * This SalesAnalysis class reads weekly sales data from a file and
 * calculates totals, averages, and summary statistics
 *
 * @author Gabby Orio gorio@student.sdccd.edu
 * @version 11/24/25
 */
public class SalesAnalysis
{
    public static final int WEEKS_IN_MONTH = 4;
    private double[] weeklyNumber;
    private String inputFile;
    private int lineNumber;

    /**
     * Constructor takes the file name and initializes the array
     */
    public SalesAnalysis(String inputFile)
    {
        this.inputFile = inputFile;
        weeklyNumber = new double[WEEKS_IN_MONTH];
    }

    /**
     * Reads each line of the file, splits it, and passes to 
     * setArrayElement()
     */
    public void processFile()
    {
        try {
            File f = new File(inputFile);
            Scanner scan = new Scanner(f);
            while (scan.hasNextLine()) {
                String line = scan.nextLine();
                String[] arr = line.split(",");
                setArrayElement(arr);
    
            }
            scan.close();
        } catch (FileNotFoundException e) {
            System.out.println("ERROR: File not found.");
        }
    }
    
    /**
     * Converts 7 daily values to doubles, totals them, and stores 
     * in the weekly array
     * 
     * @param inArray string array of 7 values
     */
    private void setArrayElement(String[] inArray) {
        double total = 0;
        for (String s : inArray) {
            total += Double.parseDouble(s);
        }
        weeklyNumber[lineNumber] = total;
        lineNumber++;
    }
    
    /**
     * Prints weekly stats and summary statistics.
     */
    public void writeOutput() {
        double totalSales = 0;
        double min = weeklyNumber[0];
        double max = weeklyNumber[0];
        int minWeek = 1;
        int maxWeek = 1;
        
        for (int i = 0; i < WEEKS_IN_MONTH; i++) {
            double weekTotal = weeklyNumber[i];
            double avgDaily = weekTotal / 7.0;
            System.out.println("\nWeek" + (i+1) + " Info");
            System.out.printf("Total Sales: $%,.2f%n", weekTotal);
            System.out.printf("Avg Daily Sales for Week: $%,.2f%n",
                avgDaily);
            totalSales += weekTotal;
            
            if (weekTotal < min) {
                min = weekTotal;
                minWeek = i + 1;
            }
            if (weekTotal > max) {
                max = weekTotal;
                maxWeek = i + 1;
            }
        }
        double avgWeekly = totalSales / WEEKS_IN_MONTH;
        
        System.out.printf("\nTotal Sales for all Weeks: $%,.2f%n", totalSales);
        System.out.printf("Avg Weekly Sales: $%,.2f%n", avgWeekly);
        System.out.println("Week" + maxWeek + " had the highest amount of sales");
        System.out.println("Week" + minWeek + " had the lowest amount of sales");
    }
}