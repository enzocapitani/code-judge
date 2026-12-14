package service;

import java.io.IOException;
import data.format.CppReturn;
import exceptions.FileDontExistsException;

// This class is for compiling cpp codes -> Uses g++, process and 
public class CppJudge {

    private final String relativeDirectory = "cpp-codes";

    private final Compiler compiler;

    private CppReturn compilerReturn;

    public CppJudge(String fileName) {
        compiler = new Compiler(fileName);
    }

    public void judge() {

        compileCpp();

        System.out.println(compilerReturn.exitCode());
        System.out.println(compilerReturn.returnMessage());
    
    }
    
    public void compileCpp(){
        
        try {
            compilerReturn = compiler.compile();
        } catch (FileDontExistsException e){
            e.printStackTrace();
        } catch(IOException e){
            e.printStackTrace();
        }
    }

    

}
