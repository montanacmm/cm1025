package tools.validation;

import java.util.ArrayList;
import java.util.List;

import tools.dto.RentalRequest;
import tools.enums.ErrorCode;

public class RentalValidator {
	public RentalValidator() {}
	
	public List<RentalError> validate(RentalRequest rentalRequest) {
		List<RentalError> errors = new ArrayList<>();
		
		if(rentalRequest.tool() == null){
			errors.add(new RentalError("tool", "Tool not provided", ErrorCode.NOTNULL, null));
		}
		

		// Validate tool code
		if (rentalRequest.tool() != null) {
		    String code = rentalRequest.tool().code();
		    if (code == null || code.trim().isEmpty()) {
		        errors.add(new RentalError("tool.code", "Tool code cannot be blank", ErrorCode.NOTBLANK, code));
		    } else if (!code.matches("^[A-Z]{4}$")) {
		        errors.add(new RentalError("tool.code", "Tool code must be 4 uppercase letters", ErrorCode.INVALID_CODE, code));
		    }
		}

		
		if(rentalRequest.rentalDayCount()<=0) {
			errors.add(new RentalError("rentalDayCount", "Rental Day count cannot be less than 1 day", ErrorCode.MINIMUM_DAYS, rentalRequest.rentalDayCount()));
		}
		
		if(rentalRequest.discountPercent()<0) {
			errors.add(new RentalError("discountPercent", "Discount Percenot cannot be negative", ErrorCode.NOTNEGATIVE, rentalRequest.discountPercent()));
		}
		
		if(rentalRequest.discountPercent()>100) {
			errors.add(new RentalError("discountPercent", "Discount Percenot cannot be greater than 100", ErrorCode.INVALID_DISCOUNT, rentalRequest.discountPercent()));
		}
		
		if(rentalRequest.checkoutDate() == null){
			errors.add(new RentalError("checkoutDate", "Checkout Date is null", ErrorCode.NOTNULL, null));
		}
		
		return errors;
	}
}