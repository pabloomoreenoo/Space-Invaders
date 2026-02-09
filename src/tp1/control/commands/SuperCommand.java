package tp1.control.commands;

import tp1.control.ExecutionResult;
import tp1.exception.CommandExecuteException;
import tp1.exception.GameModelException;
import tp1.logic.GameModel;
import tp1.view.Messages;

public class SuperCommand extends NoParamsCommand {

	@Override
	protected String getName() {
		return Messages.COMMAND_SUPERLASER_NAME;
	}

	@Override
	protected String getShortcut() {
		return Messages.COMMAND_SUPERLASER_SHORTCUT;
	}

	@Override
	protected String getDetails() {
		return Messages.COMMAND_SUPERLASER_DETAILS;
	}

	@Override
	protected String getHelp() {
		return Messages.COMMAND_SUPERLASER_HELP;
	}

	@Override
	public ExecutionResult execute(GameModel game) throws CommandExecuteException {
		try {
			game.superLaser();
			return new ExecutionResult(true);
		}
		catch(GameModelException e) {
			throw new CommandExecuteException(e.getMessage(), e);
		}
	}

}