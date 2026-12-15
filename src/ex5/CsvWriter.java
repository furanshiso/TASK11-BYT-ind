package ex5;

public class CsvWriter {
	public void write(String[][] lines) {
		for (int i = 0; i < lines.length; i++) writeLine(lines[i]);
	}

	private void writeLine(String[] fields) {
		for (int i = 0; i < fields.length; i++) {
			if (i > 0) System.out.print(',');
			writeField(fields[i]);
		}
		System.out.println();
	}

	private void writeField(String s) {
		boolean needsQuotes = s.indexOf(',') != -1 || s.indexOf('"') != -1;
		if (!needsQuotes) {
			System.out.print(s);
			return;
		}
		System.out.print('"');
		for (int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			System.out.print(c);
			if (c == '"') System.out.print('"');
		}
		System.out.print('"');
	}
}
/*
smell: printing and quote escaping mixed in one class with extra else blocks and an empty constructor.

refactoring: kept simple loops and charAt I know well and made writeLine and writeField shorter.
 */