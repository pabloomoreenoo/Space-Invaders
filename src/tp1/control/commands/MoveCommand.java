package tp1.control.commands;

import tp1.control.ExecutionResult;
import tp1.exception.CommandExecuteException;
import tp1.exception.CommandParseException;
import tp1.exception.GameModelException;
import tp1.logic.GameModel;
import tp1.logic.Move;
import tp1.view.Messages;

public class MoveCommand extends Command {

	private Move move;

	protected MoveCommand() {

	}

	protected MoveCommand(Move move) {
		this.move = move;
	}

	@Override
	protected String getName() {
		return Messages.COMMAND_MOVE_NAME;
	}

	@Override
	protected String getShortcut() {
		return Messages.COMMAND_MOVE_SHORTCUT;
	}

	@Override
	protected String getDetails() {
		return Messages.COMMAND_MOVE_DETAILS;
	}

	@Override
	protected String getHelp() {
		return Messages.COMMAND_MOVE_HELP;
	}

	@Override
	protected boolean matchCommandName(String command) {

		return command.equals(getShortcut()) || command.equals(getName());
	}

	@Override
	public ExecutionResult execute(GameModel game) throws CommandExecuteException {
		try {
			game.moveship(this.move);
			return new ExecutionResult(true);

		} catch (GameModelException e) {
			Throwable cause = e.getCause();
			throw new CommandExecuteException(e.getMessage(), cause);
		}
	}

	@Override
	public Command parse(String[] commandWords) throws CommandParseException {
		if (commandWords.length == 1) {
			if (matchCommandName(commandWords[0])) {
				throw new CommandParseException(Messages.COMMAND_PARAMETERS_MISSING);
			}
		} else if (commandWords.length > 1) {
			if (matchCommandName(commandWords[0])) {
				move = Move.StringToEnum(commandWords[1]);
				if(move != null)
				return new MoveCommand(Move.StringToEnum(commandWords[1]));
				else throw new CommandParseException(Messages.INVALID_COMMAND);
			}
		}
		return null;
	}

}