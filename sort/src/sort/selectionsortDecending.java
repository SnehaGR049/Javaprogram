package sort;

public class selectionsortDecending {
	public static int[] selectionsortDecending(int arr[]){
		for(int turn=0; turn<arr.length; turn++) {
			int minPos=turn;
			for(int j=turn+1; j<arr.length; j++) {
				if(arr[minPos]<arr[j]) {
					minPos=j;
					
		}
				int temp=arr[turn];
				arr[turn]=arr[minPos];
				arr[minPos]=temp;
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
int[] array=selectionsortDecending(arr);
System.out.println("sorted array:");
for(int i=0; i<arr.length; i++)
{
	System.out.print(array[i]+" ");
}

}
}

