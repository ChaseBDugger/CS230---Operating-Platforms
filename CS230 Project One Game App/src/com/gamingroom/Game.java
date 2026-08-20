package com.gamingroom;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/*
 * Chase Dugger
 * July 19th, 2026
 * SNHU-CS230
 */

/**
 * A simple class to hold information about a game
 * 
 * <p>
 * Notice the overloaded constructor that requires
 * an id and name to be passed when creating.
 * Also note that no mutators (setters) defined so
 * these values cannot be changed once a game is
 * created.
 * </p>
 * 
 * @author coce@snhu.edu
 *
 */
public class Game extends Entity {

	/*
	 * Per the UML diagram, id and name now live in the new Entity base
	 * class, so I removed those two fields from here and had Game extend
	 * Entity instead. The constructor below passes id and name up to Entity
	 * with super(id, name) rather than setting them directly.
	 */

	/**
	 * The list of teams participating in this game. Every game can have one
	 * or more teams, per the client's software requirements.
	 */
	private List<Team> teams = new ArrayList<Team>();

	/**
	 * Constructor with an identifier and name
	 */
	public Game(long id, String name) {
		super(id, name);
	}

	/**
	 * Adds a new team to this game, or returns the existing team if one
	 * with the same name already exists.
	 * <p>
	 * I used the same iterator pattern here that GameService uses to look
	 * up games by name, since the client requires that team names be
	 * unique (per game) the same way game names are unique application-
	 * wide. The unique id for the new team is pulled from GameService's
	 * getNextTeamId(), which keeps every team id in the whole application
	 * unique, not just unique within this one game.
	 * </p>
	 * 
	 * @param name the unique name of the team
	 * @return the team instance (new or existing)
	 */
	public Team addTeam(String name) {

		// a local team instance
		Team team = null;

		// ITERATOR PATTERN: walk this game's teams looking for a name match
		Iterator<Team> iter = teams.iterator();
		while (iter.hasNext()) {
			Team existingTeam = iter.next();
			if (existingTeam.getName().equals(name)) {
				team = existingTeam; // found it - reuse the existing instance
				break;
			}
		}

		// if not found, make a new team and add it to this game's team list
		if (team == null) {
			team = new Team(GameService.getInstance().getNextTeamId(), name);
			teams.add(team);
		}

		return team;
	}

	@Override
	public String toString() {

		return "Game [id=" + getId() + ", name=" + getName() + "]";
	}

}
