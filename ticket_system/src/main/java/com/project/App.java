package com.project;

import javax.swing.SwingUtilities;

import com.project.controllers.PageController;

public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new PageController();
        });
    }
}
