import java.awt.Color;

public class A2 {


    private static int[] weights_ = {1,1,1,1,1,1,1,1,1};
//Weights för RGB?
    private static Color average(Color[] colors, int[] weights) {
        double red = 0;
        double green = 0;
        double blue = 0;
        // Your code here

        for(int i=0;i<colors.length;i++){
            red+= colors[i].getRed()*weights[i];
            green += colors[i].getGreen()*weights[i];
            blue += colors[i].getBlue()*weights[i];    
        }
        

        return new Color((int)clamp(red/colors.length), (int)clamp(green/colors.length), (int)clamp(blue/colors.length));
    }

    private static int OutsideOfImageXPosition(int x, Picture p){

        if(x<=0){
            //System.out.println("Entered if-statement");
            return x=1;
        }
        else if(x >=p.width()){
            
            return x=p.width()-1;
        }

        return x;
    }

    private static int OutsideOfImageYPosition(int y, Picture p){
        if(y<=0){
            return y=1;  
        }
        else if(y>=p.height()){
            return y=p.height()-1;

        }
        //System.out.println(y);
        return y;

    }

    private static Color[] neighbours(int x, int y, Picture p) {
        Color[] nine = new Color[9];
        
        // x +-1 y+-1
        int startX= x-1;
        int startY=y-1;
        startX=OutsideOfImageXPosition(startX,p);
        startY=OutsideOfImageYPosition(startY,p);


        int endX =startX+2;
        int endY =startY+2;


        endX=OutsideOfImageXPosition(endX,p);
        endY=OutsideOfImageYPosition(endY,p);    

        //System.out.println("startX: "+startX+" startY: "+startY);
        //System.out.println("endX: "+endX+" endY: "+endY);

        int index =0;
        for(int i=startX; i<=endX;i++){
            //System.out.println("i: "+i);
            for(int j=startY;j<=endY;j++){
               
                //System.out.println("i: "+i+" j: "+j);
                nine[index] = p.get(i,j);
                //System.out.println("Index"+index);
                index++;
            }// 0+0-i 0+1-i 0+2-i 1+0-i 1,1-i 1,2- 2,0-i 2,1-i 2,2-i
            
          }   
        
        return nine;
    }

    public static void blur(Picture pic) {
        Color[] nine = new Color[9];
        Color averageColor = new Color(0,0,0);

        for(int i=1;i<pic.width()-1;i++){
            for(int j=1;j<pic.height()-1;j++){
                //System.out.println("j:"+j+" i: "+i);
                nine=neighbours(i,j,pic);
                //CalculateWeightedColor(nine);
                averageColor=average(nine,weights_);
                pic.set(i,j,averageColor);

                //ApplyFilter(pic,nine,Filter.BLUR);
                //DebuggingMethod(nine);

            }
            
            
            
        }
        
        pic.save("pic5.jpg");
    }



    private static double clamp(double value){
        if(value<0){
            return 0;
        }
        else if(value>255){
            return 255;
        }

        return value;
    }

    private static int clamp(int value){
        if(value<0){
            return 0;
        }
        else if(value>255){
            return 255;
        }

        return value;

    }
/*'
    private static void applyBlur(Picture pic,Color[] colorArray, Filter filter){
        int counter=1;
        for(int i=0; i<pic.width();i++){
            for(int j=0; j<pic.height();i++){
                if(counter==9)
                {

                }
                counter++;
            }
        }
    }
'
    private static Color CalculateWeightedColor(Color[] nine){
        //Color weightedColor = new Color (0,0,0);
        int weightedColorRed =0;
        int weightedColorGreen=0;
        int weightedColorBlue=0;
        int counter=0;
        for(int i=0;i<nine.length;i++){
            if(nine[i]!=null){
                weightedColorRed+=nine[i].getRed()*three_By_Three_GB_Effect[i];
                weightedColorGreen+=nine[i].getGreen()*three_By_Three_GB_Effect[i];
                weightedColorBlue+=nine[i].getBlue()*three_By_Three_GB_Effect[i];
                counter++;
            }

        }
        //System.out.println("Red: "+ clamp((int)(weightedColorRed/counter))+" Green: "+clamp((int)(weightedColorGreen/counter))+" Blue: "+clamp((int)(weightedColorBlue/counter)));
        //System.out.println("Clamp: "+clamp( weightedColorRed/counter));
        return new Color(clamp((int)(weightedColorRed/counter)),clamp((int)(weightedColorGreen/counter)),clamp((int)(weightedColorBlue/counter)));

        //weightedColor = new Color ()
    }

*/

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

        //neighbours(0,0,image);

        blur(image);

        //image.show();


        //Read a filename from the command line
        // Test EACH and ALL of your methods

    }
}