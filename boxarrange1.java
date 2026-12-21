import java.io.*;
class boxarrange1 {
    public String categorizeBox(int length, int width, int height, int mass) {
        long volume=(long)length*width*height;
        String result="";
        Boolean bulky=((length>=10000 || width>=10000 || height>=10000) ||(volume>=1000000000));
        Boolean heavy=(mass>=100);
       if(bulky && heavy){
    result="Both";
}
if(!bulky && !heavy){
    result="Neither";
}
if(bulky && !heavy){
    result="Bulky";
}
if(heavy && !bulky){
    result="Heavy";
}

        
       
       return result;
    }
    public static void main(String[] args) throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
        int length=Integer.parseInt(br.readLine());
        int width=Integer.parseInt(br.readLine());
        int height=Integer.parseInt(br.readLine());
        int mass=Integer.parseInt(br.readLine());
        boxarrange ba=new boxarrange();
       bw.write( ba.categorizeBox(length,width,height,mass));
       bw.flush();
    }
}