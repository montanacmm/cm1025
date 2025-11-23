package tools.dto;

import tools.enums.Brand;
import tools.enums.ToolType;

public record Tool(String code, ToolType type, Brand brand, RateInfo rateInfo) {}