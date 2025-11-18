package com.library.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for User creation and retrieval.
 */
@Data
@NoArgsConstructor
public class UserDTO {
    private Long id;
    private String name;
    private String email;
    private String membershipType;
}
