public class UnionFind {

	static int[] equiv;
	
	static int[] height;
	 
	static void init(int len) {
		equiv = new int[len];
		for (int i=0;i<len;i++) {
			equiv[i]=i;
		}
		height = new int[len];
		for (int i=0;i<len;i++) {
			height[i]=1;
		}
	}
	
	static int naiveFind(int x) {
		return equiv[x];
	}
	
	static int naiveUnion(int x, int y) {
		int len = equiv.length;
		int X = equiv[x];
		int Y = equiv[y];
		for (int i = 0; i < len; i++) {
			if (equiv[i]==X) {
				equiv[i]=Y;
			}
		}
		return Y;
	}
	
	static int fastFind(int x) {
		int f = x;
		int p = equiv[x];
		while (f!=p) {
			f=p;
			p=equiv[f];
		}
		return p;
	}
	
	static int fastUnion(int x, int y) {
		int X=find(x);
		int Y=find(y);
		equiv[X]=Y;
		return Y;
	}
	
	static int logUnion(int x, int y) {
		int X=find(x);
		int Y=find(y);
		if (height[X]>height[Y]) {
			equiv[Y]=X;
			return X;
		}
		else {
			equiv[X]=Y;
			if (height[X]==height[Y]) {
				height[Y]++;
			}
			return Y;
		}	
	}
	
	static int logFind (int x) {
		int f = x;
		int p = equiv[x];
		while (f!=p) {
			equiv[f]=equiv[p];
			f=p;
			p=equiv[f];
		}
		return p;	
	}
	
	static int find(int x) {
		return logFind(x);
	}
	
	static int union(int x, int y) {
		return logUnion(x,y);
	}	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
	}

}
