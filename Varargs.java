public class Varargs {
    static  void func(int...a){
   IO.println(" ARUGUMNETS NUMBERS ARE:"+a.length);
    
     for (int m:a){
        IO.println(m +" ");
     }
     IO.println();
    }
     public  static  void main(String[]args){
        func(99);
        func(888);
        func(90);
     }
}
