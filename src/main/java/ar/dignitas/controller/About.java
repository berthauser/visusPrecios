package ar.dignitas.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import ar.dignitas.main.SystemInfo;

public class About {
	@FXML
	private Label lblJava;
	@FXML
	private Label lblJavaFX;

	@FXML
	private void initialize() {

		var javaVersion = SystemInfo.javaVersion();
        var javafxVersion = SystemInfo.javafxVersion();
		
		lblJava.setText("Versión de Java: " + javaVersion + ".");
		lblJavaFX.setText("Versión de JavaFX: " + javafxVersion + ".");

	}
};
