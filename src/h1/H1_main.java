package h1;

public class H1_main {
	
public static void main (String [] args) {
	
	 Bruch b1 = new Bruch(5, 0);
     Bruch b2 = new Bruch(5, 8);

  
     
     b1.shorten(); 
     b2.shorten();
     
     
    System.out.println("haben die Brüche denselben Wert? " + b1.hasSameValueAs(b2));

}

}
