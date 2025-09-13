package oldast;

import environment.Environment;

/**
 * The BinOp class defines an operation between two expressions; the operator can be one of 
 * +, -, *, / and the two expressions should evaluate to integers. 
 * 
 * @author  Kyle Li
 * @verison 10/19/23
 */
public class BinOp extends Expression
{
    private String op;
    private Expression exp1;
    private Expression exp2;
    /**
     * The constructor for the BinOp class; initalizes the operator and the operands
     * 
     * @param op   the operator 
     * @param exp1  the first operand
     * @param exp2  the second operand
     */
    public BinOp(String op, Expression exp1, Expression exp2)
    {
        this.op = op;
        this.exp1 = exp1;
        this.exp2 = exp2;
    }
    /**
     * Evaulates the BinOp expression using the dictated operator to perform the operation 
     * between the two expressions 
     * 
     * 
     * @param env   the environment
     * @return  the result of the BinOp expression
     */
    public int eval(Environment env)
    {
        
        if(op.equals("*"))
            return exp1.eval(env) * exp2.eval(env);

        else if(op.equals("/"))
            return exp1.eval(env) / exp2.eval(env);

        else if(op.equals("+"))
            return exp1.eval(env) + exp2.eval(env);

        else if(op.equals("-"))
            return exp1.eval(env) - exp2.eval(env);

        else
            throw new RuntimeException("no operator was found");
    }
}
