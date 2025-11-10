package com.demandplatform.common.utils.math;

import java.text.DecimalFormat;

public class NumberFormat {
    public static double DoubleFormat(double data, String formatSample) {
        return Double.parseDouble(new DecimalFormat(formatSample).format(data));
    }
}
