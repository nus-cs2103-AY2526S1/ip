package chad.command;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.function.Executable;
import org.junit.jupiter.api.io.TempDir;

import chad.exception.InvalidArgumentException;
import chad.storage.Storage;
import chad.task.TodoTask;
import chad.tasklist.TaskList;

/**
 * Shared setup for command tests: a task list backed by a save file in a temporary folder.
 */
public abstract class CommandTestBase {
    protected TaskList tasks;
    protected Storage storage;

    @TempDir
    Path dir;

    @BeforeEach
    public void setUpTasksAndStorage() {
        tasks = new TaskList();
        storage = new Storage(saveFile().toString());
    }

    protected Path saveFile() {
        return dir.resolve("data.csv");
    }

    /** Adds todos and saves them, as if the user had typed them in. */
    protected void addTodos(String... descriptions) {
        for (String description : descriptions) {
            tasks.add(new TodoTask(description));
        }
        storage.write(tasks.toCsvString());
    }

    /** Loads the save file into a fresh list, as happens when the app restarts. */
    protected String reloaded() {
        TaskList fresh = new TaskList();
        new Storage(saveFile().toString()).read(fresh);
        return fresh.toString();
    }

    /** Asserts the command is rejected with the given message, and changes neither the list nor the save file. */
    protected void assertRejected(Command command, String expectedMessage) throws IOException {
        String listBefore = tasks.toString();
        String fileBefore = Files.readString(saveFile());

        Executable run = () -> command.execute(tasks, storage);
        InvalidArgumentException e = assertThrows(InvalidArgumentException.class, run);

        assertEquals(expectedMessage, e.getMessage());
        assertEquals(listBefore, tasks.toString());
        assertEquals(fileBefore, Files.readString(saveFile()));
    }
}
