package sort;

public class Decendingsort {
	public static int[] bubblesortDecending(int arr[]){
		for(int turn=0; turn<arr.length-1; turn++) {
			for(int j=0; j<arr.length-1-turn; j++) {
				if(arr[j]<arr[j+1]) {
					int temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
				}
			}
		}
		return arr;
		
	}
	public static void main(String[] args) {
		int[] arr= {2,3,1,5,4};
		System.out.println("Unsorted array");
		for(int i=0; i<arr.length; i++)
		{
			System.out.print(arr[i]+" ");
		}
		System.out.println();
		int[] array=bubblesortDecending(arr);
		System.out.println("sorted array:");
		for(int i=0; i<arr.length; i++)
		{
			System.out.print(array[i]+" ");
		}
	
	}
}
