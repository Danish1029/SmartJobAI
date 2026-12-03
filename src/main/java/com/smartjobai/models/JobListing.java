package com.smartjobai.models;

public class JobListing {
    private String title, company, location, jobUrl, description;
    private double matchScore;

    public JobListing() {}
    public JobListing(String title, String company, String location, String jobUrl, String description) {
        this.title = title; this.company = company; this.location = location;
        this.jobUrl = jobUrl; this.description = description;
    }
    public String getTitle() { return title; }
    public String getCompany() { return company; }
    public String getLocation() { return location; }
    public String getJobUrl() { return jobUrl; }
    public String getDescription() { return description; }
    public double getMatchScore() { return matchScore; }
    public void setTitle(String title) { this.title = title; }
    public void setCompany(String company) { this.company = company; }
    public void setLocation(String location) { this.location = location; }
    public void setJobUrl(String jobUrl) { this.jobUrl = jobUrl; }
    public void setDescription(String description) { this.description = description; }
    public void setMatchScore(double matchScore) { this.matchScore = matchScore; }
}
