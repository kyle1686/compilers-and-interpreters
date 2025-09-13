package oldast;

import java.util.List;
import environment.Environment;
/**
 * The Block class defines a list of all statements that fall between the block's BEGIN
 * and END
 * 
 * @author  Kyle Li
 * @verison 10/19/23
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
