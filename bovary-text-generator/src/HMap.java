
public class HMap {
	
	EntryList[] t;
	
	int nbEntries;
	
	HMap (int n) {
		t = new EntryList[n]; 
	}
	
	HMap () {
		t = new EntryList[20]; 
	}
	
	WordList find(Prefix key) {
		int n = t.length;
		int h = key.hashCode(n);
		EntryList l = t[h];
		while (l!=null) {
			if (Prefix.eq(l.head.key,key))
				return (l.head.value);
			l=l.next;
		}
		return (null);
	}
	
	void addSimple (Prefix key, String w) {
		WordList W = find(key);
		if (W==null) {
			int n = t.length;
			int h = key.hashCode(n);
			W = new WordList(w,null);
			EntryList l = t[h];
			t[h] = new EntryList (new Entry (key,W),l);
			nbEntries+=1;
		}
		else {
			W.addLast(w);
		}
	}
	
	void print() {
		int n = t.length;
		EntryList cur;
		for (int i = 0; i<n; i++) {
			cur = t[i];
			while (cur!=null) {
				System.out.print(cur.head.key.makeString());
				System.out.print(" : ");
				System.out.println(cur.head.value.toString());
				cur=cur.next;
			}
		}
	}
	
	void rehash (int n) {
		EntryList[] s = new EntryList[n];
		int N = t.length;
		EntryList cur;
		for (int i = 0; i<N; i++) {
			cur = t[i];
			while (cur!=null) {
				Prefix key = cur.head.key;
				int h = key.hashCode(n);
				EntryList l = s[h];
				s[h] = new EntryList (cur.head,l);
				cur=cur.next;
			}
		}	
		t=s;
	}

	void add (Prefix key, String w) {
		WordList W = find(key);
		if (W==null) {
			int n = t.length;
			int h = key.hashCode(n);
			W = new WordList(w,null);
			EntryList l = t[h];
			t[h] = new EntryList (new Entry (key,W),l);
			nbEntries+=1;
			if (4*nbEntries > 3*n) {
				rehash(2*n);
			}
		}
		else {
			W.addLast(w);
		}
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
