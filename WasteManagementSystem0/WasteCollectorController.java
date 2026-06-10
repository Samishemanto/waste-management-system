import java.util.ArrayList;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 * WasteCollectorController - Handles operations for waste collector users
 */
public class WasteCollectorController {
    
    /**
     * Accept a pending pickup request
     * @param collector The waste collector accepting the request
     * @param request The pickup request to accept
     * @return true if successful, false otherwise
     */
    public static boolean acceptRequest(WasteCollector collector, PickupRequest request) {
        return collector.acceptRequest(request);
    }
    
    /**
     * Mark a pickup request as completed
     * @param collector The waste collector completing the request
     * @param request The pickup request to complete
     * @return true if successful, false otherwise
     */
    public static boolean completeRequest(WasteCollector collector, PickupRequest request) {
        return collector.completeRequest(request);
    }
    
    /**
     * Cancel a pickup request
     * @param collector The waste collector canceling the request
     * @param request The pickup request to cancel
     * @return true if successful, false otherwise
     */
    public static boolean cancelRequest(WasteCollector collector, PickupRequest request) {
        return collector.cancelRequest(request);
    }
    
    /**
     * Get all assigned requests for a waste collector
     * @param collector The waste collector
     * @return List of assigned pickup requests
     */
    public static ArrayList<PickupRequest> getAssignedRequests(WasteCollector collector) {
        return collector.getAssignedRequests();
    }
    
    /**
     * Get all pending requests in the system
     * @return List of pending pickup requests
     */
    public static ArrayList<PickupRequest> getPendingRequests() {
        return Database.getPendingPickupRequests();
    }
    
    /**
     * Get all assigned requests as an observable list for UI binding
     * @param collector The waste collector
     * @return Observable list of assigned pickup requests
     */
    public static ObservableList<PickupRequest> getAssignedRequestsObservable(WasteCollector collector) {
        return collector.getAssignedRequestsObservable();
    }
    
    /**
     * Get all pending requests as an observable list for UI binding
     * @return Observable list of pending pickup requests
     */
    public static ObservableList<PickupRequest> getPendingRequestsObservable() {
        return FXCollections.observableArrayList(Database.getPendingPickupRequests());
    }
    
    /**
     * Get the total number of bins collected by a waste collector
     * @param collector The waste collector
     * @return Total number of bins collected
     */
    public static int getTotalBinsCollected(WasteCollector collector) {
        return collector.getTotalBinsCollected();
    }
    
    /**
     * Get the total number of recyclable bins collected by a waste collector
     * @param collector The waste collector
     * @return Total number of recyclable bins collected
     */
    public static int getRecyclableBinsCollected(WasteCollector collector) {
        return collector.getTotalRecyclableBinsCollected();
    }
    
    /**
     * Get the total number of non-recyclable bins collected by a waste collector
     * @param collector The waste collector
     * @return Total number of non-recyclable bins collected
     */
    public static int getNonRecyclableBinsCollected(WasteCollector collector) {
        return collector.getTotalNonRecyclableBinsCollected();
    }
}