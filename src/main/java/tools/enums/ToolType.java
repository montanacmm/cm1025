package tools.enums;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public enum ToolType {
	CHAINSAW ("Chainsaw"),
	LADDER ("Ladder"),
	JACKHAMMER ("Jackhammer");
	
	private final String type;
	
	private static final Map<String, ToolType> BY_TYPE = new HashMap<>();
	static {
        for (ToolType e: values()) {
        	BY_TYPE.put(e.type, e);
        }
    }
	
	private ToolType(String type) {
		this.type = type;
	}
	
	public static ToolType enumByType(String type) {
	    return BY_TYPE.get(type);
	}

    public String toValue() {
    	for (Entry<String, ToolType> entry : BY_TYPE.entrySet()) {
            if (entry.getValue() == this)
                return entry.getKey();
        }

        return null; // or fail
    }
}