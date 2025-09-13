package environment;

import java.util.*;

import ast.*;

/**
 * The Environment class is a storage location that keeps track of all defined variables (and procedures as well
 * if the Environment is global). Contains setters and getters for variables and procedures. If the Environment
 * is local, it may have a parent, which is the global Environment. The global Environment is checked to see if 
 * a variable is defined within it, if said variable does not already exist in the local Environment. If it does
 * exist in global but not in local, the global variable value is used; else the variable is created and assigned
 * the default value 0. 
 * 
 * @author  Kyle Li
 * @version 11/2/23
 */
public class Environment 
{
    private Map <String, Integer> varMap;
    private Map <String, ProcedureDeclaration> procedureMap;
    private Environment parent;
    /**
     * Initializes the HashMap that contains the names and corresponding values of all the variables
     */
    public Environment(Environment parent)
    {
        varMap = new HashMap<String, Integer>(); 
        procedureMap = new HashMap<String, ProcedureDeclaration>();
        this.parent = parent;
    }

    /**
     * Declares the variabe locally and assigns it the value parameter
     * 
     * @param variable  the variable
     * @param value     the value parameter
     */
    public void declareVariable(String variable, int value)
    {
        varMap.put(variable, value);
    }

    /**
     * associates the given variable name with the given value
     * 
     * @param variable  the variable
     * @param value the value
     */
    public void setVariable(String variable, int value)
    {
        if(parent != null && parent.varMap.containsKey(variable))
            parent.varMap.put(variable, value);
        else
            varMap.put(variable, value);
    }

    /**
     * returns the value associated with the given variable name
     * 
     * @param variable  the variable
     * @return  the value associated with variable
     */
    public int getVariable(String variable)
    {
        if(varMap.containsKey(variable))
        {
            return varMap.get(variable);
        }
        else if(parent.varMap.containsKey(variable))
        {
            return parent.varMap.get(variable);
        }
        else
        {
            varMap.put(variable, 0);
            return 0;
        }
    }

    /**
     * associates the given procedure name with the given statement
     * 
     * @param name  the procedure name
     * @param stmt   the statement
     */
    public void setProcedure(String name, ProcedureDeclaration procedure)
    {
        if(parent == null)
            procedureMap.put(name, procedure);
        else
            parent.procedureMap.put(name, procedure);
    }

    /**
     * returns the statement associated with the given procedure name
     * 
     * @param name  the procedure name
     * @return  the statement associated with the procedure name
     */
    public ProcedureDeclaration getProcedure(String name)
    {
        if(parent == null)
        {
            if(procedureMap.containsKey(name))
                return procedureMap.get(name);
        }
        else
        {
            if(parent.procedureMap.containsKey(name))
                return parent.procedureMap.get(name);
        }
        return null;
    }

    /**
     * Returns the global environment
     * 
     * @return  the global environment
     */
    public Environment getGlobal()
    {
        if(parent == null)
            return this;
        return this.parent;
    }
}
