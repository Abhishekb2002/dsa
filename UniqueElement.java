
import java.util.*;
public class UniqueElement {
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int N= sc.nextInt();
	
	int arr[]=new int[N];
	for(int i=0; i<arr.length; i++)
	{
	    arr[i]=sc.nextInt();
	}
	HashSet<Integer> set= new HashSet<>();
	
	for(int val : arr)
	{
	    set.add(val);
	}
	System.out.print(set.size());
	}
}