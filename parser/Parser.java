package parser;
import scanner.ScanErrorException;
import scanner.Scanner;

import java.util.*;

/**
 * The Parser class  uses a scanner to read in the input file and check the grammatical
 * accuracy of the code. 
 * 
 * @author  Kyle Li
 * @verison 10/4/23
 */
public class Parser
{
    private Scanner sc;
    private String curr;
    private Map <String, Integer> m;
    /**
     * Constructor for Parser objects that takes in a Scanner and initializes the
     * instance variables. 
     * 
     * @param s the scanner to be passed in
     */
    public Parser(Scanner s) throws ScanErrorException
    {
        sc = s;
        curr = sc.nextToken();
        m = new HashMap<String, Integer>();
    }

    /**
     * Checks if the current char is equal to expected, throws an IllegalArgumentException
     * otherwise. Throws a ScanErrorException under certain conditions detailed below.
     * 
     * @param expected   the string to be compared with the current char
     * @throws ScanErrorException   if the expected value of the character stream does not 
     *                              match curr
     */
    private void eat(String expected) throws ScanErrorException
    {
        if(expected.equals(curr))
        {
            curr = sc.nextToken();
        }
        else
        {
            throw new IllegalArgumentException("Expected token " + expected + ", found " + curr);
        }
    }

    /**
     * Parses the next token and returns the integer value of that token
     * 
     * @precondition    current token is an integer
     * @postcondition   number token has been eaten
     * @return  the value of the parsed integer
     */
    private int parseNumber() throws ScanErrorException
    {
        int num = Integer.parseInt(curr);
        eat(curr);
        return num;
    }

    /**
     * Parses the next statement, which could be a block (BEGIN to END), a WRITELN statement
     * (in which case the result of the expression inside will be printed), or assignment 
     * statements
     */
    public void parseStatement() throws ScanErrorException
    {
        
        if(curr.equals("BEGIN"))
        {
            eat("BEGIN");

            while(!curr.equals("END"))
                parseStatement();

            eat("END");
            eat(";");
        }
        else if(curr.equals("WRITELN"))
        {
            eat("WRITELN");
            eat("(");
            int num = parseTerm();
            System.out.println(num);
            eat(")");
            eat(";");
        }
        else
        {
            String str = curr;

            if(!m.containsKey(str))
                m.put(str, 0);

            eat(curr);
            eat(":=");

            int val = parseTerm();
            
            m.put(str, val);

            eat(";");
        }
    }

    /**
     * Parses the next factor, which is defined as a combination of open / close parentheses, any 
     * negative signs, and a number. 
     * 
     * @precondition    curr satisfies the definition of a factor
     * @postcondition   factor token has been eaten
     * 
     * @return  the factor's value
     */
    private int parseFactor() throws ScanErrorException
    {
        if(curr.equals("("))
        {
            eat("(");
            int num = parseTerm();
            eat(")");
            return num;
        }
        if(curr.equals("-"))
        {
            eat("-");
            return -1 * parseFactor();
        }
        if(m.containsKey(curr))
        {
            String str = curr;
            eat(curr);
            return m.get(str);
        }
        return parseNumber();
    }

    /**
     * Parses the next term, which is defined as a combination of factors mixed together with operators
     * (+, -, *, /) and parentheses to form a valid mathematical expression. 
     * 
     * @precondition    curr satisfies the definition of a term
     * @postcondition   factor token has been eaten
     */
    private int parseTerm() throws ScanErrorException
    {
        int num = parseFactor();
        while(!curr.equals(")"))
        {
            if(curr.equals("*"))
            {
                eat("*");
                num *= parseFactor();
            }
            else if(curr.equals("/"))
            {
                eat("/");
                num /= parseFactor();
            }
            else if(curr.equals("+"))
            {
                eat("+");
                num += parseTerm();
            }
            else if(curr.equals("-"))
            {
                eat("-");
                num -= parseTerm();
            }
            else
                break;
        }
        return num;
    }
}