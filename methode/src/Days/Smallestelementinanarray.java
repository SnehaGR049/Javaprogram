package Days;

public class Smallestelementinanarray {
	public static void main(String[] args) {
		
	
	   int[] arr= {10,25,5,3,7};
	   int min=arr[0];
	   for(int i=1; i <arr.length; i++) {
	   
		   if(arr[i]<min) 
		   {
			   min=arr[i];
		   }
	   }
	   System.out.println("the smallest element : "+min);
}
}