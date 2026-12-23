public class Node {

	String head;
	 
	Node next;
	
	Node(String head, Node next) {
		this.head = head;
		this.next = next;
	}


	static int lengthRec(Node l) {
		if (l==null)
			return 0;
		else 
			return lengthRec(l.next)+1;
	}
	
	static int length(Node l) {
		int L = 0;
		for (Node cur = l; cur != null; cur = cur.next) {
			L++;
		}
		return L;	
	}
	
	static String makeString(Node l) {
		String L = "[";
		for (Node cur = l; cur != null; cur = cur.next) {
			L+=cur.head;
			if (cur.next!=null) {
				L+=", ";
			}
		}
		L+="]";
		return L;
	}
	
	static void addLast(String s, Node l) {
		Node cur = l;
		while (cur.next != null){
			cur = cur.next;
		}
		cur.next = new Node(s,null);	
	}
	
	static Node copy(Node l) {
		if (l==null)
			return (null);
		else 
			return new Node (l.head,copy(l.next));
	}
	
	static Node insert(String s, Node l) {
		Node c = new Node (s,l);
		Node cur = c;
		while ((cur.next!=null)&&(cur.head.compareTo(cur.next.head)>0)) {
			s=cur.head;
			cur.head=cur.next.head;
			cur.next.head=s;
			cur=cur.next;
		}
		return (c);
	}
	static Node insertionSort(Node l) {
		Node c = null;
		for (Node cur = l; cur != null; cur = cur.next) 
			c=insert(cur.head,copy(c));
		return (c);
	}
	
	static Node merge(Node l1, Node l2) {
		if ((l1!=null)&&(l2!=null)){
			if (l1.head.compareTo(l2.head)>0)
				return (new Node(l2.head,merge(l1,l2.next)));
			else 
				return (new Node(l1.head,merge(l1.next,l2)));
		}
		else if (l1==null) 
			return (l2);
		else 
			return (l1);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}
	
	
}
