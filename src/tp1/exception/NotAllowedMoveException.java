package tp1.exception;

public class NotAllowedMoveException extends GameModelException{


	private static final long serialVersionUID = 1L;

	public NotAllowedMoveException(String mensaje, Throwable cause) {
		super(mensaje, cause);
	}

}
