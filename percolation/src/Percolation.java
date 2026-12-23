public class Percolation {
	
	static int size = 30;
	
	static int length = size * size;
	
	static boolean[] grid = new boolean[length];
	
	static void init() {
		for (int i=0;i<length;i++) {
			grid[i]=false;
		}
		UnionFind.init(length+2);
	}
		
	static void print() {
		for (int i=0;i<size;i++) {
			for (int j=0;j<size;j++) {
				if (grid[i*size+j]){
					System.out.print("*");
				}
				else
					System.out.print("-");
			}
			System.out.println();
		}
	}

	static void propagateUnion (int x) {
		if (x>=size){
			if (grid[x-size]){
				UnionFind.union(x-size,x);
			}
		}
		else 
			UnionFind.union(length,x);
		if (x<length-size){
			if (grid[x+size]){
				UnionFind.union(x+size,x);
			}
		}
		else
			UnionFind.union(length+1, x);
		if (x%size!=0){
			if (grid[x-1]){
				UnionFind.union(x-1,x);
			}
		}
		if (x%size!=size-1){
			if (grid[x+1]){
				UnionFind.union(x+1,x);
			}
		}
	}
	
	static int randomShadow(){
		int lengthempty=0;
		for (int i = 0; i < length; i++) {
			if (!grid[i])
				lengthempty++;
		}
		double I=lengthempty*Math.random();
		int i = 0;
		int k = 0;
		for (int j = 0; j < length; j++) {
			if (!grid[j]) {
				if ((i<=I) && (I<i+1)){
					grid[j]=true;
					k = j;
				}
				i++;
			}
		}
		propagateUnion(k);
		return k;
	}

	static boolean isNaivePercolation(int n){
		boolean[] seenup = new boolean[length];
		boolean[] seendown = new boolean[length];
		return detectPath(seenup, n ,true) && detectPath(seendown, n ,false);
	}

	static boolean detectPath(boolean[] seen, int n, boolean up){
		if (grid[n]){
			if (!seen[n]){
				seen[n]=true;
				if (up && (n<size)){
					return true;
				}
				else if (!up && (n>=length-size)){
					return true;
				}
				else {
					if (n>=size){
						if (grid[n-size] && detectPath(seen, n-size, up)){
							return true;
						}
					}
					if (n<length-size){
						if (grid[n+size] && detectPath(seen, n+size, up)){
							return true;
						}
					}
					if (n%size!=0){
						if (grid[n-1] && detectPath(seen, n-1, up)){
							return true;
						}
					}
					if (n%size!=size-1){
						if (grid[n+1] && detectPath(seen, n+1, up)){
							return true;
						}
					}
					return false;
				}
			}
			else
				return false;
		}
		else 
			return false;
	}
	
	static boolean isFastPercolation(int n){
		boolean up = false;
		boolean down = false;
		int N=UnionFind.find(n);
		for (int i=0; i<size;i++) {
			if (UnionFind.find(i)==N) {
				up=true;
			}
			if (UnionFind.find(length-1-i)==N) {
				down=true;
			}
		}
		return up && down;
	}
	
	static boolean isLogPercolation () {
		return (UnionFind.find(length)==UnionFind.find(length+1));
	}

	static boolean isPercolation(int n) {
		return isLogPercolation();
	}

	static double percolation (){
		int k = 1;
		init();
		int n = randomShadow();
		while (!isPercolation(n)){
			n = randomShadow();
			k++;
		}
		double l = k;
		return l/length;
	}

	static double monteCarlo (int n){
		double S =0;
		for (int i = 0; i < n; i++){
			S+=percolation();
		}
		return S/n;
	}

	public static void main(String[] args) {
		long start = System.currentTimeMillis();
		System.out.println(monteCarlo(Integer.parseInt(args[0])));
		long end = System.currentTimeMillis();
		System.out.println("Temps d'exécution: "+(end - start)+"ms");
		// TODO Auto-generated method stub
	}

}