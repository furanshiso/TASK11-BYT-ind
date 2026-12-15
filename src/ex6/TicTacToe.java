package ex6;

public class TicTacToe {
	private static final int[][] LINES = {
			{0, 1, 2}, {3, 4, 5}, {6, 7, 8},
			{0, 3, 6}, {1, 4, 7}, {2, 5, 8},
			{0, 4, 8}, {2, 4, 6}
	};

	public StringBuffer board;

	public TicTacToe(String s) {
		board = new StringBuffer(s);
	}

	public TicTacToe(String s, int pos, char player) {
		this(s);
		board.setCharAt(pos, player);
	}

	public int suggestMove(char player) {
		for (int i = 0; i < 9; i++)
			if (board.charAt(i) == '-' && makeMove(i, player).winner() == player)
				return i;
		for (int i = 0; i < 9; i++)
			if (board.charAt(i) == '-')
				return i;
		return -1;
	}

	public TicTacToe makeMove(int i, char player) {
		return new TicTacToe(board.toString(), i, player);
	}

	public char winner() {
		for (int[] l : LINES) {
			char c = board.charAt(l[0]);
			if (c != '-' && board.charAt(l[1]) == c && board.charAt(l[2]) == c)
				return c;
		}
		return '-';
	}
}
/*
smell: rows columns and diagonals checked in separate blocks with repeated
charAt calls and new StringBuffer(s) repeated in two constructors plus obvious comments.

refactoring: put winning lines in one small int[][] table and looped over it
and used this(s) in the second constructor.
 */