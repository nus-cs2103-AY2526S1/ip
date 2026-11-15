package chad.command;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;

import chad.task.DeadlineTask;
import chad.task.EventTask;
import chad.task.TodoTask;

public class ListCommandTest extends CommandTestBase {
    @Test
    public void execute_emptyList_saysEmpty() {
        assertEquals("Here are the tasks in your list:\nList is empty!", new ListCommand().execute(tasks, storage));
    }

    @Test
    public void execute_mixedTasks_listsAllInOrder() {
        tasks.add(new TodoTask("borrow book"));
        tasks.add(new DeadlineTask("return book", "2025-12-31"));
        tasks.add(new EventTask("meeting", "2025-12-31 14:00", "2025-12-31 15:00"));
        tasks.markAsDone(2);

        assertEquals("Here are the tasks in your list:\n"
                + "1.[T][ ] borrow book\n"
                + "2.[D][X] return book (by: Dec 31 2025)\n"
                + "3.[E][ ] meeting (from: Dec 31 2025 14:00 to: Dec 31 2025 15:00)",
                new ListCommand().execute(tasks, storage));
    }

    @Test
    public void isExit_false() {
        assertFalse(new ListCommand().isExit());
    }
}
