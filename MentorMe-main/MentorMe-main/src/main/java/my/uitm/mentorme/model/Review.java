package my.uitm.mentorme.model;
public class Review {
 private long reviewId, bookingId; private int rating; private String comment;
 public long getReviewId(){return reviewId;} public void setReviewId(long v){reviewId=v;}
 public long getBookingId(){return bookingId;} public void setBookingId(long v){bookingId=v;}
 public int getRating(){return rating;} public void setRating(int v){rating=v;}
 public String getComment(){return comment;} public void setComment(String v){comment=v;}
}
