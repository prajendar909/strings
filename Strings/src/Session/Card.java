/*Write a class CreditCard with private fields for card number, expiry date, and CVV.

These fields should never be directly readable or writable.

Provide a method validateTransaction(double amount) that uses these fields internally.*/

package Session;

public class Card {
	private int cardnumber;
	private  int expirydate;
	private int cvv;
	//public String getCardnumber() {
		//return cardnumber;
	//}
	public void setCardnumber(int cardnumber) {
		this.cardnumber = cardnumber;
	}
//	public int getExpirydate() {
	//	return expirydate;
	//}
	public void setExpirydate(int expirydate) {
		this.expirydate = expirydate;
	}
	//public int getCvv() {
		//return cvv;
	//}
	public void setCvv(int cvv) {
		this.cvv = cvv;
	}
	public void  validateTransaction(double Amount){
		if(cardnumber>0) {
			System.out.println(cardnumber);
		}
			if(expirydate>0) {
				System.out.println(expirydate);
				
			}
			if(cvv>0) {
				System.out.println(cvv);
			}
		}
   public static void main(String[] args) {
	   Card c=new Card();
	   c.cardnumber=123345;
	   c.expirydate=22;
	   c.cvv=123;
	   c.validateTransaction(23);
	   
   }
}
