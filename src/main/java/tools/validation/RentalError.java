package tools.validation;

import tools.enums.ErrorCode;

public record RentalError(String field, String message, ErrorCode errorCode, Object rejectedValue) {}