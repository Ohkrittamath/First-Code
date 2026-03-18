//Name: กฤตเมธ เศรษฐากา
//ID: 6887006 
//Section: 1

public class TimeRestrictedProduct extends Product {
	private int maximumTime;


	public TimeRestrictedProduct(String name, double price, int maxTime) {
		// YOUR CODE HERE
		//
		//
		super(name,price);
		this.maximumTime = maxTime;
		
		System.out.println("Time-restricted product is created ...");
	}
	

	public void setMaximumTime(int time) {
		// YOUR CODE HERE
		// 
		//
		this.maximumTime = time;


	}
	
	public int getMaximumTime() {
		// YOUR CODE HERE
		//
		//
		return maximumTime;
	}

	public boolean istime(int time) {
		// YOUR CODE HERE
		//
		//
		if(time < maximumTime){
			return true;
		}
		return false;
	}
	

	@Override
	public String toString() {
		// YOUR CODE HERE
		//
		//
		return super.toString() + ", Maximum Time: "+ maximumTime;
		
	}
}