package com.gmail.api.dto;

import java.util.List;

public class EmailDto {

    private String id;
    private String threadId;
    private String from;
    private String to;
    private String subject;
    private String date;
    private String snippet;
    private List<String> labelIds;

    public EmailDto() {
    }

    public EmailDto(String id, String threadId, String from, String to,
                    String subject, String date, String snippet, List<String> labelIds) {
        this.id = id;
        this.threadId = threadId;
        this.from = from;
        this.to = to;
        this.subject = subject;
        this.date = date;
        this.snippet = snippet;
        this.labelIds = labelIds;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getThreadId() {
        return threadId;
    }

    public void setThreadId(String threadId) {
        this.threadId = threadId;
    }

    public String getFrom() {
        return from;
    }

    public void setFrom(String from) {
        this.from = from;
    }

    public String getTo() {
        return to;
    }

    public void setTo(String to) {
        this.to = to;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getSnippet() {
        return snippet;
    }

    public void setSnippet(String snippet) {
        this.snippet = snippet;
    }

    public List<String> getLabelIds() {
        return labelIds;
    }

    public void setLabelIds(List<String> labelIds) {
        this.labelIds = labelIds;
    }
}
