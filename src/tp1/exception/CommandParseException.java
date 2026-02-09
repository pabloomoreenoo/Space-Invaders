package tp1.exception;

public class CommandParseException extends Throwable{

	private static final long serialVersionUID = 1L;

	
	public CommandParseException(String exception) {
		super(exception);
	}
	
}
