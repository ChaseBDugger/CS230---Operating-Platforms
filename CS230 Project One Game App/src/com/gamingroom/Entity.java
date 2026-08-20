package com.gamingroom;

/*
 * Chase Dugger
 * July 19th, 2026
 * SNHU-CS230
 */

/**
 * A base class to hold the attributes and behaviors that are common
 * to every entity in the game application (Game, Team, and Player).
 * <p>
 * Notice the overloaded constructor that requires an id and name to
 * be passed when creating. Also note that no mutators (setters) are
 * defined so these values cannot be changed once an entity is
 * created.
 * </p>
 * 
 * @author coce@snhu.edu
 *
 */
public class Entity {

	/*
	 * I pulled id and name up into this new Entity class since Game, Team,
	 * and Player all had the exact same two fields. Game, Team, and Player
	 * now extend Entity instead of duplicating this code, which follows the
	 * DRY (Don't Repeat Yourself) principle and demonstrates inheritance -
	 * one of the core object-oriented programming principles this project
	 * calls for.
	 */
	private long id;
	private String name;

	/**
	 * Hide the default constructor to prevent creating empty instances
	 * directly, while still allowing subclasses (Game, Team, Player) to
	 * call it through super().
	 */
	protected Entity() {
	}

	/**
	 * Constructor with an identifier and name
	 * 
	 * @param id   the unique identifier for this entity
	 * @param name the name of this entity
	 */
	public Entity(long id, String name) {
		this();
		this.id = id;
		this.name = name;
	}

	/**
	 * @return the id
	 */
	public long getId() {
		return id;
	}

	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	@Override
	public String toString() {
		return "Entity [id=" + id + ", name=" + name + "]";
	}

}
