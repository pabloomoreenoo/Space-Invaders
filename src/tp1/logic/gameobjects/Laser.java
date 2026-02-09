package tp1.logic.gameobjects;

import tp1.logic.GameWorld;
import tp1.logic.Position;
import tp1.view.Messages;

public class Laser extends UCMWeapon{
	
	private int damage;

	public Laser(GameWorld game, Position pos) {
		super(game, pos);
		this.damage = 1;
	}
	
	@Override
	public String getSymbol() {
		return Messages.LASER_SYMBOL;
	}
	
	@Override
	public int getDamage() {
		return this.damage;
	}
	
	@Override
	public void onDelete() {
		game.remove(this);
		game.resetShoot();
	}
	
}