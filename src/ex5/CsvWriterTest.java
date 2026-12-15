package ex5;

import org.junit.Test;

public class CsvWriterTest {
	@Test
	public void testWriter() {
		String[][] lines = {
				{},
				{"only one field"},
				{"two", "fields"},
				{"", "contents", "several words included"},
				{",", "embedded , commas, included", "trailing comma,"},
				{"\"", "embedded \" quotes", "multiple \"\"\" quotes\"\""},
				{"mixed commas, and \"quotes\"", "simple field"}
		};
		new CsvWriter().write(lines);
	}
}
/*
smell: lots of new String[] and new String[][] words for one test array

refactoring: used short {} array literals and called the writer in one line
 */