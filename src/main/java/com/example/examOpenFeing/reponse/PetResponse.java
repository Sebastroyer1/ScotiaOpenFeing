package com.example.examOpenFeing.reponse;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Getter
@Setter
@ToString
public class PetResponse {
    private UUID transactionId;
    private LocalDateTime dateCreate;
    private String status;
    private String name;
}
