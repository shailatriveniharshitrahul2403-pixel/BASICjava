abstract class callingABstractedmETHOD {
    abstract void result();
}
    // addition class
 class Add extends callingABstractedmETHOD{
    void result(){
        int a=9, b=9;
        IO.println(a+b);
    }
    }
    // subtaction class
     class Sub extends callingABstractedmETHOD{
            void result(){
                int a=9, b=7;
                IO.println(a-b);

            }
             // multiplication
             class  Mul extends  callingABstractedmETHOD{
                void result (){
                    int a=8, b=4;
                    IO.println(a*b);
                }
             }
             // divsion
             class  Div extends callingABstractedmETHOD{
                void result (){
                    int a=72, b=9;
                    IO.println(72/9);
                }
             }
            // driver class
            void  main(){
                callingABstractedmETHOD f1= new Add(); 
                f1.result();
                    
             callingABstractedmETHOD f2 = new Sub();
             f2.result();
             callingABstractedmETHOD f3 = new Mul();
             f3.result();
             callingABstractedmETHOD f4 = new Div();
             f4.result();

            }
            
        }
    


    

