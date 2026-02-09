package tp1.logic.gameobjects;

import tp1.logic.GameWorld;
import tp1.logic.Move;
import tp1.logic.Position;

public class UCMWeapon extends Weapon {

	private Move dir;

	public UCMWeapon(GameWorld game, Position pos) {
		super(game, pos);
		this.dir = Move.UP;
	}

	public UCMWeapon() {
		
	}
	
	@Override
	public void automaticMove() {
		if (pos.UCMLastRow()) {
			onDelete();
		} else
			pos.updatePosition(dir);
	}

	@Override
	public boolean performAttack(GameItem other) {
		if (this.isAlive() && other.isOnPosition(pos)) {
			return this.weaponAttack(other);

		}
		return false;

	}

	@Override
	public boolean weaponAttack(GameItem other) {
		boolean si = false;
		if (other.receiveAttack(this)) {
			onDelete();
			si = true;
		}
		return si;
	}
	
	@Override
	public boolean receiveAttack(UCMWeapon weapon) {
		return false;
	}
}
