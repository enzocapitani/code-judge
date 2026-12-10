import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

import exceptions.FileDontExistsException;

public class App {

    public static void main(String[] args) throws Exception {

        String fileName = "er";

        String compiler = "g++",
                codePath = "cpp-codes\\" + fileName + ".cpp",
                executor = "-o",
                executable = "cpp-codes\\" + fileName + ".exe";

        Path filePath = Path.of(codePath);

        if(!fileExists(filePath)){
            throw new FileDontExistsException("[INTERNAL ERROR] : File don't exists on -> " + filePath.toAbsolutePath());
        }

        // Build the process
        ProcessBuilder processBuilder = new ProcessBuilder(compiler, filePath.toString(), executor, executable);
        processBuilder.redirectErrorStream(true);

        // Start the process to compile of the file
        Process process = processBuilder.start();
        
        String returnMessage = returnMessage(process.getInputStream());

        /*
         * Give the output of the code of cpp file
         * output code + error massage (if haves) + output message (if haves)
         */
        System.out.println(String.valueOf(process.waitFor()) + '\n' + returnMessage);

    }

    static String returnMessage(InputStream stream) throws IOException {

        byte[] bytes = stream.readAllBytes();
        return new String(bytes);

    }

    static boolean fileExists(Path filePath){
        return Files.isRegularFile(filePath);
    }

}
