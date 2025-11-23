package tools.enums;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public enum Brand {
	DEWALT("DeWalt"),
	RIGID("Rigid"),
	STIHL("Stihl"),
	WERNER("Werner");
	
	private final String brand;
	
	private static final Map<String, Brand> BY_BRAND = new HashMap<>();
	static {
        for (Brand e: values()) {
        	BY_BRAND.put(e.brand, e);
        }
    }
	
	private Brand(String brand) {
		this.brand = brand;
	}
	
	public static Brand enumByBrand(String brand) {
	    return BY_BRAND.get(brand);
	}

    public String toBrand() {
    	for (Entry<String, Brand> entry : BY_BRAND.entrySet()) {
            if (entry.getValue() == this)
                return entry.getKey();
        }

        return null; // or fail
    }
}