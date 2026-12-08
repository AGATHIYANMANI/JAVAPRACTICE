import java.awt.*;
import java.io.*;
public class triangledraw1 extends Frame{
    int x11,x12,y11,y12;
    int x21,x22,y21,y22;
    int x31,x32,y31,y32;
    public void paint(Graphics g){
        g.setColor(Color.BLACK);
         g.drawLine(x11,x12,y11,y12);
         g.drawLine(x21,x22,y21,y22);
        g.drawLine(x31,x32,y31,y32);
        
       
    }
    public static void main(String[] args) throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        triangledraw1 f=new triangledraw1();
        System.out.println("Enter the x11 axis to start the point");
        f.x11=Integer.parseInt(br.readLine());
        System.out.println("Enter the x12 axis to start the point");
        f.x12=Integer.parseInt(br.readLine());
        System.out.println("Enter the y11 axis to start the point");
        f.y11=Integer.parseInt(br.readLine());
        System.out.println("Enter the y12 axis to start the point");
        f.y12=Integer.parseInt(br.readLine());
        System.out.println("Enter the x21 axis to start the point");
        f.x21=Integer.parseInt(br.readLine());
        System.out.println("Enter the x22 axis to start the point");
        f.x22=Integer.parseInt(br.readLine());
        System.out.println("Enter the y21 axis to start the point");
        f.y21=Integer.parseInt(br.readLine());
        System.out.println("Enter the y22 axis to start the point");
        f.y22=Integer.parseInt(br.readLine());
        System.out.println("Enter the x31 axis to start the point");
        f.x31=Integer.parseInt(br.readLine());
        System.out.println("Enter the x32 axis to start the point");
        f.x32=Integer.parseInt(br.readLine());
        System.out.println("Enter the y31 axis to start the point");
        f.y31=Integer.parseInt(br.readLine());
        System.out.println("Enter the y32 axis to start the point");
        f.y32=Integer.parseInt(br.readLine());
        f.setSize(700,700);
        f.setVisible(true);
    
    }
}