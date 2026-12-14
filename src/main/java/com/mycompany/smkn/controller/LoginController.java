/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.smkn.controller;

import java.util.function.Consumer;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.VBox;
/**
 *
 * @author Naila Salsa
 */
public class LoginController {
    @FXML private VBox layoutLogin;
    @FXML private TextField fieldUsername;
    @FXML private PasswordField fieldPassword;
    @FXML private Label labelPesan;
    @FXML private Button tombolMasuk;
    @FXML private Button tombolReset;

    private Consumer<String> aksiLogin;

    @FXML
    public void initialize() {
        tombolMasuk.setDefaultButton(true);

        layoutLogin.addEventFilter(KeyEvent.KEY_PRESSED, event -> {
            if (event.getCode() == KeyCode.ENTER) {
                handleLogin();
                event.consume();
            } else if (event.getCode() == KeyCode.ESCAPE) {
                handleReset();
                event.consume();
            }
        });
    }

    public void setAksiLogin(Consumer<String> aksiLogin) {
        this.aksiLogin = aksiLogin;
    }

    @FXML
    private void handleLogin() {
        String username = fieldUsername.getText().trim();
        String password = fieldPassword.getText();

        if (username.isEmpty() || password.isEmpty()) {
            labelPesan.setText(
                    "Username dan password harus diisi!"
            );
            return;
        }

        labelPesan.setText("");

        if (aksiLogin != null) {
            aksiLogin.accept(username);
        }
    }

    @FXML
    private void handleReset() {
        fieldUsername.clear();
        fieldPassword.clear();
        labelPesan.setText("");
        fieldUsername.requestFocus();
    }
}
