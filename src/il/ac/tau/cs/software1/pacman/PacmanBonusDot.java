package il.ac.tau.cs.software1.pacman;

import il.ac.tau.cs.software1.components.*;

public class PacmanBonusDot extends PacmanBonus {

	private float weight= 1.f;
	private float price= 12.f;


	public PacmanBonusDot(PacmanGridComponent initialPosition) {
		super(initialPosition);
		this.imageComponent = new ImageComponent("bonus-dot");
		this.bonusScore = 10;
	}

	// The two methods below belong to the Collectible interface (Question 8)

	@Override
	public float getWeight() {
		return this.weight;
	}

	@Override
	public float getPrice() {
		return this.price;
	}
}
