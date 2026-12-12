package service;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

import data.format.CppReturn;
import exceptions.FileDontExistsException;

public class Compiler {
    
    private String codePath, fileName;

    private final String compiler = "g++",
            executor = "-o";
    
    public Compiler(String codePath, String filename){
        this.codePath = codePath;
        this.fileName = filename;
    }

    public CppReturn compile()throws FileDontExistsException, IOException, InterruptedException{
        Process process = startProcessBuilder().start();

        String returnMessage = returnMessage(process.getInputStream());

        
        return new CppReturn(process.waitFor(), returnMessage);
    }

    private ProcessBuilder startProcessBuilder() throws FileDontExistsException {
        Path filePath = Path.of(codePath);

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

}
