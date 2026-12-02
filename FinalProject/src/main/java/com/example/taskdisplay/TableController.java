package com.example.taskdisplay;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import java.io.*;
import java.time.LocalDate;

public class TableController {
    @FXML
    private TableView<Task> taskTable = new TableView<>();

    @FXML
    private TableColumn<Task, String> taskColumn = new TableColumn<>();

    @FXML
    private TableColumn<Task, LocalDate> deadlineColumn = new TableColumn<>();

    public void initialize() {
        tableInitialize();
    }

    //This method initializes the table where the tasks are displayed.
    private void tableInitialize() {
        taskTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        taskColumn.setCellValueFactory(new PropertyValueFactory<Task, String>("taskName"));
        deadlineColumn.setCellValueFactory(new PropertyValueFactory<Task, LocalDate>("deadLine"));
        taskTable.setItems(getTasks());
    }

    //This method writes the tasks to the file as the table is initialized.
    private ObservableList<Task> getTasks() {
        ObservableList<Task> tasks = FXCollections.observableArrayList();
        try (BufferedReader br = new BufferedReader(new FileReader("tasks.csv"))) {
            String line;
            while((line = br.readLine()) != null){
                if (line.isEmpty() || line.isBlank()) continue;
                String [] values = line.split(",");
                if (values.length == 2) tasks.add(new Task(values[0], LocalDate.parse(values[1])));
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return tasks;
    }


}
