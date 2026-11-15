package chad.command;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MarkCommandTest extends CommandTestBase {
    private static final String USAGE_ERROR = "Error! Usage: mark TASK_INDEX";
    private static final String ID_ERROR = "Invalid task id!";

    @BeforeEach
    public void setUp() {
        addTodos("borrow book", "read book");
    }

    @Test
    public void execute_validIndex_marksAndSaves() {
        String reply = new MarkCommand("2").execute(tasks, storage);

        assertEquals("Nice! I've marked this task as done:\n  [T][X] read book", reply);
        assertEquals("1.[T][ ] borrow book\n2.[T][X] read book", reloaded());
    }

    @Test
    public void execute_alreadyDone_staysDone() {
        new MarkCommand("1").execute(tasks, storage);
        new MarkCommand("1").execute(tasks, storage);
        assertEquals("1.[T][X] borrow book\n2.[T][ ] read book", reloaded());
    }

    @Test
    public void execute_outOfRange_rejected() throws IOException {
        assertRejected(new MarkCommand("0"), ID_ERROR);
        assertRejected(new MarkCommand("3"), ID_ERROR);
        assertRejected(new MarkCommand("-1"), ID_ERROR);
    }

    @Test
    public void execute_notANumber_rejected() throws IOException {
        assertRejected(new MarkCommand(""), USAGE_ERROR);
        assertRejected(new MarkCommand("one"), USAGE_ERROR);
        assertRejected(new MarkCommand("1.5"), USAGE_ERROR);
        assertRejected(new MarkCommand("1 2"), USAGE_ERROR);
    }

    @Test
    public void isExit_false() {
        assertFalse(new MarkCommand("1").isExit());
    }
}
