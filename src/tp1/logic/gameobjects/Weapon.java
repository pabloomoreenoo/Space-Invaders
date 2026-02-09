package tp1.logic.gameobjects;

import tp1.logic.GameWorld;
import tp1.logic.Position;

public class Weapon extends GameObject{

	private final static int VIDAS = 1;
	
	public Weapon(GameWorld game, Position pos) {
		super(game, pos, VIDAS);
	}

	public Weapon() {
		
	}
	
	@Override
	protected String getSymbol() {
		// TODO Auto-generated method stub
		return " ";
	}

	@Override
	public String toString(Position pos) {
		if(isOnPosition(pos))return getSymbol();
		else return " ";
	}
	
	@Override
	protected int getDamage() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	protected int getArmour() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void onDelete() {
		// TODO Auto-generated method stub
		game.remove(this);
	}

	@Override
	public void automaticMove() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void descent() {
		automaticMove();
	}
	
	@Override
	public boolean onBorder() {
		// TODO Auto-generated method stub
		return lastRow();
	}

	@Override
	public boolean lastRow() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void computerAction() {
		// TODO Auto-generated method stub
		
	}

	
	

	
}
