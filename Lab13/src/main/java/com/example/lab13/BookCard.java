package com.example.lab13;

import java.io.IOException;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class BookCard extends VBox {

    @FXML private Label titleLabel;
    @FXML private Label authorLabel;
    @FXML private Label genreBadge;

    private final StringProperty title =
            new SimpleStringProperty(this, "title", "");
    private final StringProperty author =
            new SimpleStringProperty(this, "author", "");
    private final StringProperty genre =
            new SimpleStringProperty(this, "genre", "");
    private final BooleanProperty highlighted =
            new SimpleBooleanProperty(this, "highlighted", false);

    private final ObjectProperty<EventHandler<ActionEvent>> onDetails =
            new SimpleObjectProperty<>(this, "onDetails");
    private final ObjectProperty<EventHandler<ActionEvent>> onDelete =
            new SimpleObjectProperty<>(this, "onDelete");
    private final ObjectProperty<EventHandler<ActionEvent>> onHighlightToggle =
            new SimpleObjectProperty<>(this, "onHighlightToggle");

    public BookCard() {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("book-card.fxml"));
        loader.setRoot(this);
        loader.setController(this);
        try {
            loader.load();
        } catch (IOException ex) {
            throw new IllegalStateException("Не удалось загрузить карточку книги", ex);
        }

        titleLabel.textProperty().bind(title);
        authorLabel.textProperty().bind(author.concat("").map(a -> "Автор: " + a));
        genreBadge.textProperty().bind(genre);

        highlighted.addListener((obs, oldVal, newVal) -> updateHighlightStyle(Boolean.TRUE.equals(newVal)));
        updateHighlightStyle(highlighted.get());
    }

    private void updateHighlightStyle(boolean active) {
        if (active) {
            if (!getStyleClass().contains("highlighted")) {
                getStyleClass().add("highlighted");
            }
        } else {
            getStyleClass().remove("highlighted");
        }
    }

    public void setTitle(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Название книги не может быть пустым");
        }
        title.set(value.trim());
    }

    public String getTitle() {
        return title.get();
    }

    public StringProperty titleProperty() {
        return title;
    }

    public void setAuthor(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Автор книги не может быть пустым");
        }
        author.set(value.trim());
    }

    public String getAuthor() {
        return author.get();
    }

    public StringProperty authorProperty() {
        return author;
    }

    public void setGenre(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Жанр книги не может быть пустым");
        }
        genre.set(value.trim());
    }

    public String getGenre() {
        return genre.get();
    }

    public StringProperty genreProperty() {
        return genre;
    }

    public void setHighlighted(boolean value) {
        highlighted.set(value);
    }

    public boolean isHighlighted() {
        return highlighted.get();
    }

    public BooleanProperty highlightedProperty() {
        return highlighted;
    }

    public void setOnDetails(EventHandler<ActionEvent> handler) {
        onDetails.set(handler);
    }

    public ObjectProperty<EventHandler<ActionEvent>> onDetailsProperty() {
        return onDetails;
    }

    public void setOnDelete(EventHandler<ActionEvent> handler) {
        onDelete.set(handler);
    }

    public ObjectProperty<EventHandler<ActionEvent>> onDeleteProperty() {
        return onDelete;
    }

    public void setOnHighlightToggle(EventHandler<ActionEvent> handler) {
        onHighlightToggle.set(handler);
    }

    public ObjectProperty<EventHandler<ActionEvent>> onHighlightToggleProperty() {
        return onHighlightToggle;
    }

    @FXML
    private void handleDetails(ActionEvent event) {
        EventHandler<ActionEvent> handler = onDetails.get();
        if (handler != null) {
            handler.handle(event);
        }
    }

    @FXML
    private void handleToggleHighlight(ActionEvent event) {
        setHighlighted(!isHighlighted());
        EventHandler<ActionEvent> handler = onHighlightToggle.get();
        if (handler != null) {
            handler.handle(event);
        }
    }

    @FXML
    private void handleDelete(ActionEvent event) {
        EventHandler<ActionEvent> handler = onDelete.get();
        if (handler != null) {
            handler.handle(event);
        }
    }
}