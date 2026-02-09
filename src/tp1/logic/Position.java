package tp1.logic;

/**
 * 
 * Immutable class to encapsulate and manipulate positions in the game board
 * 
 */
public class Position {

	private int col;
	private int row;

	public Position(int col, int row) {
		this.col = col;
		this.row = row;
	}

	public int getCol() {
		return col;
	}

	public int getRow() {
		return row;
	}

	public boolean equals(Position pos) {
		return (this.col == pos.col && this.row == pos.row);
	}

	public void updatePosition(Move dir) {
		this.col = this.col + dir.getX();
		this.row = this.row + dir.getY();
	}

	public boolean isInBorder(Move dir) {
		return (this.col == Game.DIM_X - 1 && (dir == Move.RIGHT || dir == Move.RRIGHT))
				|| (this.col == 0 && (dir == Move.LEFT || dir == Move.LLEFT)) 
				|| (this.row == 0 && (dir == Move.UP));
	}

	public boolean leftBorder(Position pos) {
		return pos.col < 0;
	}
	
	public boolean lastRow() {
		return row == Game.DIM_Y - 1 ;
	}
	
	public boolean UCMLastRow() {
		return row == 0;
	}
	public boolean rightBorder(Position pos) {
		return pos.col == Game.DIM_Y;
	}
	
	public static boolean insideMap(Position pos) {
		return pos.col < Game.DIM_Y && pos.col >= 0 && pos.row < Game.DIM_X && pos.row >= 0;
	}
	
	public static String posToString(Position pos) {
		StringBuilder sb = new StringBuilder();
		sb.append(pos.getCol()).append(" ").append(pos.getRow());
		return sb.toString();
	}
	
}
