
public class prefixsum
{
	public static void main(String[] args) {
// 		System.out.println("Hello World");
		
		int arr[]={1,2,3,4,5};
		
		int pref[]=new int [arr.length];
		
		pref[0]=arr[0];
		
		for(int i=1; i<arr.length; i++)
	{
	    pref[i]=arr[i]+pref[i-1];
	    
	}
	for(int val : pref)
	System.out.print(val+" ");
	}
}