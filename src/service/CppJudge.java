package service;

import java.io.IOException;

import data.format.CppResponse;
import data.format.CppReturn;
import exceptions.FileDontExistsException;

// This class is for compiling cpp codes -> Uses g++, process and 
public class CppJudge {
    private final Compiler compiler;
    private final Executor executor;

    private CppReturn compilerReturn;

    private String fileName;

    public CppJudge(String fileName) {
        this.fileName = fileName;
        this.compiler = new Compiler();
        this.executor = new Executor();
    }

    public void judge() throws FileDontExistsException {
        System.out.println("====[COMPILING]====");
        compileCpp();

        if(compilerReturn == null) throw new FileDontExistsException("[INTERNAL ERROR] : File not found");

        System.out.println("EXIT CODE: "+compilerReturn.exitCode());
        
        if(compilerReturn.exitCode() == 0){
            System.out.println("====[COMPILATION OK]====");
            try {
                CppReturn cppReturn = executor.execute(fileName);
                System.out.println(cppReturn.returnMessage());
                System.out.println("EXIT CODE : "+cppReturn.exitCode());
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            
            System.out.println("====[COMPILATION ERROR]====");
            System.out.println("[ERROR MESSAGE] : "+compilerReturn.returnMessage());
        }
        
    }
    
    public void compileCpp(){
        
        try {
            compilerReturn = compiler.compile(fileName);
        } catch (FileDontExistsException e){
            e.printStackTrace();
        } catch(IOException e){
            e.printStackTrace();
        }
    }

    public String getFileName(){
        return this.fileName;
    }

}
