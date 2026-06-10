import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.stage.Stage;
import java.io.File;

/**
 * Main - Main application class that launches the system
 */
public class Main extends Application {
    private static Stage primaryStage;
    private static User currentUser;
    
    /**
     * Default constructor for BlueJ
     */
    public Main() {
        // Initialize database when constructed
        try {
            System.out.println("Initializing database...");
            Database.initialize();
        } catch (Exception e) {
            System.out.println("Error initializing database: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    @Override
    public void start(Stage stage) {
        try {
            System.out.println("Starting application...");
            primaryStage = stage;
            primaryStage.setTitle("Waste Management System");
            
            // Set up the login view
            showLoginView();
            
            primaryStage.setOnCloseRequest(e -> {
                // Save data when application closes
                Database.saveData();
            });
            
            primaryStage.show();
            System.out.println("Application started successfully");
        } catch (Exception e) {
            System.out.println("Error in start method: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    public static void showLoginView() {
        try {
            Scene scene = new Scene(new LoginView(), 600, 400);
            
            // Debug information about current directory
            File currentDir = new File(".");
            System.out.println("Current directory: " + currentDir.getAbsolutePath());
            File[] files = currentDir.listFiles();
            System.out.println("Files in directory:");
            for (File file : files) {
                System.out.println(" - " + file.getName());
            }
            
            // Try three different ways to load the CSS file
            try {
                // Method 1: Direct path
                scene.getStylesheets().add("Styles.css");
                System.out.println("CSS loaded with direct path");
            } catch (Exception e1) {
                System.out.println("Direct path failed: " + e1.getMessage());
                try {
                    // Method 2: Using resource
                    String css = Main.class.getResource("/Styles.css").toExternalForm();
                    scene.getStylesheets().add(css);
                    System.out.println("CSS loaded with resource path");
                } catch (Exception e2) {
                    System.out.println("Resource path failed: " + e2.getMessage());
                    try {
                        // Method 3: Using absolute file path
                        File cssFile = new File("Styles.css");
                        if (cssFile.exists()) {
                            scene.getStylesheets().add(cssFile.toURI().toURL().toString());
                            System.out.println("CSS loaded with absolute path");
                        } else {
                            System.out.println("CSS file not found at: " + cssFile.getAbsolutePath());
                        }
                    } catch (Exception e3) {
                        System.out.println("Could not load CSS file: " + e3.getMessage());
                    }
                }
            }
            
            primaryStage.setScene(scene);
            primaryStage.setTitle("Waste Management System - Login");
        } catch (Exception e) {
            System.out.println("Error showing login view: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    public static void showResidentDashboard(Resident resident) {
        try {
            Scene scene = new Scene(new ResidentView(resident), 800, 600);
            
            // Try three different ways to load the CSS file
            try {
                scene.getStylesheets().add("Styles.css");
            } catch (Exception e1) {
                try {
                    String css = Main.class.getResource("/Styles.css").toExternalForm();
                    scene.getStylesheets().add(css);
                } catch (Exception e2) {
                    try {
                        File cssFile = new File("Styles.css");
                        if (cssFile.exists()) {
                            scene.getStylesheets().add(cssFile.toURI().toURL().toString());
                        }
                    } catch (Exception e3) {
                        System.out.println("Could not load CSS file for resident dashboard: " + e3.getMessage());
                    }
                }
            }
            
            primaryStage.setScene(scene);
            primaryStage.setTitle("Waste Management System - Resident Dashboard");
        } catch (Exception e) {
            System.out.println("Error showing resident dashboard: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    public static void showWasteCollectorDashboard(WasteCollector collector) {
        try {
            Scene scene = new Scene(new WasteCollectorView(collector), 800, 600);
            
            // Try three different ways to load the CSS file
            try {
                scene.getStylesheets().add("Styles.css");
            } catch (Exception e1) {
                try {
                    String css = Main.class.getResource("/Styles.css").toExternalForm();
                    scene.getStylesheets().add(css);
                } catch (Exception e2) {
                    try {
                        File cssFile = new File("Styles.css");
                        if (cssFile.exists()) {
                            scene.getStylesheets().add(cssFile.toURI().toURL().toString());
                        }
                    } catch (Exception e3) {
                        System.out.println("Could not load CSS file for waste collector dashboard: " + e3.getMessage());
                    }
                }
            }
            
            primaryStage.setScene(scene);
            primaryStage.setTitle("Waste Management System - Waste Collector Dashboard");
        } catch (Exception e) {
            System.out.println("Error showing waste collector dashboard: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    public static void showAdminDashboard(Admin admin) {
        try {
            Scene scene = new Scene(new AdminView(admin), 1000, 700);
            
            // Try three different ways to load the CSS file
            try {
                scene.getStylesheets().add("Styles.css");
            } catch (Exception e1) {
                try {
                    String css = Main.class.getResource("/Styles.css").toExternalForm();
                    scene.getStylesheets().add(css);
                } catch (Exception e2) {
                    try {
                        File cssFile = new File("Styles.css");
                        if (cssFile.exists()) {
                            scene.getStylesheets().add(cssFile.toURI().toURL().toString());
                        }
                    } catch (Exception e3) {
                        System.out.println("Could not load CSS file for admin dashboard: " + e3.getMessage());
                    }
                }
            }
            
            primaryStage.setScene(scene);
            primaryStage.setTitle("Waste Management System - Admin Dashboard");
        } catch (Exception e) {
            System.out.println("Error showing admin dashboard: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    public static void showAlert(AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    public static User getCurrentUser() {
        return currentUser;
    }
    
    public static void setCurrentUser(User user) {
        currentUser = user;
    }
    
    public static void logout() {
        currentUser = null;
        showLoginView();
    }
    
    public static Stage getPrimaryStage() {
        return primaryStage;
    }
    
    public static void main(String[] args) {
        try {
            System.out.println("Starting main method...");
            // Instead of using launch, which can cause issues in BlueJ
            // launch(args);
            
            // Manual initialization
            Main app = new Main();
            Stage primaryStage = new Stage();
            app.start(primaryStage);
        } catch (Exception e) {
            System.out.println("Error in main method: " + e.getMessage());
            e.printStackTrace();
        }
    }
}