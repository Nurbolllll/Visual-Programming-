package com.example.lab13;

import java.util.ArrayList;
import java.util.List;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class HelloApplication extends Application {

    private final List<BookCard> allCards = new ArrayList<>();
    private final VBox cardsContainer = new VBox(12);
    private final Label counterLabel = new Label();

    @Override
    public void start(Stage stage) {
        cardsContainer.setPadding(new Insets(12, 16, 16, 16));

        Label headerLabel = new Label("Каталог книг — ЛР №13");
        headerLabel.getStyleClass().add("section-title");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        counterLabel.getStyleClass().add("status-label");
        HBox topBar = new HBox(10, headerLabel, spacer, counterLabel);
        topBar.setAlignment(Pos.CENTER_LEFT);

        TextField titleField = new TextField();
        titleField.setPromptText("Название книги");

        TextField authorField = new TextField();
        authorField.setPromptText("Автор");

        TextField genreField = new TextField();
        genreField.setPromptText("Жанр");

        Button addBtn = new Button("Добавить книгу");
        addBtn.getStyleClass().add("btn-primary");
        addBtn.setOnAction(e -> {
            try {
                createCard(titleField.getText(), authorField.getText(), genreField.getText(), false);
                titleField.clear();
                authorField.clear();
                genreField.clear();
                refreshCounter();
            } catch (IllegalArgumentException ex) {
                new Alert(Alert.AlertType.WARNING, ex.getMessage()).showAndWait();
            }
        });

        HBox formRow = new HBox(8, titleField, authorField, genreField, addBtn);
        formRow.setAlignment(Pos.CENTER_LEFT);

        TextField searchField = new TextField();
        searchField.setPromptText("Поиск по названию, автору или жанру...");
        HBox.setHgrow(searchField, Priority.ALWAYS);
        searchField.textProperty().addListener((obs, oldVal, newVal) -> applyFilter(newVal));

        Button demoRenameBtn = new Button("Переименовать 1-ю");
        demoRenameBtn.getStyleClass().add("btn-secondary");
        demoRenameBtn.setOnAction(e -> {
            if (!allCards.isEmpty()) {
                allCards.get(0).setTitle("Чистый код (2-е издание)");
            }
        });

        HBox filterRow = new HBox(8, searchField, demoRenameBtn);
        filterRow.setAlignment(Pos.CENTER_LEFT);

        VBox toolbar = new VBox(10, topBar, formRow, filterRow);
        toolbar.getStyleClass().add("toolbar-box");

        VBox topWrapper = new VBox(toolbar);
        topWrapper.setPadding(new Insets(16, 16, 4, 16));

        BookCard first = createCard("Чистый код", "Роберт Мартин", "Программирование", true);
        createCard("Дюна", "Фрэнк Герберт", "Научная фантастика", false);
        createCard("1984", "Джордж Оруэлл", "Антиутопия", false);
        first.setHighlighted(true);
        refreshCounter();

        ScrollPane scrollPane = new ScrollPane(cardsContainer);
        scrollPane.setFitToWidth(true);
        VBox.setVgrow(scrollPane, Priority.ALWAYS);

        VBox root = new VBox(8, topWrapper, scrollPane);

        Scene scene = new Scene(root, 720, 620);
        scene.getStylesheets().add(
                getClass().getResource("styles.css").toExternalForm()
        );

        stage.setTitle("Электронная библиотека — ЛР №13");
        stage.setScene(scene);
        stage.show();
    }

    private BookCard createCard(String title, String author, String genre, boolean highlighted) {
        BookCard card = new BookCard();
        card.setTitle(title);
        card.setAuthor(author);
        card.setGenre(genre);
        card.setHighlighted(highlighted);

        card.setOnDetails(e -> new Alert(
                Alert.AlertType.INFORMATION,
                "Название: " + card.getTitle()
                        + "\nАвтор: " + card.getAuthor()
                        + "\nЖанр: " + card.getGenre()
                        + "\nВ избранном: " + (card.isHighlighted() ? "Да" : "Нет")
        ).showAndWait());

        card.setOnDelete(e -> {
            allCards.remove(card);
            cardsContainer.getChildren().remove(card);
            refreshCounter();
        });

        allCards.add(card);
        cardsContainer.getChildren().add(card);
        return card;
    }

    private void applyFilter(String query) {
        String q = query == null ? "" : query.trim().toLowerCase();
        cardsContainer.getChildren().clear();
        for (BookCard card : allCards) {
            boolean matches = q.isEmpty()
                    || card.getTitle().toLowerCase().contains(q)
                    || card.getAuthor().toLowerCase().contains(q)
                    || card.getGenre().toLowerCase().contains(q);
            if (matches) {
                cardsContainer.getChildren().add(card);
            }
        }
        refreshCounter();
    }

    private void refreshCounter() {
        long favorites = allCards.stream().filter(BookCard::isHighlighted).count();
        counterLabel.setText(
                "Показано: " + cardsContainer.getChildren().size()
                        + " / Всего: " + allCards.size()
                        + " | Избранных: " + favorites
        );
    }

    public static void main(String[] args) {
        launch(args);
    }
}