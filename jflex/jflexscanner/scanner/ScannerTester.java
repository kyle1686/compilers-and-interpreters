package scanner;

import java.io.IOException;
import java.io.FileReader;
import java.io.File;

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
    public static void main(String[] str) throws IOException
    {
        FileReader reader = new FileReader(new File("./tests/bigstall.txt"));
        Scanner scanner = new Scanner(reader);
        
        while(!scanner.yyatEOF())
        {
            System.out.println(scanner.nextToken());
        }
    }
}
