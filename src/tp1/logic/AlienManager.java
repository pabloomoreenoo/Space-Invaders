package tp1.logic;

import tp1.control.InitialConfiguration;
import tp1.exception.InitializationException;
import tp1.exception.OffWorldException;
//import tp1.control.InitialConfiguration;
import tp1.logic.gameobjects.DestroyerAlien;
import tp1.logic.gameobjects.RegularAlien;
import tp1.logic.gameobjects.ShipFactory;
import tp1.logic.gameobjects.Ufo;
import tp1.view.Messages;

public class AlienManager {

	private Game game;
	private int remainingAliens;

	public AlienManager(Game game) {
		this.game = game;

	}

	public GameObjectContainer initialize(Level level, InitialConfiguration conf, int originalNumberOfAliens)
			throws InitializationException {
		try {
			this.remainingAliens = 0;
			GameObjectContainer container = new GameObjectContainer();
			if (conf.equals(InitialConfiguration.NONE)) {
				initializeRegularAliens(container, level);
				initializeDestroyerAliens(container, level);
				initializeOvni(container);
			} else {
				for (String descriptions : conf.getShipDescription()) {
					String[] alien = descriptions.split(" ");

					try {
						if (checkNumeric(alien[1], alien[2])) {
							container.add(ShipFactory.spawnAlienShip(String.valueOf(alien[0]), game,
									new Position(Integer.parseInt(alien[1]), Integer.parseInt(alien[2])), this));
							remainingAliens++;
						}
						else {StringBuilder sb =  new StringBuilder();
						sb.append(alien[1]).append(" ").append(alien[2]);
						Throwable cause = new Throwable(sb.toString());
							throw new InitializationException(Messages.INITIAL_CONFIGURATION_ERROR, cause);
							}
					} catch (OffWorldException e) {
						Throwable cause = e.getCause();
						throw new InitializationException(Messages.INITIAL_CONFIGURATION_ERROR, cause);
					}

				}
				initializeOvni(container);
			}
			return container;
		} catch (NullPointerException | IndexOutOfBoundsException | InitializationException e) {
			remainingAliens = originalNumberOfAliens;
			Throwable cause = e.getCause();
			throw new InitializationException(Messages.INITIAL_CONFIGURATION_ERROR, cause);
		}

	}

	private void initializeOvni(GameObjectContainer container) {
		container.add(new Ufo(game, new Position(Game.DIM_X - 1, 0)));
	}

	private void initializeRegularAliens(GameObjectContainer container, Level level) {
		if (level.equals(Level.valueOf("EASY"))) {
			for (int i = 0; i < level.getRegularAliens(); i++) {
				container.add(new RegularAlien(game, new Position((Game.DIM_Y / 2) - 2 + i, 2), this));
				remainingAliens += 1;
			}
		} else if (level.equals(Level.valueOf("HARD"))) {
			for (int i = 0; i < level.getRegularAliens(); i++) {
				if (i < 4) {
					container.add(new RegularAlien(game, new Position((Game.DIM_Y / 2) - 2 + i, 1), this));
					remainingAliens += 1;
				} else {
					container.add(new RegularAlien(game, new Position((Game.DIM_Y / 2) - 2 + i - 4, 2), this));
					remainingAliens += 1;
				}
			}

		} else if (level.equals(Level.valueOf("INSANE"))) {
			for (int i = 0; i < level.getRegularAliens(); i++) {
				if (i < 4) {
					container.add(new RegularAlien(game, new Position((Game.DIM_Y / 2) - 2 + i, 1), this));
					remainingAliens += 1;
				} else {
					container.add(new RegularAlien(game, new Position((Game.DIM_Y / 2) - 2 + i - 4, 2), this));
					remainingAliens += 1;
				}
			}
		}
	}

	private void initializeDestroyerAliens(GameObjectContainer container, Level level) {
		if (level.equals(Level.valueOf("EASY"))) {
			for (int i = 0; i < level.getDestroyerAliens(); i++) {
				container.add(new DestroyerAlien(game, new Position((Game.DIM_Y / 2) - 1 + i, 3), this));
				remainingAliens += 1;
			}
		} else if (level.equals(Level.valueOf("HARD"))) {
			for (int i = 0; i < level.getDestroyerAliens(); i++) {
				container.add(new DestroyerAlien(game, new Position((Game.DIM_Y / 2) - 1 + i, 3), this));
				remainingAliens += 1;
			}
		} else if (level.equals(Level.valueOf("INSANE"))) {
			for (int i = 0; i < level.getDestroyerAliens(); i++) {
				container.add(new DestroyerAlien(game, new Position((Game.DIM_Y / 2) - 2 + i, 3), this));
				remainingAliens += 1;
			}
		}
	}

	public void automaticMove(GameObjectContainer container) {
		if (container.onBorder()) {
			container.descent();
		} else {
			container.automaticMoves();
		}
	}

	public void computerAction(GameObjectContainer container) {
		container.computerActions();
	}

	public int getRemainingAliens() {
		return remainingAliens;
	}

	public boolean aliensWin(GameObjectContainer container) {
		return container.aliensWin();
	}

	public void newUfo(GameObjectContainer container) {
		container.add(new Ufo(game, new Position(Game.DIM_X - 1, 0)));
		remainingAliens++;
	}

	public void loseAlien() {
		remainingAliens--;
	}

	private boolean checkNumeric(String x, String y) {
		if (isNumeric(x) && isNumeric(y)) {
			return true;
		}
		return false;
	}

	private boolean isNumeric(String s) {
		try {
			Double.parseDouble(s);
			return true;
		} catch (NumberFormatException e) {
			return false;
		}
	}

}