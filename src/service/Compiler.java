package service;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

import data.format.CppReturn;
import exceptions.FileDontExistsException;

public class Compiler {
    
    private String codePath = "cpp-codes";

    private final String compiler = "g++",
            executor = "-o";
    
    public Compiler(){
    }

    public CppReturn compile(String fileName)throws IOException, FileDontExistsException{
        Process process;
        String returnMessage;
        process = startProcessBuilder(fileName).start();
        returnMessage = returnMessage(process.getInputStream());
        
        try{
            return new CppReturn(process.waitFor(), returnMessage);
        } catch (InterruptedException e){
            return new CppReturn(9, returnMessage);
        }

    }

    private ProcessBuilder startProcessBuilder(String fileName) throws FileDontExistsException {
        Path filePath = Path.of(codePath+"\\"+fileName+".cpp");

        if(!fileExists(filePath)){
            throw new FileDontExistsException("[INTERNAL ERROR] : "+fileName+".cpp not found in -> "+filePath.toAbsolutePath());
        }

        System.out.println(filePath.toString());
        
        ProcessBuilder processBuilder = new ProcessBuilder(compiler, filePath.toString(), executor, "cpp-codes\\"+fileName+".exe");
        processBuilder.redirectErrorStream(true);
    
        return processBuilder;
    }

    protected String returnMessage(InputStream inputStream) throws IOException{
        byte[] messageBytes = inputStream.readAllBytes();
        return new String(messageBytes);
    }

    protected boolean fileExists(Path filePath){
        return Files.isRegularFile(filePath);
    }

    public String getCodePath(){
        return this.codePath;
    }

}
