/**
 * AuthController - Handles authentication and user registration
 */
public class AuthController {
    
    /**
     * Authenticate a user with email and password
     * @param email The user's email
     * @param password The user's password
     * @return The authenticated User object, or null if authentication fails
     */
    public static User authenticate(String email, String password) {
        return Database.authenticateUser(email, password);
    }
    
    /**
     * Register a new resident
     * @param name Resident's name
     * @param email Resident's email
     * @param password Resident's password
     * @param phoneNumber Resident's phone number
     * @param address Resident's address
     * @param houseNumber Resident's house number
     * @return The newly created Resident object, or null if registration fails
     */
    public static Resident registerResident(String name, String email, String password, 
                                          String phoneNumber, String address, String houseNumber) {
        // Check if email already exists
        if (Database.findResidentByEmail(email) != null) {
            return null;
        }
        
        Resident resident = new Resident(name, email, password, phoneNumber, address, houseNumber);
        Database.addResident(resident);
        return resident;
    }
    
    /**
     * Register a new waste collector
     * @param name Waste collector's name
     * @param email Waste collector's email
     * @param password Waste collector's password
     * @param phoneNumber Waste collector's phone number
     * @return The newly created WasteCollector object, or null if registration fails
     */
    public static WasteCollector registerWasteCollector(String name, String email, String password, 
                                                      String phoneNumber) {
        // Check if email already exists
        if (Database.findWasteCollectorByEmail(email) != null) {
            return null;
        }
        
        WasteCollector collector = new WasteCollector(name, email, password, phoneNumber);
        Database.addWasteCollector(collector);
        return collector;
    }
}