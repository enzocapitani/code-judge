package service;

import java.io.IOException;
import java.nio.file.Path;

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

    public void judge() throws FileDontExistsException, IOException {
        System.out.println("====[COMPILING]====");
        compileCpp();

        System.out.println("EXIT CODE: "+compilerReturn.exitCode());
        
        if(compilerReturn.exitCode() == 0){
            System.out.println("====[COMPILATION OK]====");
            CppReturn cppReturn = executor.execute(fileName);
            System.out.println(cppReturn.returnMessage());
            System.out.println("EXIT CODE : "+cppReturn.exitCode());
        } else {
            System.out.println("====[COMPILATION ERROR]====");
            System.out.println("[ERROR MESSAGE] : "+compilerReturn.returnMessage());
        }
        
    }
    
    public void compileCpp() throws FileDontExistsException, IOException{
        compilerReturn = compiler.compile(fileName);
    }

    public String getFileName(){
        return this.fileName;
    }

}
