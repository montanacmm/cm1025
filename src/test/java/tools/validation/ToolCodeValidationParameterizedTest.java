package tools.validation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import tools.dto.RentalRequest;
import tools.dto.Tool;
import tools.enums.Brand;
import tools.enums.ErrorCode;
import tools.enums.ToolType;
import tools.testUtil.TestFixtures;

class ToolCodeValidationParameterizedTest {

    private final RentalValidator validator = new RentalValidator();

    static Stream<org.junit.jupiter.params.provider.Arguments> invalidCodes() {
        return Stream.of(
            org.junit.jupiter.params.provider.Arguments.of("", ErrorCode.NOTBLANK),
            org.junit.jupiter.params.provider.Arguments.of("   ", ErrorCode.NOTBLANK),
            org.junit.jupiter.params.provider.Arguments.of("ladw", ErrorCode.INVALID_CODE),
            org.junit.jupiter.params.provider.Arguments.of("L@DW", ErrorCode.INVALID_CODE),
            org.junit.jupiter.params.provider.Arguments.of("LAD", ErrorCode.INVALID_CODE),
            org.junit.jupiter.params.provider.Arguments.of("LADWW", ErrorCode.INVALID_CODE)
        );
    }

    @ParameterizedTest(name = "Invalid code rejected: '{0}'")
    @MethodSource("invalidCodes")
    void invalid_codes_are_rejected(String codeInput, ErrorCode expected) {
        Tool bad = new Tool(codeInput, ToolType.LADDER, Brand.WERNER, TestFixtures.LADDER_RATE);
        var req = new RentalRequest(bad, 1, 0, LocalDate.of(2020, 2, 28));
        List<RentalError> errors = validator.validate(req);
        assertTrue(errors.stream().anyMatch(e -> "tool.code".equals(e.field()) && e.errorCode() == expected),
                   () -> "Expected error for code='" + codeInput + "' but was: " + errors);
    }
}