import java.util.*;

public class SpeedDistanceTime {

  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);

    double speed = sc.nextInt();

    // double Time = 0;
    int TotalDistance = 400 + 400;

    double SpeedConvertion = speed * 5.0 / 18.0;

    int Time = (int) (TotalDistance / SpeedConvertion);

    System.out.println(Time);

    sc.close();
  }

}
