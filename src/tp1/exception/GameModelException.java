package tp1.exception;

public abstract class GameModelException extends CommandExecuteException{

	private static final long serialVersionUID = 1L;

	public GameModelException(String mensaje, Throwable cause) {
		super(mensaje, cause);
	}
	
}
