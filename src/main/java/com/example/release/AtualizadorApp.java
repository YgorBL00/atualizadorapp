package com.example.release;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONObject;

public class AtualizadorApp extends Application {

    // 🔹 Versão atual do programa
    private static final String VERSAO_ATUAL = "v1.0.0";

    // 🔹 Caminho do seu repositório no GitHub (troque para o seu!)
    private static final String GITHUB_API =
            "https://github.com/YgorBL00/atualizadorapp.git/releases/latest";

    @Override
    public void start(Stage stage) {
        Button btnVersao = new Button("Versão atual: " + VERSAO_ATUAL);
        Button btnUpdate = new Button("Verificar atualização");

        btnUpdate.setOnAction(e -> verificarAtualizacao());

        VBox root = new VBox(10, btnVersao, btnUpdate);
        Scene scene = new Scene(root, 300, 200);

        stage.setTitle("Programa com Atualização");
        stage.setScene(scene);
        stage.show();
    }

    private void verificarAtualizacao() {
        try {
            // Faz requisição HTTP para a API do GitHub
            URL url = new URL(GITHUB_API);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(conn.getInputStream())
            );
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();

            // Interpreta JSON
            JSONObject json = new JSONObject(response.toString());
            String ultimaVersao = json.getString("tag_name");

            if (!ultimaVersao.equals(VERSAO_ATUAL)) {
                mostrarAlerta("Atualização disponível!",
                        "Nova versão encontrada: " + ultimaVersao +
                                "\nBaixe no GitHub Releases.");
            } else {
                mostrarAlerta("Você já está atualizado!", "Versão atual: " + VERSAO_ATUAL);
            }

        } catch (Exception ex) {
            mostrarAlerta("Erro", "Não foi possível verificar atualização.\n" + ex.getMessage());
        }
    }

    private void mostrarAlerta(String titulo, String mensagem) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
