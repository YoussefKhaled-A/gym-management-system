package com.gym.model;

import java.util.Date;
import java.util.UUID;

public class Membership {
    private String membershipId;
    private String memberId;
    private MembershipType type;
    private Date startDate;
    private Date endDate;
    private MembershipStatus status;
    private double price;
    private boolean autoRenew;
    
    // Constructor
    public Membership() {
        this.membershipId = UUID.randomUUID().toString();
        this.status = MembershipStatus.ACTIVE;
        this.autoRenew = false;
    }
    
    public Membership(String memberId, MembershipType type, double price) {
        this.membershipId = UUID.randomUUID().toString();
        this.memberId = memberId;
        this.type = type;
        this.price = price;
        this.startDate = new Date();
        this.endDate = calculateEndDate(type);
        this.status = MembershipStatus.ACTIVE;
        this.autoRenew = false;
    }
    
    private Date calculateEndDate(MembershipType type) {
        Date start = new Date();
        long oneDay = 24 * 60 * 60 * 1000;
        
        switch (type) {
            case MONTHLY:
                return new Date(start.getTime() + (30 * oneDay));
            case QUARTERLY:
                return new Date(start.getTime() + (90 * oneDay));
            case ANNUAL:
                return new Date(start.getTime() + (365 * oneDay));
            case DAY_PASS:
                return new Date(start.getTime() + oneDay);
            default:
                return new Date(start.getTime() + (30 * oneDay));
        }
    }
    
    // Getters and Setters
    public String getMembershipId() {
        return membershipId;
    }
    
    public void setMembershipId(String membershipId) {
        this.membershipId = membershipId;
    }
    
    public String getMemberId() {
        return memberId;
    }
    
    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }
    
    public MembershipType getType() {
        return type;
    }
    
    public void setType(MembershipType type) {
        this.type = type;
    }
    
    public Date getStartDate() {
        return startDate;
    }
    
    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }
    
    public Date getEndDate() {
        return endDate;
    }
    
    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }
    
    public MembershipStatus getStatus() {
        return status;
    }
    
    public void setStatus(MembershipStatus status) {
        this.status = status;
    }
    
    public double getPrice() {
        return price;
    }
    
    public void setPrice(double price) {
        this.price = price;
    }
    
    public boolean isAutoRenew() {
        return autoRenew;
    }
    
    public void setAutoRenew(boolean autoRenew) {
        this.autoRenew = autoRenew;
    }
}
