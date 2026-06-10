import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.*;
import javafx.scene.text.Text;

/**
 * WasteCollectorView - JavaFX UI for the waste collector dashboard
 */
public class WasteCollectorView extends BorderPane {
    private WasteCollector collector;
    private TableView<PickupRequest> assignedRequestsTable;
    private TableView<PickupRequest> pendingRequestsTable;
    
    public WasteCollectorView(WasteCollector collector) {
        this.collector = collector;
        setPadding(new Insets(20));
        
        // Create header
        VBox headerBox = createHeader();
        
        // Create tab pane for different sections
        TabPane tabPane = new TabPane();
        tabPane.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
        
        // Create tabs
        Tab assignedTab = new Tab("My Assigned Pickups");
        assignedTab.setContent(createAssignedRequestsView());
        
        Tab availableTab = new Tab("Available Requests");
        availableTab.setContent(createPendingRequestsView());
        
        Tab statsTab = new Tab("Collection Stats");
        statsTab.setContent(createStatsView());
        
        tabPane.getTabs().addAll(assignedTab, availableTab, statsTab);
        
        // Set up layout
        setTop(headerBox);
        setCenter(tabPane);
    }
    
    private VBox createHeader() {
        VBox headerBox = new VBox(10);
        headerBox.setPadding(new Insets(0, 0, 20, 0));
        
        HBox titleBox = new HBox();
        titleBox.setAlignment(Pos.CENTER_LEFT);
        
        Text title = new Text("Waste Collector Dashboard");
        title.getStyleClass().add("dashboard-title");
        
        titleBox.getChildren().add(title);
        
        HBox userInfoBox = new HBox(50);
        userInfoBox.setAlignment(Pos.CENTER_LEFT);
        
        Text userInfo = new Text("Welcome, " + collector.getName());
        Button logoutButton = new Button("Logout");
        logoutButton.setOnAction(e -> Main.logout());
        
        userInfoBox.getChildren().addAll(userInfo, logoutButton);
        
        headerBox.getChildren().addAll(titleBox, userInfoBox);
        return headerBox;
    }
    
    private VBox createAssignedRequestsView() {
        VBox requestsBox = new VBox(15);
        requestsBox.setPadding(new Insets(20));
        requestsBox.getStyleClass().add("dashboard-pane");
        
        // Create requests table
        assignedRequestsTable = new TableView<>();
        
        // Create columns
        TableColumn<PickupRequest, Integer> idColumn = new TableColumn<>("ID");
        idColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleIntegerProperty(
                cellData.getValue().getRequestID()).asObject());
        
