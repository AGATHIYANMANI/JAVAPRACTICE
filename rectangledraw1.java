import java.awt.*;
import java.io.*;
public class rectangledraw extends Frame {
    int x,y,widthh,height;
    public void paint(Graphics g){
        g.setColor(Color.BLUE);
        g.fillRect(x,y,widthh,height);
    }
    public static void main(String[] args) throws IOException{
        rectangledraw rd=new rectangledraw();
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        rd.x=Integer.parseInt(br.readLine());
        rd.y=Integer.parseInt(br.readLine());
        rd.widthh=Integer.parseInt(br.readLine());
        rd.height=Integer.parseInt(br.readLine());
        rd.setSize(300,600);
        rd.setVisible(true);
        }
    
}
