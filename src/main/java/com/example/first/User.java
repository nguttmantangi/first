package com.example.first;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

@Document (collection = "user")
@Data
public class User {
    private String id;
    private String username;
    private Integer password;
}
