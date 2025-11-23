package tools.generator;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;
import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import tools.dto.RentalAgreement;
import tools.dto.RentalRequest;
import tools.testUtil.TestFixtures;

class RentalAgreementGeneratorParameterizedTest {
    private final RentalAgreementGenerator generator = new RentalAgreementGenerator();

    static Stream<org.junit.jupiter.params.provider.Arguments> mandatoryCases() {
        return Stream.of(
            // code, tool, checkout, days, discount, expChargeDays, expPre, expDisc, expFinal, expDue
            org.junit.jupiter.params.provider.Arguments.of(
                "CASE1_INVALID", TestFixtures.JAKR, LocalDate.of(2015, 9, 3), 5, 101, 2, 5.98, 6.04, -0.06, LocalDate.of(2015, 9, 8)
            ),
            org.junit.jupiter.params.provider.Arguments.of(
                "CASE2_LADW", TestFixtures.LADW, LocalDate.of(2020, 7, 2), 3, 10, 1, 1.99, 0.20, 1.79, LocalDate.of(2020, 7, 5)
            ),
            org.junit.jupiter.params.provider.Arguments.of(
                "CASE3_CHNS", TestFixtures.CHNS, LocalDate.of(2015, 7, 2), 5, 25, 4, 5.96, 1.49, 4.47, LocalDate.of(2015, 7, 7)
            ),
            org.junit.jupiter.params.provider.Arguments.of(
                "CASE4_JAKD", TestFixtures.JAKD, LocalDate.of(2015, 9, 3), 6, 0, 3, 8.97, 0.00, 8.97, LocalDate.of(2015, 9, 9)
            ),
            org.junit.jupiter.params.provider.Arguments.of(
                "CASE5_JAKR", TestFixtures.JAKR, LocalDate.of(2015, 7, 2), 9, 0, 5, 14.95, 0.00, 14.95, LocalDate.of(2015, 7, 11)
            ),
            org.junit.jupiter.params.provider.Arguments.of(
                "CASE6_JAKR", TestFixtures.JAKR, LocalDate.of(2015, 7, 2), 4, 50, 1, 2.99, 1.50, 1.50, LocalDate.of(2015, 7, 6)
            )
        );
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("mandatoryCases")
    void generator_mandatory_cases(String caseName,
                                   tools.dto.Tool tool,
                                   LocalDate checkout,
                                   int days,
                                   int discount,
                                   int expChargeDays,
                                   double expPre,
                                   double expDiscount,
                                   double expFinal,
                                   LocalDate expDue) {
        RentalAgreement ra = generator.generateAgreement(
            new RentalRequest(tool, days, discount, checkout)
        );
        assertEquals(expDue, ra.dueDate());
        assertEquals(expChargeDays, ra.chargeDays());
        assertEquals(expPre, ra.prediscountCharge(), 1e-6);
        assertEquals(expDiscount, ra.discountAmount(), 1e-6);
        assertEquals(expFinal, ra.finalCharge(), 1e-6);
    }
}
