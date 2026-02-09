package tp1.logic.gameobjects;

import tp1.logic.GameWorld;
import tp1.logic.Position;

public abstract class GameObject implements GameItem {

	protected Position pos;
	protected int life;
	protected GameWorld game;

	public GameObject(GameWorld game, Position pos, int life) {	
		this.pos = pos;
		this.game = game;
		this.life = life;
	}

	public GameObject() {
		
	}
	
	@Override
	public boolean isAlive() {
		return this.life > 0;
	}

	public String toString(Position pos) {
		StringBuilder sb = new StringBuilder();
		if(isOnPosition(pos)) {
			sb.append(getSymbol()).append("[").append(getLife()).append("]");
		}
		else sb.append(" ");
		return sb.toString();
	}
	
	protected int getLife() {
		return this.life;
	}

	public boolean isOnPosition(Position pos) {
		return this.pos.equals(pos);
	}
	
	//TODO fill with your code


	protected abstract String getSymbol();
	protected abstract int getDamage();
	protected abstract int getArmour();

	public abstract boolean lastRow();
	public abstract boolean onBorder();
	public abstract void onDelete();
	public abstract void automaticMove();
	public abstract void computerAction();

	//TODO fill with your code

	@Override
	public boolean performAttack(GameItem other) {return false;}
	
	@Override
	public boolean weaponAttack(GameItem other) {
		return false;
	}

	@Override
	public boolean receiveAttack(EnemyWeapon weapon) {
		if(weapon.isOnPosition(this.pos)) {
			this.life -= weapon.getDamage();
			if(!isAlive()) {
				onDelete();
			}
		}
		return true;
	}

	@Override
	public boolean receiveAttack(UCMWeapon weapon) {
		this.life -= weapon.getDamage();
		if(!isAlive()) {
			onDelete();
		}
		return true;
	}

	public void shockwave() {
		
	}
	
	public void descent() {
		// TODO Auto-generated method stub
		
	}

	public void explosion() {
		life--;
		if(!isAlive()) {
			onDelete();
		}
	}

}