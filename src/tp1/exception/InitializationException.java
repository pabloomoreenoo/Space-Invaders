package tp1.exception;

public class InitializationException extends GameModelException{


	private static final long serialVersionUID = 1L;

	public InitializationException(String mensaje, Throwable causa) {
		super(mensaje, causa);

	}
	
}
