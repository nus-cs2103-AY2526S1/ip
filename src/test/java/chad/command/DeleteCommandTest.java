package chad.command;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class DeleteCommandTest extends CommandTestBase {
    private static final String USAGE_ERROR = "Error! Usage: delete TASK_INDEX";
    private static final String ID_ERROR = "Invalid task id!";

    @BeforeEach
    public void setUp() {
        addTodos("borrow book", "read book", "return book");
    }

    @Test
    public void execute_validIndex_deletesRenumbersAndSaves() {
        String reply = new DeleteCommand("2").execute(tasks, storage);

        assertEquals("Noted. I've removed the task:\n  [T][ ] read book\nYou now have 2 tasks in the list.", reply);
        assertEquals("1.[T][ ] borrow book\n2.[T][ ] return book", reloaded());
    }

    @Test
    public void execute_lastTask_listEmpty() {
        new DeleteCommand("1").execute(tasks, storage);
        new DeleteCommand("1").execute(tasks, storage);
        String reply = new DeleteCommand("1").execute(tasks, storage);

        assertEquals("Noted. I've removed the task:\n  [T][ ] return book\nYou now have 0 tasks in the list.", reply);
        assertEquals("List is empty!", reloaded());
    }

    @Test
    public void execute_outOfRange_rejected() throws IOException {
        assertRejected(new DeleteCommand("0"), ID_ERROR);
        assertRejected(new DeleteCommand("4"), ID_ERROR);
        assertRejected(new DeleteCommand("-1"), ID_ERROR);
    }

    @Test
    public void execute_notANumber_rejected() throws IOException {
        assertRejected(new DeleteCommand(""), USAGE_ERROR);
        assertRejected(new DeleteCommand("all"), USAGE_ERROR);
    }

    @Test
    public void isExit_false() {
        assertFalse(new DeleteCommand("1").isExit());
    }
}
