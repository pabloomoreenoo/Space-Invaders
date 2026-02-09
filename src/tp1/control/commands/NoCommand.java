package tp1.control.commands;

import tp1.control.ExecutionResult;
import tp1.logic.GameModel;
import tp1.view.Messages;

public class NoCommand extends NoParamsCommand {

	public NoCommand() {

	}

	@Override
	protected String getName() {
		return Messages.COMMAND_NONE_NAME;
	}

	@Override
	protected String getShortcut() {
		return Messages.COMMAND_NONE_SHORTCUT;
	}

	@Override
	protected String getDetails() {
		return Messages.COMMAND_NONE_DETAILS;
	}

	@Override
	protected String getHelp() {
		return Messages.COMMAND_NONE_HELP;
	}

	@Override
	public ExecutionResult execute(GameModel game) {
		game.update();
		return new ExecutionResult(true);
	}

	@Override
	public boolean matchCommandName(String command) {
		return command.equals(getName()) || command.equals(getName()) || command.equals("");
	}

}
