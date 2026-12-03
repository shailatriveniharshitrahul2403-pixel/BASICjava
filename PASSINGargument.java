public class PASSINGargument {
    public  static  void main(java.lang.String[]args){
        if(args.length!= 2){
            IO.println("provide the number");
            return;

        }
        int x=Integer.parseInt(args[0]);
        int y=Integer.parseInt(args[1]);
        IO.println("Sum:"+(x+y));
    }
    
}
