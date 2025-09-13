package ast;

import environment.Environment;
import java.util.List;

/**
 * The Program class defines the entire block of code; this includes the procedure declarations 
 * and the rest of the code as well. 
 * 
 * @author  Kyle Li
 * @verison 11/2/23
 */
public class Program extends Statement
{
    private List<ProcedureDeclaration> procedures;
    private Statement stmt;
    /**
     * The constructor for the Program class
     * 
     * @param ls the list of all the procedure declarations
     * @param stmt  the statement to be executed
     */
    public Program(List<ProcedureDeclaration> procedures, Statement stmt)
    {
        this.procedures = procedures;
        this.stmt = stmt;
    }

    /**
     * Defines all the procedures and executes the main body of the code
     * 
     * @param env   the environment
     */
    public void exec(Environment env)
    {
        for(ProcedureDeclaration procedure : procedures)
        {
            env.setProcedure(procedure.getName(), procedure);
        }
        stmt.exec(env);
    }
}