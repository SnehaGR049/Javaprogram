package oops;


abstract class Payment_gateway {
	abstract void pay(int amount) {
		void ShowPaymentgateway();
		{
			System.out.println("using secure payment gateway");
			
		}
		
	}
	class Creditcardpayment extends Payment_gateway
	{
		@override
		void pay(int amount)
		{
			System.out.println("paid$"+amount+"using credit card");
		}
	}
	class Cashpayment extends Payment{
		@override
		void pay(int amount)
		{
			System.out.println("paid$"+amount+"in cash");
	}
}
public class AbstractionExample{
	public static void main(String[] args) {
		Payment p1= new CreditCardPayment();
		Payment p2= new UPIPayment();
		Payment p3=new CashPayment();
		
		p1.ShowPaymentGateway();
		p1.pay(500);
		p2.ShowPaymentGateway();
		p2.pay(1000);
		
		p3.ShowPaymentGateway();
		p3.pay(1500);
	}
}

