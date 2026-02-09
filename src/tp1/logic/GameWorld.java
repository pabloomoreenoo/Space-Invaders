package tp1.logic;

import tp1.logic.gameobjects.GameObject;

public interface GameWorld {

	public void addObject(GameObject object);
	public void remove(GameObject object);
	public void resetShoot();
	public boolean generateRandomUfo();
	public boolean moveFrequency();
	public void addNewUfo();
	public void enableShockWave();
	public boolean getShock();
	public void resetShock();
	public boolean shootFrequency();
	public void addPoints(int points);
	public void quitUfo();
	public void explosion(Position pos);
}
