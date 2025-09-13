package ast;

import environment.Environment;

/**
 * The Assignment class defines an assignment operation; it contains information about
 * the variable to modify and the value that the variable should be modified to
 * 
 * @author  Kyle Li
 * @verison 10/31/23
 */
public class Assignment extends Statement
{
    private String var;
    private Expression exp;
    /**
     * The constructor for the Assignment class
     * 
     * @param var   the variable
     * @param exp   the expression 
     */
    public Assignment(String var, Expression exp)
    {
        this.var = var;
        this.exp = exp;
    }

    /**
     * Executes the assignment statement, setting the value of the expression to 
     * the given variable
     * 
     * @param env   the environment
     */
    public void exec(Environment env)
    {
        env.setVariable(var, exp.eval(env));
    }
}