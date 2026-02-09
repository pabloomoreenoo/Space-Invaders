package tp1.control.commands;

import tp1.control.ExecutionResult;
import tp1.exception.CommandExecuteException;
import tp1.exception.LaserInFlightException;
import tp1.logic.GameModel;
import tp1.view.Messages;

public class ShootCommand extends NoParamsCommand {

	public ShootCommand() {

	}

	@Override
	protected String getName() {
		return Messages.COMMAND_SHOOT_NAME;
	}

	@Override
	protected String getShortcut() {
		return Messages.COMMAND_SHOOT_SHORTCUT;
	}

	@Override
	protected String getDetails() {
		return Messages.COMMAND_SHOOT_DETAILS;
	}

	@Override
	protected String getHelp() {
		return Messages.COMMAND_SHOOT_HELP;
	}

	@Override
	public ExecutionResult execute(GameModel game) throws CommandExecuteException {
		try {
			game.shoot();
			return new ExecutionResult(true);
		}
		catch(LaserInFlightException e) {
			throw new CommandExecuteException(e.getMessage(), e);
		}

	}

}
