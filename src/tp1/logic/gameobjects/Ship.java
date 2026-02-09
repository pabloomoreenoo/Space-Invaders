package tp1.logic.gameobjects;

import tp1.logic.GameWorld;
import tp1.logic.Position;

public class Ship extends GameObject {
	
	public Ship(GameWorld game, Position pos, int life) {
		super(game, pos, life);
	}

	public Ship() {
		
	}
	
	@Override
	protected String getSymbol() {
		// TODO Auto-generated method stub
		return " ";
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
	public boolean isOnPosition(Position pos) {
		// TODO Auto-generated method stub
		return this.pos.equals(pos);
	}
	
	@Override
	public int getLife() {
		return this.life;
	}

	@Override
	public boolean onBorder() {
		// TODO Auto-generated method stub
		return false;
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
