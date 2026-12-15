package service;

import java.io.IOException;
import java.io.InputStream;
import java.lang.ProcessBuilder.Redirect;

import data.format.CppResponse;
import data.format.CppReturn;

public class Executor {
    
    public Executor(){}

    public CppReturn execute(String fileName) throws IOException{
        Process process = buildProcess(fileName).start();

        String returnMessage = returnMessage(process.getInputStream());
        
        try{
            return new CppReturn(process.waitFor(), returnMessage);
        } catch (InterruptedException e){
            return new CppReturn(9, returnMessage);
        }
    } 

     protected String returnMessage(InputStream inputStream) throws IOException{
        byte[] messageBytes = inputStream.readAllBytes();
        return new String(messageBytes);
    }

    private ProcessBuilder buildProcess(String fileName){
        ProcessBuilder processBuilder = new ProcessBuilder("cpp-codes\\"+fileName+".exe");
        processBuilder.redirectError(Redirect.DISCARD);

        return processBuilder;
    }   

}
