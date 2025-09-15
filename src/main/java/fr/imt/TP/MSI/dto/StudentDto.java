package fr.imt.TP.MSI.dto;

import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StudentDto {
    private UUID email;            // generated
    private String firstname;
    private String lastname;
    private String studentNumber;
    private String specialityName; // reference by name
    private Instant lastLoginTimestamp;
}
