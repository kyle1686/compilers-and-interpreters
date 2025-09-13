package ast;

import java.util.List;
import environment.Environment;
/**
 * The Block class defines a list of other Statements bounded by a BEGIN and an END. 
 * 
 * @author  Kyle Li
 * @verison 10/31/23
 */
public class Block extends Statement
{
    private List<Statement> stmts;   
    /**
     * The constructor for the Block class
     * 
     * @param stmts the list of all the statements
     */
    public Block(List<Statement> stmts)
    {
        this.stmts = stmts;
    }

    /**
     * Executes the block statement, i.e. calls the exec of all Statements within the Block
     * 
     * @param env   the environment
     */
    public void exec(Environment env)
    {
        for(Statement s : stmts)
            s.exec(env);
    }
}
