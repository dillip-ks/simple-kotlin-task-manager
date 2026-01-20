package taskexceptions

sealed class TaskException(
    message: String,
) : IllegalArgumentException(message)

class EmptyTitleException : TaskException("Task title must not be empty")

class InvalidDateException : TaskException("Due date must not be in the past")

class InvalidPriorityException : TaskException("Priority must be between 1 and 5")

class EmptyFieldException(
    field: String,
) : TaskException("$field must not be empty")

class InvalidContactNumberException : TaskException("Contact number must be of 10 digits!!")
