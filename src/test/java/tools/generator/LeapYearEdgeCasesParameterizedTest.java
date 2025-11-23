
package tools.generator;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;
import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import tools.dto.RentalAgreement;
import tools.dto.RentalRequest;
import tools.testUtil.TestFixtures;

class LeapYearEdgeCasesParameterizedTest {

    private final RentalAgreementGenerator generator = new RentalAgreementGenerator();

    // Cases:
    // A) LADDER checkout 2020-02-28, 3 days -> 2/29 (Sat), 3/1 (Sun), 3/2 (Mon).
    //    Ladder charges weekends & weekdays -> 3 charge days.
    // B) JACKHAMMER checkout 2020-02-27, 4 days -> 2/28 (Fri), 2/29 (Sat), 3/1 (Sun), 3/2 (Mon).
    //    Jackhammer charges weekdays only -> 2 charge days.
    // C) CHAINSAW checkout 2020-02-28, 2 days -> 2/29 (Sat), 3/1 (Sun).
    //    Chainsaw weekendCharge=false -> 0 charge days.
    static Stream<org.junit.jupiter.params.provider.Arguments> leapYearCases() {
        return Stream.of(
            org.junit.jupiter.params.provider.Arguments.of(TestFixtures.LADW, LocalDate.of(2020, 2, 28), 3, 0, 3, 5.97, 5.97, LocalDate.of(2020, 3, 2)),
            org.junit.jupiter.params.provider.Arguments.of(TestFixtures.JAKD, LocalDate.of(2020, 2, 27), 4, 0, 2, 5.98, 5.98, LocalDate.of(2020, 3, 2)),
            org.junit.jupiter.params.provider.Arguments.of(TestFixtures.CHNS, LocalDate.of(2020, 2, 28), 2, 0, 0, 0.00, 0.00, LocalDate.of(2020, 3, 1))
        );
    }

    @ParameterizedTest(name = "Leap case: {0} {1} days={2}")
    @MethodSource("leapYearCases")
    void leap_year_logic(tools.dto.Tool tool,
                         LocalDate checkout,
                         int days,
                         int discount,
                         int expChargeDays,
                         double expPre,
                         double expFinal,
                         LocalDate expDue) {
        RentalAgreement ra = generator.generateAgreement(new RentalRequest(tool, days, discount, checkout));
        assertEquals(expDue, ra.dueDate());
        assertEquals(expChargeDays, ra.chargeDays());
        assertEquals(expPre, ra.prediscountCharge(), 1e-6);
        assertEquals(expFinal, ra.finalCharge(), 1e-6);
    }
}
