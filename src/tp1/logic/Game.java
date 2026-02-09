package tp1.logic;

import java.util.Random;

import tp1.control.InitialConfiguration;
import tp1.exception.GameModelException;
import tp1.exception.InitializationException;
import tp1.exception.LaserInFlightException;
import tp1.exception.NotEnoughPointsException;
import tp1.logic.gameobjects.GameObject;
import tp1.logic.gameobjects.ShockWave;
import tp1.logic.gameobjects.UCMShip;
import tp1.view.Messages;

public class Game implements GameStatus, GameModel, GameWorld {

	public static final int DIM_X = 9;
	public static final int DIM_Y = 8;
	private static final InitialConfiguration conf = InitialConfiguration.NONE;

	private GameObjectContainer container;
	private UCMShip player;
	private AlienManager alienManager;
	private int currentCycle;
	private boolean finished;
	private Level level;
	private Random rand;
	private int score;
	private ShockWave sw;

	public Game(Level level, long seed) {
		this.rand = new Random(seed);
		this.alienManager = new AlienManager(this);
		this.level = level;
		try {
			initGame();
		} catch (InitializationException e) {

		}
		this.finished = false;

	}

	private final void initGame() throws InitializationException {
		try {
			this.container = alienManager.initialize(this.level, Game.conf, alienManager.getRemainingAliens());
			this.player = new UCMShip(this, new Position(DIM_X / 2, DIM_Y - 1));
			container.add(player);
			this.score = 0;
			this.currentCycle = 0;
			this.sw = new ShockWave();
		} catch (InitializationException e) {
			Throwable cause = e.getCause();
			throw new InitializationException(Messages.INITIAL_CONFIGURATION_ERROR, cause);
		}

	}

	private final void configInit(InitialConfiguration config) throws InitializationException {
		try {
			this.container = alienManager.initialize(this.level, config, alienManager.getRemainingAliens());
			this.player = new UCMShip(this, new Position(DIM_X / 2, DIM_Y - 1));
			container.add(player);
			this.score = 0;
			this.currentCycle = 0;
			this.sw = new ShockWave();
		} catch (InitializationException e) {
			Throwable cause = e.getCause();
			throw new InitializationException(Messages.INITIAL_CONFIGURATION_ERROR, cause);
		}
	}

	// CONTROL METHODS

	@Override
	public boolean isFinished() {
		if (aliensWin())
			finished = aliensWin();
		else if (playerWin())
			finished = playerWin();
		return finished;
	}

	@Override
	public void exit() {
		finished = true;
	}

	@Override
	public void list() {
		StringBuilder sb = new StringBuilder();
		sb.append(Messages.UCMSHIP_DESCRIPTION).append(": ").append(Messages.UCM_DESCRIPTION)
				.append(System.lineSeparator()).append(Messages.REGULAR_ALIEN_DESCRIPTION).append(": ")
				.append(Messages.ALIEN_DESCRIPTION).append(System.lineSeparator())
				.append(Messages.DESTROYER_ALIEN_DESCRIPTION).append(": ").append(Messages.ALIEN_DESCRIPTION)
				.append(System.lineSeparator()).append(Messages.UFO_DESCRIPTION).append(": ")
				.append(Messages.ALIEN_DESCRIPTION).append(System.lineSeparator());
		System.out.println(sb);
	}

	@Override
	public void update() {
		this.currentCycle++;
		alienManager.automaticMove(container);
		alienManager.computerAction(container);

	}

	@Override
	public void reset() throws InitializationException {
		try {
			initGame();
		} catch (InitializationException e) {
			Throwable cause = e.getCause();
			throw new InitializationException(Messages.INITIAL_CONFIGURATION_ERROR, cause);
		}
	}

	@Override
	public void resetConfiguration(InitialConfiguration config) throws InitializationException {
		try {
			configInit(config);
		} catch (InitializationException e) {
			Throwable cause = e.getCause();
			throw new InitializationException(Messages.INITIAL_CONFIGURATION_ERROR, cause);
		}
	}

