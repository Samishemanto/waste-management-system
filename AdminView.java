import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.*;
import javafx.scene.text.Text;

/**
 * AdminView - JavaFX UI for the admin dashboard
 */
public class AdminView extends BorderPane {
    private Admin admin;
    private TableView<Resident> residentsTable;
    private TableView<WasteCollector> collectorsTable;
    private TableView<PickupRequest> requestsTable;
    private TableView<Review> reviewsTable;
    
    public AdminView(Admin admin) {
        this.admin = admin;
        setPadding(new Insets(20));
        
        // Create header
        VBox headerBox = createHeader();
        
        // Create tab pane for different sections
        TabPane tabPane = new TabPane();
        tabPane.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
        
        // Create tabs
        Tab dashboardTab = new Tab("Dashboard");
        dashboardTab.setContent(createDashboardView());
        
        Tab residentsTab = new Tab("Residents");
        residentsTab.setContent(createResidentsView());
        
        Tab collectorsTab = new Tab("Waste Collectors");
        collectorsTab.setContent(createCollectorsView());
        
        Tab requestsTab = new Tab("Pickup Requests");
        requestsTab.setContent(createRequestsView());
        
        Tab reviewsTab = new Tab("Reviews");
        reviewsTab.setContent(createReviewsView());
        
        tabPane.getTabs().addAll(dashboardTab, residentsTab, collectorsTab, requestsTab, reviewsTab);
        
        // Set up layout
        setTop(headerBox);
        setCenter(tabPane);
    }
    
    private VBox createHeader() {
        VBox headerBox = new VBox(10);
        headerBox.setPadding(new Insets(0, 0, 20, 0));
        
        HBox titleBox = new HBox();
        titleBox.setAlignment(Pos.CENTER_LEFT);
        
        Text title = new Text("Admin Dashboard");
        title.getStyleClass().add("dashboard-title");
        
        titleBox.getChildren().add(title);
        
        HBox userInfoBox = new HBox(50);
        userInfoBox.setAlignment(Pos.CENTER_LEFT);
        
        Text userInfo = new Text("Welcome, Admin");
        Button logoutButton = new Button("Logout");
        logoutButton.setOnAction(e -> Main.logout());
        
        userInfoBox.getChildren().addAll(userInfo, logoutButton);
        
        headerBox.getChildren().addAll(titleBox, userInfoBox);
        return headerBox;
    }
    
    private VBox createDashboardView() {
        VBox dashboardBox = new VBox(30);
        dashboardBox.setPadding(new Insets(20));
        dashboardBox.getStyleClass().add("dashboard-pane");
        
        // Create stats grid
        GridPane statsGrid = new GridPane();
        statsGrid.setHgap(40);
        statsGrid.setVgap(20);
        statsGrid.setPadding(new Insets(20));
        
        // Get statistics
        int totalResidents = AdminController.getAllResidents(admin).size();
        int totalCollectors = AdminController.getAllWasteCollectors(admin).size();
        int totalRequests = AdminController.getAllPickupRequests(admin).size();
        int totalRecyclableBins = AdminController.getTotalRecyclableBinsCollected(admin);
        int totalNonRecyclableBins = AdminController.getTotalNonRecyclableBinsCollected(admin);
        double totalEarnings = AdminController.getTotalEarnings(admin);
        
        // Create stat labels with larger, bold text
        Text residentsTitle = new Text("Total Residents:");
        residentsTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
        
        Text residentsValue = new Text(String.valueOf(totalResidents));
        residentsValue.setStyle("-fx-font-size: 24px; -fx-fill: #2196F3;");
        
        Text collectorsTitle = new Text("Total Waste Collectors:");
        collectorsTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
        
        Text collectorsValue = new Text(String.valueOf(totalCollectors));
        collectorsValue.setStyle("-fx-font-size: 24px; -fx-fill: #2196F3;");
        
        Text requestsTitle = new Text("Total Pickup Requests:");
        requestsTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
        
        Text requestsValue = new Text(String.valueOf(totalRequests));
        requestsValue.setStyle("-fx-font-size: 24px; -fx-fill: #2196F3;");
        
        Text recyclableTitle = new Text("Recyclable Bins Collected:");
        recyclableTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
        
        Text recyclableValue = new Text(String.valueOf(totalRecyclableBins));
        recyclableValue.setStyle("-fx-font-size: 24px; -fx-fill: #4CAF50;");
        
        Text nonRecyclableTitle = new Text("Non-Recyclable Bins Collected:");
        nonRecyclableTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
        
        Text nonRecyclableValue = new Text(String.valueOf(totalNonRecyclableBins));
        nonRecyclableValue.setStyle("-fx-font-size: 24px; -fx-fill: #FF9800;");
        
        Text earningsTitle = new Text("Total Earnings:");
        earningsTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
        
        Text earningsValue = new Text("£" + String.format("%.2f", totalEarnings));
        earningsValue.setStyle("-fx-font-size: 24px; -fx-fill: #4CAF50;");
        
        // Add to grid
        statsGrid.add(residentsTitle, 0, 0);
        statsGrid.add(residentsValue, 1, 0);
        statsGrid.add(collectorsTitle, 0, 1);
        statsGrid.add(collectorsValue, 1, 1);
        statsGrid.add(requestsTitle, 0, 2);
        statsGrid.add(requestsValue, 1, 2);
        statsGrid.add(recyclableTitle, 2, 0);
        statsGrid.add(recyclableValue, 3, 0);
        statsGrid.add(nonRecyclableTitle, 2, 1);
        statsGrid.add(nonRecyclableValue, 3, 1);
        statsGrid.add(earningsTitle, 2, 2);
        statsGrid.add(earningsValue, 3, 2);
        
        // Add components to the box
        dashboardBox.getChildren().addAll(
            new Text("System Overview:"),
            statsGrid
        );
        
        return dashboardBox;
    }
    
