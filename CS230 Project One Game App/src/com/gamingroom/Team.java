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
 * A simple class to hold information about a team
 * <p>
 * Notice the overloaded constructor that requires
 * an id and name to be passed when creating.
 * Also note that no mutators (setters) defined so
 * these values cannot be changed once a team is
 * created.
 * </p>
 * @author coce@snhu.edu
 *
 */
public class Team extends Entity {

	/*
	 * Same change as Game - id and name now come from Entity, so I removed
	 * them from here and call super(id, name) in the constructor instead.
	 */

	/**
	 * The list of players on this team. Each team has multiple players
	 * assigned to it, per the client's software requirements.
	 */
	private List<Player> players = new ArrayList<Player>();

	/*
	 * Constructor with an identifier and name
	 */
	public Team(long id, String name) {
		super(id, name);
	}

	/**
	 * Adds a new player to this team, or returns the existing player if one
	 * with the same name is already on the team.
	 * <p>
	 * Uses the iterator pattern to search this team's existing players for
	 * a name match before creating a new one, the same approach used for
	 * unique game and team names. The new player's id comes from
	 * GameService's getNextPlayerId() so every player id is unique across
	 * the whole application.
	 * </p>
	 * 
	 * @param name the unique name of the player
	 * @return the player instance (new or existing)
	 */
	public Player addPlayer(String name) {

		// a local player instance
		Player player = null;

		// ITERATOR PATTERN: walk this team's players looking for a name match
		Iterator<Player> iter = players.iterator();
		while (iter.hasNext()) {
			Player existingPlayer = iter.next();
			if (existingPlayer.getName().equals(name)) {
				player = existingPlayer; // found it - reuse the existing instance
				break;
			}
		}

		// if not found, make a new player and add to this team's player list
		if (player == null) {
			player = new Player(GameService.getInstance().getNextPlayerId(), name);
			players.add(player);
		}

		return player;
	}

	@Override
	public String toString() {
		return "Team [id=" + getId() + ", name=" + getName() + "]";
	}
}
