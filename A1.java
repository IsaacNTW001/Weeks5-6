
import java.awt.Color;

public class A1 {

    public static void complement(Picture pic) {
        for(int row = 0; row<pic.width();row++){

            for(int colum =0; colum<pic.height();colum++){
                Color oldColor = pic.get(row,colum);

                int red = 255-oldColor.getRed();
                int green =255-oldColor.getGreen();
                int blue = 255-oldColor.getBlue();

                Color complementColor = new Color (red,green,blue);
                pic.set(row,colum,complementColor);
            }
        }

        pic.save("pic2.jpg");
    }
    public static void blackAndWhite(Picture pic) {
        Luminance luminance = new Luminance();
        for(int i=0; i<pic.width();i++){
            for(int j=0; j<pic.height();j++){
                Color oldColor = pic.get(i,j);

                oldColor = luminance.toGray(oldColor);
                pic.set(i,j,oldColor);
            }
        }
        pic.save("pic1.jpg");
    }

    public static void rotate(Picture pic) {
        for(int i=0;i<pic.width()/2;i++){
            for(int j=0; j<pic.height()/2;j++){
                Color colorTopRight = pic.get(pic.width()-1-j,i);
                Color colorTopLeft = pic.get(i,j);
                Color colorBottomRight = pic.get(pic.width()-i-1,pic.height()-1-j);
                Color colorBottomLeft = pic.get(j,pic.height()-1-i); //Jag förstod inte riktigt vad jag gjorde men det fungerar här nu.
             
            
                pic.set(pic.width()-1-j,i,colorTopLeft);
                pic.set(pic.width()-1-i,pic.height()-1-j,colorTopRight);
                pic.set(j,pic.width()-1-i,colorBottomRight);
                pic.set(i,j,colorBottomLeft);
            }
        }
        pic.save("pic3.jpg");
    }
    
    public static void flip(Picture pic) {

        for(int i=0; i<pic.width()/2;i++){
            for(int j=0; j<pic.height();j++){
                Color oldColorLeft = pic.get(i,j);
                Color oldColorRight = pic.get((pic.width()-i-1),j);


                pic.set((pic.width()-i-1),j,oldColorLeft);
                pic.set(i,j,oldColorRight);
            }
        }
        pic.save("pic4.jpg");
    }

    public static void main(String[] args) {
        String inputImageName = args[0];

        Picture image = new Picture(inputImageName+".jpg");

        //complement(image);
        //blackAndWhite(image);
        //flip(image);
        rotate(image);
        image.show();
    }
}
