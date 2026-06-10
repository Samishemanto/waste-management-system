import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.*;
import javafx.scene.text.Text;

/**
 * ResidentView - JavaFX UI for the resident dashboard
 */
public class ResidentView extends BorderPane {
    private Resident resident;
    private TableView<PickupRequest> requestsTable;
    
    public ResidentView(Resident resident) {
        this.resident = resident;
        setPadding(new Insets(20));
        
        // Create header
        VBox headerBox = createHeader();
        
        // Create tab pane for different sections
        TabPane tabPane = new TabPane();
        tabPane.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
        
        // Create tabs
        Tab requestsTab = new Tab("My Requests");
        requestsTab.setContent(createRequestsView());
        
        Tab newRequestTab = new Tab("New Request");
        newRequestTab.setContent(createNewRequestView());
        
        Tab paymentHistoryTab = new Tab("Payment History");
        paymentHistoryTab.setContent(createPaymentHistoryView());
        
        tabPane.getTabs().addAll(requestsTab, newRequestTab, paymentHistoryTab);
        
        // Set up layout
        setTop(headerBox);
        setCenter(tabPane);
    }
    
    private VBox createHeader() {
        VBox headerBox = new VBox(10);
        headerBox.setPadding(new Insets(0, 0, 20, 0));
        
        HBox titleBox = new HBox();
        titleBox.setAlignment(Pos.CENTER_LEFT);
        
        Text title = new Text("Resident Dashboard");
        title.getStyleClass().add("dashboard-title");
        
        titleBox.getChildren().add(title);
        
        HBox userInfoBox = new HBox(50);
        userInfoBox.setAlignment(Pos.CENTER_LEFT);
        
        Text userInfo = new Text("Welcome, " + resident.getName());
        Button logoutButton = new Button("Logout");
        logoutButton.setOnAction(e -> Main.logout());
        
        userInfoBox.getChildren().addAll(userInfo, logoutButton);
        
        headerBox.getChildren().addAll(titleBox, userInfoBox);
        return headerBox;
    }
    
    private VBox createRequestsView() {
        VBox requestsBox = new VBox(15);
        requestsBox.setPadding(new Insets(20));
        requestsBox.getStyleClass().add("dashboard-pane");
        
        // Create requests table
        requestsTable = new TableView<>();
        
        // Create columns
        TableColumn<PickupRequest, Integer> idColumn = new TableColumn<>("ID");
        idColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleIntegerProperty(
                cellData.getValue().getRequestID()).asObject());
        
