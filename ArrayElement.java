public class ArrayElement {
    void  main () {
    int [] myArr= {575,8099,57657,798};// how to acess thg element
    IO.println("second element:"+ myArr[1]);
    // update elment
    myArr [3]=87578;
     //how to traveres the array
     IO.println("AFTER TRAVERSING THE ARRAY:" );
      for ( int x=0;x< myArr.length; x++){
        IO.println(myArr[x]);

  }
  // how to find array length
  IO.println ("\nthe array length:"+myArr.length);
 }
}