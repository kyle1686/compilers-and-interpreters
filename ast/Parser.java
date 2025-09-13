package oldast;
import scanner.ScanErrorException;
import scanner.Scanner;

import java.util.*;


/**
 * The Parser class uses a scanner to read in the input file and check the grammatical accuracy of the code. Has many 
 * parseXXX methods that parse specific small things at a time to facilitate things. Parser checks one token at a time,
 * checking the order of the token with the previous tokens to make sure the token is syntactically correct, and calling 
 * eat() if it works; if not, an IllegalArgumentException is thrown. Parser continues to parse until either a token in
 * an incorrect location is discovered, a '.' is found within the file, or if the end of the file is reached. 
 * 
 * @author  Kyle Li
 * @verison 10/19/23
 */
public class Parser
{
    private Scanner sc;
    private String curr;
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
    private Expression parseNumber() throws ScanErrorException
    {
        int num = Integer.parseInt(curr);
        eat(curr); 
        return new Number(num);
    }

    /**
     * Parses the next statement, which could be a block (BEGIN to END), a WRITELN statement
     * (in which case the result of the expression inside will be printed), or assignment 
     * statements
     */
    public Statement parseStatement() throws ScanErrorException
    {
        if(curr.equals("BEGIN"))
        {
            eat("BEGIN");
            List<Statement> ls = new ArrayList<Statement>();

            while(!curr.equals("END"))
                ls.add(parseStatement());
            
            eat("END");
            eat(";");
            return new Block(ls);
        }
        else if(curr.equals("WRITELN"))
        {
            eat("WRITELN");
            eat("(");
            Expression exp = parseExpression();
            eat(")");
            eat(";");
            return new Writeln(exp);
        }
        else if(curr.equals("IF"))
        {
            eat("IF");
            Expression cond = parseCondition();
            eat("THEN");
            return new If(cond, parseStatement());
        }
        else if(curr.equals("WHILE"))
        {
            eat("WHILE");
            Expression cond = parseCondition();
            eat("DO");
            return new While(cond, parseStatement());
        }
        else 
        {
            String var = curr;
            eat(curr);
            eat(":=");
            Expression exp = parseExpression();
            eat(";");
            return new Assignment(var, exp);
        }
    }

    /**
     * Parses the next factor, which is defined as a combination of open / close parentheses, any 
     * negative signs, and a number. 
     * 
     * @precondition    curr satisfies the definition of a factor, defined above
     * @postcondition   factor token has been eaten
     * 
     * @return  the factor's value
     */
    private Expression parseFactor() throws ScanErrorException
    {
        if(curr.equals("("))
        {
            eat("(");
            Expression exp = parseExpression();
            eat(")");
            return exp;
        }
        else if(curr.equals("-"))
        {
            eat("-");
            return new BinOp("*", new Number(-1), parseFactor());
        }
        else if(curr.matches("[A-Za-z]([A-Za-z]|\\d)*"))
        {
            String var = curr;
            eat(curr);
            return new Variable(var);
        }
        return parseNumber();
    }

    /**
     * Parses the next term, which is defined as two factors connected with an operator
     * 
     * @return  the next term
     */
    private Expression parseTerm() throws ScanErrorException
    {
        Expression exp = parseFactor();
        while(curr.equals("*") || curr.equals("/"))
        {
            Expression temp = exp;
            if(curr.equals("*"))
            {
                eat("*");
                exp = new BinOp("*", temp, parseFactor());
            }
            if(curr.equals("/"))
            {
                eat("/");
                exp = new BinOp("/", temp, parseFactor());
            }
        }
        return exp;
    }

    /**
     * Parses the next expression, which is defined as a combination of factors mixed together with operators
     * (+, -, *, /) and parentheses to form a valid mathematical expression. 
     * 
     * @precondition    curr satisfies the definition of a expression
     * @postcondition   factor token has been eaten
     */
    private Expression parseExpression() throws ScanErrorException
    {
        Expression exp = parseTerm();
        while(curr.equals("+") || curr.equals("-"))
        {
            Expression temp = exp;
            if(curr.equals("+"))
            {
                eat("+");
                exp = new BinOp("+", temp, parseTerm());
            }
            if(curr.equals("-"))
            {
                eat("-");
                exp = new BinOp("-", temp, parseTerm());
            }
        }
        return exp;
    }

    /**
     * Parses a conditional statement; returns the boolean value of the statement
     * 
     * @return  returns the boolean value of the statement
     */
    private Expression parseCondition() throws ScanErrorException
    {
        Expression exp1 = parseExpression();
        String op = curr;
        eat(curr);
        Expression exp2 = parseExpression();
        return new Condition(op, exp1, exp2);
    }
}