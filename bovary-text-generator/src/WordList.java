public class WordList {

	Node content;

	WordList() {
		content = null;
	}
	  
	WordList(String head, Node next){
		content = new Node(head,next);
	}
	
	//static WordList foobar = new WordList(new String[] {"foo","bar","baz"});
	static WordList foobar = new WordList("foo", new Node ("bar", new Node("baz", null)));
	
	int length() {
		return (Node.length(content));
	}
	
	public String toString() {
		return (Node.makeString(content));
	}
	
	void addFirst(String w) {
		Node c = new Node(w,content);
		content = c;
	}
	
	void addLast(String w) {
		if (content==null)
			content = new Node(w, null);
		else
			Node.addLast(w, content);
	}
	
	String removeFirst() {
		String head=content.head;
		Node next = content.next;
		content = next;
		return (head);
	}
	
	String removeLast() {
		if (content==null) {
			return ("");
		}
		else if (content.next==null) {
			String head = content.head;
			content = null;
			return (head);
		}
		else {
			Node cur = content;
			while (cur.next.next!=null){
				cur = cur.next;
			}
			String head = cur.next.head;
			cur.next = null;
			return (head);
		}
	}
	
	void insert(String s) {
		content = Node.insert(s,content); 
	}

	void insertionSort() {
		content = Node.insertionSort(content);
	}
	
	/*void mergeSort() {
		if (content.next!=null) {
			int n =length()/2;
			WordList c = new WordList();
			for (int i=0; i<n;i++) {
				c.addFirst(removeFirst());
			}
			mergeSort();
			c.mergeSort();
			content=Node.merge(content,c.content);
		}
		
	}*/
	
	void mergeSort() {
		if (content!=null) {
			String s = removeLast();
			mergeSort();
			content = Node.merge(new Node (s,null),content);
		}
	}
	
	WordList(String[] t){
		content = null;
		Node cur = content;
		for (int i=0; i<t.length;i++) {
			cur = new Node(t[i],null);
			cur = cur.next;
		}
	}
	
	String[] toArray() {
		int n= this.length();
		String[] t = new String[n];
		Node cur=content;
		for (int i=0; i<n;i++) {
			t[i]=cur.head;
			cur=cur.next;
		}
		return (t);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
