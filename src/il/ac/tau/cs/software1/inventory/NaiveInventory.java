package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;

	// TODO: add the fields:
	// - an array of Collectibles (it may be larger than the number of items
	// actually stored)
	private Collectible[] Collectibles;
	// - an int that counts how many items are actually stored
	private int balance;

	public NaiveInventory() {
		this.Collectibles = new Collectible[INITIAL_CAPACITY];
		this.balance = 0;
	}

	@Override
	public void collect(Collectible collectible) {
		if (balance == Collectibles.length) {
			Collectible[] temp1 = new Collectible[2 * Collectibles.length];
			for (int i = 0; i < Collectibles.length; i++) {
				temp1[i] = Collectibles[i];
			}
			Collectibles = temp1;
		}
		Collectibles[balance++] = collectible;
	}

	@Override
	public float getTotalWeight() {
		float f = 0.f;
		for (int i = 0; i < balance; i++) {
			f = f + Collectibles[i].getWeight();
		}
		return f;
	}

	@Override
	public int getCurrentCount() {
		return balance;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return Collectibles;
	}
}
