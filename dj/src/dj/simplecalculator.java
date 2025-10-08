package dj;

public class simplecalculator {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.err.println();
		int a=2;
		int b=5;
		char operator='+';
		switch(operator) {
		case '/':
			System.out.println("sum="+(a+b));
			break;
		case '-':
			System.out.println("diff="+(a-b));
			break;
		case '*':
			System.out.println("product="+(a*b));
			break;
		case '/':
			System.out.println("division="+(a/b));
			break;
		}
	}

}
