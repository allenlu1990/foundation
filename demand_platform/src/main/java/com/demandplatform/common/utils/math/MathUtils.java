package com.demandplatform.common.utils.math;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.DoubleStream;
import java.util.stream.Stream;

import static com.demandplatform.common.utils.DateUtils.getClassTime;
import static com.demandplatform.common.utils.DateUtils.getDateSecondPoor;
import static com.demandplatform.common.utils.DateUtils.getNowDate;

public class MathUtils {
    private static final int SPLITNUMBER = 10;

    public static double Sum(List<Double> data) {
        double sum = 0;
        for (Double d : data) {
            sum += d;
        }
        return sum;
    }

    public static double Mean(List<Double> data) {
        double mean = 0;
        mean = Sum(data) / data.size();
        return mean;
    }

    // population variance 总体方差
    public static double POP_Variance(List<Double> data) {
        double variance = 0;
        // for (int i = 0; i < data.size(); i++) {
        // variance = variance + (Math.pow((data[i] - Mean(data)), 2));
        // }
        for (Double d : data) {
            variance = variance + (Math.pow((d - Mean(data)), 2));
        }
        variance = variance / data.size();
        return variance;
    }

    // population standard deviation 总体标准差
    public static double POP_STD_dev(List<Double> data) {
        double std_dev;
        std_dev = Math.sqrt(POP_Variance(data));
        return std_dev;
    }

    // sample variance 样本方差
    public static double Sample_Variance(List<Double> data) {
        double variance = 0;
        // for (int i = 0; i < data.size(); i++) {
        // variance = variance + (Math.pow((data[i] - Mean(data)), 2));
        // }
        for (Double d : data) {
            variance = variance + (Math.pow((d - Mean(data)), 2));
        }
        variance = variance / (data.size() - 1);
        return variance;
    }

    // sample standard deviation 样本标准差
    public static double Sample_STD_dev(List<Double> data) {
        double std_dev;
        std_dev = Math.sqrt(Sample_Variance(data));
        return std_dev;
    }

    public static double Max(List<Double> data) {
        return data.stream().max(Comparator.comparing(i -> i)).get();
    }

    public static double Min(List<Double> data) {
        return data.stream().min(Comparator.comparing(i -> i)).get();
    }

    public static double NormalDistribution(double x, double mean, double stddev) {
        return NumberFormat.DoubleFormat(
                (1 / Math.sqrt(2 * Math.PI) * stddev) * Math.exp(-1 * ((x - mean) * (x - mean)) / (2 * stddev * stddev)),
                "0.0000000");
        // return (1 / Math.sqrt(2 * Math.PI) * stddev) * Math.exp( -1 * ((x-mean) * (x-mean)) / (2 * stddev * stddev));
    }

    public static double DutyCaculator(long n1, long n2) {
        return NumberFormat.DoubleFormat((Math.abs(n1 - n2) * 1.0 / getDateSecondPoor(getNowDate(), getClassTime())) * 100, "0.00");
    }

    public static double Cpk_Caculator(List<Double> data, double uppercase, double lowercase) {
        double std_dev = Sample_STD_dev(data);
        double avg = Mean(data);
        double v1 = (uppercase - avg) / (3 * std_dev);
        double v2 = (avg - lowercase) / (3 * std_dev);
        return Math.abs(Math.min(v1, v2));
    }

    public static double Range_Caculator(List<Double> data) {
        double range = 0;
        for (int i = 0; i < data.size() - 1; i++) {
            range += Math.abs(data.get(i) - data.get(i + 1));
        }
        return range / ((data.size() - 1) * 1.128);
    }

    public static double Cpk_Caculator_Range(List<Double> data, double uppercase, double lowercase) {
        double std_dev = Range_Caculator(data);
        double avg = Mean(data);
        double v1 = (uppercase - avg) / (3 * std_dev);
        double v2 = (avg - lowercase) / (3 * std_dev);
        if (std_dev > 0) {
            return Math.min(v1, v2);
        } else {
            return 99.0;
        }
    }

    public static NdData formatNdData(List<Double> nodeValueList) {
        if (nodeValueList.size() > 0) {
            double mean = MathUtils.Mean(nodeValueList);
            double stdev = MathUtils.Sample_STD_dev(nodeValueList);
            double max = MathUtils.Max(nodeValueList);
            double min = MathUtils.Min(nodeValueList);
            double interval = NumberFormat.DoubleFormat((max - min) / SPLITNUMBER, "0.0000000");
//            double[] x = DoubleStream.iterate(min, item -> item + interval).limit(SPLITNUMBER)
//                    .map(d -> NumberFormat.DoubleFormat(d, "0.00000")).toArray();
            double[] x = DoubleStream.iterate(min - (10 * interval), item -> item + interval).limit(SPLITNUMBER * 3)
                    .map(d -> NumberFormat.DoubleFormat(d, "0.00000")).toArray();
            double[] ndData = Arrays.stream(x).map(d -> MathUtils.NormalDistribution(d, mean, stdev)).toArray();
            List<Long> freData = Stream.iterate(1, i -> i + 1).limit((SPLITNUMBER * 3) - 1).map(i -> {
                double upper = x[i];
                double lower = x[i - 1];
                long count = nodeValueList.stream().filter(d -> {
                    if (d >= lower && d < upper) {
                        return true;
                    } else {
                        return false;
                    }
                }).count();
                return count;
            }).collect(Collectors.toList());
            long maxCount = nodeValueList.stream().filter(d -> {
                if (d >= x[(SPLITNUMBER * 3) - 1] && d <= max) {
                    return true;
                } else {
                    return false;
                }
            }).count();
            freData.add(maxCount);
            NdData nd = new NdData();
            nd.setMax(max);
            nd.setMin(min);
            nd.setMean(mean);
            nd.setData(ndData);
            nd.setStdev(stdev);
            nd.setX(x);
            nd.setY(freData);
            nd.setxNodeData(nodeValueList);
            return nd;
        } else {
            return null;
        }

    }

    public static boolean filterContainHoldOn(int m) {
        String binaryString = Integer.toBinaryString(m);
        StringBuilder reverseBinaryString = new StringBuilder(binaryString).reverse();
        if (reverseBinaryString.length() >= 3) {
            return reverseBinaryString.substring(2, 3).equals("1") ? true : false;
        } else {
            return false;
        }
    }
}
