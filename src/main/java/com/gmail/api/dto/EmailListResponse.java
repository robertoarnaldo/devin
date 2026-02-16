package com.gmail.api.dto;

import java.util.List;

public class EmailListResponse {

    private List<EmailDto> emails;
    private int totalResults;
    private String nextPageToken;

    public EmailListResponse() {
    }

    public EmailListResponse(List<EmailDto> emails, int totalResults, String nextPageToken) {
        this.emails = emails;
        this.totalResults = totalResults;
        this.nextPageToken = nextPageToken;
    }

    public List<EmailDto> getEmails() {
        return emails;
    }

    public void setEmails(List<EmailDto> emails) {
        this.emails = emails;
    }

    public int getTotalResults() {
        return totalResults;
    }

    public void setTotalResults(int totalResults) {
        this.totalResults = totalResults;
    }

    public String getNextPageToken() {
        return nextPageToken;
    }

    public void setNextPageToken(String nextPageToken) {
        this.nextPageToken = nextPageToken;
    }
}
