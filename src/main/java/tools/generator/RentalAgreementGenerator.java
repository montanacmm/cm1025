package tools.generator;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Month;

import tools.dto.RateInfo;
import tools.dto.RentalAgreement;
import tools.dto.RentalRequest;

public class RentalAgreementGenerator{
	public RentalAgreementGenerator() {}
	
	public RentalAgreement generateAgreement(RentalRequest request) {
		RateInfo rateInfo = request.tool().rateInfo();
		
		LocalDate checkoutDate = request.checkoutDate();
		int rentalDays = request.rentalDayCount();
		int chargeDays = processChargeDays(rateInfo, checkoutDate, rentalDays);
		double preDicountCharge = processRentalCharge(rateInfo, chargeDays);
		int discountPercent = request.discountPercent();
		double discountAmount = preDicountCharge * (discountPercent/100.00);
		
		return new RentalAgreement(request.tool(), rentalDays, checkoutDate, checkoutDate.plusDays(rentalDays),
				request.tool().rateInfo().dailyCharge(), chargeDays, preDicountCharge, request.discountPercent(), discountAmount,
				preDicountCharge - discountAmount);
	}
	
	private boolean isChargeDay(RateInfo rateInfo, LocalDate date) {
		boolean charge = false;
		
		int dayOfWeek = date.getDayOfWeek().getValue();
		
		if(dayOfWeek <=5){
			charge = rateInfo.weekdayCharge();
			
			if(isHoliday(date)) {
				charge = rateInfo.holidayCharge();
			}
		}else{
			charge = rateInfo.weekendCharge();
			
			if(isHoliday(date)) {
				charge = rateInfo.holidayCharge();
			}
		}
		
		return charge;
	}
	
	private boolean isHoliday(LocalDate d) {
		// Independence Day (observed)
		if (d.getMonth() == Month.JULY) {
			if (d.getDayOfMonth() == 4)
				return true; // actual July 4
			if (d.getDayOfMonth() == 3 && d.getDayOfWeek() == DayOfWeek.FRIDAY)
				return true; // observed when 4th is Sat
			if (d.getDayOfMonth() == 5 && d.getDayOfWeek() == DayOfWeek.MONDAY)
				return true; // observed when 4th is Sun
		}
		// Labor Day: first Monday in September
		if (d.getMonth() == Month.SEPTEMBER && d.getDayOfWeek() == DayOfWeek.MONDAY && d.getDayOfMonth() <= 7)
			return true;

		return false;
	}
	
	private int processChargeDays(RateInfo rateInfo, LocalDate checkoutDate,  int rentalDayCount) {
		int chargeDays = 0;
		
		for(int x = 1; x <= rentalDayCount; x++) {
			if(isChargeDay(rateInfo, checkoutDate.plusDays(x))) {
				chargeDays++;
			}
		}
		
		return chargeDays;
	}
	
	private double processRentalCharge(RateInfo rateInfo, int chargeDays) {
		return rateInfo.dailyCharge() * (chargeDays*1.0);
	}
}