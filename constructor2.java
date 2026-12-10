class constructor2 {
String title;
double price;
void display() {
	System.out.println("book title:"+title);
	System.out.println("book price:"+price);
}
constructor2(String title,double price){
	System.out.println("parameterized constructor");
	this.title=title;
	this.price=price;
}

	public static void main(String[] args) {
		System.out.println("main method started");
	constructor2 b1=new constructor2("Twisted love",123456);
	b1.display();
	constructor2 b2=new constructor2("TSITP",4545765);
	b2.display();
	System.out.println("main method ended");
	}
	

}
