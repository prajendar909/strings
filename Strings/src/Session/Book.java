package Session;

 class Book {
	String title;
	int pages;
	 
    void display() {
    	System.out.println(title);
    	System.out.println(pages);
    }
   public static void  main(String[] args) {
	   Book mybook=new Book();
	   mybook.title="nexnra";
	   mybook.pages=10;
	   mybook.display();
   
    }
}
