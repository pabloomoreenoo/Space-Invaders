package tp1.logic.gameobjects;

import tp1.logic.GameWorld;
import tp1.logic.Position;
import tp1.view.Messages;

public class Super extends UCMWeapon{

	private int damage;
	
	public Super(GameWorld game, Position pos) {
		super(game, pos);
		this.damage = 2;
	}

	@Override
	public String getSymbol() {
		return Messages.SUPERLASER_SYMBOL;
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