import java.awt.Color;

public class A2 {


    private static int[] weights_Blur = {1,1,1,1,1,1,1,1,1};
    private static int[] weights_Sharpen = {-1,-1,-1,-1,16,-1,-1,-1,-1};
//Weights för RGB?
    private static Color average(Color[] colors, int[] weights) {
        double red = 0;
        double green = 0;
        double blue = 0;
;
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

        int index =0;
        for(int i=startX; i<=endX;i++){
          
            for(int j=startY;j<=endY;j++){
             
                nine[index] = p.get(i,j);
                index++;
            }
            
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
                averageColor=average(nine,weights_Blur);
                pic.set(i,j,averageColor);
            }
            
        }
        pic.show();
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


    public static void sharpen(Picture pic) {
        Color[] nine = new Color[9];
        Color averageColor = new Color(0,0,0);
        Picture sharpenedImage = new Picture(pic.width(),pic.height());
        for(int i=1;i<pic.width()-1;i++){
            for(int j=1;j<pic.height()-1;j++){
                //System.out.println("j:"+j+" i: "+i);
                nine=neighbours(i,j,pic);
                //CalculateWeightedColor(nine);
                averageColor=average(nine,weights_Sharpen);
                sharpenedImage.set(i,j,averageColor);
            }
            
        }
        sharpenedImage.show();
        sharpenedImage.save("pic6.jpg");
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


        //blur(image);
        sharpen(image); 
        //image.show();


        //Read a filename from the command line
        // Test EACH and ALL of your methods

    }
}