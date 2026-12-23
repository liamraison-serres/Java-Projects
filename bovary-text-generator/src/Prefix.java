
public class Prefix {

	String[] t;

	final static String start = "<START>", end = "<END>", par = "<PAR>";
	
	Prefix (int n){
		t = new String[n];
		for (int i = 0; i<n; i++) 
			t[i]=start;
	}
	
	static boolean eq(Prefix p1, Prefix p2) {
		int l1 = p1.t.length;
		int l2 = p2.t.length;
		if (l1 == l2) {
			for (int i = 0; i<l1; i++) {
				String s1 = p1.t[i];
				String s2 = p2.t[i];
				if (!s1.equals(s2)) {
					return (false);
				}
			}
			return (true);
		}
		return (false);
	}
	
	Prefix addShift(String w) {
		int l = t.length;
		Prefix s = new Prefix(l);
		for (int i = 0; i<l-1; i++) {
			s.t[i]=t[i+1];
		}
		s.t[l-1] = w;
		return (s);
	}
	
	String makeString() {
		int len=t.length;
		String L = "[";
		for (int i = 0; i < len; i++) {
			L+=t[i];
			if (i<len-1)
				L+=", ";
		}
		L+="]";
		return (L);
	}
	
	public int hashCode() {
		int l = t.length;
		int h = 0;
		for (int i = 0; i < l; i++)
			h = 37*h + t[i].hashCode();
		return h;
	}
	
	public int hashCode(int n) {
		int r = hashCode()%n;
		if (r < 0)
			r+=n;
		return r;
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
