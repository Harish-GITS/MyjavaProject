
public class Sort1 {

	public static void main(String[] args) {
		
		int temp=0;
		
		int[] arr= {7,3,6,2,8,9,5,1};
		
		for( int i=0;i<arr.length;i++) {
			
			for( int j=i+1;j<arr.length;j++) {
				
			if(arr[j]<arr[i]) {
				
				temp=arr[i];
				arr[i]=arr[j];
				arr[j]=temp;
			}
			}
			System.out.print(arr[i]+" ");
		}
		
	}

}
