import java.awt.*;
import java.util.*;
public class rectangledraw extends Frame {
    int x,y,widthh,height;
    public void paint(Graphics g){
        g.setColor(Color.BLUE);
        g.fillRect(x,y,widthh,height);
    }
    public static void main(String[] args){
        rectangledraw rd=new rectangledraw();
        Scanner sc=new Scanner(System.in);
        rd.x=sc.nextInt();
        rd.y=sc.nextInt();
        rd.widthh=sc.nextInt();
        rd.height=sc.nextInt();
       
        rd.setSize(300,600);
        rd.setVisible(true);
        }
    
}
