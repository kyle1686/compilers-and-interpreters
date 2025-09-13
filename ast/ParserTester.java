package oldast;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

import environment.Environment;
import scanner.Scanner;
import scanner.ScanErrorException;


/**
 * The ParserTester class tests the Parser class for any errors.
 *
 * @author Kyle Li
 * @version 10/19/23
 */
public class ParserTester 
{
    /**
     * Main tester method 
     *
     * @param  str array of String objects 
     */
    public static void main(String[] str) throws FileNotFoundException, ScanErrorException
    {
        FileReader reader = new FileReader(new File("./parsertests/parserTest6.txt"));
        Scanner scanner = new Scanner(reader);
        Parser parser = new Parser(scanner);
        
        while(scanner.hasNext())
            parser.parseStatement().exec(new Environment(null));
    }
}