package tp1.logic;

import java.util.ArrayList;
import java.util.List;
import tp1.logic.gameobjects.GameObject;

public class GameObjectContainer {

	private List<GameObject> objects;

	public GameObjectContainer() {
		objects = new ArrayList<>();
	}

	public void add(GameObject object) {
		objects.add(object);
	}

	public void remove(GameObject object) {
		objects.remove(object);
	}

	public void automaticMoves() {
		for (int i = 0; i < objects.size(); i++) {
			GameObject object1 = objects.get(i);
			object1.automaticMove();
			for(int j = 0; j < objects.size(); j++) {
				GameObject object2 = objects.get(j);
				if(object1 != object2) {
					object1.performAttack(object2);
				}
			}
		}
	}

	public void computerActions() {
		for (int i = 0; i < objects.size(); i++) {
			GameObject object = objects.get(i);
			object.computerAction();
			
		}
	}

	public void descent() {
		for (int i = 0; i < objects.size(); i++) {
			GameObject object1 = objects.get(i);
			object1.descent();
			for(int j = 0; j < objects.size(); j++) {
				GameObject object2 = objects.get(j);
				if(object1 != object2) {
					object1.performAttack(object2);
				}
			}
		}
	}

	public boolean onBorder() {
		boolean border = false;
		for (int i = 0; i < objects.size() && !border; i++) {
			GameObject object = objects.get(i);
			if (object.onBorder())
				border = true;
		}
		return border;
	}

	public String toString(Position pos) {
		for (int i = 0; i < objects.size(); i++) {
			if (objects.get(i).isOnPosition(pos)) {
				GameObject object = objects.get(i);
				return object.toString(pos);
			}
		}
		return " ";
	}

	public void shockWave() {
		for(int i = 0; i < objects.size(); i++) {
			GameObject object = objects.get(i);
			object.shockwave();
			
		}
		for(int i = 0; i < objects.size(); i++) {
			GameObject object2 = objects.get(i);
			if(!object2.isAlive())object2.onDelete();
		}
	}
	
	public boolean aliensWin() {
		boolean lastRow = false;
		for (int i = 0; i < objects.size() && !lastRow; i++) {
			GameObject object = objects.get(i);
			if(object.lastRow())lastRow = true;
		}
		return lastRow;
	}
	
	public void explosion(Position pos) {
		for(int i = 0; i < objects.size(); i++) {
			GameObject object = objects.get(i);
			for(int j = 0; j < 3; j++) {
				for(int l = 0; l < 3; l++) {
					if(object.isOnPosition(new Position(pos.getCol() - 1 + j, pos.getRow() - 1 + l))) {
						object.explosion();
					}
				}
			}
		} 
	}
	
}