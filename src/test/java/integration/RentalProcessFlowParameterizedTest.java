package integration;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import tools.dto.RentalAgreement;
import tools.dto.RentalRequest;
import tools.enums.ErrorCode;
import tools.generator.RentalAgreementGenerator;
import tools.testUtil.TestFixtures;
import tools.validation.RentalError;
import tools.validation.RentalValidator;

class RentalProcessFlowParameterizedTest {

    private final RentalValidator validator = new RentalValidator();
    private final RentalAgreementGenerator generator = new RentalAgreementGenerator();

    static Stream<org.junit.jupiter.params.provider.Arguments> invalidCases() {
        return Stream.of(
            org.junit.jupiter.params.provider.Arguments.of(
                TestFixtures.JAKR, LocalDate.of(2015, 9, 3), 5, 101, ErrorCode.INVALID_DISCOUNT
            )
        );
    }

    static Stream<org.junit.jupiter.params.provider.Arguments> validCases() {
        return Stream.of(
        	org.junit.jupiter.params.provider.Arguments.of(TestFixtures.LADW, LocalDate.of(2020, 7, 2), 3, 10, 1, 1.99, 1.79, LocalDate.of(2020, 7, 5)),
            org.junit.jupiter.params.provider.Arguments.of(TestFixtures.CHNS, LocalDate.of(2015, 7, 2), 5, 25, 4, 5.96, 4.47, LocalDate.of(2015, 7, 7)),
            org.junit.jupiter.params.provider.Arguments.of(TestFixtures.JAKD, LocalDate.of(2015, 9, 3), 6, 0, 3, 8.97, 8.97, LocalDate.of(2015, 9, 9)),
            org.junit.jupiter.params.provider.Arguments.of(TestFixtures.JAKR, LocalDate.of(2015, 7, 2), 9, 0, 5, 14.95, 14.95, LocalDate.of(2015, 7, 11)),
            org.junit.jupiter.params.provider.Arguments.of(TestFixtures.JAKR, LocalDate.of(2015, 7, 2), 4, 50, 1, 2.99, 1.50, LocalDate.of(2015, 7, 6))
        );
    }

    @ParameterizedTest
    @MethodSource("invalidCases")
    void invalid_input_shows_errors(tools.dto.Tool tool, LocalDate checkout, int days, int discount, ErrorCode expectedCode) {
        RentalRequest request = new RentalRequest(tool, days, discount, checkout);
        List<RentalError> errors = validator.validate(request);
        assertFalse(errors.isEmpty());
        assertTrue(errors.stream().anyMatch(e -> e.errorCode() == expectedCode));
    }

    @ParameterizedTest
    @MethodSource("validCases")
    void valid_input_generates_and_prints(tools.dto.Tool tool,
                                          LocalDate checkout,
                                          int days,
                                          int discount,
                                          int expChargeDays,
                                          double expPre,
                                          double expFinal,
                                          LocalDate expDue) {
        RentalRequest request = new RentalRequest(tool, days, discount, checkout);
        List<RentalError> errors = validator.validate(request);
        System.out.println(errors);
        assertTrue(errors.isEmpty());

        RentalAgreement ra = generator.generateAgreement(request);
        String printed = ra.printAgreement();

        assertAll(
            () -> assertTrue(printed.contains("Tool code: " + tool.code())),
            () -> assertTrue(printed.contains("Tool type: " + tool.type().toValue())),
            () -> assertTrue(printed.contains("Tool brand: " + tool.brand().toBrand())),
            () -> assertTrue(printed.contains("Rental days: " + days)),
            () -> assertTrue(printed.contains("Checkout date: " + checkout)),
            () -> assertTrue(printed.contains("Due date: " + expDue)),
            () -> assertTrue(printed.contains("Charge days: " + expChargeDays))
        );
        assertEquals(expDue, ra.dueDate());
        assertEquals(expChargeDays, ra.chargeDays());
        assertEquals(expPre, ra.prediscountCharge(), 1e-6);
        assertEquals(expFinal, ra.finalCharge(), 1e-6);
    }
}
