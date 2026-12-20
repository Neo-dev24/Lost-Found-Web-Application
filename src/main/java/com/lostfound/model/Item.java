/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lostfound.model;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/**
 *
 * @author siyan
 */

public class Item {
    private int itemId;
    private int userId;
    private String itemName;
    private String itemType;
    private String description;
    private String location;
    private String dateReported;   // yyyy-MM-dd
    private String reportType;     // Lost or Found
    private String status;         // Unclaimed or Claimed

    public Item() {}

    /** Claim Deadline = Date Reported + 14 days, only for Found items. */
    public String getClaimDeadline() {
        if ("Found".equals(reportType) && dateReported != null && !dateReported.isEmpty()) {
            return LocalDate.parse(dateReported).plusDays(14)
                    .format(DateTimeFormatter.ofPattern("dd MMMM yyyy", Locale.ENGLISH));
        }
        return null;
    }

    public int getItemId() { return itemId; }
    public void setItemId(int itemId) { this.itemId = itemId; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }
    public String getItemType() { return itemType; }
    public void setItemType(String itemType) { this.itemType = itemType; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getDateReported() { return dateReported; }
    public void setDateReported(String dateReported) { this.dateReported = dateReported; }
    public String getReportType() { return reportType; }
    public void setReportType(String reportType) { this.reportType = reportType; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
