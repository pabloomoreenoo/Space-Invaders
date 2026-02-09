package tp1.logic;

/**
 * Represents the allowed movements in the game
 *
 */
public enum Move {
	LEFT(-1, 0), LLEFT(-2, 0), RIGHT(1, 0), RRIGHT(2, 0), DOWN(0, 1), UP(0, -1), NONE(0, 0);

	private int x;
	private int y;

	private Move(int x, int y) {
		this.x = x;
		this.y = y;
	}

	public int getX() {
		return this.x;
	}

	public int getY() {
		return this.y;
	}

	public static Move StringToEnum(String s) {
		if (s.equals("L") || s.equals("l"))
			return LEFT;
		else if (s.equals("R") || s.equals("r"))
			return RIGHT;
		else if (s.equals("Rr") || s.equals("rr"))
			return RRIGHT;
		else if (s.equals("Ll") || s.equals("ll"))
			return LLEFT;
		else if (s.equals("U") || s.equals("u"))
			return UP;
		else if (s.equals("D") || s.equals("d"))
			return DOWN;
		else if (s.equals("N") || s.equals("n") || s.equals(" "))
			return NONE;
		else
			return null;
	}

	public static String enumToString(Move m) {
		if (m.equals(DOWN))
			return "Down";
		else if (m.equals(LEFT))
			return "Left";
		else if (m.equals(LLEFT))
			return "LLeft";
		else if (m.equals(RIGHT))
			return "Right";
		else if (m.equals(RRIGHT))
			return "RRight";
		else if (m.equals(UP))
			return "Up";
		else
			return "None";
	}

	public Move changeDirection(Move dir) {
		if (dir.equals(LEFT))
			dir = RIGHT;
		else if (dir.equals(RIGHT))
			dir = LEFT;
		return dir;
	}

	public static boolean shipsDirections(Move dir) {
		if (dir.equals(LEFT) || dir.equals(LLEFT) || dir.equals(RIGHT) || dir.equals(RRIGHT))
			return true;
		return false;
	}
	
}