    private VBox createResidentsView() {
        VBox residentsBox = new VBox(15);
        residentsBox.setPadding(new Insets(20));
        residentsBox.getStyleClass().add("dashboard-pane");
        
        // Create residents table
        residentsTable = new TableView<>();
        
        // Create columns
        TableColumn<Resident, Integer> idColumn = new TableColumn<>("ID");
        idColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleIntegerProperty(
                cellData.getValue().getUserID()).asObject());
        
        TableColumn<Resident, String> nameColumn = new TableColumn<>("Name");
        nameColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(
                cellData.getValue().getName()));
        
        TableColumn<Resident, String> emailColumn = new TableColumn<>("Email");
        emailColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(
                cellData.getValue().getEmail()));
        
        TableColumn<Resident, String> phoneColumn = new TableColumn<>("Phone");
        phoneColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(
                cellData.getValue().getPhoneNumber()));
        
        TableColumn<Resident, String> addressColumn = new TableColumn<>("Address");
        addressColumn.setCellValueFactory(cellData -> {
            Resident resident = cellData.getValue();
            return new javafx.beans.property.SimpleStringProperty(
                resident.getAddress() + ", #" + resident.getHouseNumber());
        });
        
        TableColumn<Resident, String> spentColumn = new TableColumn<>("Total Spent");
        spentColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(
                "£" + String.format("%.2f", cellData.getValue().getTotalSpent())));
        
        // Add columns to table
        residentsTable.getColumns().addAll(idColumn, nameColumn, emailColumn, phoneColumn, addressColumn, spentColumn);
        
        // Set table data
        residentsTable.setItems(AdminController.getResidentsObservable(admin));
        
        // Add components to the box
        residentsBox.getChildren().addAll(
            new Label("Registered Residents:"),
            residentsTable
        );
        
        return residentsBox;
    }
    
    private VBox createCollectorsView() {
        VBox collectorsBox = new VBox(15);
        collectorsBox.setPadding(new Insets(20));
        collectorsBox.getStyleClass().add("dashboard-pane");
        
        // Create collectors table
        collectorsTable = new TableView<>();
        
        // Create columns
        TableColumn<WasteCollector, Integer> idColumn = new TableColumn<>("ID");
        idColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleIntegerProperty(
                cellData.getValue().getUserID()).asObject());
        
        TableColumn<WasteCollector, String> nameColumn = new TableColumn<>("Name");
        nameColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(
                cellData.getValue().getName()));
        
        TableColumn<WasteCollector, String> emailColumn = new TableColumn<>("Email");
        emailColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(
                cellData.getValue().getEmail()));
        
        TableColumn<WasteCollector, String> phoneColumn = new TableColumn<>("Phone");
        phoneColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(
                cellData.getValue().getPhoneNumber()));
        
        TableColumn<WasteCollector, Integer> requestsColumn = new TableColumn<>("Assigned Requests");
        requestsColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleIntegerProperty(
                cellData.getValue().getAssignedRequests().size()).asObject());
        
        TableColumn<WasteCollector, Integer> binsColumn = new TableColumn<>("Bins Collected");
        binsColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleIntegerProperty(
                cellData.getValue().getTotalBinsCollected()).asObject());
        
        // Add columns to table
        collectorsTable.getColumns().addAll(idColumn, nameColumn, emailColumn, phoneColumn, requestsColumn, binsColumn);
        
        // Set table data
        collectorsTable.setItems(AdminController.getWasteCollectorsObservable(admin));
        
        // Add components to the box
        collectorsBox.getChildren().addAll(
            new Label("Registered Waste Collectors:"),
            collectorsTable
        );
        
        return collectorsBox;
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
        
        TableColumn<PickupRequest, String> collectorColumn = new TableColumn<>("Waste Collector");
        collectorColumn.setCellValueFactory(cellData -> {
            WasteCollector collector = cellData.getValue().getCollector();
            if (collector == null) {
                return new javafx.beans.property.SimpleStringProperty("Not assigned");
            }
            return new javafx.beans.property.SimpleStringProperty(collector.getName());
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
        
        TableColumn<PickupRequest, String> costColumn = new TableColumn<>("Cost");
        costColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(
                "£" + cellData.getValue().getCost()));
        
        // Add columns to table
        requestsTable.getColumns().addAll(idColumn, dateColumn, residentColumn, addressColumn, 
                                        collectorColumn, binsColumn, statusColumn, costColumn);
        
        // Set table data
        requestsTable.setItems(AdminController.getPickupRequestsObservable(admin));
        
        // Create buttons
        HBox buttonBox = new HBox(10);
        buttonBox.setAlignment(Pos.CENTER_LEFT);
        
        Button assignButton = new Button("Assign Collector");
        assignButton.setOnAction(e -> handleAssignCollector());
        
        buttonBox.getChildren().addAll(assignButton);
        
        // Add components to the box
        requestsBox.getChildren().addAll(
            new Label("Pickup Requests:"),
            requestsTable,
            buttonBox
        );
        
        return requestsBox;
    }
    
    private VBox createReviewsView() {
        VBox reviewsBox = new VBox(15);
        reviewsBox.setPadding(new Insets(20));
        reviewsBox.getStyleClass().add("dashboard-pane");
        
        // Create reviews table
        reviewsTable = new TableView<>();
        
        // Create columns
        TableColumn<Review, Integer> idColumn = new TableColumn<>("ID");
        idColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleIntegerProperty(
                cellData.getValue().getReviewID()).asObject());
        
        TableColumn<Review, String> dateColumn = new TableColumn<>("Date");
        dateColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(
                cellData.getValue().getFormattedReviewDate()));
        
        TableColumn<Review, String> residentColumn = new TableColumn<>("Resident");
        residentColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(
                cellData.getValue().getResident().getName()));
        
        TableColumn<Review, String> requestColumn = new TableColumn<>("Request ID");
        requestColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(
                String.valueOf(cellData.getValue().getRequest().getRequestID())));
        
        TableColumn<Review, String> ratingColumn = new TableColumn<>("Rating");
        ratingColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(
                cellData.getValue().getStars()));
        
        TableColumn<Review, String> commentColumn = new TableColumn<>("Comment");
        commentColumn.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(
                cellData.getValue().getComment()));
        
        // Add columns to table
        reviewsTable.getColumns().addAll(idColumn, dateColumn, residentColumn, requestColumn, ratingColumn, commentColumn);
        
        // Set table data
        reviewsTable.setItems(AdminController.getReviewsObservable(admin));
        
        // Add components to the box
        reviewsBox.getChildren().addAll(
            new Label("Customer Reviews:"),
            reviewsTable
        );
        
        return reviewsBox;
    }
    
    private void handleAssignCollector() {
        PickupRequest selectedRequest = requestsTable.getSelectionModel().getSelectedItem();
        
        if (selectedRequest == null) {
            Main.showAlert(AlertType.WARNING, "No Selection", 
                          "Please select a request to assign.");
            return;
        }
        
        if (selectedRequest.getStatus() != RequestStatus.PENDING) {
            Main.showAlert(AlertType.ERROR, "Cannot Assign", 
                          "Only pending requests can be assigned.");
            return;
        }
        
        // Create a dialog for assignment
        Dialog<WasteCollector> dialog = new Dialog<>();
        dialog.setTitle("Assign Waste Collector");
        dialog.setHeaderText("Select a waste collector for request #" + selectedRequest.getRequestID());
        
        // Set the button types
        ButtonType assignButtonType = new ButtonType("Assign", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(assignButtonType, ButtonType.CANCEL);
        
        // Create the form
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 150, 10, 10));
        
        // Create dropdown for waste collectors
        ComboBox<WasteCollector> collectorComboBox = new ComboBox<>();
        collectorComboBox.setItems(AdminController.getWasteCollectorsObservable(admin));
        
        grid.add(new Label("Waste Collector:"), 0, 0);
        grid.add(collectorComboBox, 1, 0);
        
        dialog.getDialogPane().setContent(grid);
        
        // Set result converter
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == assignButtonType) {
                return collectorComboBox.getValue();
            }
            return null;
        });
        
        // Show the dialog and process the result
        dialog.showAndWait().ifPresent(collector -> {
            if (collector != null) {
                boolean success = AdminController.assignWasteCollector(admin, selectedRequest, collector);
                
                if (success) {
                    // Refresh the table
                    requestsTable.setItems(AdminController.getPickupRequestsObservable(admin));
                    
                    Main.showAlert(AlertType.INFORMATION, "Assignment Successful", 
                                  "The waste collector has been assigned to the request.");
                } else {
                    Main.showAlert(AlertType.ERROR, "Error", 
                                  "Could not assign the waste collector.");
                }
            }
        });
    }
}