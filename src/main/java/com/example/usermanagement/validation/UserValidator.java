package com.example.usermanagement.validation;

import com.example.usermanagement.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserValidator {

	public void validateMandatoryFields(User user) {
		if (user == null) {
			throw new IllegalArgumentException("User payload cannot be null");
		}

		if (isBlank(user.getUserName())) {
			throw new IllegalArgumentException("User name is mandatory");
		}

		if (isBlank(user.getMobileNumber())) {
			throw new IllegalArgumentException("Mobile number is mandatory");
		}

		if (isBlank(user.getEmailId())) {
			throw new IllegalArgumentException("Email is mandatory");
		}
	}

	private boolean isBlank(String value) {
		return value == null || value.trim().isEmpty();
	}

}

