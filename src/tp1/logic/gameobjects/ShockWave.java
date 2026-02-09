package tp1.logic.gameobjects;

public class ShockWave extends UCMWeapon{
		
	private boolean activo;
	private int damage; 
	
	public ShockWave() {
		this.activo = false;
		this.damage = 1;
	}

	@Override
	public int getDamage() {
		return this.damage;
	}
	
	public void resetShock() {
		this.activo = false; 
	}
	
	public void canShock() {
		this.activo = true; 
	}
	
	public boolean getShock() {
		return this.activo; 
	}
	
	
}