	@Override
	public boolean checkLaser() {
		return player.shoot();
	}

	@Override
	public void shoot() throws GameModelException {
		if (!checkLaser())
			player.shootLaser();
		else {
			Throwable cause = new Throwable("Laser already on board");
			throw new LaserInFlightException(Messages.LASER_ERROR, cause);
		}
	}

	@Override
	public void superLaser() throws GameModelException {
		if (checkSuperLaser()) {
			if (player.shoot()) {
				player.shootSuperLaser();
				this.score -= 5;
			} else {
				Throwable cause = new Throwable("Laser already on board");
				throw new LaserInFlightException(Messages.SUPERLASER_ERROR, cause);
			}
		} else {
			Throwable cause = new Throwable("Not enough points: only " + score + " points, 5 points required");
			throw new NotEnoughPointsException(Messages.SUPERLASER_ERROR, cause);
		}
	}

	@Override
	public void resetShoot() {
		player.resetShoot();
	}

	@Override
	public void moveship(Move move) throws GameModelException {
		player.performMovement(move);
		update();
	}

	@Override
	public boolean checkSuperLaser() {
		return this.score >= 5;
	}

	@Override
	public void shockWave() throws GameModelException {
		container.shockWave();
		sw.resetShock();
	}

	// CALLBACK METHODS

	@Override
	public void addObject(GameObject object) {
		this.container.add(object);
	}

	@Override
	public void remove(GameObject object) {
		this.container.remove(object);
	}

	@Override
	public boolean generateRandomUfo() {
		return this.rand.nextDouble() < this.level.getUfoFrequency();
	}

	@Override
	public boolean moveFrequency() {
		return this.currentCycle % this.level.getNumCyclesToMove() == 0;
	}

	@Override
	public void addNewUfo() {
		alienManager.newUfo(container);
	}

	@Override
	public void enableShockWave() {
		sw.canShock();
	}

	@Override
	public boolean getShock() {
		return sw.getShock();
	}

	@Override
	public void resetShock() {
		sw.resetShock();
	}

	@Override
	public void addPoints(int points) {
		alienManager.loseAlien();
		this.score += points;
	}

	@Override
	public boolean shootFrequency() {
		return (getCycle() * getLevel().getShootFrequency()) % 1 == 0;
	}

	@Override
	public void quitUfo() {
		alienManager.loseAlien();
	}

	@Override
	public void explosion(Position pos) {
		container.explosion(pos);
	}

	// VIEW METHODS (GameStatus)

	@Override
	public String positionToString(int col, int row) {
		return container.toString(new Position(col, row));
	}

	@Override
	public String infoToString() {
		return null;
	}

	@Override
	public String stateToString() {
		StringBuilder buffer = new StringBuilder();
		buffer.append("Lifes").append(": ").append(player.getLife()).append(System.lineSeparator())
				.append(Messages.SCORE).append(" ").append(this.score).append(System.lineSeparator())
				.append("ShockWave").append(" ").append(writeShock()).append(System.lineSeparator());
		return buffer.toString();
	}

	@Override
	public boolean showShock() {
		if (getShock())
			return true;
		return false;
	}

	public String writeShock() {
		if (showShock())
			return "YES";
		else
			return "NO";
	}

	@Override
	public boolean playerWin() {
		if (alienManager.getRemainingAliens() == 0)
			return true;
		return false;
	}

	@Override
	public boolean aliensWin() {
		if (player.getLife() == 0 || alienManager.aliensWin(container))
			return true;
		return false;
	}

	@Override
	public int getCycle() {
		return currentCycle;
	}

	@Override
	public int getScore() {
		return this.score;
	}

	@Override
	public int getRemainingAliens() {
		return alienManager.getRemainingAliens();
	}

	@Override
	public Random getRandom() {
		return this.rand;
	}

	@Override
	public Level getLevel() {
		return this.level;
	}

}