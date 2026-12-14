import service.CppJudge;

public class App {

    public static void main(String[] args) throws Exception {
        CppJudge cppJudge = new CppJudge("sum.cpp");

        cppJudge.judge();
    }

}
