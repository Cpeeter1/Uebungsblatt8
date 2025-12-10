package p1;

public class P1_main {
	
	
	public static int getNumber(int a) {
		
		int t = (a>42)? 42 : 0;
		return t;
	}
	
		
	public static void main (String [] args){
		int a = 43;
		int t = getNumber(a);
		System.out.println(t);
	}
}

