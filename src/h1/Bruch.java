package h1;

public class Bruch {
	int zaehler;
	int nenner;
    Bruch(int zaehler, int nenner) {	
    	this.zaehler = zaehler;
    	this.nenner = nenner;
}
 private int ggT(int x, int y) {
	 
	int a = Math.abs(x);
	int b = Math.abs(y);
	
	if (b>a) {
		int temp = a;
		a = b; 
		b = temp;
	}
	
	if (b==0) {
		return a;
	}
	
	
	int r = a%b; 
	while (r!= 0) {
		a = b;
		b = r;
		r = a%b;
	}
	return b;
	
 }
 
 
 
 public void shorten() {
	 
	 int g = ggT(zaehler, nenner);
	 
	 int zaehlerneu = zaehler/g;
	 int nennerneu = nenner/g;
	 System.out.println("gekürzter Bruch beträgt "+ zaehlerneu + "/" + nennerneu);
	 // SOll das ausgegeben werden?
	 }
 
 public boolean hasSameValueAs (Bruch b) {
	 if (this.zaehler * b.nenner == this.nenner * b.zaehler) {
		 return true;
	 }
	 else return false;
	 }
	 }
 
 
 // kann auch 0 als Zähler gewählt werden? Falls ja, wo testen
 
 
 
 

