package tp1.logic.gameobjects;

import java.util.Arrays;
import java.util.List;

import tp1.exception.OffWorldException;
import tp1.logic.AlienManager;
import tp1.logic.GameWorld;
import tp1.logic.Position;
import tp1.view.Messages;

public abstract class ShipFactory {

	private static final List<AlienShip> AVAILABLE_ALIEN_SHIPS = Arrays.asList(new RegularAlien(), new DestroyerAlien(),
			new ExplosiveShip());

	public static AlienShip spawnAlienShip(String input, GameWorld game, Position pos, AlienManager am)
			throws OffWorldException {
		for (AlienShip s : AVAILABLE_ALIEN_SHIPS) {
			if (s.search(input)) {
				if (Position.insideMap(pos))
					return s.copy(game, pos, am);
				else {
					Throwable cause = new Throwable(
							"position (" + pos.getCol() + " " + pos.getRow() + ") out of the map");
					throw new OffWorldException(Messages.OUT_OF_WORLD, cause);
				}
			}
		}
		return null;
	}

	public static boolean checkAlien(String name) {
		for (AlienShip s : AVAILABLE_ALIEN_SHIPS) {
			if (s.search(name))
				return true;
		}
		return false;
	}

}
