package com.slotbooking.model;

import java.time.LocalDateTime;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("bookings")
public class Booking {
    @Id private String id;
    private String slotId;
    private String userId;
    private LocalDateTime bookedAt = LocalDateTime.now();
    private String status = "CONFIRMED";
    public Booking() {}
    public Booking(String slotId, String userId) { this.slotId=slotId; this.userId=userId; }
    public String getId(){return id;} public void setId(String id){this.id=id;}
    public String getSlotId(){return slotId;} public void setSlotId(String slotId){this.slotId=slotId;}
    public String getUserId(){return userId;} public void setUserId(String userId){this.userId=userId;}
    public LocalDateTime getBookedAt(){return bookedAt;} public void setBookedAt(LocalDateTime bookedAt){this.bookedAt=bookedAt;}
    public String getStatus(){return status;} public void setStatus(String status){this.status=status;}
}
