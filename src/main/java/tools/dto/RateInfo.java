package tools.dto;

import tools.enums.ToolType;

public record RateInfo(ToolType toolType, double dailyCharge, boolean weekdayCharge, boolean weekendCharge, boolean holidayCharge){}