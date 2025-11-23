package tools.dto;

import java.time.LocalDate;

public record RentalRequest(Tool tool, int rentalDayCount, int discountPercent, LocalDate checkoutDate) {}