package ex1;

public class Matcher {
	public boolean match(int[] e, int[] a, int clip, int delta) {
		for (int i = 0; i < a.length; i++)
			if (a[i] > clip) a[i] = clip;
		if (a.length != e.length) return false;
		for (int i = 0; i < a.length; i++)
			if (Math.abs(e[i] - a[i]) > delta) return false;
		return true;
	}
}
/*
smell: comments that just repeat what the code already does and two loops with
extra lines and an empty constructor doing nothing

refactoring: cut the empty constructor and comments and made the loops short and direct
 */