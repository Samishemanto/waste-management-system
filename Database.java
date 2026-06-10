import java.util.ArrayList;
import java.io.*;

/**
 * Database - Class to store and manage system data
 */
public class Database {
    private static ArrayList<Resident> residents = new ArrayList<>();
    private static ArrayList<WasteCollector> wasteCollectors = new ArrayList<>();
    private static ArrayList<PickupRequest> pickupRequests = new ArrayList<>();
    private static ArrayList<Review> reviews = new ArrayList<>();
    private static boolean initialized = false;
    
    // Initialize with sample data if not already initialized
    public static void initialize() {
        if (!initialized) {
            System.out.println("Database initialization started");
            
            // Add admin first to avoid null errors
            Admin.getInstance();
            
            // Try to load saved data first
            boolean dataLoaded = loadData();
            
            // If no data was loaded, create sample data
            if (!dataLoaded) {
                System.out.println("Creating sample data");
                createSampleData();
            }
            
            initialized = true;
            System.out.println("Database initialization completed");
            System.out.println("Residents: " + residents.size());
            System.out.println("Waste Collectors: " + wasteCollectors.size());
            System.out.println("Pickup Requests: " + pickupRequests.size());
            System.out.println("Reviews: " + reviews.size());
        }
    }
    
    // Create sample data for testing
    private static void createSampleData() {
        try {
            // Add some sample residents
            Resident r1 = new Resident("John Doe", "john@example.com", "password", "1234567890",
                                     "123 Main St", "A1");
            Resident r2 = new Resident("Jane Smith", "jane@example.com", "password", "0987654321",
                                     "456 Elm St", "B2");
            
            residents.add(r1);
            residents.add(r2);
            
            // Add some sample waste collectors
            WasteCollector wc1 = new WasteCollector("Mike Johnson", "mike@example.com", "password", "5551234567");
            WasteCollector wc2 = new WasteCollector("Sarah Williams", "sarah@example.com", "password", "5559876543");
            
            wasteCollectors.add(wc1);
            wasteCollectors.add(wc2);
            
            // Add some sample pickup requests
            PickupRequest pr1 = r1.requestPickup(2, 1, "Please collect from the back door.");
            PickupRequest pr2 = r2.requestPickup(1, 2, "The bins are by the garage.");
            
            // Add requests to the database (should already be added by requestPickup method)
            if (!pickupRequests.contains(pr1)) pickupRequests.add(pr1);
            if (!pickupRequests.contains(pr2)) pickupRequests.add(pr2);
            
            // Assign and complete a request
            wc1.acceptRequest(pr1);
            wc1.completeRequest(pr1);
            
            // Add a review
            Review rev1 = r1.addReview(pr1, 4, "Good service, but they were a bit late.");
            
            // Add review to the database (should already be added by addReview method)
            if (!reviews.contains(rev1)) reviews.add(rev1);
            
            // Print sample data info
            System.out.println("Sample data created successfully");
            System.out.println("Sample resident: " + r1.getName() + " (" + r1.getEmail() + ")");
            System.out.println("Sample collector: " + wc1.getName() + " (" + wc1.getEmail() + ")");
            
            // Save the initial data
            saveData();
        } catch (Exception e) {
            System.out.println("Error creating sample data: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    // Resident methods
    public static void addResident(Resident resident) {
        residents.add(resident);
        saveData(); // Save after modification
        System.out.println("Resident added: " + resident.getName() + " (" + resident.getEmail() + ")");
    }
    
    public static ArrayList<Resident> getResidents() {
        initialize(); // Ensure data is loaded
        return residents;
    }
    
    public static Resident findResidentByEmail(String email) {
        initialize(); // Ensure data is loaded
        for (Resident resident : residents) {
            if (resident.getEmail().equals(email)) {
                return resident;
            }
        }
        return null;
    }
    
    // WasteCollector methods
    public static void addWasteCollector(WasteCollector collector) {
        wasteCollectors.add(collector);
        saveData(); // Save after modification
        System.out.println("Waste collector added: " + collector.getName() + " (" + collector.getEmail() + ")");
    }
    
    public static ArrayList<WasteCollector> getWasteCollectors() {
        initialize(); // Ensure data is loaded
        return wasteCollectors;
    }
    
    public static WasteCollector findWasteCollectorByEmail(String email) {
        initialize(); // Ensure data is loaded
        for (WasteCollector collector : wasteCollectors) {
            if (collector.getEmail().equals(email)) {
                return collector;
            }
        }
        return null;
    }
    
    // PickupRequest methods
    public static void addPickupRequest(PickupRequest request) {
        pickupRequests.add(request);
        saveData(); // Save after modification
        System.out.println("Pickup request added: #" + request.getRequestID());
    }
    
    public static ArrayList<PickupRequest> getPickupRequests() {
        initialize(); // Ensure data is loaded
        return pickupRequests;
    }
    
    public static ArrayList<PickupRequest> getPendingPickupRequests() {
        initialize(); // Ensure data is loaded
        ArrayList<PickupRequest> pendingRequests = new ArrayList<>();
        for (PickupRequest request : pickupRequests) {
            if (request.getStatus() == RequestStatus.PENDING) {
                pendingRequests.add(request);
            }
        }
        return pendingRequests;
    }
    
    // Review methods
    public static void addReview(Review review) {
        reviews.add(review);
        saveData(); // Save after modification
        System.out.println("Review added: #" + review.getReviewID());
    }
    
    public static ArrayList<Review> getReviews() {
        initialize(); // Ensure data is loaded
        return reviews;
    }
    
    // User authentication
    public static User authenticateUser(String email, String password) {
        initialize(); // Ensure data is loaded
        
        System.out.println("Authenticating user: " + email);
        
        // Check if it's admin
        Admin admin = Admin.getInstance();
        if (admin.getEmail().equals(email) && admin.getPassword().equals(password)) {
            System.out.println("Admin authenticated");
            return admin;
        }
        
        // Check residents
        Resident resident = findResidentByEmail(email);
        if (resident != null && resident.login(email, password)) {
            System.out.println("Resident authenticated: " + resident.getName());
            return resident;
        }
        
        // Check waste collectors
        WasteCollector collector = findWasteCollectorByEmail(email);
        if (collector != null && collector.login(email, password)) {
            System.out.println("Waste collector authenticated: " + collector.getName());
            return collector;
        }
        
        System.out.println("Authentication failed for: " + email);
        return null; // Authentication failed
    }
    
    // Save data to file
    public static void saveData() {
        try {
            // Get current directory
            String path = "wastemanagement.dat";
            File file = new File(path);
            System.out.println("Saving data to: " + file.getAbsolutePath());
            
            FileOutputStream fileOut = new FileOutputStream(path);
            ObjectOutputStream out = new ObjectOutputStream(fileOut);
            out.writeObject(residents);
            out.writeObject(wasteCollectors);
            out.writeObject(pickupRequests);
            out.writeObject(reviews);
            out.close();
            fileOut.close();
            System.out.println("Data saved successfully");
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    // Load data from file
    @SuppressWarnings("unchecked")
    public static boolean loadData() {
        try {
            String path = "wastemanagement.dat";
            File file = new File(path);
            System.out.println("Loading data from: " + file.getAbsolutePath());
            
            if (!file.exists()) {
                System.out.println("Data file does not exist");
                return false;
            }
            
            FileInputStream fileIn = new FileInputStream(path);
            ObjectInputStream in = new ObjectInputStream(fileIn);
            residents = (ArrayList<Resident>) in.readObject();
            wasteCollectors = (ArrayList<WasteCollector>) in.readObject();
            pickupRequests = (ArrayList<PickupRequest>) in.readObject();
            reviews = (ArrayList<Review>) in.readObject();
            in.close();
            fileIn.close();
            System.out.println("Data loaded successfully");
            System.out.println("Loaded residents: " + residents.size());
            System.out.println("Loaded waste collectors: " + wasteCollectors.size());
            return true;
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("No saved data found or error loading data: " + e.getMessage());
            return false;
        }
    }
}