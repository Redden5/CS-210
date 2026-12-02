package com.example.taskdisplay;

import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import java.io.*;
import java.time.DateTimeException;
import java.time.LocalDate;

public class TaskController{
    @FXML
    private Button addTask;

    @FXML
    private Button deleteTask;

    @FXML
    private Button displayTasks;

    @FXML
    private TextField taskName;

    @FXML
    private TextField taskDeadLine;

    TaskManager manager;

    public  void initialize(){
        manager = new TaskManager();
    }

    //This method adds the task from the user input to the array.
    @FXML
    protected void onAddButtonClick() throws IOException {
        try {
            Task task = new Task(taskName.getText(), LocalDate.parse(taskDeadLine.getText()));
            taskName.setText("");
            taskDeadLine.setText("");
            manager.addTask(task);
        } catch (DateTimeException | IllegalArgumentException e) {
            getAlert("Invalid Date");
        }
    }

    //This method deletes the task given from user input from the array.
    @FXML
    protected void onDeleteButtonClick() throws IOException {
        try {
            Task task = new Task(taskName.getText(), LocalDate.parse(taskDeadLine.getText()));
            taskName.setText("");
            taskDeadLine.setText("");
            manager.deleteTask(task);
        } catch (DateTimeException | IllegalArgumentException e) {
            getAlert("Invalid Date");
        }
    }

    //This method calls the writeTaskOnFile method and then displays the file in a table.
    @FXML
    protected void onDisplayButtonClick() throws IOException {
        writeTaskOnFile();
        SceneSwitcher.openDisplay();

    }

    //This method write the array of Tasks to a file so it can be written into the table later on.
    private void writeTaskOnFile() {
        clearFile();
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("tasks.csv", true))) {
            ObservableList<Task> tasks = manager.getTasks();
            for(Task t: tasks){
                bw.write(t.getTaskName() + "," + t.getDeadLine() + "\n");
            }
            bw.flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    //This method creates the alert for when the user inputs an invalid date.
    private void getAlert(String errorMsg) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setContentText(errorMsg);
        alert.show();
    }

    //This method clears the file so that each time the user clicks the display button,
    //so that it does not duplicate the items that have been written previously.
    private void clearFile() {
        String filePath = "tasks.csv";
        try (RandomAccessFile rf = new RandomAccessFile(filePath, "rw")) {
            rf.setLength(0);
        } catch (IOException e) {
            throw new RuntimeException();
        }
    }
}