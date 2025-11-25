import java.io.File;
import java.util.Scanner;
/**
 * SalesAnalysisDemo asks user for file name, which it then
 * validates and runs an analysis.
 *
 * @author Gabby Orio gorio@student.sdccd.edu
 * @version 11/24/25
 */
public class SalesAnalysisDemo
{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String filename;
        
        System.out.print("Enter the path to the SalesData.txt file: ");
        filename = input.nextLine();
        
        while (!new File(filename).exists()) {
            System.out.println("File not found. Try again.");
            System.out.print("Enter the path to the SalesData.txt file: ");
            filename = input.nextLine();
        }
        SalesAnalysis a = new SalesAnalysis(filename);
        a.processFile();
        a.writeOutput();
        input.close();
    }
}