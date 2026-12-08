import java.awt.Color;

public class A2 {
//Weights för RGB?
    private static Color average(Color[] colors, int[] weights) {
        double red = 0;
        double green = 0;
        double blue = 0;
        // Your code here

        for(int i=0;i<colors.length;i++){
            red= colors[i].getRed();
            green = colors[i].getGreen();
            blue = colors[i].getBlue();    
        }
        

        return new Color((int) red, (int) green, (int) blue);
    }

    private static int OutsideOfImageXPosition(int x, Picture p){

        if(x<0){
            System.out.println("Entered if-statement");
            return x=0;
        }
        else if(x >=p.width()){
            
            return x=p.width();
        }

        return x;
    }

    private static int OutsideOfImageYPosition(int y, Picture p){
        if(y<0){
            return y=0;  
        }
        else if(y>=p.height()){
            return y=p.height();

        }

        return y;

    }

    private static Color[] neighbours(int x, int y, Picture p) {
        Color[] nine = new Color[9];
        // x +-1 y+-1
        int startX= x-2;
        int startY=y-2;
        int endX =x+2;
        int endY =y+2;

        startX=OutsideOfImageXPosition(startX,p);
        startY=OutsideOfImageYPosition(startY,p);
        endX=OutsideOfImageXPosition(endX,p);
        endY=OutsideOfImageYPosition(endY,p);    

        System.out.println("startX: "+startX+" startY: "+startY);
        System.out.println("startX: "+endX+" startY: "+endY);

        int index =0;
        for(int i=startX; i<=endX;i++){
            //System.out.println("i: "+i);
            for(int j=startY;j<=endY;j++){
                //Om inte indexet fungerar, ändra till variabeln index.
                System.out.println("i: "+i+" j: "+j);
                nine[index] = p.get(i,j);
                System.out.println("Index"+index);
                index++;
            }// 0+0-i 0+1-i 0+2-i 1+0-i 1,1-i 1,2- 2,0-i 2,1-i 2,2-i
            
        }
        // Your code here
        DebuggingMethod(nine);
        return nine;
    }

    private static int OneDemensionalGuassianFormula(int x, int sigma){
        return (int) (1/Math.sqrt(2*StrictMath.PI*Math.pow(sigma,2)) * Math.pow(StrictMath.E,-(Math.pow(x,2)/(2*Math.pow(sigma,2)))));
    }

    private static int CalculateGuassianBlur(int[] rgbArray){
        int sigma = NumericalArrays.standardDeviation(rgbArray);
        //int firstTerm= 1/(2*StrictMath.PI*Math.pow(sigma,2));
        //int secondTerm= Math.pow(StrictMath.E,-(Math.pow(i,2)/(2*Math.pow(sigma,2)));
        //int secondTerm=
        int[] guassianBlurValueArray=new int[rgbArray.length];
        int guassianBlur=0;
        for(int i=0;i<rgbArray.length;i++){

            //firstTerm= 1/Math.sqrt(2*StrictMath.PI*Math.pow(sigma,2));
            //secondTerm= Math.pow(StrictMath.E,-(Math.pow(i,2)/(2*Math.pow(sigma,2)));
            guassianBlurValueArray[i] = OneDemensionalGuassianFormula(i,sigma);
            
        }

        guassianBlur = NumericalArrays.average(guassianBlurValueArray);
        
        return guassianBlur;
    }

    private static int WeightedColorRed(Picture pic){
        //int weightedGreenColor = 0;
        int[] greenColorArrayValues = new int[pic.width()*pic.width()];
        int guassianBlur=0;
        for(int i=0; i<pic.width();i++){
            for(int j=0;i<pic.height();j++){
                greenColorArrayValues[i]=pic.get(i,j).getRed();
            }
        }

        //weightedGreenColor= ;



        return CalculateGuassianBlur(greenColorArrayValues);

    }

    private static int[] WeightedColorRGB(Picture pic){
        int[] weightedColors= new int[pic.width()*pic.height()];
        Color[] colorArray= new Color[9];
        int guassianBlur=0;
        double sigma = 0.0; 
        for(int i=0;i<pic.width();i++){
            for(int j=0; j<pic.height();j++){
                colorArray = neighbours(i,j,pic);//<--
                //sigma=NumericalArrays.standardDeviation(colorArray);
                //guassianBlur = (int) (1/(2*StrictMath.PI*Math.pow(sigma,2)) * Math.pow(StrictMath.E,-(Math.pow(i,2)+Math.pow(j,2))/(2*Math.pow(sigma,2))));
                //weightedColors[i]= guassianBlur;

                //pic.set(i,j,guassianBlur);
            }

        }

        return weightedColors;
    } 

    public static void blur(Picture pic) {
        //double constantE= StrictMath.E;
        
        Color[] colorArray= new Color[9];
        //int[] weightedColorArray = WeightedColor(pic);
        int weightedColorGreenValue = WeightedColorRed(pic);
        System.out.print("Weighted green color value: "+weightedColorGreenValue);
        //Color weightedColorGreen =average(colorArray,weightedColorArray);


/*
        for(int i=0;i<pic.width();i++){
            
            for(int j=0;j<pic.height();j++){
                //pic.set(i,j,weightedColor);
            }
        }
*/

        
        pic.save("pic5.jpg");


        //double sigma = NumericalArrays.StandardDeviation()
        //double guassianBlur =  1/(2*StrictMath.PI*)

        // Implement the blur method
        // Mind what you have to do with the ootput (show, save)
        //pic.save("")
    }

    public static void sharpen(Picture pic) {
        // Implement the sharpen method
        // Mind what you have to do with the ootput (show, save)
    }

    public static void vignette(Picture pic) {
        // Implement the vignete method
        // Mind what you have to do with the ootput (show, save)
    }

    private static void DebuggingMethod(Color[] colorArray){
        for(int i=0; i<colorArray.length;i++){
            System.out.println("Hexcode of Color: "+colorArray[i]);
        }


    }

    public static void main(String[] args) {

        String inputString = args[0];

        Picture image = new Picture (inputString+".jpg");

        neighbours(0,0,image);

        blur(image);


        //Color temp = image.get(0,2);
      
        //System.out.println("0,0"+ temp+" "+tempe);

        image.show();

        //NumericalArrays numericalArray = new NumericalArrays();

        //int temp = numericalArray.sum()


        //Read a filename from the command line
        // Test EACH and ALL of your methods

    }
}