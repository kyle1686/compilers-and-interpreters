package oldast;

import environment.Environment;

/**
 * The Expression class defines a mathematically valid combination of numbers and/or operators. 
 * There are a number of classes that extend this, namely the Number, Variable, and BinOp classes
 * 
 * @author  Kyle Li
 * @verison 10/19/23
 */
public abstract class Expression 
{
    public abstract int eval(Environment env);
}
