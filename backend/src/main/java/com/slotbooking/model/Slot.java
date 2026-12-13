package com.slotbooking.model;

import java.time.LocalDateTime;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("slots")
public class Slot {
    @Id private String id;
    private String title;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private boolean active = true;
    private String createdBy;
    public Slot() {}
    public Slot(String title, LocalDateTime startTime, LocalDateTime endTime, String createdBy) { this.title=title; this.startTime=startTime; this.endTime=endTime; this.createdBy=createdBy; }
    public String getId(){return id;} public void setId(String id){this.id=id;}
    public String getTitle(){return title;} public void setTitle(String title){this.title=title;}
    public LocalDateTime getStartTime(){return startTime;} public void setStartTime(LocalDateTime startTime){this.startTime=startTime;}
    public LocalDateTime getEndTime(){return endTime;} public void setEndTime(LocalDateTime endTime){this.endTime=endTime;}
    public boolean isActive(){return active;} public void setActive(boolean active){this.active=active;}
    public String getCreatedBy(){return createdBy;} public void setCreatedBy(String createdBy){this.createdBy=createdBy;}
}
