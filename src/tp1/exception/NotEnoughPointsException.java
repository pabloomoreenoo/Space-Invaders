package tp1.exception;

public class NotEnoughPointsException extends GameModelException{

	
	private static final long serialVersionUID = 1L;

	public NotEnoughPointsException(String mensaje, Throwable cause) {
		super(mensaje, cause);
	}

}
