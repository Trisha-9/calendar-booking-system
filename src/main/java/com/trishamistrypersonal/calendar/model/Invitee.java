package com.trishamistrypersonal.calendar.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("invitee")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Invitee {
    @Id
    private String id;       // inviteeId
    private String name;     // inviteeName
    private String email;    // inviteeEmail
}