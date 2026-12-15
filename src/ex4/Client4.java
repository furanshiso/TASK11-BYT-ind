package ex4;

public class Client4 {
	public static String toString(Person p) {
		return p.lastFirstMiddle();
	}
}
/*
smell: ternary string building for middle name duplicated from other clients

refactoring: called the helper method on Person directly
 */