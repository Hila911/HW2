package il.ac.tau.cs.software1.pacman;

import il.ac.tau.cs.software1.components.*;

public class PacmanBonusDot extends PacmanBonus {

	public PacmanBonusDot(PacmanGridComponent initialPosition) {
		super(initialPosition);
		this.imageComponent = new ImageComponent("bonus-dot");
		this.bonusScore = 10;
	}

	// The two methods below belong to the Collectible interface (Question 8)
	private static final float WEIGHT = 1;
	private static final float PRICE = 12;

	@Override
	public float getWeight() {
		// TODO: implement
		return WEIGHT;
	}

	@Override
	public float getPrice() {
		// TODO: implement
		return PRICE;
	}
}
