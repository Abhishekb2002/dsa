import java.io.*;

public class tcsInputcase3BufferReader {

  public static void main(String args[]) throws IOException {

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    int a = Integer.parseInt(br.readLine());
    double b = Double.parseDouble(br.readLine());
    // boolean
    String s = br.readLine();
    System.out.println(a);
    System.out.println(b);
    System.out.println(s);

  }
}