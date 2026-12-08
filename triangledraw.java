import java.awt.*;
import java.util.*;
public class triangledraw extends Frame{
    int x11,x12,y11,y12;
    int x21,x22,y21,y22;
    int x31,x32,y31,y32;
    public void paint(Graphics g){
        g.setColor(Color.BLACK);
         g.drawLine(x11,x12,y11,y12);
         g.drawLine(x21,x22,y21,y22);
        g.drawLine(x31,x32,y31,y32);
        
       
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        triangledraw f=new triangledraw();
        System.out.println("Enter the x11 axis to start the point");
        f.x11=sc.nextInt();
        System.out.println("Enter the x12 axis to start the point");
        f.x12=sc.nextInt();
        System.out.println("Enter the y11 axis to start the point");
        f.y11=sc.nextInt();
        System.out.println("Enter the y12 axis to start the point");
        f.y12=sc.nextInt();
        System.out.println("Enter the x21 axis to start the point");
        f.x21=sc.nextInt();
        System.out.println("Enter the x22 axis to start the point");
        f.x22=sc.nextInt();
        System.out.println("Enter the y21 axis to start the point");
        f.y21=sc.nextInt();
        System.out.println("Enter the y22 axis to start the point");
        f.y22=sc.nextInt();
        System.out.println("Enter the x31 axis to start the point");
        f.x31=sc.nextInt();
        System.out.println("Enter the x32 axis to start the point");
        f.x32=sc.nextInt();
        System.out.println("Enter the y31 axis to start the point");
        f.y31=sc.nextInt();
        System.out.println("Enter the y32 axis to start the point");
        f.y32=sc.nextInt();
        f.setSize(700,700);
        f.setVisible(true);
    
    }
}