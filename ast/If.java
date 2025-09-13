package oldast;

import environment.Environment;
/**
 * The If class defines an if statement, involving a Condition and a Block statement. Executing the If
 * statement involves checking if the condition is true, executing the block statement if so and doing
 * nothing otherwise
 * 
 * @author  Kyle Li
 * @verison 10/19/23
 */
public class If extends Statement
{
    private Expression cond;
    private Statement block;
    /**
     * The constructor for the If class
     * 
     * @param name  the name to be assigned
     */
    public If(Expression cond, Statement block)
    {
        this.cond = cond;
        this.block = block;
    }

    /**
     * Executes the if statement if the condition is true, otherwise do nothing
     * 
     * @param env   the environment
     */
    public void exec(Environment env)
    {
        if(cond.eval(env) > 0)
            block.exec(env);
    }
}
