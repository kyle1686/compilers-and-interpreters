package oldast;

import environment.Environment;

/**
 * The Number class defines and stores a number; evaluating the Number returns the value stored
 * 
 * @author  Kyle Li
 * @verison 10/19/23
 */
public class Number extends Expression
{
    private int val;
    /**
     * The constructor for the Number class; assigns a value to a Number
     * 
     * @param val   the value to be assigned
     */
    public Number(int val)
    {
        this.val = val;
    }
    /**
     * Evaulates the Number expression (the value stored inside)
     * 
     * @param env   the environment
     * @return  the value stored inside the Number (val)
     */
    public int eval(Environment env)
    {
        return val;
    }
}
