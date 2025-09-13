package ast;

import java.util.List;

import environment.Environment;

/**
 * The ProcedureCall class contains a String and a List of Expressions, the former 
 * being the name of the procedure and the latter being the expressions that define
 * the parameters passed into the procedure call. Evaluating the ProcedureCall sets 
 * the variables in the procedure to the values of the corresponding Expressions, then 
 * calls the exec of the ProcedureDeclaration to execute the procedure's block statement

 * 
 * @author  Kyle Li
 * @verison 11/2/23
 */
public class ProcedureCall extends Expression
{
    private String name;
    private List<Expression> paramvals;
    /**
     * The constructor for the ProcedureCall class; stores the name of the procedure
     * 
     * @param name  the name of the procedure
     */
    public ProcedureCall(String name, List<Expression> paramvals)
    {
        this.name = name;
        this.paramvals = paramvals;
    }

    /**
     * Sets the variables in the procedure to the values of the corresponding Expressions, then 
     * calls the exec of the ProcedureDeclaration to execute the procedure's block statement. 
     * Additionally, creates a local variable with the same name as the procedure, and returns the
     * value of that variable at the end. 
     * 
     * @param env   the environment
     * @return  returns the value of the variable with the same name as the procedure
     */
    public int eval(Environment env)
    {
        Environment child = new Environment(env.getGlobal());
        ProcedureDeclaration procedure = env.getProcedure(name);

        List<String> params = procedure.getParams();
        child.declareVariable(name, 0);
        
        for(int i = 0; i < params.size(); i++)
        {
            child.declareVariable(params.get(i), paramvals.get(i).eval(env));
        }

        procedure.exec(child);
        return child.getVariable(name);
    }
}