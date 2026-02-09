package tp1.exception;

public class NoShockWaveException extends GameModelException{

	private static final long serialVersionUID = 1L;

	public NoShockWaveException(String mensaje, Throwable cause) {
		super(mensaje, cause);
	}

}
