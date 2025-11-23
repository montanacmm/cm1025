package tools.testUtil;

import tools.dto.RateInfo;
import tools.dto.Tool;
import tools.enums.Brand;
import tools.enums.ToolType;

public final class TestFixtures {
    public static final RateInfo LADDER_RATE =
        new RateInfo(ToolType.LADDER, 1.99, true, true, false);
    public static final RateInfo CHAINSAW_RATE =
        new RateInfo(ToolType.CHAINSAW, 1.49, true, false, true);
    public static final RateInfo JACKHAMMER_RATE =
        new RateInfo(ToolType.JACKHAMMER, 2.99, true, false, false);

    public static final Tool CHNS =
        new Tool("CHNS", ToolType.CHAINSAW, Brand.STIHL, CHAINSAW_RATE);
    public static final Tool JAKD =
        new Tool("JAKD", ToolType.JACKHAMMER, Brand.DEWALT, JACKHAMMER_RATE);
    public static final Tool JAKR =
        new Tool("JAKR", ToolType.JACKHAMMER, Brand.STIHL, JACKHAMMER_RATE);
    public static final Tool LADW =
        new Tool("LADW", ToolType.LADDER, Brand.WERNER, LADDER_RATE);

    private TestFixtures() {}
}