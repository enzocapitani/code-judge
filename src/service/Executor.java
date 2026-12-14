package service;

import java.io.IOException;
import java.io.InputStream;

import data.format.CppResponse;

public class Executor {

    private String executablePath, fileName;
    
    public Executor(String executablePath, String fileName){
        this.executablePath = executablePath;
        this.fileName = fileName;
    }

    public CppResponse execute() throws IOException{
        Process process = buildProcess().start();

        String returnMessage = returnMessage(process.getInputStream());
        
        return new CppResponse(returnMessage);
    } 

     protected String returnMessage(InputStream inputStream) throws IOException{
        byte[] messageBytes = inputStream.readAllBytes();
        return new String(messageBytes);
    }

    private ProcessBuilder buildProcess(){
        ProcessBuilder processBuilder = new ProcessBuilder(fileName+".exe");
        processBuilder.redirectError();

        return processBuilder;
    }   

}
