package ex1;

import org.junit.Test;
import static org.junit.Assert.assertTrue;

public class MatcherTest {
	@Test
	public void testMatch() {
		Matcher m = new Matcher();
		int[] e = {10, 50, 30, 98};
		assertTrue(m.match(e, new int[]{12, 55, 25, 110}, 100, 5));
		assertTrue(!m.match(e, new int[]{10, 60, 30, 98}, 100, 5));
		assertTrue(!m.match(e, new int[]{10, 50, 30}, 100, 5));
	}
}
/*
smell: too many extra variables and repeated new int[] writes for three simple checks

refactoring: put values straight into the calls and kept the same three checks.
 */