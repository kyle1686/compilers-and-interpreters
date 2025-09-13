package oldast;

import environment.Environment;
/**
 * The While statement defines a while statement, involving a Condition and a Block statement. 
 * The Block statement continues executing as long as the Condition is true
 * 
 * @author  Kyle Li
 * @verison 10/19/23
 */
public class While extends Statement
{
    private Expression cond;
    private Statement block;
    /**
     * The constructor for the While class
     * 
     * @param name  the name to be assigned
     */
    public While(Expression cond, Statement block)
    {
        this.cond = cond;
        this.block = block;
    }

    /**
     * Executes the while statement as long as the condition is true, otherwise quit
     * 
     * @param env   the environment
     */
    public void exec(Environment env)
    {
        while(cond.eval(env) > 0)
            block.exec(env);
    }
}
