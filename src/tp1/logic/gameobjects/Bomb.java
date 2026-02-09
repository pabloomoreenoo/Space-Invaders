package tp1.logic.gameobjects;

import tp1.logic.GameWorld;
import tp1.logic.Position;
import tp1.view.Messages;

public class Bomb extends EnemyWeapon{
	
	private int damage;
	
	public Bomb (GameWorld game, Position pos) {
		super(game, pos);
		this.damage = 1; 
	}
	
	@Override
	public String getSymbol() {
		return Messages.BOMB_SYMBOL; 
	}
	
	
	@Override
	public int getDamage() {
		return this.damage;
	}


	
}