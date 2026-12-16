
    import java.io.*;
class squarex1{
    public int mySqrt(int x) {
        int i = 0;

        while ((long)i * i <= x) {
            i++;
        }

        return i-1;
    }
    public static void main(String[] args) throws IOException{
      BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
      BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
        int x=Integer.parseInt(br.readLine());
        squarex1 sq=new squarex1();
        bw.write(String.valueOf(sq.mySqrt(x)));
        bw.flush();
    }
}


