import java.util.ArrayList;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 * AdminController - Handles operations for admin users
 */
public class AdminController {
    
    /**
     * Get the singleton admin instance
     * @return The Admin object
     */
    public static Admin getAdmin() {
        return Admin.getInstance();
    }
    
    /**
     * Assign a waste collector to a pending pickup request
     * @param admin The admin making the assignment
     * @param request The pickup request to assign
     * @param collector The waste collector to assign
     * @return true if successful, false otherwise
     */
    public static boolean assignWasteCollector(Admin admin, PickupRequest request, WasteCollector collector) {
        return admin.assignWasteCollector(request, collector);
    }
    
    /**
     * Get all residents in the system
     * @param admin The admin requesting the data
     * @return List of all residents
     */
    public static ArrayList<Resident> getAllResidents(Admin admin) {
        return admin.getAllResidents();
    }
    
    /**
     * Get all waste collectors in the system
     * @param admin The admin requesting the data
     * @return List of all waste collectors
     */
    public static ArrayList<WasteCollector> getAllWasteCollectors(Admin admin) {
        return admin.getAllWasteCollectors();
    }
    
    /**
     * Get all pickup requests in the system
     * @param admin The admin requesting the data
     * @return List of all pickup requests
     */
    public static ArrayList<PickupRequest> getAllPickupRequests(Admin admin) {
        return admin.getAllPickupRequests();
    }
    
    /**
     * Get all reviews in the system
     * @param admin The admin requesting the data
     * @return List of all reviews
     */
    public static ArrayList<Review> getAllReviews(Admin admin) {
        return admin.getAllReviews();
    }
    
    /**
     * Get all residents as an observable list for UI binding
     * @param admin The admin requesting the data
     * @return Observable list of all residents
     */
    public static ObservableList<Resident> getResidentsObservable(Admin admin) {
        return FXCollections.observableArrayList(admin.getAllResidents());
    }
    
    /**
     * Get all waste collectors as an observable list for UI binding
     * @param admin The admin requesting the data
     * @return Observable list of all waste collectors
     */
    public static ObservableList<WasteCollector> getWasteCollectorsObservable(Admin admin) {
        return FXCollections.observableArrayList(admin.getAllWasteCollectors());
    }
    
    /**
     * Get all pickup requests as an observable list for UI binding
     * @param admin The admin requesting the data
     * @return Observable list of all pickup requests
     */
    public static ObservableList<PickupRequest> getPickupRequestsObservable(Admin admin) {
        return FXCollections.observableArrayList(admin.getAllPickupRequests());
    }
    
    /**
     * Get all reviews as an observable list for UI binding
     * @param admin The admin requesting the data
     * @return Observable list of all reviews
     */
    public static ObservableList<Review> getReviewsObservable(Admin admin) {
        return FXCollections.observableArrayList(admin.getAllReviews());
    }
    
    /**
     * Get the total earnings from waste collection
     * @param admin The admin requesting the data
     * @return Total earnings
     */
    public static double getTotalEarnings(Admin admin) {
        return admin.getTotalEarnings();
    }
    
    /**
     * Get the total number of recyclable bins collected
     * @param admin The admin requesting the data
     * @return Total recyclable bins collected
     */
    public static int getTotalRecyclableBinsCollected(Admin admin) {
        return admin.getTotalRecyclableBinsCollected();
    }
    
    /**
     * Get the total number of non-recyclable bins collected
     * @param admin The admin requesting the data
     * @return Total non-recyclable bins collected
     */
    public static int getTotalNonRecyclableBinsCollected(Admin admin) {
        return admin.getTotalNonRecyclableBinsCollected();
    }
}