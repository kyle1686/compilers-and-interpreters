package scanner;

import java.io.IOException;
import java.io.Reader;

/**
 * A Scanner is responsible for reading an input stream, one character at a
 * time, and separating the input into tokens.  A token is defined as:
 *  1. A 'number', defined as an unbroken sequence of only digits
 *  2. An 'identifier', defined as a letter followed by an unbroken sequence
 *      of either a digit or a letter
 *  3. An 'operand', defined as an element of this list: [‘=’ ‘+’ ‘-‘ ‘*’ ‘/’ ‘%’ ‘(‘ 
 *                                                          ‘)’, ';', ':', '<', '>']
 * 
 * @author Kyle Li
 * @version 09/05/23
 */

public class Scanner
{
    private Reader in;
    private String currentChar;
    private boolean eof;
    /**
     * Constructor for Scanner objects.  The Reader object should be one of
     *  1. A StringReader
     *  2. A BufferedReader wrapped around an InputStream
     *  3. A BufferedReader wrapped around a FileReader
     *  The instance field for the Reader is initialized to the input parameter,
     *  and the endOfFile indicator is set to false.  The currentChar field is
     *  initialized by the getNextChar method.
     * @param in is the reader object supplied by the program constructing
     *        this Scanner object.
     */
    public Scanner(Reader in)
    {
        this.in = in;
        eof = false;
        getNextChar();
    }
    /**
     * The getNextChar method attempts to get the next character from the input
     * stream.  It sets the endOfFile flag true if the end of file is reached on
     * the input stream.  Otherwise, it reads the next character from the stream
     * and converts it to a Java String object.
     * postcondition: The input stream is advanced one character if it is not at
     * end of file and the currentChar instance field is set to the String 
     * representation of the character read from the input stream.  The flag
     * endOfFile is set true if the input stream is exhausted.
     */
    private void getNextChar()
    {
        try
        {
            int inp = in.read();
            if(inp == -1)
                eof = true;
            else 
                currentChar = "" + (char) inp;
            if(currentChar.equals("."))
            {
                System.out.println("END");
                System.exit(0);
            }
        }
        catch (IOException e)
        {
            e.printStackTrace();
            System.exit(-1);
        }
    }

    /**
     * Checks if the current char is equal to str, throws an IllegalArgumentException
     * otherwise. Throws a ScanErrorException under certain conditions detailed below.
     * 
     * @param str   the string to be compared with the current char
     * @throws ScanErrorException   if there is an illegal character / if the expected
     *                              value of the character stream does not match actual
     */
    private void eat(String s) throws ScanErrorException
    {
        if(currentChar.equals(s))
            getNextChar();
        else
            throw new IllegalArgumentException("the current char is not equal to str");
    }

    /**
     * Returns whether s is a letter
     * 
     * @param s the string to be checked
     * @return  a boolean value indicating if s is a letter
     */
    private static boolean isLetter(String s)
    {
        return s.length() == 1 && (s.compareTo("a") >= 0 && s.compareTo("z") <= 0 
                                    || s.compareTo("A") >= 0 && s.compareTo("Z") <= 0);
    }

    /**
     * Returns whether s is a digit
     * 
     * @param s the string to be checked
     * @return  a boolean value indicating if s is a digit
     */
    private static boolean isDigit(String s)
    {
        return s.length() == 1 && s.compareTo("0") >= 0 && s.compareTo("9") <= 0;
    }

    /**
     * Returns whether s is whitespace
     * 
     * @param s the string to be checked
     * @return  a boolean value indicating if s is whitespace
     */
    private static boolean isWhiteSpace(String s)
    {
        return s.equals(" ") || s.equals("\n") || s.equals("\r") || s.equals("\t");
    }

    /**
     * Returns whether s is an operand
     * 
     * @param s the string to be checked
     * @return  a boolean value indicating if s is an operand
     */
    private static boolean isOperand(String s)
    {
        return s.equals("=") || s.equals("+") || s.equals("-") || s.equals("*") || s.equals("/") 
            || s.equals("%") || s.equals("(") || s.equals(")") || s.equals(";") || s.equals(":")
            || s.equals("<") || s.equals(">");
    }

    /**
     * Scans in a number (defined as an unbroken sequence of only digits) by
     * eating the next char continously until the sequence is broken
     * 
     * @return  the number consisting of only digits
     * @throws ScanErrorException   if there is an illegal character / if the expected
     *                              value of the character stream does not match actual
     */
    private String scanNumber() throws ScanErrorException
    {
        String ans = "";
        while(hasNext() && isDigit(currentChar))
        {
            ans += currentChar;
            eat(currentChar);
        }
        return ans;
    }

    /**
     * Scans in an identifier (defined as a letter followed by an unbroken sequence
     * of either a digit or a letter) by continously eating the next character until
     * the sequence is broken
     * 
     * @return  the identifier, defined above
     * @throws ScanErrorException   if there is an illegal character / if the expected
     *                              value of the character stream does not match actual
     */
    private String scanIdentifier() throws ScanErrorException
    {
        String ans = "";
        if(isLetter(currentChar))
        {
            ans += currentChar;
            eat(currentChar);
        }
        else
            return null;

        while(hasNext() && isDigit(currentChar) || isLetter(currentChar))
        {
            ans += currentChar;
            eat(currentChar);
        }
        return ans;
    }

    /**
     * Scans in an operand, defined by this list: [‘=’ ‘+’ ‘-‘ ‘*’ ‘/’ ‘%’ ‘(‘ ‘)’ ';' ':' '<' '>']
     * 
     * @return  the operand, defined above
     * @throws ScanErrorException   if there is an illegal character / if the expected
     *                              value of the character stream does not match actual
     */
    private String scanOperand() throws ScanErrorException
    {
        String ans = "";
        if(hasNext() && isOperand(currentChar))
        {
            String prev = currentChar;
            eat(currentChar);
            if(((prev.equals(":") || prev.equals("<") || prev.equals(">")) && currentChar.equals("=")) 
                || prev.equals("<") && currentChar.equals(">"))
            {
                String temp = currentChar;
                eat(currentChar);
                return prev + temp;
            }
                
            if(prev.equals("/") && currentChar.equals("/"))
            {
                while(!currentChar.equals("\n"))
                    eat(currentChar);
                return "";
            }
            ans += prev;
        }
        return ans;
    } 

    /**
     * Returns whether there are any more tokens
     * 
     * @return  a boolean value indicating if there are any more tokens
     */
    public boolean hasNext()
    {
        return !eof;
    }

    /**
     * Returns the next token in the file. nextToken() will skip whitespaces, 
     * and it returns the next number, letter, or operand in the file
     * 
     * @return  the next token in the file, based on the designations above
     * @throws ScanErrorException   if there is an illegal character / if the expected
     *                              value of the character stream does not match actual
     */
    public String nextToken() throws ScanErrorException
    {
        while(hasNext() && isWhiteSpace(currentChar))
            eat(currentChar);

        if(!hasNext())
            return "END";
        
        if(isDigit(currentChar))
            return scanNumber();
        if(isLetter(currentChar))
            return scanIdentifier();
        if(isOperand(currentChar))
            return scanOperand();

        // unknown character
        throw new ScanErrorException("Unknown character: " + currentChar);
    }
}
