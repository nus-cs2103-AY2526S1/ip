package chad.command;

import java.util.List;
import java.util.stream.Collectors;

import chad.exception.InvalidArgumentException;
import chad.storage.Storage;
import chad.tasklist.TaskList;

/**
 * Command to find tasks that match a keyword.
 */
public class FindCommand extends Command {
    private static final String FORMAT = "find KEYWORD";

    public FindCommand(String args) {
        super(args);
    }

    public static String getFormat() {
        return FORMAT;
    }

    @Override
    public String execute(TaskList tasks, Storage storage) {
        if (args.isEmpty()) {
            throw new InvalidArgumentException("Error! Usage: " + FORMAT);
        }

        List<Integer> matches = tasks.getMatchingIndices(args);
        if (matches.isEmpty()) {
            return "No tasks in your list match \"" + args + "\".";
        }

        // Number each match by its position in the full list, so it can be used with mark/unmark/delete
        String body = matches.stream()
                .map(i -> String.format("\n%d.%s", i, tasks.getTask(i)))
                .collect(Collectors.joining());

        return "Here are the matching tasks in your list:" + body;
    }

    @Override
    public boolean isExit() {
        return false;
    }
}