        TableColumn<PickupRequest, String> dateColumn = new TableColumn<>("Date");
        dateColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(
                cellData.getValue().getFormattedRequestDate()));
        
        TableColumn<PickupRequest, String> statusColumn = new TableColumn<>("Status");
        statusColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(
                cellData.getValue().getStatus().toString()));
        
        TableColumn<PickupRequest, String> binsColumn = new TableColumn<>("Bins");
        binsColumn.setCellValueFactory(cellData -> {
            PickupRequest request = cellData.getValue();
            return new javafx.beans.property.SimpleStringProperty(
                "R: " + request.getRecyclableBins() + ", NR: " + request.getNonRecyclableBins());
        });
        
        TableColumn<PickupRequest, String> costColumn = new TableColumn<>("Cost");
        costColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(
                "£" + cellData.getValue().getCost()));
        
        // Add columns to table
        requestsTable.getColumns().addAll(idColumn, dateColumn, statusColumn, binsColumn, costColumn);
        
        // Set table data
        updateRequestsTable();
        
        // Create buttons
        HBox buttonBox = new HBox(10);
        buttonBox.setAlignment(Pos.CENTER_LEFT);
        
        Button cancelButton = new Button("Cancel Request");
        cancelButton.getStyleClass().add("cancel-button");
        cancelButton.setOnAction(e -> handleCancelRequest());
        
        Button reviewButton = new Button("Submit Review");
        reviewButton.setOnAction(e -> handleSubmitReview());
        
        buttonBox.getChildren().addAll(cancelButton, reviewButton);
        
        // Add components to the box
        requestsBox.getChildren().addAll(
            new Label("Your Pickup Requests:"),
            requestsTable,
            buttonBox
        );
        
        return requestsBox;
    }
    
    private VBox createNewRequestView() {
        VBox newRequestBox = new VBox(15);
        newRequestBox.setPadding(new Insets(20));
        newRequestBox.getStyleClass().add("dashboard-pane");
        
        // Create form fields
        TextField recyclableBinsField = new TextField();
        recyclableBinsField.setPromptText("Number of recyclable bins");
        recyclableBinsField.setPrefWidth(200);
        
        TextField nonRecyclableBinsField = new TextField();
        nonRecyclableBinsField.setPromptText("Number of non-recyclable bins");
        nonRecyclableBinsField.setPrefWidth(200);
        
        TextArea notesField = new TextArea();
        notesField.setPromptText("Additional notes for the waste collector");
        notesField.setPrefRowCount(4);
        notesField.setWrapText(true);
        
        // Create price calculation
        HBox priceBox = new HBox(20);
        priceBox.setAlignment(Pos.CENTER_LEFT);
        
        Text priceLabel = new Text("Total Cost: £0.00");
        
        // Update price when bin counts change
        recyclableBinsField.textProperty().addListener((obs, oldVal, newVal) -> {
            updatePrice(priceLabel, recyclableBinsField, nonRecyclableBinsField);
        });
        
        nonRecyclableBinsField.textProperty().addListener((obs, oldVal, newVal) -> {
            updatePrice(priceLabel, recyclableBinsField, nonRecyclableBinsField);
        });
        
        priceBox.getChildren().add(priceLabel);
        
        // Create submit button
        Button submitButton = new Button("Submit Request");
        submitButton.setOnAction(e -> {
            try {
                int recyclableBins = Integer.parseInt(recyclableBinsField.getText().trim());
                int nonRecyclableBins = Integer.parseInt(nonRecyclableBinsField.getText().trim());
                String notes = notesField.getText().trim();
                
                if (recyclableBins <= 0 && nonRecyclableBins <= 0) {
                    Main.showAlert(AlertType.ERROR, "Invalid Request", 
                                  "You must request at least one bin.");
                    return;
                }
                
                ResidentController.createPickupRequest(resident, recyclableBins, nonRecyclableBins, notes);
                
                // Clear the form
                recyclableBinsField.clear();
                nonRecyclableBinsField.clear();
                notesField.clear();
                
                // Update the table
                updateRequestsTable();
                
                Main.showAlert(AlertType.INFORMATION, "Request Submitted", 
                              "Your pickup request has been submitted successfully.");
                
            } catch (NumberFormatException ex) {
                Main.showAlert(AlertType.ERROR, "Invalid Input", 
                              "Please enter valid numbers for bins.");
            }
        });
        
        // Add cost information
        VBox infoBox = new VBox(5);
        infoBox.getChildren().addAll(
            new Label("Cost Information:"),
            new Label("• Recyclable bins: £10 each"),
            new Label("• Non-recyclable bins: £15 each")
        );
        
        // Add components to the box
        newRequestBox.getChildren().addAll(
            new Label("Request Waste Pickup:"),
            new Label("Number of Recyclable Bins:"),
            recyclableBinsField,
            new Label("Number of Non-Recyclable Bins:"),
            nonRecyclableBinsField,
            new Label("Additional Notes:"),
            notesField,
            infoBox,
            priceBox,
            submitButton
        );
        
        return newRequestBox;
    }
    
    private VBox createPaymentHistoryView() {
        VBox paymentBox = new VBox(15);
        paymentBox.setPadding(new Insets(20));
        paymentBox.getStyleClass().add("dashboard-pane");
        
        // Create payment history table
        TableView<PickupRequest> paymentTable = new TableView<>();
        
        // Create columns
        TableColumn<PickupRequest, Integer> idColumn = new TableColumn<>("Request ID");
        idColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleIntegerProperty(
                cellData.getValue().getRequestID()).asObject());
        
        TableColumn<PickupRequest, String> dateColumn = new TableColumn<>("Date");
        dateColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(
                cellData.getValue().getFormattedRequestDate()));
        
        TableColumn<PickupRequest, String> statusColumn = new TableColumn<>("Status");
        statusColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(
                cellData.getValue().getStatus().toString()));
        
        TableColumn<PickupRequest, String> detailsColumn = new TableColumn<>("Details");
        detailsColumn.setCellValueFactory(cellData -> {
            PickupRequest request = cellData.getValue();
            return new javafx.beans.property.SimpleStringProperty(
                "R: " + request.getRecyclableBins() + ", NR: " + request.getNonRecyclableBins());
        });
        
        TableColumn<PickupRequest, String> costColumn = new TableColumn<>("Amount");
        costColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(
                "£" + cellData.getValue().getCost()));
        
        // Add columns to table
        paymentTable.getColumns().addAll(idColumn, dateColumn, statusColumn, detailsColumn, costColumn);
        
        // Set table data
        paymentTable.setItems(FXCollections.observableArrayList(
            ResidentController.getPickupRequests(resident)));
        
        // Create summary section
        HBox summaryBox = new HBox(30);
        summaryBox.setAlignment(Pos.CENTER_LEFT);
        
        Text totalSpent = new Text("Total Spent: £" + 
            String.format("%.2f", ResidentController.getTotalSpent(resident)));
        totalSpent.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
        
        summaryBox.getChildren().add(totalSpent);
        
        // Add components to the box
        paymentBox.getChildren().addAll(
            new Label("Payment History:"),
            paymentTable,
            summaryBox
        );
        
        return paymentBox;
    }
    
    private void updatePrice(Text priceLabel, TextField recyclableBinsField, TextField nonRecyclableBinsField) {
        try {
            int recyclableBins = 0;
            int nonRecyclableBins = 0;
            
            if (!recyclableBinsField.getText().trim().isEmpty()) {
                recyclableBins = Integer.parseInt(recyclableBinsField.getText().trim());
            }
            
            if (!nonRecyclableBinsField.getText().trim().isEmpty()) {
                nonRecyclableBins = Integer.parseInt(nonRecyclableBinsField.getText().trim());
            }
            
            double price = ResidentController.calculateCost(recyclableBins, nonRecyclableBins);
            priceLabel.setText("Total Cost: £" + String.format("%.2f", price));
            
        } catch (NumberFormatException e) {
            priceLabel.setText("Total Cost: £0.00");
        }
    }
    
    private void updateRequestsTable() {
        requestsTable.setItems(FXCollections.observableArrayList(
            ResidentController.getPickupRequests(resident)));
    }
    
    private void handleCancelRequest() {
        PickupRequest selectedRequest = requestsTable.getSelectionModel().getSelectedItem();
        
        if (selectedRequest == null) {
            Main.showAlert(AlertType.WARNING, "No Selection", 
                          "Please select a request to cancel.");
            return;
        }
        
        if (selectedRequest.getStatus() != RequestStatus.PENDING) {
            Main.showAlert(AlertType.ERROR, "Cannot Cancel", 
                          "Only pending requests can be cancelled.");
            return;
        }
        
        boolean success = ResidentController.cancelPickupRequest(resident, selectedRequest);
        
        if (success) {
            updateRequestsTable();
            Main.showAlert(AlertType.INFORMATION, "Request Cancelled", 
                          "Your pickup request has been cancelled.");
        } else {
            Main.showAlert(AlertType.ERROR, "Error", 
                          "Could not cancel the request.");
        }
    }
    
    private void handleSubmitReview() {
        PickupRequest selectedRequest = requestsTable.getSelectionModel().getSelectedItem();
        
        if (selectedRequest == null) {
            Main.showAlert(AlertType.WARNING, "No Selection", 
                          "Please select a completed request to review.");
            return;
        }
        
        if (selectedRequest.getStatus() != RequestStatus.COMPLETED) {
            Main.showAlert(AlertType.ERROR, "Cannot Review", 
                          "Only completed requests can be reviewed.");
            return;
        }
        
        // Create a dialog for review
        Dialog<Review> dialog = new Dialog<>();
        dialog.setTitle("Submit Review");
        dialog.setHeaderText("Please rate the service for request #" + selectedRequest.getRequestID());
        
        // Set the button types
        ButtonType submitButtonType = new ButtonType("Submit", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(submitButtonType, ButtonType.CANCEL);
        
        // Create the review form
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 150, 10, 10));
        
        ComboBox<Integer> ratingComboBox = new ComboBox<>();
        ratingComboBox.getItems().addAll(1, 2, 3, 4, 5);
        ratingComboBox.setValue(5); // Default to 5 stars
        
        TextArea commentField = new TextArea();
        commentField.setPromptText("Enter your comments");
        commentField.setPrefRowCount(4);
        commentField.setWrapText(true);
        
        grid.add(new Label("Rating (1-5 stars):"), 0, 0);
        grid.add(ratingComboBox, 1, 0);
        grid.add(new Label("Comments:"), 0, 1);
        grid.add(commentField, 1, 1);
        
        dialog.getDialogPane().setContent(grid);
        
        // Convert the result when the submit button is clicked
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == submitButtonType) {
                int rating = ratingComboBox.getValue();
                String comment = commentField.getText().trim();
                
                if (comment.isEmpty()) {
                    Main.showAlert(AlertType.ERROR, "Invalid Review", 
                                  "Please enter a comment.");
                    return null;
                }
                
                return ResidentController.submitReview(resident, selectedRequest, rating, comment);
            }
            return null;
        });
        
        // Show the dialog and process the result
        dialog.showAndWait().ifPresent(review -> {
            if (review != null) {
                Main.showAlert(AlertType.INFORMATION, "Review Submitted", 
                              "Your review has been submitted successfully.");
            }
        });
    }
}