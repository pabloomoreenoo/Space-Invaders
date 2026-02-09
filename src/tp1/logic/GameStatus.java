package tp1.logic;

import java.util.Random;

public interface GameStatus {

	public String positionToString(int x, int y);
	public String infoToString();
	public String stateToString();

	public boolean playerWin();
	public boolean aliensWin();

	public int getCycle();
	public int getRemainingAliens();
	public int getScore();
	public Random getRandom();
	public Level getLevel();

}