package Collect;

import java.util.Comparator;

public class BaesdonId implements Comparator<Pedilite> { // implents with comparator and override unimplented methods.

	@Override
	public int compare(Pedilite o1, Pedilite o2) {
		return o1.pid-o2.pid;
	}

}
