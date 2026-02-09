package tp1.logic.gameobjects;

import tp1.logic.AlienManager;
import tp1.logic.GameWorld;
import tp1.logic.Position;
import tp1.view.Messages;

public class ExplosiveShip extends AlienShip{

	public static final int VIDAS = 3;

	public int points;
	
	public ExplosiveShip(GameWorld game, Position pos, AlienManager alienManager){
		super(game, pos, VIDAS);
		this.points = 10;
	}
	
	public ExplosiveShip() {
		
	}
	
	@Override
	public void onDelete() {
		game.remove(this);
		game.explosion(this.pos);
		game.addPoints(points);
		
	}
	
	@Override
	public String getSymbol() {
		return Messages.EXPLOSIVE_ALIEN_SYMBOL;
	}

	@Override
	protected AlienShip copy(GameWorld game, Position pos, AlienManager am) {
		// TODO Auto-generated method stub
		return new ExplosiveShip(game, pos, am);
	}
	
	
	
}
