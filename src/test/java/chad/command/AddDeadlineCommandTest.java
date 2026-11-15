package chad.command;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.io.IOException;

import org.junit.jupiter.api.Test;

public class AddDeadlineCommandTest extends CommandTestBase {
    private static final String USAGE_ERROR = "Error! Usage: deadline TASK_NAME /by YYYY-MM-DD";
    private static final String DATE_ERROR = "Invalid date! Usage: deadline TASK_NAME /by YYYY-MM-DD";

    @Test
    public void execute_validArgs_addsAndSaves() {
        String reply = new AddDeadlineCommand("return book /by 2025-12-31").execute(tasks, storage);

        assertEquals("Got it. I've added this task:\n  [D][ ] return book (by: Dec 31 2025)\n"
                + "You now have 1 task in the list.", reply);
        assertEquals("1.[D][ ] return book (by: Dec 31 2025)", reloaded());
    }

    @Test
    public void execute_invalidDate_rejected() throws IOException {
        assertRejected(new AddDeadlineCommand("x /by Wednesday"), DATE_ERROR);
        assertRejected(new AddDeadlineCommand("x /by 2025-13-01"), DATE_ERROR);
        assertRejected(new AddDeadlineCommand("x /by 2025-02-30"), DATE_ERROR);
        assertRejected(new AddDeadlineCommand("x /by 31-12-2025"), DATE_ERROR);
    }

    @Test
    public void execute_missingParts_rejected() throws IOException {
        assertRejected(new AddDeadlineCommand(""), USAGE_ERROR);
        assertRejected(new AddDeadlineCommand("return book"), USAGE_ERROR);
        assertRejected(new AddDeadlineCommand("return book /by"), USAGE_ERROR);
        assertRejected(new AddDeadlineCommand("/by 2025-12-31"), USAGE_ERROR);
        assertRejected(new AddDeadlineCommand("x /by 2025-12-31 /by 2026-01-01"), USAGE_ERROR);
        assertRejected(new AddDeadlineCommand("   /by 2025-12-31"), USAGE_ERROR);
        assertRejected(new AddDeadlineCommand("x /by    "), USAGE_ERROR);
    }

    @Test
    public void execute_extraSpacesAroundParts_trimmed() {
        new AddDeadlineCommand("return book   /by   2025-12-31  ").execute(tasks, storage);

        assertEquals("1.[D][ ] return book (by: Dec 31 2025)", reloaded());
        assertEquals("D,0,return book,2025-12-31\n", tasks.toCsvString()); // no trailing space saved in the name
    }

    @Test
    public void isExit_false() {
        assertFalse(new AddDeadlineCommand("").isExit());
    }
}
