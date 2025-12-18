package com.loancalc.application;

import com.loancalc.component.*;
import com.loancalc.model.*;
import com.loancalc.model.AmortizationEntry;
import java.util.List;
import com.loancalc.interfaces.ILoanCalculator;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class BankingApp extends Application implements LoanCalculatorListener {

    private LoanCalculator calculator;
    private TextField principalField;
    private TextField rateField;
    private TextField termField;
    private Label monthlyPaymentLabel;
    private Label totalInterestLabel;
    private Label totalPaymentLabel;
    private TableView<AmortizationEntry> scheduleTable;
    private TextArea statusArea;

    @Override
    public void start(Stage primaryStage) {
        // Initialize component
        calculator = new LoanCalculator();
        calculator.addEventListener(this);

        // Create UI
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(20));

        // Top: Title
        Label titleLabel = new Label("Bank Loan Calculator");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        HBox titleBox = new HBox(titleLabel);
        titleBox.setAlignment(Pos.CENTER);
        titleBox.setPadding(new Insets(0, 0, 20, 0));
        root.setTop(titleBox);

        // Center: Input form and results
        VBox centerBox = new VBox(15);
        centerBox.setPadding(new Insets(10));

        // Input section
        GridPane inputGrid = new GridPane();
        inputGrid.setHgap(10);
        inputGrid.setVgap(10);
        inputGrid.setStyle("-fx-border-color: #ccc; -fx-border-width: 1; -fx-padding: 15;");

        Label inputTitle = new Label("Loan Details");
        inputTitle.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        inputGrid.add(inputTitle, 0, 0, 2, 1);

        inputGrid.add(new Label("Principal Amount ($):"), 0, 1);
        principalField = new TextField();
        principalField.setPromptText("e.g., 200000");
        inputGrid.add(principalField, 1, 1);

        inputGrid.add(new Label("Annual Interest Rate (%):"), 0, 2);
        rateField = new TextField();
        rateField.setPromptText("e.g., 5.5");
        inputGrid.add(rateField, 1, 2);

        inputGrid.add(new Label("Loan Term (months):"), 0, 3);
        termField = new TextField();
        termField.setPromptText("e.g., 360 for 30 years");
        inputGrid.add(termField, 1, 3);

        Button calculateBtn = new Button("Calculate");
        calculateBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-weight: bold;");
        calculateBtn.setOnAction(e -> performCalculation());

        Button clearBtn = new Button("Clear");
        clearBtn.setStyle("-fx-background-color: #f44336; -fx-text-fill: white; -fx-font-weight: bold;");
        clearBtn.setOnAction(e -> clearFields());

        HBox buttonBox = new HBox(10, calculateBtn, clearBtn);
        inputGrid.add(buttonBox, 0, 4, 2, 1);

        // Results section
        GridPane resultsGrid = new GridPane();
        resultsGrid.setHgap(10);
        resultsGrid.setVgap(10);
        resultsGrid.setStyle("-fx-border-color: #ccc; -fx-border-width: 1; -fx-padding: 15;");

        Label resultsTitle = new Label("Calculation Results");
        resultsTitle.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        resultsGrid.add(resultsTitle, 0, 0, 2, 1);

        resultsGrid.add(new Label("Monthly Payment:"), 0, 1);
        monthlyPaymentLabel = new Label("$0.00");
        monthlyPaymentLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14;");
        resultsGrid.add(monthlyPaymentLabel, 1, 1);

        resultsGrid.add(new Label("Total Interest:"), 0, 2);
        totalInterestLabel = new Label("$0.00");
        totalInterestLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14;");
        resultsGrid.add(totalInterestLabel, 1, 2);

        resultsGrid.add(new Label("Total Payment:"), 0, 3);
        totalPaymentLabel = new Label("$0.00");
        totalPaymentLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14;");
        resultsGrid.add(totalPaymentLabel, 1, 3);

        Button scheduleBtn = new Button("View Amortization Schedule");
        scheduleBtn.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white;");
        scheduleBtn.setOnAction(e -> showAmortizationSchedule());
        resultsGrid.add(scheduleBtn, 0, 4, 2, 1);

        centerBox.getChildren().addAll(inputGrid, resultsGrid);
        root.setCenter(centerBox);

        // Bottom: Status area
        statusArea = new TextArea();
        statusArea.setEditable(false);
        statusArea.setPrefRowCount(3);
        statusArea.setStyle("-fx-border-color: #ccc;");
        statusArea.setText("Ready. Enter loan details and click Calculate.");
        root.setBottom(statusArea);

        // Create scene
        Scene scene = new Scene(root, 600, 550);
        primaryStage.setTitle("Banking Application - Loan Calculator Component");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void performCalculation() {
        try {
            double principal = Double.parseDouble(principalField.getText());
            double rate = Double.parseDouble(rateField.getText());
            int term = Integer.parseInt(termField.getText());

            LoanDetails details = calculator.calculateLoan(principal, rate, term);

            monthlyPaymentLabel.setText(String.format("$%.2f", details.getMonthlyPayment()));
            totalInterestLabel.setText(String.format("$%.2f", details.getTotalInterest()));
            totalPaymentLabel.setText(String.format("$%.2f", details.getTotalPayment()));

        } catch (NumberFormatException e) {
            statusArea.setText("ERROR: Please enter valid numbers in all fields.");
            statusArea.setStyle("-fx-text-fill: red;");
        } catch (IllegalArgumentException e) {
            statusArea.setText("VALIDATION ERROR: " + e.getMessage());
            statusArea.setStyle("-fx-text-fill: red;");
        }
    }

    private void showAmortizationSchedule() {
        try {
            List<AmortizationEntry> schedule = calculator.getFullAmortizationSchedule();

            Stage scheduleStage = new Stage();
            scheduleStage.setTitle("Amortization Schedule");

            scheduleTable = new TableView<>();

            TableColumn<AmortizationEntry, Integer> monthCol = new TableColumn<>("Month");
            monthCol.setCellValueFactory(new PropertyValueFactory<>("month"));

            TableColumn<AmortizationEntry, Double> paymentCol = new TableColumn<>("Payment");
            paymentCol.setCellValueFactory(new PropertyValueFactory<>("payment"));

            TableColumn<AmortizationEntry, Double> principalCol = new TableColumn<>("Principal");
            principalCol.setCellValueFactory(new PropertyValueFactory<>("principalPayment"));

            TableColumn<AmortizationEntry, Double> interestCol = new TableColumn<>("Interest");
            interestCol.setCellValueFactory(new PropertyValueFactory<>("interestPayment"));

            TableColumn<AmortizationEntry, Double> balanceCol = new TableColumn<>("Balance");
            balanceCol.setCellValueFactory(new PropertyValueFactory<>("remainingBalance"));

            scheduleTable.getColumns().addAll(monthCol, paymentCol, principalCol, interestCol, balanceCol);
            scheduleTable.getItems().addAll(schedule);

            Scene scene = new Scene(new BorderPane(scheduleTable), 700, 500);
            scheduleStage.setScene(scene);
            scheduleStage.show();

        } catch (IllegalStateException e) {
            statusArea.setText("ERROR: " + e.getMessage());
            statusArea.setStyle("-fx-text-fill: red;");
        }
    }

    private void clearFields() {
        principalField.clear();
        rateField.clear();
        termField.clear();
        monthlyPaymentLabel.setText("$0.00");
        totalInterestLabel.setText("$0.00");
        totalPaymentLabel.setText("$0.00");
        statusArea.setText("Fields cleared. Ready for new calculation.");
        statusArea.setStyle("-fx-text-fill: black;");
    }

    // Event handlers
    @Override
    public void onCalculationComplete(LoanCalculatorEvent event) {
        statusArea.setText("SUCCESS: " + event.getMessage());
        statusArea.setStyle("-fx-text-fill: green;");
    }

    @Override
    public void onValidationError(LoanCalculatorEvent event) {
        statusArea.setText("VALIDATION ERROR: " + event.getMessage());
        statusArea.setStyle("-fx-text-fill: red;");
    }

    @Override
    public void onPaymentScheduleGenerated(LoanCalculatorEvent event) {
        statusArea.setText("SUCCESS: " + event.getMessage());
        statusArea.setStyle("-fx-text-fill: green;");
    }

    public static void main(String[] args) {
        launch(args);
    }
}