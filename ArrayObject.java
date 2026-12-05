class religion{
    int myNumber;
    String myString;
      String originPlace;
    religion(int myNumber, String myString,String originPlace){
        this.myNumber =myNumber;
        this.myString = myString;
        this.originPlace = originPlace;

    }

}

public  class ArrayObject {
 void main (){
    religion [] myArr= new religion[4];
    // how to create objects 
    myArr [0] = new religion(1, "HINDUGIM", "VARANASI");
    myArr [1] = new  religion(2, "ISLAM", "MAKKA");
    myArr [2] = new  religion(3, "CHRISTINTY", "YERUSLUM");
    myArr [3] = new religion(4, "BUDHIGM", "BOTDH GAYA");
    
// traverse the array
for (religion r :myArr){
    IO.println (r.myNumber + " " + r.myString +" " + r.originPlace);

}
    
}
}