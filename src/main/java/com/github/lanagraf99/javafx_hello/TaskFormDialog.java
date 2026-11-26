package com.github.lanagraf99.javafx_hello;

import com.github.lanagraf99.taskmanager.model.Task;
import com.github.lanagraf99.taskmanager.service.TaskService;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class TaskFormDialog {
    private final TaskService taskService;
    private final Stage dialogStage;
    private Task editingTask = null;

    private final TextField categoryField = new TextField();
    private final TextField shortNameField = new TextField();
    private final TextArea descriptionArea = new TextArea();

    public TaskFormDialog(TaskService taskService) {
        this.taskService = taskService;
        dialogStage = new Stage();
        initUI();
    }

    public TaskFormDialog(TaskService taskService, Task task) {
        this.editingTask = task;
        this.taskService = taskService;
        dialogStage = new Stage();
        initUI();
    }

    private void initUI() {

        dialogStage.initModality(Modality.APPLICATION_MODAL);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));

        ColumnConstraints labelCol = new ColumnConstraints();
        labelCol.setMinWidth(Region.USE_PREF_SIZE);

        ColumnConstraints fieldCol = new ColumnConstraints();
        fieldCol.setHgrow(Priority.ALWAYS);

        grid.getColumnConstraints().addAll(labelCol, fieldCol);

        categoryField.setPrefColumnCount(25);
        shortNameField.setPrefColumnCount(25);
        descriptionArea.setPrefRowCount(5);
        descriptionArea.setWrapText(true);

        grid.add(new Label("Категория:"), 0, 0);
        grid.add(categoryField, 1, 0);

        grid.add(new Label("Название:"), 0, 1);
        grid.add(shortNameField, 1, 1);

        grid.add(new Label("Описание:"), 0, 2);
        grid.add(descriptionArea, 1, 2);

        Button saveBtn = new Button("Сохранить");
        saveBtn.setOnAction(e -> save());

        Button cancelBtn = new Button("Отмена");
        cancelBtn.setOnAction(e -> dialogStage.close());

        HBox buttonBox = new HBox(10, saveBtn, cancelBtn);
        grid.add(buttonBox, 1, 3);

        if (editingTask == null) {
            dialogStage.setTitle("Добавить задачу");
        } else {
            dialogStage.setTitle("Редактировать задачу");
            categoryField.setText(editingTask.getCategory());
            shortNameField.setText(editingTask.getShortName());
            descriptionArea.setText(editingTask.getDescription());
        }

        Scene scene = new Scene(grid, 400, 300);
        dialogStage.setScene(scene);
    }

    private void save() {
        String category = categoryField.getText().trim();
        String shortName = shortNameField.getText().trim();
        String description = descriptionArea.getText().trim();

        if (shortName.isEmpty() || description.isEmpty()) {
            javafx.scene.control.Alert alert = new javafx.scene.control.Alert(
                    Alert.AlertType.WARNING
            );
            alert.setTitle("Ошибка");
            alert.setHeaderText("Название и описание обязательны");
            alert.showAndWait();
            return;
        }

        if (editingTask == null) {
            taskService.createTask(shortName, description, category);
        } else {
            editingTask.setCategory(category);
            editingTask.setShortName(shortName);
            editingTask.setDescription(description);
            taskService.updateTask(editingTask);
        }

        dialogStage.close();
    }

    public void show() {
        dialogStage.showAndWait();
    }
}