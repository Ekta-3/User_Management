package com.example.usermanagement.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "Users")
@Schema(description = "User entity representing a user in the system")
public class User {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Schema(description = "User ID (auto-generated, read-only)", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
	private long id;

	@Schema(description = "Unique username", example = "johndoe", required = true)
	private String userName;

	@Schema(description = "User's first name", example = "John")
	private String firstName;

	@Schema(description = "User's last name", example = "Doe")
	private String lastName;

	@Schema(description = "Unique mobile number", example = "1234567890", required = true)
	private String mobileNumber;

	@Schema(description = "Unique email address", example = "john.doe@example.com", required = true)
	private String emailId;

	@Schema(description = "Primary address", example = "123 Main Street")
	private String address1;

	@Schema(description = "Secondary address", example = "Apt 4B")
	private String address2;

}
