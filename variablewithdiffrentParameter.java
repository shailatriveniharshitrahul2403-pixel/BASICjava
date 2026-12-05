public class variablewithdiffrentParameter {
    static  void func(String s,int ... x){
        IO.println("String:"+ s);
        IO.println("number of argument:"+ x.length);

        for (int m :x){
            IO.println();
        }
        IO.println();

    }
    public static void main(String[]args){
        func("my job portal", 35645);
        func("csp", 46564);
        func("my name is john", 0);
    }
    
}
