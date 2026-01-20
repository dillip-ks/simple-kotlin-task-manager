import taskexceptions.EmptyFieldException
import taskexceptions.EmptyTitleException
import taskexceptions.InvalidContactNumberException
import taskexceptions.InvalidDateException
import taskexceptions.InvalidPriorityException
import java.time.LocalTime

sealed class Task {
    abstract val taskTitle: String

    init {
        if (taskTitle.isBlank()) throw EmptyTitleException()
    }
}

data class PersonalTask(
    override val taskTitle: String,
    var dueDate: LocalTime,
    var location: String,
    var notes: String?,
    var priority: Int,
    var reminderTime: LocalTime?,
    var contact: String?,
) : Task() {
    init {
        if (dueDate.isBefore(LocalTime.now())) throw InvalidDateException()
        if (reminderTime != null && reminderTime!!.isBefore(LocalTime.now())) throw InvalidDateException()
        if (location.isBlank()) throw EmptyFieldException("Location")
        if (priority !in 1..5) throw InvalidPriorityException()
        if (contact != null && contact!!.length < 10) throw InvalidContactNumberException()
    }
}

data class WorkTIme(
    override val taskTitle: String,
    var projectName: String,
    var deadline: LocalTime,
    var assignedTo: String?,
    var priority: Int,
    var status: String?,
    var clientName: String?,
    var estimatedHours: Int?,
) : Task() {
    init {
        if (projectName.isBlank()) throw EmptyFieldException("Project")
        if (deadline.isBefore(LocalTime.now())) throw InvalidDateException()
        if (priority !in 1..5) throw InvalidPriorityException()
    }
}

data class EducationalTask(
    override val taskTitle: String,
    var subjectName: String,
    var dueDate: LocalTime,
    var instructor: String,
    var priority: Int?,
    var notes: String?,
    var classLocation: String?,
//    var groupMembers: ArrayList<String>
) : Task() {
    init {
        if (subjectName.isBlank()) throw EmptyFieldException("Subject")
        if (instructor.isBlank()) throw EmptyFieldException("Instructor")
        if (dueDate.isBefore(LocalTime.now())) throw InvalidDateException()
    }
}

class TaskManager {
    private val tasks = mutableListOf<Task>()
}

fun main() {
    println("this is working")
}
