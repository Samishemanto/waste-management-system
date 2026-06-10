/**
 * AppStarter - Simple class to start the application in BlueJ
 * This avoids the JavaFX application lifecycle issues
 */
public class AppStarter {
    
    private boolean running = false;
    
    /**
     * Simple method to start the application from BlueJ
     * Call this method directly from BlueJ's object menu
     */
    public void startApp() {
        if (!running) {
            running = true;
            try {
                System.out.println("Starting application via AppStarter...");
                // Call Main's main method directly
                String[] args = new String[0];
                Main.main(args);
            } catch (Exception e) {
                System.out.println("Error starting application: " + e.getMessage());
                e.printStackTrace();
            }
        } else {
            System.out.println("Application is already running.");
        }
    }
}