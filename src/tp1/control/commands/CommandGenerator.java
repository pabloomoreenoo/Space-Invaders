package tp1.control.commands;

import java.util.Arrays;
import java.util.List;
import tp1.exception.CommandParseException;

import tp1.view.Messages;

public class CommandGenerator {

	private static final List<Command> availableCommands = Arrays.asList(
		new HelpCommand(),
		new MoveCommand(),
		new ExitCommand(), 
		new ListCommand(), 
		new NoCommand(), 
		new ResetCommand(), 
		new ShootCommand(), 
		new ShockWaveCommand(),
		new SuperCommand()
	);

	public static Command parse(String[] commandWords) throws CommandParseException{	
		Command comandoParseado;
		for (Command c : availableCommands) {
			comandoParseado = c.parse(commandWords);
	        if (comandoParseado != null) {
	            return comandoParseado;
	        }
	    }
	    throw new CommandParseException(Messages.UNKNOWN_COMMAND);
	}

	public static String commandHelp() {
		StringBuilder commands = new StringBuilder();	
		for (Command c: availableCommands) {
			commands.append(c.helpText());
		}
		return commands.toString();
	}

}