package ex4;

public class Client2 {
	public static String formatPerson(Person p) {
		return p.lastFirstMiddle();
	}
}
/*
smell: building last comma first string by hand

refactoring: called the helper method on Person instead.
 */