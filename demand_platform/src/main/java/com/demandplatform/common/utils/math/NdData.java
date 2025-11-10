package com.demandplatform.common.utils.math;

import java.util.Arrays;
import java.util.List;

public class NdData {
    private double mean;
    private double stdev;
    private double max;
    private double min;
    private double[] x;
    private double[] data;
    private List<Long> y;
    private List<Double> xNodeData;

    public double getMean() {
        return mean;
    }

    public void setMean(double mean) {
        this.mean = mean;
    }

    public double getStdev() {
        return stdev;
    }

    public void setStdev(double stdev) {
        this.stdev = stdev;
    }

    public double getMax() {
        return max;
    }

    public void setMax(double max) {
        this.max = max;
    }

    public double getMin() {
        return min;
    }

    public void setMin(double min) {
        this.min = min;
    }

    public double[] getX() {
        return x;
    }

    public void setX(double[] x) {
        this.x = x;
    }

    public double[] getData() {
        return data;
    }

    public void setData(double[] data) {
        this.data = data;
    }

    public List<Long> getY() {
        return y;
    }

    public void setY(List<Long> y) {
        this.y = y;
    }

    public List<Double> getxNodeData() {
        return xNodeData;
    }

    public void setxNodeData(List<Double> xNodeData) {
        this.xNodeData = xNodeData;
    }

    @Override
    public String toString() {
        return "NdData{" + "mean=" + mean + ", stdev=" + stdev + ", max=" + max + ", min=" + min + ", x="
                + Arrays.toString(x) + ", ndData=" + Arrays.toString(data) + ", y=" + y + '}';
    }
}
