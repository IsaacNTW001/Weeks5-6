import java.awt.Color;
public class NumericalArrays {


  public static int []SortIntegerArrayInAscendingOrder(int [] integerArray){
    int tempValue = 0;

    for(int i=0, k=1; i<integerArray.length;i++,k++){
      if(k<integerArray.length){
        if(integerArray[i]>integerArray[k]){
          tempValue= integerArray[k];
          integerArray[k]=integerArray[i];
          integerArray[i] = tempValue;

        }
      }
    }
    return integerArray;

  }

  public static int []SortIntegerArrayInDescendingOrder(int [] integerArray){
    int tempValue = 0;

    for(int i=0, k=1; i<integerArray.length;i++,k++){
      if(k<integerArray.length){
        if(integerArray[i]<integerArray[k]){
          tempValue= integerArray[k];
          integerArray[k]=integerArray[i];
          integerArray[i] = tempValue;

        }
      }
    }
    return integerArray;

  }



  /*
   * Returns the smallest value in the array of doubles it gets as argument.
   */
  public static double min(double[] numarray) {
    double min = Double.MAX_VALUE;

    double temp = 0;

    for(int i=0; i<numarray.length;i++){
      temp=numarray[i];
      if(temp<min){
        min=temp;
      }

    }
    
    // Compare every value in numarray to max, if the value is smaller
    // than min, replace min!
    
    return min;
  }



  /*
   * Returns the largest value in in the array of doubles it gets as argument.
   */
  public static double max(double[] numarray) {
    double max = Double.MIN_VALUE;
    double temp = 0;


    for(int i=0; i<numarray.length;i++){
      temp = numarray[i];

      if(temp>max){
        max = temp;
      }
    }


    // Compare every value in numarray to max, if the value is greater
    // than max, replace max!

    return max;
  }

  /*
   * Returns the smallest value in in the array of ints it gets as argument.
   */
  public static int min(int[] numarray) {
    int min = Integer.MAX_VALUE;
    int temp = 0;

    for(int i=0; i<numarray.length; i++){
      temp = numarray[i];

      if(temp<min){
        min = temp;
      }
    }
    
    // Compare every value in numarray to max, if the value is smaller
    // than min, replace min!

    return min;
  }

  /*
   * Returns the largest value in in the array of ints it gets as argument.
   */
  public static int max(int[] numarray) {
    int max = Integer.MIN_VALUE;
    int temp = 0;

    for(int i=0; i<numarray.length-1;i++){
      temp = numarray[i];
      if(temp>max){
        max = temp;
      }

    }

    
    // Compare every value in numarray to max, if the value is greater
    // than max, replace max!

    return max;
  }

  /*
   * Returns the addition of all the values in he array of doubles it gets
   * as argument.
   */
  public static double sum(double[] numarray) {
    double sum = 0;
    
    for(int i = 0; i<numarray.length-1;i++){
      sum += numarray[i];
    }
    // Go through every element in the array and add it to sum

    return sum;
  }

  public static int sum(Color[] colorArray){
    int sum = 0;
    for(int i=0;i<colorArray.length;i++){
      sum+= colorArray[i].getRed() +colorArray[i].getGreen() + colorArray[i].getBlue();
    }

    return sum;
  }


  public static int sumRed(Color[] colorArray){
    int sum = 0;
    for(int i=0;i<colorArray.length;i++){
      sum+= colorArray[i].getRed();
    }

    return sum;
  }

  public static int averageRed(Color[] colorArray){
    return sumRed(colorArray)/colorArray.length;
  }

  public static int averageGreen(Color[] colorArray){
    return sumGreen(colorArray)/colorArray.length;
  }

  public static int averageBlue(Color[] colorArray){
    return sumBlue(colorArray)/colorArray.length;
  }





  public static int sumGreen(Color[] colorArray){
    int sum = 0;
    for(int i=0;i<colorArray.length;i++){
      sum+=colorArray[i].getGreen();
    }

    return sum;
  }


  public static int sumBlue(Color[] colorArray){
    int sum = 0;
    for(int i=0;i<colorArray.length;i++){
      sum+=colorArray[i].getBlue();
    }

    return sum;
  }
    public static int average(int sum,int length){
    return sum/length;
  }

  public static int average(Color[] colorArray){
    return sum(colorArray)/colorArray.length;
  }

  /*
   * Returns the addition of all the values in the array of ints it gets
   * as argument.
   */
  public static int sum(int[] numarray) {
    int sum = 0;

    for (int i = 0; i<numarray.length-1;i++){
      sum += numarray[i];
    }
    
    // Go through every element in the array and add it to sum
    
    return sum;
  }

  /*
   * Returns the median of all the values in the array of ints it gets
   * as argument.
   */
  public static double median(double[] numarray) {
    double median = 0;
    double swap = 0;


    for(int i=0; i<numarray.length;i++){
      for(int j=0 ,k=1; j<numarray.length-1;j++,k++){
        
        if(j<numarray.length){
          if(numarray[j]>numarray[k]){
            swap = numarray[j];
            numarray[j]=numarray[k];
            numarray[k]=swap;
          }
        }
        

      }
    }
    
    if(numarray.length%2==0){
      median= (numarray[(numarray.length/2)-1]+numarray[(numarray.length/2)-2])/2;
      //System.out.println(numarray[(numarray.length/2)-1]+ "length "+ numarray.length +" " +numarray[(numarray.length/2)-2] );  
      //System.out.println(median);
    }
    else{
      median = numarray[(numarray.length/2)];

    }
    
    // Your code here

    return median;
  }

