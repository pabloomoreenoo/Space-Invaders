package tp1.logic.gameobjects;

import tp1.logic.AlienManager;
import tp1.logic.GameWorld;
import tp1.logic.Position;
import tp1.view.Messages;

public class DestroyerAlien extends AlienShip{

	private final static int VIDAS = 1;
	private int points;
	
	public DestroyerAlien(GameWorld game, Position pos, AlienManager manager) {
		super(game, pos, VIDAS);
		this.points = 10;
	}
	
	public DestroyerAlien() {
		
	}
	
	@Override
	public String getSymbol() {
		return Messages.DESTROYER_ALIEN_SYMBOL;
	}

	@Override
	public void onDelete() {
		game.remove(this);
		game.addPoints(points);
	}
	
	@Override
	public void computerAction() {
		if(game.shootFrequency()) {
			game.addObject(new Bomb(game, new Position(pos.getCol(), pos.getRow() + 1)));
		} 
	}

	@Override
	public AlienShip copy(GameWorld game, Position pos, AlienManager am) {
		// TODO Auto-generated method stub
		return new DestroyerAlien(game, pos, am);
	}
	
}
