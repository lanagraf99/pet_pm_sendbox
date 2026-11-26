package com.github.lanagraf99.javafx_hello;

import com.github.lanagraf99.taskmanager.dao.TaskDaoImpl;
import com.github.lanagraf99.taskmanager.model.Task;
import com.github.lanagraf99.taskmanager.service.TaskService;
import com.github.lanagraf99.taskmanager.util.HibernateUtil;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import java.util.List;
import java.util.Optional;
// проверка работы
public class TaskManagerApp extends Application {

    private TaskService taskService;
    private List<Task> tasks;

    private ListView<String> taskListView;

    @Override
    public void start(Stage primaryStage) {
        taskService = new TaskService(
                new TaskDaoImpl(HibernateUtil.getSessionFactory())
        );

        taskListView = new ListView<>();
        taskListView.setPlaceholder(new Label("Пока нет задач."));
        tasks = taskService.getAllTasks();
        loadTasks();

        Button addBtn = new Button("Добавить");
        addBtn.setOnAction(event -> {
            TaskFormDialog dialog = new TaskFormDialog(taskService);
            dialog.show();
            loadTasks();
        });

        Button editBtn = new Button("Редактировать");
        editBtn.setOnAction(event -> {
            Optional<Task> taskForEdit = getSelectedTask();
            taskForEdit.ifPresentOrElse( task -> {
                TaskFormDialog dialog = new TaskFormDialog(taskService, task);
                dialog.show();
                loadTasks();
            }, this::invokeAlert);
        });

        Button refreshBtn = new Button("Обновить список");
        refreshBtn.setOnAction(event -> loadTasks());

        Button deleteBtn = new Button("Удалить");
        deleteBtn.setOnAction(event -> {
            Optional<Task> taskForDel = getSelectedTask();
            taskForDel.ifPresentOrElse(task -> {
                taskService.deleteTask(task.getId());
                loadTasks();
            }, this::invokeAlert);
        });

        HBox layout = new HBox(10);
        layout.getChildren().addAll(
                new Label("Мои задачи:"),
                taskListView,
                addBtn,
                editBtn,
                refreshBtn,
                deleteBtn
        );
        layout.setPadding(new javafx.geometry.Insets(20));

        Scene scene = new Scene(layout, 400, 500);
        primaryStage.setTitle("Менеджер задач (JavaFX)");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void loadTasks() {
        tasks = taskService.getAllTasks();
        taskListView.getItems().clear();

        for (Task task : tasks) {
            String displayText = "[" + task.getCategory() +"] "
                    + task.getShortName() + " - " + task.getDescription();
            taskListView.getItems().add(displayText);
        }
    }

    private void invokeAlert() {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Ошибка!");
        alert.setHeaderText("Не выбрана задача.");
        alert.showAndWait();
    }

    private Optional<Task> getSelectedTask() {
        int indexTaskByList = taskListView.getSelectionModel().getSelectedIndex();
        if (indexTaskByList >= 0 && indexTaskByList < tasks.size()) {
            return Optional.of(tasks.get(indexTaskByList));
        }
        return Optional.empty();
    }

    @Override
    public void stop() {
        HibernateUtil.shutdown();
    }

    public static void main(String[] args) {
        launch(args);
    }
}