        TableColumn<PickupRequest, String> dateColumn = new TableColumn<>("Date");
        dateColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(
                cellData.getValue().getFormattedRequestDate()));
        
        TableColumn<PickupRequest, String> residentColumn = new TableColumn<>("Resident");
        residentColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(
                cellData.getValue().getResident().getName()));
        
        TableColumn<PickupRequest, String> addressColumn = new TableColumn<>("Address");
        addressColumn.setCellValueFactory(cellData -> {
            Resident resident = cellData.getValue().getResident();
            return new javafx.beans.property.SimpleStringProperty(
                resident.getAddress() + ", #" + resident.getHouseNumber());
        });
        
        TableColumn<PickupRequest, String> binsColumn = new TableColumn<>("Bins");
        binsColumn.setCellValueFactory(cellData -> {
            PickupRequest request = cellData.getValue();
            return new javafx.beans.property.SimpleStringProperty(
                "R: " + request.getRecyclableBins() + ", NR: " + request.getNonRecyclableBins());
        });
        
        TableColumn<PickupRequest, String> statusColumn = new TableColumn<>("Status");
        statusColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(
                cellData.getValue().getStatus().toString()));
        
        TableColumn<PickupRequest, String> notesColumn = new TableColumn<>("Notes");
        notesColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(
                cellData.getValue().getNotes()));
        
        // Add columns to table
        assignedRequestsTable.getColumns().addAll(idColumn, dateColumn, residentColumn, 
                                                addressColumn, binsColumn, statusColumn, notesColumn);
        
        // Set table data
        updateAssignedRequestsTable();
        
        // Create buttons
        HBox buttonBox = new HBox(10);
        buttonBox.setAlignment(Pos.CENTER_LEFT);
        
        Button completeButton = new Button("Mark as Completed");
        completeButton.setOnAction(e -> handleCompleteRequest());
        
        Button cancelButton = new Button("Cancel Request");
        cancelButton.getStyleClass().add("cancel-button");
        cancelButton.setOnAction(e -> handleCancelRequest());
        
        buttonBox.getChildren().addAll(completeButton, cancelButton);
        
        // Add components to the box
        requestsBox.getChildren().addAll(
            new Label("Your Assigned Pickup Requests:"),
            assignedRequestsTable,
            buttonBox
        );
        
        return requestsBox;
    }
    
    private VBox createPendingRequestsView() {
        VBox pendingBox = new VBox(15);
        pendingBox.setPadding(new Insets(20));
        pendingBox.getStyleClass().add("dashboard-pane");
        
        // Create pending requests table
        pendingRequestsTable = new TableView<>();
        
        // Create columns
        TableColumn<PickupRequest, Integer> idColumn = new TableColumn<>("ID");
        idColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleIntegerProperty(
                cellData.getValue().getRequestID()).asObject());
        
        TableColumn<PickupRequest, String> dateColumn = new TableColumn<>("Date");
        dateColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(
                cellData.getValue().getFormattedRequestDate()));
        
        TableColumn<PickupRequest, String> residentColumn = new TableColumn<>("Resident");
        residentColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(
                cellData.getValue().getResident().getName()));
        
        TableColumn<PickupRequest, String> addressColumn = new TableColumn<>("Address");
        addressColumn.setCellValueFactory(cellData -> {
            Resident resident = cellData.getValue().getResident();
            return new javafx.beans.property.SimpleStringProperty(
                resident.getAddress() + ", #" + resident.getHouseNumber());
        });
        
        TableColumn<PickupRequest, String> binsColumn = new TableColumn<>("Bins");
        binsColumn.setCellValueFactory(cellData -> {
            PickupRequest request = cellData.getValue();
            return new javafx.beans.property.SimpleStringProperty(
                "R: " + request.getRecyclableBins() + ", NR: " + request.getNonRecyclableBins());
        });
        
        TableColumn<PickupRequest, String> notesColumn = new TableColumn<>("Notes");
        notesColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(
                cellData.getValue().getNotes()));
        
        // Add columns to table
        pendingRequestsTable.getColumns().addAll(idColumn, dateColumn, residentColumn, 
                                               addressColumn, binsColumn, notesColumn);
        
        // Set table data
        updatePendingRequestsTable();
        
        // Create button
        Button acceptButton = new Button("Accept Request");
        acceptButton.setOnAction(e -> handleAcceptRequest());
        
        // Add components to the box
        pendingBox.getChildren().addAll(
            new Label("Available Pickup Requests:"),
            pendingRequestsTable,
            acceptButton
        );
        
        return pendingBox;
    }
    
    private VBox createStatsView() {
        VBox statsBox = new VBox(20);
        statsBox.setPadding(new Insets(20));
        statsBox.getStyleClass().add("dashboard-pane");
        
        int totalCollected = WasteCollectorController.getTotalBinsCollected(collector);
        int recyclable = WasteCollectorController.getRecyclableBinsCollected(collector);
        int nonRecyclable = WasteCollectorController.getNonRecyclableBinsCollected(collector);
        
        // Create stats grid
        GridPane statsGrid = new GridPane();
        statsGrid.setHgap(20);
        statsGrid.setVgap(15);
        statsGrid.setPadding(new Insets(20));
        
        // Add stat labels with larger, bold text
        Text totalTitle = new Text("Total Bins Collected:");
        totalTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
        
        Text totalValue = new Text(String.valueOf(totalCollected));
        totalValue.setStyle("-fx-font-size: 24px; -fx-fill: #4CAF50;");
        
        Text recyclableTitle = new Text("Recyclable Bins:");
        recyclableTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
        
        Text recyclableValue = new Text(String.valueOf(recyclable));
        recyclableValue.setStyle("-fx-font-size: 24px; -fx-fill: #2196F3;");
        
        Text nonRecyclableTitle = new Text("Non-Recyclable Bins:");
        nonRecyclableTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
        
        Text nonRecyclableValue = new Text(String.valueOf(nonRecyclable));
        nonRecyclableValue.setStyle("-fx-font-size: 24px; -fx-fill: #FF9800;");
        
        // Add to grid
        statsGrid.add(totalTitle, 0, 0);
        statsGrid.add(totalValue, 1, 0);
        statsGrid.add(recyclableTitle, 0, 1);
        statsGrid.add(recyclableValue, 1, 1);
        statsGrid.add(nonRecyclableTitle, 0, 2);
        statsGrid.add(nonRecyclableValue, 1, 2);
        
        // Add spacing around the grid
        BorderPane borderPane = new BorderPane();
        borderPane.setCenter(statsGrid);
        borderPane.setPadding(new Insets(20));
        
        // Add components to the box
        statsBox.getChildren().addAll(
            new Label("Your Collection Statistics:"),
            borderPane
        );
        
        return statsBox;
    }
    
    private void updateAssignedRequestsTable() {
        assignedRequestsTable.setItems(WasteCollectorController.getAssignedRequestsObservable(collector));
    }
    
    private void updatePendingRequestsTable() {
        pendingRequestsTable.setItems(WasteCollectorController.getPendingRequestsObservable());
    }
    
    private void handleCompleteRequest() {
        PickupRequest selectedRequest = assignedRequestsTable.getSelectionModel().getSelectedItem();
        
        if (selectedRequest == null) {
            Main.showAlert(AlertType.WARNING, "No Selection", 
                          "Please select a request to mark as completed.");
            return;
        }
        
        if (selectedRequest.getStatus() != RequestStatus.ASSIGNED) {
            Main.showAlert(AlertType.ERROR, "Cannot Complete", 
                          "Only assigned requests can be marked as completed.");
            return;
        }
        
        boolean success = WasteCollectorController.completeRequest(collector, selectedRequest);
        
        if (success) {
            updateAssignedRequestsTable();
            Main.showAlert(AlertType.INFORMATION, "Request Completed", 
                          "The pickup request has been marked as completed.");
        } else {
            Main.showAlert(AlertType.ERROR, "Error", 
                          "Could not complete the request.");
        }
    }
    
    private void handleCancelRequest() {
        PickupRequest selectedRequest = assignedRequestsTable.getSelectionModel().getSelectedItem();
        
        if (selectedRequest == null) {
            Main.showAlert(AlertType.WARNING, "No Selection", 
                          "Please select a request to cancel.");
            return;
        }
        
        if (selectedRequest.getStatus() != RequestStatus.ASSIGNED) {
            Main.showAlert(AlertType.ERROR, "Cannot Cancel", 
                          "Only assigned requests can be cancelled.");
            return;
        }
        
        boolean success = WasteCollectorController.cancelRequest(collector, selectedRequest);
        
        if (success) {
            updateAssignedRequestsTable();
            updatePendingRequestsTable();
            Main.showAlert(AlertType.INFORMATION, "Request Cancelled", 
                          "The pickup request has been cancelled.");
        } else {
            Main.showAlert(AlertType.ERROR, "Error", 
                          "Could not cancel the request.");
        }
    }
    
    private void handleAcceptRequest() {
        PickupRequest selectedRequest = pendingRequestsTable.getSelectionModel().getSelectedItem();
        
        if (selectedRequest == null) {
            Main.showAlert(AlertType.WARNING, "No Selection", 
                          "Please select a request to accept.");
            return;
        }
        
        if (selectedRequest.getStatus() != RequestStatus.PENDING) {
            Main.showAlert(AlertType.ERROR, "Cannot Accept", 
                          "Only pending requests can be accepted.");
            return;
        }
        
        boolean success = WasteCollectorController.acceptRequest(collector, selectedRequest);
        
        if (success) {
            updateAssignedRequestsTable();
            updatePendingRequestsTable();
            Main.showAlert(AlertType.INFORMATION, "Request Accepted", 
                          "The pickup request has been assigned to you.");
        } else {
            Main.showAlert(AlertType.ERROR, "Error", 
                          "Could not accept the request.");
        }
    }
}