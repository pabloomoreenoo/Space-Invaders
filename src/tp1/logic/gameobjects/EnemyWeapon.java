package tp1.logic.gameobjects;

import tp1.logic.GameWorld;
import tp1.logic.Move;
import tp1.logic.Position;

public class EnemyWeapon extends Weapon {
	private Move dir;

	public EnemyWeapon(GameWorld game, Position pos) {
		super(game, pos);
		this.dir = Move.DOWN;
	}

	@Override
	public void automaticMove() {
		if (pos.lastRow()) {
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
}
