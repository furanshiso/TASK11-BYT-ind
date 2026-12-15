package ex6;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class TicTacToeTest {
	@Test
	public void testDefaultMove() {
		assertEquals(5, new TicTacToe("XOXOX-OXO").suggestMove('X'));
		assertEquals(8, new TicTacToe("XOXOXOOX-").suggestMove('O'));
		assertEquals(0, new TicTacToe("---------").suggestMove('X'));
		assertEquals(-1, new TicTacToe("XXXXXXXXX").suggestMove('X'));
	}

	@Test
	public void testFindWinningMove() {
		TicTacToe g = new TicTacToe("XO-XX-OO-");
		assertEquals(5, g.suggestMove('X'));
		assertEquals(8, g.suggestMove('O'));
	}

	@Test
	public void testWinConditions() {
		String[] wins = {
				"---XXX---", "XXX------", "------XXX",
				"X--X--X--", "-X--X--X-", "--X--X--X",
				"X---X---X", "--X-X-X--"
		};
		for (String b : wins) {
			assertWinner(b, 'X');
			assertWinner(b.replace('X', 'O'), 'O');
		}
		assertWinner("---------", '-');
		assertWinner("XXOOOXXOO", '-');
	}

	private void assertWinner(String s, char w) {
		assertEquals(w, new TicTacToe(s).winner());
	}
}
/*
smell: many separate assertWinner lines for X and O on the same shapes

refactoring: looped over the win shapes for X and O while keeping all checks
 */