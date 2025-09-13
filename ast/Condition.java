package oldast;

import environment.Environment;
/**
 * The Condition class defines a conditional between two expressions; calling the eval 
 * for this method checks whether or not the conditional is true given the expressions, 
 * and returns a 'boolean' value (1 if true, 0 if false);
 * 
 * @author  Kyle Li
 * @verison 10/19/23
 */
public class Condition extends Expression
{
    private String op;
    private Expression exp1;
    private Expression exp2;
    /**
     * The constructor for the Condition class; intializes the operator and the expressions
     * 
     * @param name  the name to be assigned
     */
    public Condition(String op, Expression exp1, Expression exp2)
    {
        this.op = op;
        this.exp1 = exp1;
        this.exp2 = exp2; 
    }

    /**
     * Evaluates the boolean expression, returning 1 if true and 0 if false
     * 
     * @param env   the environment
     * @return  1 or 0 based on whether or not the boolean expression evaluates to be true or false
     */
    public int eval(Environment env)
    {
        int a = exp1.eval(env);
        int b = exp2.eval(env);

        if(op.equals("="))  return a == b ? 1 : 0;
        if(op.equals("<>")) return a != b ? 1 : 0;
        if(op.equals("<"))  return a < b ? 1 : 0;
        if(op.equals(">"))  return a > b ? 1 : 0;
        if(op.equals("<=")) return a <= b ? 1 : 0;
        if(op.equals(">=")) return a >= b ? 1 : 0;

        return -1; // not a valid operand 
    }
}
