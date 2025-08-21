package com.trishamistrypersonal.calendar.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("owner")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Owner {
    @Id
    private String id;       // ownerId
    private String name;     // ownerName
    private String email;    // ownerEmail
}