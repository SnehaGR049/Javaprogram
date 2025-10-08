package sort;

public class Slectionsort {
	public static void main(String[] args) {
		int[] arr= {6,4,2,5,8};
		System.out.println("unsorted array");
		for(int i =0 ;i<arr.length;i++) {
				System.out.println(arr[i]+" ");
			}
		    System.out.println();
		    int[] array=selectionSort(arr);
		    System.out.println("sorted array");
		    for(int i-0;i<arr.length;i++)
		    {
		    	System.out.println(arr[i]+" ");
			int minPos=i;
			for(int j=i+1;j<arr.length;j++)
			{
				if(arr[minPos]>arr[j])
				{
					minPos=j;
				}
				int temp=arr[minPos];
				arr[minPos]=arr[i];
				arr[i]=temp;
			}
		}
		
	}
}
