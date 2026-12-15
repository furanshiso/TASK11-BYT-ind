package ex4;

public class Person {
	public String last, first, middle;

	public Person(String last, String first, String middle) {
		this.last = last;
		this.first = first;
		this.middle = middle;
	}

	public String firstMiddleLast() {
		return middle == null ? first + " " + last : first + " " + middle + " " + last;
	}

	public String lastFirstMiddle() {
		return last + ", " + first + (middle == null ? "" : " " + middle);
	}
}
/*
smell: name parts are read from outside instead of formatting them near the fields

refactoring: added two short methods inside Person to build the name strings
 */