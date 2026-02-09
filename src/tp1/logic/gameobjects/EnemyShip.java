package tp1.logic.gameobjects;

import tp1.logic.GameWorld;
import tp1.logic.Position;

public class EnemyShip extends Ship {
	
	private int points;
	
	public EnemyShip(GameWorld game, Position pos, int life) {
		super(game, pos, life);
	}

	public EnemyShip() {
		
	}

	@Override
	public void onDelete() {
		game.remove(this);
		game.addPoints(getPoints());
	}
	
	@Override
	public void shockwave() {
		this.life--;
		
	}
	
	public int getPoints() {
		return this.points;
	}
	
}
