
public class Sort2 {

	public static void main(String[] args) {
		int temp=0;
		int[] arr= {5,6,2,3,1,9,8,7};
		for(int i=0;i<arr.length;i++) {
			
			for(int j=i+1;j<arr.length;j++) {
				
				if(arr[j]>arr[i]) {
					
					temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
			}
			System.out.print(arr[i]+" ");
		}
		

	}

}
