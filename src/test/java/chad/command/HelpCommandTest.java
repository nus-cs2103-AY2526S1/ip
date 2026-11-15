package chad.command;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class HelpCommandTest {
    @Test
    public void execute_listsEveryCommand() {
        String reply = new HelpCommand("").execute(null, null); // help never touches tasks or storage

        String[] formats = {
            HelpCommand.getFormat(), ListCommand.getFormat(), ExitCommand.getFormat(),
            AddTodoCommand.getFormat(), AddDeadlineCommand.getFormat(), AddEventCommand.getFormat(),
            MarkCommand.getFormat(), UnmarkCommand.getFormat(), DeleteCommand.getFormat(),
            FindCommand.getFormat(),
        };
        for (String format : formats) {
            assertTrue(reply.contains(format), "help is missing: " + format);
        }
    }

    @Test
    public void isExit_false() {
        assertFalse(new HelpCommand("").isExit());
    }
}
