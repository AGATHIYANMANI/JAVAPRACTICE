import java.io.*;
import java.util.Arrays;

class rplaceelement1 {
    public int[] replaceElements(int[] arr) {
        int [] values=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            int max=-1;
            for(int j=i+1;j<arr.length;j++){
              if(arr[j]>max){
                max=arr[j];

            }
            }
            values[i]=max;

        }
        return values;
    }
    public static void main(String[] args) throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
        int n=Integer.parseInt(br.readLine());
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=Integer.parseInt(br.readLine());

        }
        rplaceelement re=new rplaceelement();
        bw.write(Arrays.toString(re.replaceElements(arr)));
        bw.flush();

    }
}



            
