import java.util.ArrayList;

/**
 * ResidentController - Handles operations for resident users
 */
public class ResidentController {
    
    /**
     * Create a new pickup request
     * @param resident The resident making the request
     * @param recyclableBins Number of recyclable bins
     * @param nonRecyclableBins Number of non-recyclable bins
     * @param notes Additional notes for the pickup
     * @return The created PickupRequest object
     */
    public static PickupRequest createPickupRequest(Resident resident, int recyclableBins, 
                                                 int nonRecyclableBins, String notes) {
        return resident.requestPickup(recyclableBins, nonRecyclableBins, notes);
    }
    
    /**
     * Cancel a pickup request
     * @param resident The resident canceling the request
     * @param request The pickup request to cancel
     * @return true if successful, false otherwise
     */
    public static boolean cancelPickupRequest(Resident resident, PickupRequest request) {
        return resident.cancelPickupRequest(request);
    }
    
    /**
     * Submit a review for a completed pickup
     * @param resident The resident submitting the review
     * @param request The pickup request being reviewed
     * @param rating The rating (1-5)
     * @param comment The review comment
     * @return The created Review object, or null if the request is not completed
     */
    public static Review submitReview(Resident resident, PickupRequest request, 
                                    int rating, String comment) {
        return resident.addReview(request, rating, comment);
    }
    
    /**
     * Get all pickup requests for a resident
     * @param resident The resident
     * @return List of pickup requests
     */
    public static ArrayList<PickupRequest> getPickupRequests(Resident resident) {
        return resident.getPickupRequests();
    }
    
    /**
     * Get the total amount spent by a resident
     * @param resident The resident
     * @return Total amount spent
     */
    public static double getTotalSpent(Resident resident) {
        return resident.getTotalSpent();
    }
    
    /**
     * Calculate the cost of a pickup request
     * @param recyclableBins Number of recyclable bins
     * @param nonRecyclableBins Number of non-recyclable bins
     * @return Total cost
     */
    public static double calculateCost(int recyclableBins, int nonRecyclableBins) {
        // 10 pounds per recyclable bin, 15 pounds per non-recyclable bin
        return (recyclableBins * 10.0) + (nonRecyclableBins * 15.0);
    }
}