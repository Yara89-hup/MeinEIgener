package Test.business;



import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.function.BooleanSupplier;

import org.junit.jupiter.api.Test;

import business.Moebelstueck;



class MoebelTest {
	
	private Moebelstueck moebelstueck;
	
	@Test
	void test() {
		moebelstueck = new Moebelstueck("QWE", "asf", "asda", 3.3f, new String[] {"wqeq","safafs"});
		BooleanSupplier bs = () -> this.moebelstueck.getName().equals("QWE");
		assertTrue(bs);
	}
	
	@Test
	void test1() {
		assertThrows(NullPointerException.class, () -> new Moebelstueck("Ali", "gfdg", "frauen", 2.35f, null));
	}
}
