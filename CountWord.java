import java.util.*;

// i/p: apple banana apple mango
// output:
// 
public class CountWord
{
    public static void Arrayx()
    {
        
    }
    public static void Stringx(){
        
    }
	public static void main(String[] args) {
	    
	    HashMap<String , Integer> map= new HashMap<>();
// 		System.out.println("Hello World");
		
		Scanner sc = new Scanner(System.in);
// 		int n=sc.nextInt();
		String str=sc.nextLine();
		
		String arr[]=str.split(" ");
// 		String s=sc.nextLine().toLowerCase();
// 		String s1=sc.nextLine().toUpperCase();
		
// 		for(String ss: arr)
// 		{
// 		    System.out.println(" "+ss);
// 		}
		
		for(String a: arr)
		{
		    map.put(a,map.getOrDefault(a,0)+1);
		}
		for(String a: map.keySet())
		{
		    System.out.println(a+" "+map.get(a));
		}
		
		
	}
}