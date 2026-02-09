package tp1.control.commands;

import java.io.IOException;
import tp1.control.ExecutionResult;
import tp1.control.InitialConfiguration;
import tp1.exception.CommandExecuteException;
import tp1.exception.CommandParseException;
import tp1.exception.InitializationException;
import tp1.logic.GameModel;
import tp1.view.Messages;

public class ResetCommand extends NoParamsCommand {

	private InitialConfiguration config;

	public ResetCommand() {

		this.config = InitialConfiguration.NONE;

	}

	public ResetCommand(InitialConfiguration conf) {
		this.config = conf;
	}

	@Override
	protected String getName() {
		return Messages.COMMAND_RESET_NAME;
	}

	@Override
	protected String getShortcut() {
		return Messages.COMMAND_RESET_SHORTCUT;
	}

	@Override
	protected String getDetails() {
		return Messages.COMMAND_RESET_DETAILS;
	}

	@Override
	public Command parse(String[] CommandWords) throws CommandParseException{
		if (CommandWords.length == 1) {
			if (matchCommandName(CommandWords[0])) {
				return new ResetCommand();
			}
		} else if (CommandWords.length > 1) {
			if (matchCommandName(CommandWords[0])) {
				try {
					this.config = InitialConfiguration.readFromFile(CommandWords[1]);
					return new ResetCommand(config);
				} catch (IOException e) {
					throw new CommandParseException(e.getMessage());
				}
			}
		}
		return null;
	}

	@Override
	protected String getHelp() {
		return Messages.COMMAND_RESET_HELP;
	}

	@Override
	public ExecutionResult execute(GameModel game) throws CommandExecuteException {
		try {
			if (config.equals(InitialConfiguration.NONE)) {
				game.reset();
				return new ExecutionResult(true);
			} else {
				game.resetConfiguration(config);
				return new ExecutionResult(true);
			}
		} catch (InitializationException e) {
			Throwable cause = e.getCause();
			throw new CommandExecuteException(Messages.INITIAL_CONFIGURATION_ERROR, cause);
		}
	}

}
