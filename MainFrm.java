package com.smartcrm;

public class FollowUp {
    private int id;
    private int clientId;
    private String followUpDate;
    private String followUpType;
    private String details;
    private String nextAction;

    public FollowUp() {
    }

    public FollowUp(int clientId, String followUpDate, String followUpType, String details, String nextAction) {
        this.clientId = clientId;
        this.followUpDate = followUpDate;
        this.followUpType = followUpType;
        this.details = details;
        this.nextAction = nextAction;
    }

    public FollowUp(int id, int clientId, String followUpDate, String followUpType, String details, String nextAction) {
        this.id = id;
        this.clientId = clientId;
        this.followUpDate = followUpDate;
        this.followUpType = followUpType;
        this.details = details;
        this.nextAction = nextAction;
    }

    public int getId() {
        return id;
    }

    public int getClientId() {
        return clientId;
    }

    public String getFollowUpDate() {
        return followUpDate;
    }

    public String getFollowUpType() {
        return followUpType;
    }

    public String getDetails() {
        return details;
    }

    public String getNextAction() {
        return nextAction;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setClientId(int clientId) {
        this.clientId = clientId;
    }

    public void setFollowUpDate(String followUpDate) {
        this.followUpDate = followUpDate;
    }

    public void setFollowUpType(String followUpType) {
        this.followUpType = followUpType;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    public void setNextAction(String nextAction) {
        this.nextAction = nextAction;
    }
}