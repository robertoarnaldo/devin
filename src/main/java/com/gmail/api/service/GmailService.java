package com.gmail.api.service;

import com.gmail.api.dto.EmailDto;
import com.gmail.api.dto.EmailListResponse;
import com.google.api.services.gmail.Gmail;
import com.google.api.services.gmail.model.ListMessagesResponse;
import com.google.api.services.gmail.model.Message;
import com.google.api.services.gmail.model.MessagePartHeader;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class GmailService {

    private static final String USER_ID = "me";

    private final Gmail gmail;

    public GmailService(Gmail gmail) {
        this.gmail = gmail;
    }

    public EmailListResponse listEmails(int maxResults, String pageToken, String query) throws IOException {
        Gmail.Users.Messages.List request = gmail.users().messages().list(USER_ID)
                .setMaxResults((long) maxResults);

        if (pageToken != null && !pageToken.isEmpty()) {
            request.setPageToken(pageToken);
        }

        if (query != null && !query.isEmpty()) {
            request.setQ(query);
        }

        ListMessagesResponse response = request.execute();

        List<Message> messages = response.getMessages();
        if (messages == null || messages.isEmpty()) {
            return new EmailListResponse(Collections.emptyList(), 0, null);
        }

        List<EmailDto> emailDtos = new ArrayList<>();
        for (Message messageSummary : messages) {
            Message fullMessage = gmail.users().messages().get(USER_ID, messageSummary.getId())
                    .setFormat("metadata")
                    .setMetadataHeaders(List.of("From", "To", "Subject", "Date"))
                    .execute();

            emailDtos.add(convertToDto(fullMessage));
        }

        return new EmailListResponse(
                emailDtos,
                emailDtos.size(),
                response.getNextPageToken()
        );
    }

    public EmailDto getEmailById(String messageId) throws IOException {
        Message message = gmail.users().messages().get(USER_ID, messageId)
                .setFormat("metadata")
                .setMetadataHeaders(List.of("From", "To", "Subject", "Date"))
                .execute();

        return convertToDto(message);
    }

    private EmailDto convertToDto(Message message) {
        String from = getHeader(message, "From");
        String to = getHeader(message, "To");
        String subject = getHeader(message, "Subject");
        String date = getHeader(message, "Date");

        return new EmailDto(
                message.getId(),
                message.getThreadId(),
                from,
                to,
                subject,
                date,
                message.getSnippet(),
                message.getLabelIds()
        );
    }

    private String getHeader(Message message, String headerName) {
        if (message.getPayload() == null || message.getPayload().getHeaders() == null) {
            return null;
        }
        return message.getPayload().getHeaders().stream()
                .filter(header -> headerName.equalsIgnoreCase(header.getName()))
                .map(MessagePartHeader::getValue)
                .findFirst()
                .orElse(null);
    }
}
