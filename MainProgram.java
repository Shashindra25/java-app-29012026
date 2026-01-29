package program;

import mathematics.Addition;
import mathematics.Division;
import bank.CreditCard;
import bank.DebitCard;
import ecommerce.Product;
import ecommerce.Order;
import mathematics.geometry.Triangle;
import mathematics.geometry.Square;

public class MainProgram {
	public static void main(String[] args) {
		
		Addition addition = new Addition();
		addition.additionOperation1();
		addition.additionOperation2();
		
		Division division = new Division();
		division.divisionOperation1();
		division.divisionOperation2();
		
		CreditCard creditcard = new CreditCard();
		creditcard.creditcardOperation1();
		creditcard.creditcardOperation2();
		
		DebitCard debitcard = new DebitCard();
		debitcard.debitcardOperation1();
		debitcard.debitcardOperation2();
		
		Product product = new Product();
		product.productOperation1();
		product.productOperation2();
		
		Order order = new Order();
		order.orderOperation1();
		order.orderOperation2();
		
		Square square = new Square();
		square.squareOperation1();
		square.squareOperation2();
		
		Triangle triangle = new Triangle();
		triangle.triangleOperation1();
		triangle.triangleOperation2();
	}
}