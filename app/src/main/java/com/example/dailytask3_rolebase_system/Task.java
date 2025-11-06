package com.example.dailytask3_rolebase_system;

    public class Task {
        private int id;
        private String title;
        private String description;

        // Constructor
        public Task(int id, String title, String description) {
            this.id = id;
            this.title = title;
            this.description = description;
        }

        // Getter and Setter for ID
        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        // Getter and Setter for Title
        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        // Getter and Setter for Description
        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }
    }
