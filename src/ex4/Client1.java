package ex4;

import java.io.*;

public class Client1 {
	public static void printPerson(Writer out, Person p) throws IOException {
		out.write(p.firstMiddleLast());
	}
}
/*
smell: manual string and space writing for a person name

refactoring: called the new helper method on Person and wrote the result out
 */