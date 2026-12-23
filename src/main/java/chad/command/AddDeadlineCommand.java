package chad.command;

import java.time.format.DateTimeParseException;

import chad.exception.InvalidArgumentException;
import chad.storage.Storage;
import chad.task.DeadlineTask;
import chad.tasklist.TaskList;

/**
 * Command that adds deadline tasks.
 */
public class AddDeadlineCommand extends AddCommand {
    private static final String FORMAT = "deadline TASK_NAME /by YYYY-MM-DD";

    public AddDeadlineCommand(String args) {
        super(args);
    }

    public static String getFormat() {
        return FORMAT;
    }

    @Override
    public String execute(TaskList tasks, Storage storage) {
        String[] parts = args.split(" /by ");
        if (parts.length != 2) {
            throw new InvalidArgumentException("Error! Usage: " + FORMAT);
        }

        // Ignore extra spaces around the name and date, as AddEventCommand does
        String taskName = parts[0].strip();
        String deadline = parts[1].strip();
        if (taskName.isEmpty() || deadline.isEmpty()) {
            throw new InvalidArgumentException("Error! Usage: " + FORMAT);
        }

        DeadlineTask task;
        try {
            task = new DeadlineTask(taskName, deadline);
        } catch (DateTimeParseException e) {
            throw new InvalidArgumentException("Invalid date! Usage: " + FORMAT);
        }

        String res = tasks.add(task);
        storage.write(tasks.toCsvString());
        return res;
    }
}
