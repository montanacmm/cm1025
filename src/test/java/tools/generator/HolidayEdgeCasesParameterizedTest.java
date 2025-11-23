package tools.generator;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;
import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import tools.dto.RentalAgreement;
import tools.dto.RentalRequest;
import tools.testUtil.TestFixtures;

class HolidayEdgeCasesParameterizedTest {

    private final RentalAgreementGenerator generator = new RentalAgreementGenerator();

    // Case A: 2015 — July 4 is Saturday; observed holiday is Friday July 3.
    // Checkout 2015-07-02 for 2 days covers 7/3 and 7/4.
    static Stream<org.junit.jupiter.params.provider.Arguments> july3Observed_whenFourthIsSaturday() {
        return Stream.of(
            // tool, checkout, days, discount, expChargeDays, expPre, expFinal
            org.junit.jupiter.params.provider.Arguments.of(TestFixtures.LADW, LocalDate.of(2015, 7, 2), 2, 0, 0, 0.00, 0.00),
            org.junit.jupiter.params.provider.Arguments.of(TestFixtures.CHNS, LocalDate.of(2015, 7, 2), 2, 0, 2, 2.98, 2.98)
        );
    }

    // Case B: 2021 — July 4 is Sunday; observed holiday is Monday July 5.
    // Checkout 2021-07-03 for 3 days covers 7/4 (Sun, actual), 7/5 (Mon, observed), 7/6 (Tue).
    static Stream<org.junit.jupiter.params.provider.Arguments> july5Observed_whenFourthIsSunday() {
        return Stream.of(
            org.junit.jupiter.params.provider.Arguments.of(TestFixtures.LADW, LocalDate.of(2021, 7, 3), 3, 0, 1, 1.99, 1.99),
            org.junit.jupiter.params.provider.Arguments.of(TestFixtures.CHNS, LocalDate.of(2021, 7, 3), 3, 0, 3, 4.47, 4.47)
        );
    }

    // Case C: Labor Day — first Monday in September (2015-09-07).
    // Checkout 2015-09-04 for 3 days covers 9/5 (Sat), 9/6 (Sun), 9/7 (Mon, Labor Day).
    static Stream<org.junit.jupiter.params.provider.Arguments> laborDayFirstMonday() {
        return Stream.of(
            org.junit.jupiter.params.provider.Arguments.of(TestFixtures.LADW, LocalDate.of(2015, 9, 4), 3, 0, 2, 3.98, 3.98),
            org.junit.jupiter.params.provider.Arguments.of(TestFixtures.CHNS, LocalDate.of(2015, 9, 4), 3, 0, 1, 1.49, 1.49)
        );
    }

    @ParameterizedTest(name = "July 3 observed: {0}")
    @MethodSource("july3Observed_whenFourthIsSaturday")
    void july3_observed_logic(tools.dto.Tool tool,
                              LocalDate checkout,
                              int days,
                              int discount,
                              int expChargeDays,
                              double expPre,
                              double expFinal) {
        RentalAgreement ra = generator.generateAgreement(new RentalRequest(tool, days, discount, checkout));
        assertEquals(expChargeDays, ra.chargeDays());
        assertEquals(expPre, ra.prediscountCharge(), 1e-6);
        assertEquals(expFinal, ra.finalCharge(), 1e-6);
    }

    @ParameterizedTest(name = "July 5 observed: {0}")
    @MethodSource("july5Observed_whenFourthIsSunday")
    void july5_observed_logic(tools.dto.Tool tool,
                              LocalDate checkout,
                              int days,
                              int discount,
                              int expChargeDays,
                              double expPre,
                              double expFinal) {
        RentalAgreement ra = generator.generateAgreement(new RentalRequest(tool, days, discount, checkout));
        assertEquals(expChargeDays, ra.chargeDays());
        assertEquals(expPre, ra.prediscountCharge(), 1e-6);
        assertEquals(expFinal, ra.finalCharge(), 1e-6);
    }

    @ParameterizedTest(name = "Labor Day: {0}")
    @MethodSource("laborDayFirstMonday")
    void labor_day_logic(tools.dto.Tool tool,
                         LocalDate checkout,
                         int days,
                         int discount,
                         int expChargeDays,
                         double expPre,
                         double expFinal) {
        RentalAgreement ra = generator.generateAgreement(new RentalRequest(tool, days, discount, checkout));
        assertEquals(expChargeDays, ra.chargeDays());
        assertEquals(expPre, ra.prediscountCharge(), 1e-6);
        assertEquals(expFinal, ra.finalCharge(), 1e-6);
    }
}