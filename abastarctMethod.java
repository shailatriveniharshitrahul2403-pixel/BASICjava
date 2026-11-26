abstract class A {
    abstract void  x1();
    void  x2 (){
        IO.println("this is my absatract method");
    }
}
class B extends  A {
    void x1() {
        IO.println(" this is my x1 implemetion in abstract method");
    }
}
    








public class abastarctMethod {
    void  main(){
        B b= new B();
        b.x1();;
        b.x2();

    }
    
}
