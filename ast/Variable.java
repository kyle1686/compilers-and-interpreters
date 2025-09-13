package oldast;

import environment.Environment;

/**
 * The Variable class defines a string with a value associated to it
 * 
 * @author  Kyle Li
 * @verison 10/19/23
 */
public class Variable extends Expression
{
    private String name;
    /**
     * The constructor for the Variable class; assigns the name of the Variable
     * 
     * @param name  the name to be assigned
     */
    public Variable(String name)
    {
        this.name = name;
    }

    /**
     * Finds the value stored in the variable and returns it
     * 
     * @param env   the environment
     * @return  the value stored in the variable
     */
    public int eval(Environment env)
    {
        return env.getVariable(name);
    }
}
