package ast;

import environment.Environment;
import java.util.List;

/**
 * The ProcedureDeclaration class contains the name of the procedure, the statement that the procedure
 * is defined by, as well as any parameters that the procedure may have. Executing the ProcedureDeclaration
 * executes the statement contained within. 
 * 
 * @author  Kyle Li
 * @verison 11/2/23
 */
public class ProcedureDeclaration extends Statement
{
    private String name; 
    private Statement stmt;
    private List<String> params;
    /**
     * The constructor for the ProcedureDeclaration class; stores the name of the procedure
     * and the defined statement associated with it
     * 
     * @param name  the name of the procedure
     * @param stmt   the statement containing the ProcedureDeclaration's instructions
     * @param params    a list of the parameters declared in the Procedure
     */
    public ProcedureDeclaration(String name, Statement stmt, List<String> params)
    {
        this.name = name;
        this.stmt = stmt;
        this.params = params;
    }

    /**
     * Gets the name of the ProcedureDeclaration
     * 
     * @return  the name of the ProcedureDeclaration
     */
    public String getName()
    {
        return name;
    }

    /**
     * Gets the parameters in the ProcedureDeclaration, as a List of Strings
     * 
     * @return  the parameters in the ProcedureDeclaration, as a List of Strings
     */
    public List<String> getParams()
    {
        return params;
    }

    /**
     * Executes the statement defined in the ProcedureDeclaration
     * 
     * @param env   the environment
     */
    public void exec(Environment env)
    {
        stmt.exec(env);
    }
}
