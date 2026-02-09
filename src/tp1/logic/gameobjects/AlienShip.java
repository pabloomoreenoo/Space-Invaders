package tp1.logic.gameobjects;

import tp1.logic.AlienManager;
import tp1.logic.GameWorld;
import tp1.logic.Move;
import tp1.logic.Position;

public abstract class AlienShip extends EnemyShip{
	
	private Move dir;
	
	
	public AlienShip(GameWorld game, Position pos, int life) {
		super(game, pos, life);
		this.dir = Move.LEFT;
	}
	
	public AlienShip() {
		
	}
	
	protected abstract AlienShip copy(GameWorld game, Position pos, AlienManager am);
	
	@Override 
	public void automaticMove() {
		if(game.moveFrequency())pos.updatePosition(dir);
	}
	
	@Override
	public boolean onBorder() {
		return this.pos.isInBorder(dir);
	}
	
	@Override
	public void descent() {
		pos.updatePosition(Move.DOWN);
		this.dir = dir.changeDirection(dir);
	}
	
	@Override
	public boolean lastRow() {
		return this.pos.lastRow();
	}
	
	public boolean search(String input) {
		return input.equals(getSymbol());
	}
	
}
