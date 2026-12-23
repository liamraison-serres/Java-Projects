public class Tokenizer {
	
	boolean isStart;
	boolean isIntNum;
	boolean isNonIntNum;
	int decimalDigits;
	boolean isMinUnary;
	boolean isNeg;
	boolean isIndex;
	double num;
	Calculator calc;
	
	Tokenizer () {
		this.isStart = true;
		this.isIntNum = false;
		this.isNonIntNum = false;
		this.decimalDigits = 0;
		this.isMinUnary = true;
		this.isNeg = false;
		this.num = 0;
		this.calc = new Calculator();
	}
	
	void readChar (char c) {
		if (Character.isDigit(c)) {
			if (isIntNum) {
				num = num*10 + Character.getNumericValue(c);
			}
			else {
				if (isNonIntNum) {
					decimalDigits++;
					num = num + Character.getNumericValue(c)*Math.pow(10,-decimalDigits);
				}
				else {
					num = Character.getNumericValue(c);
					isIntNum = true;
				}
			}
			isMinUnary = false;
			isStart = false;
		}
		if (c=='.') {
			isIntNum = false;
			isNonIntNum = true;
		}
		if (c=='+') {
			if (isIndex) {
				calc.commandReadMemory((int) num);
				num = calc.numbers.pop();
			}
			if (isIntNum) {
				if (isNeg) num=-num;
				calc.numbers.add(num);
				isIntNum = false;
				isNeg = false;
			}
			if (isNonIntNum) {
				if (isNeg) num=-num;
				calc.numbers.add(num);
				isNonIntNum = false;
				decimalDigits = 0;
				isNeg = false;
			}
			calc.commandOperator(Operator.PLUS);
			isMinUnary = true;
			isStart = false;
		}
		if (c=='-') {
			if (isIndex) {
				calc.commandReadMemory((int) num);
				num = calc.numbers.pop();
			}
			if (isMinUnary) {
				isNeg = true;
			}
			else {
				if (isIntNum) {
					if (isNeg) num=-num;
					calc.numbers.add(num);
					isIntNum = false;
				}
				if (isNonIntNum) {
					if (isNeg) num=-num;
					calc.numbers.add(num);
					isNonIntNum = false;
					decimalDigits = 0;
				}
				calc.commandOperator(Operator.MINUS);
				isMinUnary = true;
			}
			isMinUnary = true;
			isStart = false;
		}
		if (c=='*') {
			if (isIndex) {
				calc.commandReadMemory((int) num);
				num = calc.numbers.pop();
			}
			if (isIntNum) {
				if (isNeg) num=-num;
				calc.numbers.add(num);
				isIntNum = false;
			}
			if (isNonIntNum) {
				if (isNeg) num=-num;
				calc.numbers.add(num);
				isNonIntNum = false;
				decimalDigits = 0;
			}
			calc.commandOperator(Operator.MULT);
			isMinUnary = true;
			isStart = false;
		}
		if (c=='/') {
			if (isIndex) {
				calc.commandReadMemory((int) num);
				num = calc.numbers.pop();
			}
			if (isIntNum) {
				if (isNeg) num=-num;
				calc.numbers.add(num);
				isIntNum = false;
			}
			if (isNonIntNum) {
				if (isNeg) num=-num;
				calc.numbers.add(num);
				isNonIntNum = false;
				decimalDigits = 0;
			}
			calc.commandOperator(Operator.DIV);
			isMinUnary = true;
			isStart = false;
		}
		if (c=='(') {
			isIntNum = false;
			isNonIntNum = false;
			decimalDigits = 0;
			calc.commandLPar();
			isMinUnary = true;
			isStart = false;
		}
		if (c==')') {
			if (isIndex) {
				calc.commandReadMemory((int) num);
				num = calc.numbers.pop();
			}
			if (isIntNum) {
				if (isNeg) num=-num;
				calc.numbers.add(num);
				isIntNum = false;
			}
			if (isNonIntNum) {
				if (isNeg) num=-num;
				calc.numbers.add(num);
				isNonIntNum = false;
				decimalDigits = 0;
			}
			calc.commandRPar();
			isMinUnary = false;
			isStart = false;
		}
		if (c=='=') {
			if (isIndex) {
				calc.commandReadMemory((int) num);
				num = calc.numbers.pop();
			}
			if (isIntNum) {
				if (isNeg) num=-num;
				calc.numbers.add(num);
				isIntNum = false;
			}
			if (isNonIntNum) {
				if (isNeg) num=-num;
				calc.numbers.add(num);
				isNonIntNum = false;
				decimalDigits = 0;
			}
			calc.commandEqual();
			isMinUnary = true;
			isStart = true;			
		}
		if (c=='C') {
			isStart = true;
			isIntNum = false;
			isNonIntNum = false;
			decimalDigits = 0;
			isMinUnary = true;
			isNeg = false;
			num = 0;
			calc.commandInit();
		}
		if (c=='$') {
			isIndex = true;
		}
		if (c==':') {
			if (isNeg) num=-num;
			calc.numbers.add(num);
			isIntNum = false;
			isNonIntNum = false;
			decimalDigits = 0;
			isMinUnary = true;
			isStart = true;
		}
	}
	
	void readString (String s) {
		int n = s.length();
		for (int i=0; i<n; i++) {
			readChar (s.charAt(i));
		}
	}
	
	public static void main(String[] args) {
		String sp = "8*-2=";
		Tokenizer tp = new Tokenizer();
		tp.readString(sp);
		System.out.println(tp.calc.toString());
	}
}
