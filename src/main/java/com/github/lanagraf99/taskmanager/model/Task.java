package com.github.lanagraf99.taskmanager.model;

import jakarta.persistence.*;

@Entity
@Table(name = "tasks")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "shortName", nullable = false, length = 1000)
    private String shortName;

    @Column(name = "description", nullable = false, length = 2000)
    private String description;

    @Column(name = "category")
    private String category;

    @Column(name = "isDone")
    private boolean isDone;

    protected Task() {}

    public Task(String shortName, String description, String category) {
        this.shortName = shortName;
        this.description = description;
        this.category = category;
        isDone = false;
    }

    public Long getId() { return id; }

    public String getShortName() { return shortName; }
    public void setShortName(String shortName) { this.shortName = shortName; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public boolean isDone() { return isDone; }
    public void setDone(boolean done) { isDone = done; }

    @Override
    public String toString() {
        return "Task {id = " + id + ", category = '" + category
                + "', shortName = '" + shortName + "'}";
    }
}
