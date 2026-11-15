package chad.command;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class UnmarkCommandTest extends CommandTestBase {
    private static final String USAGE_ERROR = "Error! Usage: unmark TASK_INDEX";
    private static final String ID_ERROR = "Invalid task id!";

    @BeforeEach
    public void setUp() {
        addTodos("borrow book", "read book");
        new MarkCommand("1").execute(tasks, storage);
        new MarkCommand("2").execute(tasks, storage);
    }

    @Test
    public void execute_validIndex_unmarksAndSaves() {
        String reply = new UnmarkCommand("1").execute(tasks, storage);

        assertEquals("Ok, I've marked this task as not done yet:\n  [T][ ] borrow book", reply);
        assertEquals("1.[T][ ] borrow book\n2.[T][X] read book", reloaded());
    }

    @Test
    public void execute_alreadyNotDone_staysNotDone() {
        new UnmarkCommand("1").execute(tasks, storage);
        new UnmarkCommand("1").execute(tasks, storage);
        assertEquals("1.[T][ ] borrow book\n2.[T][X] read book", reloaded());
    }

    @Test
    public void execute_outOfRange_rejected() throws IOException {
        assertRejected(new UnmarkCommand("0"), ID_ERROR);
        assertRejected(new UnmarkCommand("3"), ID_ERROR);
        assertRejected(new UnmarkCommand("-2"), ID_ERROR);
    }

    @Test
    public void execute_notANumber_rejected() throws IOException {
        assertRejected(new UnmarkCommand(""), USAGE_ERROR);
        assertRejected(new UnmarkCommand("two"), USAGE_ERROR);
    }

    @Test
    public void isExit_false() {
        assertFalse(new UnmarkCommand("1").isExit());
    }
}
