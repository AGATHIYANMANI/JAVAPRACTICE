import java.io.*;
public class bill1 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        int bill = 0;
        System.out.println("Enter total current units:");
        int units = Integer.parseInt(br.readLine());
        if (units > 0 && units <= 100) {
            bill = units * 2;
        } else if (units >= 101 && units <= 200) {
            bill = (100 * 2) + (units - 100) * 3;
        } else if (units >= 201 && units <= 300) {
            bill = (100 * 2) + (100 * 3) + (units - 200) * 5;
        } else if (units > 300) {
            bill = (100 * 2) + (100 * 3) + (100 * 5) + (units - 300) * 7;
        }

        bw.write("TOTAL COST:" + bill);
        bw.flush();
    }

}
