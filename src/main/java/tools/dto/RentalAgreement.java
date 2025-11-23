package tools.dto;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.time.LocalDate;

public record RentalAgreement(Tool tool, int rentalDays, LocalDate checkoutDate, LocalDate dueDate, double dailyRentalCharge, int chargeDays, 
		double prediscountCharge, int discountPercent, double discountAmount, double finalCharge) {
	
	public double prediscountCharge() {
		// We use this so that our double always returns 2 decimal places.
		return BigDecimal.valueOf(prediscountCharge)
	    .setScale(2, RoundingMode.HALF_UP).doubleValue();
	}
	
	public double discountAmount() {
		// We use this so that our double always returns 2 decimal places.
		return BigDecimal.valueOf(discountAmount)
	    .setScale(2, RoundingMode.HALF_UP).doubleValue();
	}
	
	public double finalCharge() {
		// We use this so that our double always returns 2 decimal places.
		return BigDecimal.valueOf(finalCharge)
	    .setScale(2, RoundingMode.HALF_UP).doubleValue();
	}
	
	public String printAgreement() {
		NumberFormat formatter = NumberFormat.getCurrencyInstance();
		StringBuilder sb = new StringBuilder("");
		
		sb.append("Tool code: " + tool.code());
		sb.append(System.lineSeparator());
		sb.append("Tool type: " + tool.type().toValue());
		sb.append(System.lineSeparator());
		sb.append("Tool brand: " + tool.brand().toBrand());
		sb.append(System.lineSeparator());
		sb.append("Rental days: " + rentalDays);
		sb.append(System.lineSeparator());
		sb.append("Checkout date: " + checkoutDate.toString());
		sb.append(System.lineSeparator());
		sb.append("Due date: " + dueDate.toString());
		sb.append(System.lineSeparator());
		sb.append("Daily rental charge: " + formatter.format(dailyRentalCharge));
		sb.append(System.lineSeparator());
		sb.append("Charge days: " + chargeDays);
		sb.append(System.lineSeparator());
		sb.append("Prediscount charge: " + formatter.format(prediscountCharge));
		sb.append(System.lineSeparator());
		sb.append("Discount percent: " + discountPercent +"%");
		sb.append(System.lineSeparator());
		sb.append("Discount amount: " + formatter.format(discountAmount));
		sb.append(System.lineSeparator());
		sb.append("Final charge: " + formatter.format(finalCharge));
		
		return sb.toString();
	}
}