package ex3;

public class Expression {
	private final char op;
	private final Expression l, r;
	private final int c;

	public Expression(int c) {
		this.op = 'c';
		this.c = c;
		this.l = null;
		this.r = null;
	}

	public Expression(char op, Expression l, Expression r) {
		this.op = op;
		this.l = l;
		this.r = r;
		this.c = 0;
	}

	public int evaluate() {
		switch (op) {
			case 'c': return c;
			case '+': return l.evaluate() + r.evaluate();
			case '-': return l.evaluate() - r.evaluate();
			case '*': return l.evaluate() * r.evaluate();
			case '/': return l.evaluate() / r.evaluate();
			default: throw new IllegalStateException();
		}
	}
}
/*
smell: switch on a char sign and long constructor lines setting null and zero

refactoring: kept one plain class and basic switch like in c and trimmed extra lines
 */