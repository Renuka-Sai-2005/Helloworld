import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.time.LocalTime;

public class HelloWorldAIApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Dynamic greeting label
        Label greetingLabel = new Label(getAIGreeting());
        greetingLabel.setStyle("-fx-font-size: 24px; -fx-text-fill: red; -fx-font-family: 'Arial';");

        // Sentiment analysis UI components
        TextField inputField = new TextField();
        inputField.setPromptText("Type something to analyze sentiment...");
        Button analyzeButton = new Button("Analyze Sentiment");
        Label sentimentLabel = new Label();
        sentimentLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: white;");

        analyzeButton.setOnAction(e -> {
            String input = inputField.getText();
            String sentiment = analyzeSentiment(input);
            sentimentLabel.setText(sentiment);
        });

        // Layout for sentiment analysis
        VBox aiBox = new VBox(10, inputField, analyzeButton, sentimentLabel);
        aiBox.setPadding(new Insets(20));
        aiBox.setAlignment(Pos.CENTER);
        aiBox.setStyle("-fx-background-color: #2e8b57;");

        // Main layout
        BorderPane rootLayout = new BorderPane();
        rootLayout.setTop(greetingLabel);
        BorderPane.setAlignment(greetingLabel, Pos.CENTER);
        rootLayout.setCenter(aiBox);
        rootLayout.setStyle("-fx-background-color: green;");

        // Scene setup
        Scene scene = new Scene(rootLayout, 400, 250);
        primaryStage.setTitle("JavaFX AI-Enhanced Hello World");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // Time-based greeting
    private String getAIGreeting() {
        LocalTime now = LocalTime.now();
        if (now.isBefore(LocalTime.NOON)) {
            return "Good morning, World!";
        } else if (now.isBefore(LocalTime.of(18, 0))) {
            return "Good afternoon, World!";
        } else {
            return "Good evening, World!";
        }
    }

    // Simple sentiment analysis
    private String analyzeSentiment(String text) {
        text = text.toLowerCase();
        if (text.contains("happy") || text.contains("great") || text.contains("love")) {
            return "Positive sentiment detected.";
        } else if (text.contains("sad") || text.contains("bad") || text.contains("hate")) {
            return "Negative sentiment detected.";
        } else if (text.trim().isEmpty()) {
            return "Please enter some text.";
        } else {
            return "Neutral sentiment.";
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
