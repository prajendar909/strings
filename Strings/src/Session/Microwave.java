/*ate an abstract class Appliance with abstract method turnOn().

Subclasses: WashingMachine, Microwave implement the method differently.*/

package Session;

abstract class Microwave {
  abstract void turnon();
}
  class  WaschingMachine extends Microwave{
	void turnon() {
		System.out.println("hi");
	}
}
	public class Microwave extends Microwave{
		void turnon() {
			System.out.println("hello");
		}
	
	public static void main(String[] args) {
		 WaschingMachine w=new  WaschingMachine();
		 Microwave m=new  Microwave();
	
}}