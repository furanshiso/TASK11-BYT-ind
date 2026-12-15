package ex3;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class ExpressionTest {
	private Expression e(char op, int a, int b) {
		return new Expression(op, new Expression(a), new Expression(b));
	}

	@Test public void testConstant() { assertEquals(-43, new Expression(-43).evaluate()); }
	@Test public void testAddition() { assertEquals(0, e('+', 100, -100).evaluate()); }
	@Test public void testSubtraction() { assertEquals(200, e('-', 100, -100).evaluate()); }
	@Test public void testMultiplication() { assertEquals(-10000, e('*', 100, -100).evaluate()); }
	@Test public void testDivision() { assertEquals(-1, e('/', 100, -100).evaluate()); }

	@Test
	public void testComplexExpression() {
		Expression tree = new Expression('-',
				e('+', 1, 2),
				new Expression('/', e('*', 3, 4), new Expression(5)));
		assertEquals(1, tree.evaluate());
	}
}
/*
smell: long nested new Expression calls repeated in almost every test

refactoring: added a tiny helper in the test file to build small math pairs faster
 */