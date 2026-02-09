package tp1.logic.gameobjects;

import tp1.exception.NotAllowedMoveException;
import tp1.exception.OffWorldException;
import tp1.logic.GameWorld;
import tp1.logic.Move;
import tp1.logic.Position;
import tp1.view.Messages;

public class UCMShip extends Ship {

	private static int VIDAS = 3;

	private boolean canShoot;


	public UCMShip(GameWorld game, Position position) {
		super(game, position, VIDAS);
		this.canShoot = false;
	}


	@Override
	public String getSymbol() {
		if (isAlive())
			return Messages.UCMSHIP_SYMBOL;
		else
			return Messages.UCMSHIP_DEAD_SYMBOL;
	}

	@Override
	public String toString(Position pos) {
		if (isOnPosition(pos))
			return getSymbol();
		return " ";
	}

	@Override
	public boolean receiveAttack(UCMWeapon weapon) {
		return false;
	}

	public void performMovement(Move dir) throws OffWorldException, NotAllowedMoveException {
		if (dir.equals(Move.UP) || dir.equals(Move.DOWN)) {
			Throwable cause = new Throwable( "Movement " + Move.enumToString(dir) + "is not avilable for UCM_ship, only can use lleft, left, rright, right");
			throw new NotAllowedMoveException(Messages.DIRECTION_ERROR, cause);
		} else {
			if (this.pos.isInBorder(dir)) {
				Throwable cause = new Throwable("Can´t go " + Move.enumToString(dir) + " in position " + Position.posToString(pos));
				throw new OffWorldException(Messages.MOVEMENT_ERROR,  cause);
			} else
				this.pos.updatePosition(dir);
		}
	}

	public void shootLaser() {
		canShoot = true;
		game.addObject(new Laser(game, new Position(pos.getCol(), pos.getRow() - 1)));
	}

	public void shootSuperLaser() {
		canShoot = true;
		game.addObject(new Super(game, new Position(pos.getCol(), pos.getRow() - 1)));
	}

	public boolean shoot() {
		return canShoot;
	}

	public void resetShoot() {
		canShoot = false;
	}

}