# Nova

A simple task management chatbot that helps you track to-dos, deadlines, and events via natural text commands.

## Quick Start

1. Ensure you have Java **17** or above installed.
   - Mac users: install the exact JDK version described [here](https://se-education.org/guides/tutorials/javaInstallationMac.html).
2. Download the latest release from the [Releases page](https://github.com/jireh0108/ip/releases).
3. Copy the file to the folder you want to use as Nova's home folder.
4. Run the app with:
   ```bash
   java -jar nova.jar
   ```
   The app starts with some sample data already loaded.

## Example Commands

```
todo borrow book
deadline return book /by Dec 31 2025
event project meeting /from Dec 30 2025 /to Dec 31 2025
list
mark 1
schedule Dec 31 2025
delete 1
```

## Interface

<p align="center">
  <img src="docs/Ui.png" alt="Nova chatbot interface" width="600">
</p>

## Command Summary

| Command | Format | Description |
|---|---|---|
| Help | `help` | Lists available commands |
| Add To Do | `todo <description>` | Adds a task with no date/time |
| Add Deadline | `deadline <description> /by <date>` | Adds a task with a due date |
| Add Event | `event <description> /from <date> /to <date>` | Adds a task spanning two dates |
| List | `list` | Shows all tasks |
| Schedule | `schedule <date>` | Shows tasks on a given date |
| Mark | `mark <task number>` | Marks a task as done |
| Unmark | `unmark <task number>` | Marks a task as not done |
| Delete | `delete <task number>` | Removes a task |
| Exit | `bye` | Closes the application |

Data is saved automatically to `[JAR file location]/data/tasks.txt` after every change; no manual saving is required.

## Full Documentation

See the [User Guide](https://jireh0108.github.io/ip/) for complete details on installation, features, and commands.
