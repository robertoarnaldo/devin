package com.gmail.api.controller;

import com.gmail.api.dto.EmailDto;
import com.gmail.api.dto.EmailListResponse;
import com.gmail.api.service.GmailService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@RequestMapping("/api/emails")
public class GmailController {

    private final GmailService gmailService;

    public GmailController(GmailService gmailService) {
        this.gmailService = gmailService;
    }

    @GetMapping
    public ResponseEntity<EmailListResponse> listEmails(
            @RequestParam(defaultValue = "10") int maxResults,
            @RequestParam(required = false) String pageToken,
            @RequestParam(required = false) String query) throws IOException {

        EmailListResponse response = gmailService.listEmails(maxResults, pageToken, query);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmailDto> getEmail(@PathVariable String id) throws IOException {
        EmailDto email = gmailService.getEmailById(id);
        return ResponseEntity.ok(email);
    }
}
