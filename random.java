import java.util.Random;
public class random {
    void main(){
        // creating random object
        Random rand= new Random();
        // generate a number frpm 0 to 2000
        int number=rand.nextInt(200999990);
        IO.println(" a Random Number:"+ number);

    }
    
}
