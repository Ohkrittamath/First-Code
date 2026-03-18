//Name: กฤตเมธ เศรษฐากา
//ID: 6887006 
//Section: 1
import java.util.ArrayList;

public class ShoppingCart {
	
	private ArrayList<Product> products;
	private int customerAge;
	private int currentTime;
	private boolean isMember;

	
	
	public ShoppingCart(int customerAge) {
		this.products = new ArrayList<Product>();
		this.customerAge = customerAge;
		this.currentTime = 12;
		System.out.println("Shopping Cart is created ... ");
	}
	public ShoppingCart(int customerAge ,int time,boolean isMember) {
		this.products = new ArrayList<Product>();
		this.customerAge = customerAge;
		this.currentTime = time;
		System.out.println("Shopping Cart is created ... ");
	}
	public void setTime(int time){
		this.currentTime = time;
	}
	public int getTime(){
		return this.currentTime;
	}
	
	public void setCustomerAge(int age) {
		this.customerAge = age;
	}
	
	public int getCustomerAge() {
		return this.customerAge;
	}
	
	// TODO 5: add product
	public void addProduct(Product product) {
		// YOUR CODE HERE
		//
		//
		if(product instanceof AgeRestrictedProduct){
		AgeRestrictedProduct restrictedItem = (AgeRestrictedProduct) product;
			if(restrictedItem.isEligible(this.customerAge)){
				products.add(product);
				System.out.println( product.getName() + " added" + " to cart.");
			}
			else{
				System.out.println("You are not eligible to purchase " + product.getName());
			}
		}
		else if(product instanceof TimeRestrictedProduct){
		TimeRestrictedProduct restrictedtime = (TimeRestrictedProduct) product;
			if(restrictedtime.istime(this.currentTime)){
				products.add(product);
				System.out.println( product.getName() + " added" + " to cart.");
			}
			else{
				System.out.println("Time limit exceeded for " + product.getName());
			}
		}

		else if (product instanceof MembershipProduct) {
    		MembershipProduct memProduct = (MembershipProduct) product;
    // เช็คสถานะ isMember ของตะกร้า กับเงื่อนไขของสินค้า
    		if (memProduct.canPurchase(this.isMember)) {
        		products.add(product);
        		System.out.println(product.getName() + " added to cart.");
    		} else {
        System.out.println("Membership required for " + product.getName());
    		}
		}
		
		else{
			products.add(product);
			System.out.println( product.getName() + " added" + " to cart.");
		}
		
		
	}
	
	// TODO 6: calculate total price

	public double calculateTotalPrice() {
		// YOUR CODE HERE
		//
		//
		double total = 0 ;
		for (Product p:products){
			total += p.getPrice();
         
        }
		return total;
	}

	public void clear() {
		products.clear();
		System.out.println("Shopping Cart is cleared ... ");
	}
	
	
	// DO NOT MODIFY MAIN
	public static void main(String[] args) {
		System.out.println("Creating Products");
		Product candy = new Product("Candy", 25.00);
		AgeRestrictedProduct wine = new AgeRestrictedProduct("Wine", 999, 21 );
		TimeRestrictedProduct apple = new TimeRestrictedProduct("applewine", 999,12);
		MembershipProduct orange = new MembershipProduct("orange", 20, false);
		System.out.println("------------------------------------------\n");
		
		ShoppingCart cart = new ShoppingCart(20);
		cart.addProduct(candy);
		cart.addProduct(wine);
		
		
		System.out.println("\nChecking out (Age:" + cart.getCustomerAge()+ ")");
		System.out.println("Total price: " + cart.calculateTotalPrice());
		System.out.println("------------------------------------------\n");
		
		
		cart.clear();				// clear shopping cart (remove all products in the cart)
		cart.setCustomerAge(35);	// change the customer age to 35 years old
		cart.addProduct(candy);
		cart.addProduct(wine);
		cart.setTime(11); //เวลาที่ซื้อ
		cart.addProduct(apple);
		cart.addProduct(orange);
		

		
		System.out.println("\nChecking out (Age:" + cart.getCustomerAge() + ")");
		System.out.println("Total price: " + cart.calculateTotalPrice());
		System.out.println("------------------------------------------\n");
		
	}

}