package ex4;

import java.io.*;

public class Client3 {
	public static void display(Writer out, Person p) throws IOException {
		out.write(p.lastFirstMiddle());
	}
}
/*
smell: repeating the same last first middle logic with out.write

refactoring: called the helper method on Person and sent it to out.write
 */