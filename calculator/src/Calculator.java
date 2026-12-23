public class Calculator {
	
	public java.util.Stack<Double> numbers;
	public java.util.Stack<Operator> operators;
	public java.util.LinkedList<Double> results;	
	
	Calculator () {
		this.numbers = new java.util.Stack<Double>();
		this.operators = new java.util.Stack<Operator>();
		this.results = new java.util.LinkedList<Double> ();
	}
	
	Calculator (java.util.Stack<Double> numbers,java.util.Stack<Operator> operators){
		this.numbers = numbers;
		this.operators = operators;
	}
	
	public String toString() {
		return (numbers.toString()+"\n"+operators.toString());
	}
	
	public void pushDouble (double d) {
		numbers.push(d);
	}
	
	public void pushOperator (Operator o) {
		operators.push(o);
	}
	
	public double getResult () {
		if (numbers.empty()) {
			throw new RuntimeException("La liste est vide");
		}
		return numbers.peek();
	}
	
	public void executeBinOperator (Operator op) {
		double n2 = numbers.pop();
		double n1 = numbers.pop();
		switch(op) {
		case PLUS: numbers.push(n1+n2);
			break;
		case MINUS: numbers.push(n1-n2);
			break;
		case MULT: numbers.push(n1*n2);
			break;
		case DIV: numbers.push(n1/n2);
			break;
		}
	}
	
	private static int precedence (Operator op) {
		switch(op) {
		case PLUS: return (1);
		case MINUS: return (2);
		case MULT: return (3);
		case DIV: return (4);
		default: return(0);
		}
	}
	
	void commandDouble (double d) {
		numbers.push(d);
	}	
	
	void commandOperator (Operator op) {
		while (!operators.isEmpty() && (precedence(operators.peek())>=precedence(op))) {
			Operator opp = operators.pop();
			executeBinOperator(opp);
		}
		operators.push(op);
	}
	
	void commandEqual() {
		while (!operators.isEmpty()) {
			Operator op = operators.pop();
			executeBinOperator(op);
		}
		results.add(numbers.peek());
	}
	
	void commandLPar() {
		operators.push(Operator.OPEN);
	}
	
	void commandRPar() {
		while (!operators.isEmpty() && (operators.peek()!=Operator.OPEN)) {
			Operator op = operators.pop();
			executeBinOperator(op);
		}
		operators.pop();
	}
	
	void commandInit() {
		numbers = new java.util.Stack<Double>();
		operators = new java.util.Stack<Operator>();
	}
	
	void commandReadMemory (int i) {
		int n = results.size();
		numbers.add(results.get(n-i));
	}
	
	public static void main(String[] args) {
		Calculator c = new Calculator ();
		c.pushDouble(6);
		c.pushDouble(3);
		c.pushDouble(3);
		c.pushOperator(Operator.MINUS);
		System.out.println(c.toString());
		c.commandOperator(Operator.MINUS);
		System.out.println(c.toString());
		/*Calculator c = new Calculator();
		c.pushOperator(Operator.OPEN);
		System.out.println(c.toString());*/
	}
		
}