  /*
   * Returns the mode of the values in the array of ints it gets as
   * argument.
   */
  public static int mode(int[] numarray) {
    //Spara värdena i en array och gå sedan igenom den en sista gång där man jämför värdet av hur ofta en viss
    //Lön förekommer.
    int mode = 0;
    int temp = 0;
    int previousValue=mode;
    int [] previousValueArray = new int [numarray.length];
    int counter = 0;

    for(int i = 0; i<numarray.length;i++){
      temp = numarray[i];
      
      for(int j = 1; j<numarray.length;j++){
        if(temp == numarray[j]){
          counter++;

        }
      }

    

      previousValueArray[i] = counter;
      counter=0;
    

    }

    int minValue = Integer.MIN_VALUE;
    for(int i =0 ;i<numarray.length; i++){
      if(previousValueArray[i]> minValue){
        minValue = previousValueArray[i];
        //System.out.println(minValue);
      }

    }

    for(int i =0 ;i<numarray.length;i++){
      if(previousValueArray[i]>=minValue){
        //System.out.println(numarray[i]);
        mode = numarray[i];
      }
    }
 
    return mode;
  }

  /*
   * Returns the average of the values in the array of doubles it gets as
   * argument.
   */
  public static double average(double[] numarray) {
    // Hint: use the sum() method and the size of the array
    // and return the sum of the values of numarray divided
    // by numarray.length

    return sum(numarray)/numarray.length;
  }
  public static int average(int[] numarray) {
    // Hint: use the sum() method and the size of the array
    // and return the sum of the values of numarray divided
    // by numarray.length

    return sum(numarray)/numarray.length;
  }

  /*
   * Returns the number of equal elements of the values in the array of ints it
   * gets as
   * argument.
   */
  public static int numEqualElements(int[] numarray) {
    int same = 0;
    // Your code here

    for(int i=0,k=i+1;i<numarray.length-1 ; i++,k++){
     
      if(i>0 && numarray[i-1]== numarray[i]){
        System.out.println("Two phone numbers in a row has the same number.");
      }
      if(numarray[i]==numarray[k]){
        System.out.println("indx: "+k + "indx i " + i);
        System.out.println("i: "+numarray[i]+" k: "+ numarray[k]);

        same+=1;
      }
       System.out.println("i: "+numarray[i]+" k: "+ numarray[k]);
  
    }
    return same;

  }

  /*
   * Returns the standard deviation of the values in the array of doubles
   * it gets as argument.
   */
  public static double standardDeviation(double[] numarray) {
    double avrg = average(numarray);
    double variance = 0;
    double sigma = 0;

    for(int i=0;i<numarray.length;i++){
      sigma+= Math.pow(numarray[i]-avrg,2);
    }

    variance = sigma/(numarray.length-1);
    // Your code here



    return Math.sqrt(variance);
  }

  public static int standardDeviation(int[] numarray) {
    double avrg = average(numarray);
    double variance = 0;
    double sigma = 0;

    for(int i=0;i<numarray.length;i++){
      sigma+= Math.pow(numarray[i]-avrg,2);
    }

    variance = sigma/(numarray.length-1);
    // Your code here



    return (int)Math.sqrt(variance);
  }

  /*
   * Returns the dot product between two arrays of doubles of the same length.
   * The arguments are two arrays of doubles, a and b, that have the same
   * number of elements.
   * The result is the dot product: a0*b0 + a1*b1 + ... + an*bn
   */
  public static double dotproduct(double[] a, double[] b) {
    double sum = 0;
    for (int i = 0; i < a.length; i++) {
      sum = sum + a[i] * b[i];
    }
    return sum;
  }

  /*
   * Plots the elements of the array as points using the course books StdDraw.
   * For each element in the array we draw a point with the position in the array
   * as x-value and the value in that position as y-value.
   * The scale is set to: on the x-dimension [-1, length] and on the
   * y-dimension [minimum in array - 0.1, maximum in array + 0.1].
   * The pen colour and the pen radius are set by the program that uses this
   * method,
   * they should not be set in the method.
   */
  public static void plot(double[] numarray) {
    double min = min(numarray);
    double max = max(numarray);
    StdDraw.setXscale(-1, numarray.length);
    StdDraw.setYscale(min - 0.1, max + 0.1);
    for (int i = 0; i < numarray.length; i++) {
      StdDraw.point(i, numarray[i]);
    }
  }

  /*
   * Plots the elements of the array as points using the course books StdDraw.
   * For each element in the array we draw a point with the position in the array
   * as x-value and the value in that position as y-value.
   * The scale is set to: on the x-dimension [-1, length] and on the
   * y-dimension [minimum in array - 1, maximum in array + 1].
   * The pen colour and the pen radius are set by the program that uses this
   * method,
   * they should not be set in the method.
   */
  public static void plot(int[] numarray) {
    int min = min(numarray);
    int max = max(numarray);
    StdDraw.setXscale(-1, numarray.length);
    StdDraw.setYscale(min - 1, max + 1);
    for (int i = 0; i < numarray.length; i++) {
      StdDraw.point(i, numarray[i]);
    }
  }

}
