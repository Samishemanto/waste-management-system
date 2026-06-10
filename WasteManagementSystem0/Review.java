import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Review - Class representing a service review in the system
 */
public class Review implements Serializable {
    private static int idCounter = 1;
    
    private int reviewID;
    private Resident resident;
    private PickupRequest request;
    private int rating; // Out of 5 stars
    private String comment;
    private LocalDateTime reviewDate;
    
    public Review(Resident resident, PickupRequest request, int rating, String comment) {
        this.reviewID = idCounter++;
        this.resident = resident;
        this.request = request;
        this.rating = rating > 5 ? 5 : (rating < 1 ? 1 : rating); // Ensure rating is between 1-5
        this.comment = comment;
        this.reviewDate = LocalDateTime.now();
    }
    
    // Getters
    public int getReviewID() {
        return reviewID;
    }
    
    public Resident getResident() {
        return resident;
    }
    
    public PickupRequest getRequest() {
        return request;
    }
    
    public int getRating() {
        return rating;
    }
    
    public String getComment() {
        return comment;
    }
    
    public LocalDateTime getReviewDate() {
        return reviewDate;
    }
    
    public String getFormattedReviewDate() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return reviewDate.format(formatter);
    }
    
    // For displaying stars in UI
    public String getStars() {
        StringBuilder stars = new StringBuilder();
        for (int i = 0; i < rating; i++) {
            stars.append("★");
        }
        for (int i = rating; i < 5; i++) {
            stars.append("☆");
        }
        return stars.toString();
    }
    
    @Override
    public String toString() {
        return "Review #" + reviewID + 
               " - Rating: " + getStars() + 
               " - Comment: " + comment;
    }
}