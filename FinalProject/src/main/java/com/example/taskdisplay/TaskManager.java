package com.example.taskdisplay;


import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class TaskManager {

    private final ObservableList<Task> tasks = FXCollections.observableArrayList();

    public ObservableList<Task> getTasks() {
        return tasks;
    }

    public void addTask(Task task) {
        if (!tasks.contains(task)) {
            tasks.add(task);
        }
    }

    public void deleteTask(Task task) {
        for (int i = 0; i < getTasks().size(); i++) {
            if (getTasks().get(i).getTaskName().equalsIgnoreCase(task.getTaskName())) {
                getTasks().remove(getTasks().get(i));
            }
        }
    }
}