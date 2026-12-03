public class variableArgument {
    static void myInteger(int...x){
        for(int myInteger:x){
            IO.println(myInteger +" ");
        }
        IO.println();
    }
    public  static  void main(String[]args){
        myInteger(3,7,8);
        myInteger(4);
        myInteger(5);
    }
    
}
