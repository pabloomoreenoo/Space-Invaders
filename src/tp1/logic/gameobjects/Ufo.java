	package tp1.logic.gameobjects;

import tp1.logic.GameWorld;
import tp1.logic.Move;
import tp1.logic.Position;
import tp1.view.Messages;

public class Ufo extends EnemyShip {

	private static final int VIDAS = 1;

	private Move dir;
	private boolean activo;

	public Ufo(GameWorld game, Position pos) {
		super(game, pos, VIDAS);

		this.dir = Move.LEFT;
		this.activo = false;
	}
	
	@Override
	public String getSymbol() {
		return Messages.UFO_SYMBOL;
	}

	@Override
	public int getLife() {
		return this.life;
	}

	@Override
	public void onDelete() {
		game.remove(this);
		game.quitUfo();
		game.addNewUfo();
	}
	
	@Override
	public void automaticMove() {
		if (pos.equals(new Position(0, pos.getRow())))
			onDelete();
		else
			if(activo) pos.updatePosition(dir);
	}

	@Override 
	public void descent() {
		automaticMove();
	}
	
	@Override
	public void computerAction() {
		 if((game.generateRandomUfo()) && !activo) {
			 activo = true;
		 }
	}

	@Override
	public boolean receiveAttack(UCMWeapon weapon) {
		this.life -= weapon.getDamage();
		if(life <= 0) {
			game.enableShockWave();
			onDelete();
		}
		return true;
	}
	
	@Override
	public String toString(Position pos) {
		StringBuilder sb = new StringBuilder();
		if (isOnPosition(pos) && activo) {
			sb.append(getSymbol()).append("[").append(getLife()).append("]");

		} else
			sb.append(" ");

		return sb.toString();
	}
	
}
