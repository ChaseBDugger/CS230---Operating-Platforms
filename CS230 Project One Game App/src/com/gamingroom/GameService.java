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
 * A singleton service for the game engine
 * 
 * @author coce@snhu.edu
 */
public class GameService {

	/**
	 * A list of the active games
	 */
	private static List<Game> games = new ArrayList<Game>();

	/*
	 * Holds the next game identifier
	 */
	private static long nextGameId = 1;

	/*
	 * The UML diagram for this project has GameService also owning the next
	 * identifier for players and teams, not just games. I added these two
	 * counters here (instead of inside Team/Player) so that every id handed
	 * out anywhere in the application - game, team, or player - comes from
	 * one single, centralized source. That keeps ids unique application-wide
	 * and matches the client's requirement that every game, team, and player
	 * have a unique identifier.
	 */
	private static long nextPlayerId = 1;
	private static long nextTeamId = 1;

	/*
	 * SINGLETON PATTERN
	 * -----------------
	 * The singleton pattern restricts a class to a single instance and
	 * provides one global point of access to it. Here that means only
	 * one GameService can ever exist in memory, and every part of the
	 * application shares that same instance (and therefore the same
	 * list of games).
	 *
	 * This is implemented with:
	 *   1) a private static reference to the one instance (below),
	 *   2) a private constructor so no other class can call "new GameService()",
	 *   3) a public static getInstance() method that creates the instance
	 *      the first time it's needed (lazy initialization) and returns
	 *      that same instance on every later call.
	 */

	// the one-and-only instance of this class (starts out unassigned)
	private static GameService instance = null;

	/**
	 * Private constructor - prevents other classes from instantiating
	 * GameService directly with the "new" keyword.
	 */
	private GameService() {
	}

	/**
	 * Returns the single shared instance of GameService, creating it
	 * on the first call and returning that same instance thereafter.
	 * 
	 * @return the singleton instance of GameService
	 */
	public static GameService getInstance() {
		if (instance == null) {
			instance = new GameService();
		}
		return instance;
	}


	/**
	 * Construct a new game instance
	 * 
	 * @param name the unique name of the game
	 * @return the game instance (new or existing)
	 */
	public Game addGame(String name) {

		// a local game instance
		Game game = null;

		/*
		 * ITERATOR PATTERN
		 * ----------------
		 * The iterator pattern provides a standard way to move through
		 * the elements of a collection (here, the games List) one at a
		 * time without exposing how that collection is stored internally.
		 * We ask the List for an Iterator, then use hasNext()/next() to
		 * walk through every existing Game looking for a name match.
		 */
		Iterator<Game> iter = games.iterator();
		while (iter.hasNext()) {
			Game existingGame = iter.next();
			if (existingGame.getName().equals(name)) {
				game = existingGame; // found it - reuse the existing instance
				break;
			}
		}

		// if not found, make a new game instance and add to list of games
		if (game == null) {
			game = new Game(nextGameId++, name);
			games.add(game);
		}

		// return the new/existing game instance to the caller
		return game;
	}

	/**
	 * Returns the game instance at the specified index.
	 * <p>
	 * Scope is package/local for testing purposes.
	 * </p>
	 * @param index index position in the list to return
	 * @return requested game instance
	 */
	Game getGame(int index) {
		return games.get(index);
	}
	
	/**
	 * Returns the game instance with the specified id.
	 * 
	 * @param id unique identifier of game to search for
	 * @return requested game instance
	 */
	public Game getGame(long id) {

		// a local game instance
		Game game = null;

		// ITERATOR PATTERN: walk the list looking for a matching id
		Iterator<Game> iter = games.iterator();
		while (iter.hasNext()) {
			Game existingGame = iter.next();
			if (existingGame.getId() == id) {
				game = existingGame;
				break;
			}
		}

		return game;
	}

	/**
	 * Returns the game instance with the specified name.
	 * 
	 * @param name unique name of game to search for
	 * @return requested game instance
	 */
	public Game getGame(String name) {

		// a local game instance
		Game game = null;

		// ITERATOR PATTERN: walk the list looking for a matching name
		Iterator<Game> iter = games.iterator();
		while (iter.hasNext()) {
			Game existingGame = iter.next();
			if (existingGame.getName().equals(name)) {
				game = existingGame;
				break;
			}
		}

		return game;
	}

	/**
	 * Returns the number of games currently active
	 * 
	 * @return the number of games currently active
	 */
	public int getGameCount() {
		return games.size();
	}

	/**
	 * Returns the next available player identifier and increments the
	 * counter, so every Player created anywhere in the application gets a
	 * unique id.
	 * 
	 * @return the next available player id
	 */
	public long getNextPlayerId() {
		return nextPlayerId++;
	}

	/**
	 * Returns the next available team identifier and increments the
	 * counter, so every Team created anywhere in the application gets a
	 * unique id.
	 * 
	 * @return the next available team id
	 */
	public long getNextTeamId() {
		return nextTeamId++;
	}
}
