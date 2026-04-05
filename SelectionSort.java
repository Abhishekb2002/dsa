
// select smallest  
//  sorted and unsorted 
// write discription of Selection sort
public class SelectionSort {

  public static void sort(int arr[]) {

    for (int i = 0; i < arr.length - 1; i++) {

      int smallest = i; // store index of smallest element

      for (int j = i + 1; j < arr.length; j++) {
        if (arr[j] < arr[smallest]) {
          smallest = j;
        }
      }

      // swap after finding smallest
      int temp = arr[i];
      arr[i] = arr[smallest];
      arr[smallest] = temp;
    }

    // print sorted array
    for (int i = 0; i < arr.length; i++) {
      System.out.println(arr[i]);
    }

  }

  public static void main(String rgs[]) {

    // Scanner sobj = new Scanner(System.in);
    // System.out.println("enter size of array : ");
    // int N = sobj.nextInt();

    // int arr[] = new int[N];

    // System.out.println("enter the element of arrary: ");

    // for (int i : arr) {
    // arr[i] = sobj.nextInt();

    // // System.out.println(arr[i]);
    // }
    // for (int i : arr) {
    // // arr[i] = sobj.nextInt();

    // System.out.println(arr[i]);
    // }

    int arr2[] = { 4, 5, 3, 6, 7, 2, 8, 1 };
    int arr[] = { 4, 1, 5, 2, 3 };

    sort(arr2);

  }

}
