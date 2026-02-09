package tp1.exception;

public class LaserInFlightException extends GameModelException{

	private static final long serialVersionUID = 1L;

	public LaserInFlightException(String mensaje, Throwable cause) {
		super(mensaje, cause);
	}

}
