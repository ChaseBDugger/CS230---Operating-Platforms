package com.gamingroom;

/*
 * Chase Dugger
 * July 19th, 2026
 * SNHU-CS230
 */

/**
 * A simple class to hold information about a player
 * <p>
 * Notice the overloaded constructor that requires
 * an id and name to be passed when creating.
 * Also note that no mutators (setters) defined so
 * these values cannot be changed once a player is
 * created.
 * </p>
 * @author coce@snhu.edu
 *
 */
public class Player extends Entity {

	/*
	 * Same pattern as Game and Team - id and name are inherited from
	 * Entity, so Player just passes them along with super(id, name).
	 * Player doesn't add any fields or behavior of its own beyond what
	 * Entity already provides, per the UML diagram.
	 */

	/*
	 * Constructor with an identifier and name
	 */
	public Player(long id, String name) {
		super(id, name);
	}

	@Override
	public String toString() {
		return "Player [id=" + getId() + ", name=" + getName() + "]";
	}
}
