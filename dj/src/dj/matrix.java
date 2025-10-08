package dj;

public class matrix {
	public static void main(String[] args) {
		  int[][] matrix={
				  		{1,2,3,5},
		  				{4,5,6,2},
		  				{7,8,9,8},  
		  				{7,6,9,1}
		  				};
		  int sum=0;
		  for(int i=0; i<matrix.length; i++)
		  {
			  sum=sum+matrix[i][i];
		  }
		  System.out.println("sum of diagonal elements is:"+sum);		  
	}

}
