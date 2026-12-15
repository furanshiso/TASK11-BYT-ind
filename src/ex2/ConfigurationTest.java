package ex2;

import org.junit.Test;
import java.io.*;
import java.util.Properties;
import static org.junit.Assert.*;

public class ConfigurationTest {
	@Test
	public void testGoodInput() throws Exception {
		Configuration c = new Configuration();
		c.load(props("interval = 10\nduration = 100\ndeparture = 200\n"));
		assertEquals(10, c.interval);
		assertEquals(100, c.duration);
		assertEquals(200, c.departure);
	}

	@Test
	public void testNegativeValues() throws Exception {
		assertFail("interval = -10\nduration = 100\ndeparture = 200\n");
		assertFail("interval = 10\nduration = -100\ndeparture = 200\n");
		assertFail("interval = 10\nduration = 100\ndeparture = -200\n");
	}

	@Test
	public void testInvalidDuration() throws Exception {
		assertFail("interval = 10\nduration = 99\ndeparture = 200\n");
	}

	@Test
	public void testInvalidDeparture() throws Exception {
		assertFail("interval = 10\nduration = 100\ndeparture = 199\n");
	}

	private void assertFail(String s) throws Exception {
		try {
			new Configuration().load(props(s));
			fail();
		} catch (ConfigurationException expected) {}
	}

	private Properties props(String s) throws IOException {
		Properties p = new Properties();
		try (Reader r = new StringReader(s)) { p.load(r); }
		return p;
	}
}
/*
smell: repeated try catch blocks and old input stream class in tests

refactoring: used a small helper for bad input and a simple reader so tests are shorter
 */