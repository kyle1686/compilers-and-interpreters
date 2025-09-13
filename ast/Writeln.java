package oldast;

import environment.Environment;
/**
 * The Writeln statement is in effect a print statement that prints the value of the expression
 * contained within
 * 
 * @author  Kyle Li
 * @verison 10/19/23
 */
public class Writeln extends Statement
{
    private Expression exp;
    /**
     * The constructor for the Writeln class; initalizes the expression in the writeln
     * 
     * @param exp   the expression 
     */
    public Writeln(Expression exp)
    {
        this.exp = exp;
    }
    
    /**
     * Prints the value of the expression inside the WRITELN statement
     * 
     * @param env   the environment
     */
    public void exec(Environment env)
    {
        System.out.println(exp.eval(env));
    }
}
