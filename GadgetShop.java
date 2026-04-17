import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import java.util.ArrayList;

public class GadgetShop extends Application {

    private ArrayList<Gadget> gadgets = new ArrayList<>();

    // TEXT FIELDS
    private TextField modelField = new TextField();
    private TextField priceField = new TextField();
    private TextField weightField = new TextField();
    private TextField sizeField = new TextField();
    private TextField creditField = new TextField();
    private TextField memoryField = new TextField();
    private TextField phoneField = new TextField();
    private TextField durationField = new TextField();
    private TextField downloadField = new TextField();
    private TextField displayField = new TextField();

    @Override
    public void start(Stage stage) {

        GridPane grid = new GridPane();
        grid.setHgap(5);
        grid.setVgap(5);

        // LABELS + FIELDS
        grid.add(new Label("Model"), 0, 0); grid.add(modelField, 1, 0);
        grid.add(new Label("Price"), 0, 1); grid.add(priceField, 1, 1);
        grid.add(new Label("Weight"), 0, 2); grid.add(weightField, 1, 2);
        grid.add(new Label("Size"), 0, 3); grid.add(sizeField, 1, 3);
        grid.add(new Label("Credit"), 0, 4); grid.add(creditField, 1, 4);
        grid.add(new Label("Memory"), 0, 5); grid.add(memoryField, 1, 5);
        grid.add(new Label("Phone"), 0, 6); grid.add(phoneField, 1, 6);
        grid.add(new Label("Duration"), 0, 7); grid.add(durationField, 1, 7);
        grid.add(new Label("Download Size"), 0, 8); grid.add(downloadField, 1, 8);
        grid.add(new Label("Display No"), 0, 9); grid.add(displayField, 1, 9);

        // BUTTONS
        Button addMobile = new Button("Add Mobile");
        Button addMP3 = new Button("Add MP3");
        Button clear = new Button("Clear");
        Button displayAll = new Button("Display All");
        Button call = new Button("Make Call");
        Button download = new Button("Download Music");

        grid.add(addMobile, 0, 10);
        grid.add(addMP3, 1, 10);
        grid.add(clear, 0, 11);
        grid.add(displayAll, 1, 11);
        grid.add(call, 0, 12);
        grid.add(download, 1, 12);

        // BUTTON ACTIONS
        addMobile.setOnAction(e -> addMobile());
        addMP3.setOnAction(e -> addMP3());
        clear.setOnAction(e -> clearFields());
        displayAll.setOnAction(e -> displayAll());
        call.setOnAction(e -> makeCall());
        download.setOnAction(e -> downloadMusic());

        stage.setScene(new Scene(grid, 400, 500));
        stage.setTitle("Gadget Shop");
        stage.show();
    }

    // INPUT METHODS (with try/catch)
    private double getPrice() {
        try { return Double.parseDouble(priceField.getText()); }
        catch (Exception e) { error("Invalid price"); return 0; }
    }

    private int getWeight() {
        try { return Integer.parseInt(weightField.getText()); }
        catch (Exception e) { error("Invalid weight"); return 0; }
    }

    private int getCredit() {
        try { return Integer.parseInt(creditField.getText()); }
        catch (Exception e) { error("Invalid credit"); return 0; }
    }

    private int getMemory() {
        try { return Integer.parseInt(memoryField.getText()); }
        catch (Exception e) { error("Invalid memory"); return 0; }
    }

    private int getDuration() {
        try { return Integer.parseInt(durationField.getText()); }
        catch (Exception e) { error("Invalid duration"); return 0; }
    }

    private int getDownloadSize() {
        try { return Integer.parseInt(downloadField.getText()); }
        catch (Exception e) { error("Invalid download size"); return 0; }
    }

    private int getDisplayNumber() {
        try {
            int num = Integer.parseInt(displayField.getText());
            if (num >= 0 && num < gadgets.size()) return num;
            else error("Index out of range");
        } catch (Exception e) {
            error("Display must be integer");
        }
        return -1;
    }

    // BUTTON METHODS
    private void addMobile() {
        gadgets.add(new Mobile(
                modelField.getText(),
                getPrice(),
                getWeight(),
                sizeField.getText(),
                getCredit()
        ));
    }

    private void addMP3() {
        gadgets.add(new MP3(
                modelField.getText(),
                getPrice(),
                getWeight(),
                sizeField.getText(),
                getMemory()
        ));
    }

    private void displayAll() {
        for (int i = 0; i < gadgets.size(); i++) {
            System.out.println("Index: " + i);
            gadgets.get(i).display();
        }
    }

    private void makeCall() {
        int index = getDisplayNumber();
        if (index != -1 && gadgets.get(index) instanceof Mobile) {
            ((Mobile) gadgets.get(index))
                    .makeCall(phoneField.getText(), getDuration());
        } else {
            error("Not a mobile");
        }
    }

    private void downloadMusic() {
        int index = getDisplayNumber();
        if (index != -1 && gadgets.get(index) instanceof MP3) {
            ((MP3) gadgets.get(index))
                    .downloadMusic(getDownloadSize());
        } else {
            error("Not an MP3");
        }
    }

    private void clearFields() {
        modelField.clear();
        priceField.clear();
        weightField.clear();
        sizeField.clear();
        creditField.clear();
        memoryField.clear();
        phoneField.clear();
        durationField.clear();
        downloadField.clear();
        displayField.clear();
    }

    // ERROR DIALOG
    private void error(String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setContentText(msg);
        alert.show();
    }

    public static void main(String[] args) {
        launch();
    }
}