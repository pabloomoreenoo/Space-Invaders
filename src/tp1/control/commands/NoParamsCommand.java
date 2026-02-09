package tp1.control.commands;

import tp1.view.Messages;
import tp1.exception.CommandParseException;

public abstract class NoParamsCommand extends Command {

	@Override
	public Command parse(String[] commandWords) throws CommandParseException{
		if(matchCommandName(commandWords[0]))
			if(commandWords.length == 1) {
				return this;
			}
			else {
				throw new CommandParseException(Messages.COMMAND_INCORRECT_PARAMETER_NUMBER);
			}
		return null;
	}
	
	@Override
	public boolean matchCommandName(String s) {
		return s.equals(getName()) || s.equals(getShortcut());
	}

}