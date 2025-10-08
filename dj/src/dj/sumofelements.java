package dj;

public class sumofelements {
	public static void main(String[] args) {
		int[][] arr={
		  			{1,2,3},
		  			{4,5,6},
		  			{1,4,3}
					};
		int sum=0;
for(int i=0; i<arr.length; i++)
{
	for(int j=0; j<arr[i].length; j++)
	{
		sum+=arr[i][j];

	}
	System.out.println("row"+(i+1)+"sum="+sum);
	}
}
}