package h2;

public class SimpleList {

	public Node head;
	SimpleList(Node head) {
		this.head = head;	
		
	}
	
public Node getFirst() {
return head.next;
}

public Node getLast(){
	
if (head.next == null){ 
	return null;
}
	
Node n = head.next;
while ( n.next != null) {
	n =n.next;
}
return n;
} 

public void append (int newValue) {
	Node m = new Node (newValue);
	if (head.next == null ) {
		head.next = m;
		return;
	}
	
	Node a = getLast();
	a.next = m;	
}

public Node findFirst(int value){
	Node j = head.next;
	
	while ( j!= null && j.value != value) {
		j =j.next;
	}
	
	return j;
}

public boolean insertAfter(int preValue, int newValue) {
	Node k = findFirst (preValue);
	if (k == null) {
		return false;
	}
	Node p = new Node (newValue);
	p.next = k.next;
	k.next = p;
	return true;
}


public boolean delete (int value) {
	Node q = head;
	Node r = head.next;
	
	
	while ( r != null && r.value != value) {
		q = r;
		r = r.next;
	}
	if ( r == null){
			return false;
		}
		q.next = r.next;
		
			return true;
	}

	
	
}





