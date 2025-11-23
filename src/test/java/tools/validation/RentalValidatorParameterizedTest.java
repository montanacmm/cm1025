package tools.validation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import tools.dto.RentalRequest;
import tools.dto.Tool;
import tools.enums.ErrorCode;
import tools.testUtil.TestFixtures;

class RentalValidatorParameterizedTest {

    private final RentalValidator validator = new RentalValidator();

    static Stream<Arguments> nonPositiveDays() {
        return Stream.of(
            Arguments.of(0),
           Arguments.of(-1)
        );
    }

    static Stream<org.junit.jupiter.params.provider.Arguments> discountBounds() {
        return Stream.of(
            Arguments.of(-1, ErrorCode.NOTNEGATIVE),
            Arguments.of(101, ErrorCode.INVALID_DISCOUNT)
        );
    }
    
    static Stream<Arguments> nullTool() {
        return Stream.of(
            Arguments.of(null, ErrorCode.NOTNULL)
        );
    }
    
    static Stream<Arguments> nullCheckoutDate() {
        return Stream.of(
            Arguments.of(null, ErrorCode.NOTNULL)
        );
    }

    @ParameterizedTest
    @MethodSource("nonPositiveDays")
    void non_positive_days_are_rejected(int days) {
        RentalRequest request = new RentalRequest(TestFixtures.JAKR, days, 0, LocalDate.of(2015, 9, 3));
        List<RentalError> errors = validator.validate(request);
        assertTrue(errors.stream().anyMatch(e -> e.errorCode() == ErrorCode.MINIMUM_DAYS));
    }

    @ParameterizedTest
    @MethodSource("discountBounds")
    void discount_bounds_enforced(int discount, ErrorCode expected) {
        RentalRequest request = new RentalRequest(TestFixtures.JAKR, 5, discount, LocalDate.of(2015, 9, 3));
        List<RentalError> errors = validator.validate(request);
        assertTrue(errors.stream().anyMatch(e -> e.errorCode() == expected));
    }
    
    @ParameterizedTest
    @MethodSource("nullTool")
    void null_Tool_are_rejected(Tool tool, ErrorCode expected) {
        RentalRequest request = new RentalRequest(null, 5, 0, LocalDate.of(2015, 9, 3));
        List<RentalError> errors = validator.validate(request);
        assertTrue(errors.stream().anyMatch(e -> e.errorCode() == expected));
    }
    
    @ParameterizedTest
    @MethodSource("nullCheckoutDate")
    void null_Checkout_date_are_rejected(Tool tool, ErrorCode expected) {
        RentalRequest request = new RentalRequest(TestFixtures.JAKR, 5, 0, null);
        List<RentalError> errors = validator.validate(request);
        assertTrue(errors.stream().anyMatch(e -> e.errorCode() == expected));
    }
}
