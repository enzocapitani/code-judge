package service;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

import data.format.CppReturn;
import exceptions.FileDontExistsException;

public class Compiler {
    
    private String codePath = "cpp-codes", fileName;

    private final String compiler = "g++",
            executor = "-o";
    
    public Compiler(String filename){
        this.fileName = filename;
    }

    public CppReturn compile()throws IOException, FileDontExistsException{
        Process process;
        String returnMessage;
        process = startProcessBuilder().start();
        returnMessage = returnMessage(process.getInputStream());
        
        try{
            return new CppReturn(process.waitFor(), returnMessage);
        } catch (InterruptedException e){
            return new CppReturn(9, returnMessage);
        }

    }

    private ProcessBuilder startProcessBuilder() throws FileDontExistsException {
        Path filePath = Path.of(codePath+"\\"+fileName);

        if(!fileExists(filePath)){
            throw new FileDontExistsException("[INTERNAL ERROR] : File not found in -> "+filePath.toAbsolutePath());
        }
        
        ProcessBuilder processBuilder = new ProcessBuilder(compiler, filePath.toString(), executor, fileName+".exe");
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
