package ex2;

public class ConfigurationException extends Exception {
	private static final long serialVersionUID = 1L;
	public ConfigurationException() { super(); }
	public ConfigurationException(String m) { super(m); }
	public ConfigurationException(String m, Throwable c) { super(m, c); }
	public ConfigurationException(Throwable c) { super(c); }
}
/*
smell: extra blank lines around simple constructors

refactoring: squished blank lines to save space and keep all constructors
 */