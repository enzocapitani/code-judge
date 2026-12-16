import java.io.IOException;

import exceptions.FileDontExistsException;
import service.CppJudge;

public class App {

    public static void main(String[] args) throws Exception {
        CppJudge cppJudge = new CppJudge("err");

        try {
            cppJudge.judge();
        } catch (FileDontExistsException e) {
            System.err.println(e.getMessage());
            System.exit(1);
        } catch (IOException e) {
            System.err.println(e.getMessage());
            System.exit(1);
        }
    }

}
