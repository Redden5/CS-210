package com.example.taskdisplay;

import java.time.LocalDate;

public class Task {

    //Variables with getters and setters:
    private String taskName;
    private LocalDate deadLine;

    //Constructor for the task:
    public Task(String taskName, LocalDate deadLine) {

        this.taskName = taskName;
        this.deadLine = deadLine;
    }

    public String getTaskName() {
        return taskName;
    }

    public LocalDate getDeadLine() {
        return deadLine;
    }

    @Override
    public String toString() {
        return "Task: " + getTaskName() + "\nDeadline: " + getDeadLine();
    }

}
