import java.util.Scanner;


public class LinearSearch {
	static int isKeyFound(int k,int[] a,int n) {
		
		for(int i=0;i<n;i++) {
			
			if(a[i]==k) 
				return i;
			
		}
		return -1;
	}

	public static void main(String[] args) {
		
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the size of the array");
		int size=scan.nextInt();
		System.out.println("Enter the array values");
		int[] arr= new int[size];
		for(int i=0;i<size;i++) {
			arr[i]=scan.nextInt();
		}
		System.out.println("Enter the key value to search");
		int key=scan.nextInt();

		int rst=isKeyFound(key,arr,size);
		scan.close();
		
		if(rst==-1) {
			System.out.println("The element is not present in the array");
			
		}
		else {
			System.out.println("The element is present at index["+rst+"]");
		}
	}

}
