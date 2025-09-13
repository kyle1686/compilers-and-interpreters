package oldast;

import environment.Environment;
/**
 * The Statement class defines a line of code that involves executing a command. The Assignment, 
 * Block, Condition, If, While, and Writeln classes extend this class. 
 * 
 * @author  Kyle Li
 * @verison 10/19/23
 */
public abstract class Statement 
{
    public abstract void exec(Environment env);
}
