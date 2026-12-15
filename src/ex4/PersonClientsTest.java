package ex4;

import org.junit.Test;
import static org.junit.Assert.assertEquals;
import java.io.*;

public class PersonClientsTest {
	private String written(Person p, boolean firstOrder) throws IOException {
		StringWriter out = new StringWriter();
		if (firstOrder) Client1.printPerson(out, p);
		else Client3.display(out, p);
		return out.toString();
	}

	@Test
	public void testClients() throws IOException {
		Person bob = new Person("Smith", "Bob", null);
		Person jenny = new Person("Jones", "Jenny", "J");

		assertEquals("Bob Smith", written(bob, true));
		assertEquals("Jenny J Jones", written(jenny, true));

		assertEquals("Smith, Bob", Client2.formatPerson(bob));
		assertEquals("Jones, Jenny J", Client2.formatPerson(jenny));

		assertEquals("Smith, Bob", written(bob, false));
		assertEquals("Jones, Jenny J", written(jenny, false));

		assertEquals("Smith, Bob", Client4.toString(bob));
		assertEquals("Jones, Jenny J", Client4.toString(jenny));
	}
}
/*
smell: making a new StringWriter again and again for print and display tests

refactoring: made a small helper in the test to run out checks with less typing
 */