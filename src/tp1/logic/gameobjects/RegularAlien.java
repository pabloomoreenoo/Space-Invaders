package tp1.logic.gameobjects;

import tp1.logic.AlienManager;
import tp1.logic.GameWorld;
import tp1.logic.Position;
import tp1.view.Messages;

public class RegularAlien extends AlienShip {

	private static int VIDAS = 3;
	
	private int points;
	
	public RegularAlien(GameWorld game, Position pos, AlienManager alienManager) {
		// TODO fill with your code
		super(game, pos, VIDAS);
		this.points = 5;
		
	}

	public RegularAlien() {
		
	}
	
	@Override
	public void onDelete() {
		game.remove(this);
		game.addPoints(points);
	}
	
	@Override
	public String getSymbol() {
		// TODO fill with your code
		return Messages.REGULAR_ALIEN_SYMBOL;
	}

	@Override
	protected AlienShip copy(GameWorld game, Position pos, AlienManager am) {
		// TODO Auto-generated method stub
		return new RegularAlien(game, pos, am);
	}

	
	
}