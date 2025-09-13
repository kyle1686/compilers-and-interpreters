package scanner;

import java.io.*;
/**
 * The ScannerTester class tests the Scanner class for any errors.
 *
 * @author Anu Datar, Kyle Li
 * @version 09/05/23
 */
public class ScannerTester
{
    /**
     * Main tester method 
     *
     * @param  str array of String objects 
     */
    public static void main(String[] str) throws FileNotFoundException, ScanErrorException
    {
        FileReader reader = new FileReader(new File("./scannertests/scannerTestAdvanced.txt"));
        Scanner scanner = new Scanner(reader);
        
        while(scanner.hasNext())
        {
            System.out.println(scanner.nextToken());
        }
    }
}
