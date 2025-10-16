/*Create a class Car with private fields model, price.

Write only getter methods for both fields.

Show how this makes the fields read-only.*/

package Session;

public class Car {
 private  String model;
 private static int price;
  
 

 public String getModel() {
	return model;
 }

 public void setModel(String model) {
	this.model = model;
 }

 public int getPrice() {
	return price;
 }

 public void setPrice(int price) {
	this.price = price;
 }
 public static void main(String[] args) {
	 Car c=new Car();
	 c.setModel("nexnors");
	 c.setPrice(80);
	 
	 System.out.println(c.model);
	 System.out.println(c.price);
 }
 
 
}
