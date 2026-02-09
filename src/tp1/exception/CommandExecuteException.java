package tp1.exception;

public class CommandExecuteException extends Throwable{


	private static final long serialVersionUID = 1L;
	public String mensajeError;
	
	public CommandExecuteException(String mensaje, Throwable cause) {
		super(mensaje, cause);
		this.mensajeError = mensaje;
	}
	
	
}
