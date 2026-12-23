
public class Bovary {

	static HMap buildTable (String[] files, int n) {
		HMap h = new HMap();
		int N = files.length;
		for (int i = 0; i<N; i++) {
			Prefix p = new Prefix(n);
			WordReader wr = new WordReader(files[i]);
			for (String w = wr.read(); w != null; w = wr.read()) {
				h.add(p,w);
				p=p.addShift(w);
			}
			h.add(p,"<END>");
		}
		return (h);
	}
	
	static void generate(HMap t, int n) {
		Prefix p = new Prefix(n);
		Node W = t.find(p).content;
		int N = Node.length(W);
		double kp = N*Math.random();
		int k = (int) kp;
		for (int i =0; i<k; i++) {
			W=W.next;
		}
		String w = W.head;
		p=p.addShift(w);
		while (!w.equals("<END>")) {
			if (!w.equals("<PAR>")) {
				System.out.print(w+" ");
			}
			else {
				System.out.println("");
				System.out.println("");
			}
			W = t.find(p).content;
			N = Node.length(W);
			kp = N*Math.random();
			k = (int) kp;
			for (int i =0; i<k; i++) {
				W=W.next;
			}
			w = W.head;
			p=p.addShift(w);
		}
		System.out.println("");
	}
	
	public static void main(String[] args) {
		String[] files = {"bovary/01.txt","bovary/02.txt","bovary/03.txt","bovary/04.txt","bovary/05.txt","bovary/06.txt","bovary/07.txt","bovary/08.txt","bovary/09.txt","bovary/10.txt","bovary/11.txt","bovary/12.txt","bovary/13.txt","bovary/14.txt","bovary/15.txt","bovary/16.txt","bovary/17.txt","bovary/18.txt","bovary/19.txt","bovary/20.txt","bovary/21.txt","bovary/22.txt","bovary/23.txt","bovary/24.txt","bovary/25.txt","bovary/26.txt","bovary/27.txt","bovary/28.txt","bovary/29.txt","bovary/30.txt","bovary/31.txt","bovary/32.txt","bovary/33.txt","bovary/34.txt","bovary/35.txt"};
		HMap t = buildTable (files,3);
		generate (t,3);
		// TODO Auto-generated method stub
	}
	
}
