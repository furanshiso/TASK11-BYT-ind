package ex2;

import java.util.Properties;

public class Configuration {
	public int interval, duration, departure;

	public void load(Properties p) throws ConfigurationException {
		interval = parse(p, "interval", "monitor interval", false);
		duration = parse(p, "duration", "duration", true);
		departure = parse(p, "departure", "departure offset", true);
	}

	private int parse(Properties p, String k, String missingMsg, boolean checkMod)
			throws ConfigurationException {
		String s = p.getProperty(k);
		if (s == null) throw new ConfigurationException(missingMsg);
		int v = Integer.parseInt(s);
		if (v <= 0)
			throw new ConfigurationException("interval".equals(k) ? "monitor interval > 0" : k + " > 0");
		if (checkMod && v % interval != 0)
			throw new ConfigurationException(k + " % interval");
		return v;
	}
}
/*
smell: same check logic copied three times in load for interval duration and departure

refactoring: put the check work into one small helper method so it is written once
 */