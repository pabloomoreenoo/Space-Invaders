package tp1.logic;

import tp1.control.InitialConfiguration;
import tp1.exception.GameModelException;
import tp1.exception.InitializationException;



public interface GameModel {
	
	public boolean isFinished();
	
	//PLAYER ACTIONS
	public void moveship(Move move) throws GameModelException;
	public void shoot() throws GameModelException;
	public void reset() throws InitializationException;
	public void superLaser() throws GameModelException;
	public void resetConfiguration(InitialConfiguration config) throws InitializationException;
	public void exit();
	public void list();
	public void update();
	public boolean checkLaser();
	public boolean checkSuperLaser();
	public void shockWave() throws GameModelException;
	public boolean showShock();
}
