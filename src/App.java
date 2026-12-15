import exceptions.FileDontExistsException;
import service.CppJudge;

public class App {

    public static void main(String[] args) throws Exception {
        CppJudge cppJudge = new CppJudge("sum");

        try {
            cppJudge.judge();
        } catch (FileDontExistsException e) {
            System.err.println("[INTERNAL ERROR] : "+cppJudge.getFileName()+".cpp not found in program, please put a valid file...");
        }
    }

}
