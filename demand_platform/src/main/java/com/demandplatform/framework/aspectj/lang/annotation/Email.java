package com.demandplatform.framework.aspectj.lang.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 自定义导出Excel数据注解
 *
 * @author ruoyi
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface Email {
    /**
     * 生成Email中Table的列名字.
     */
    public String name() default "";

    /**
     * 生成Email中行数
     */
    public int rowspan() default 1;

    /**
     * 生成Email中列数.
     */
    public int colspan() default 1;

    public ColumnType cellType() default ColumnType.STRING;

    public DayType dayType() default DayType.DAY_0;

    /**
     * 字段是否有CSS样式
     */
    public boolean isHaveCSS() default false;

    /**
     * 另一个类中的属性名称,支持多级获取,以小数点隔开
     */
    public String compareWithAttrName() default "";

    /**
     * 字段类型（0：小于；1：大于）
     */
    CompareType compareType() default CompareType.CPK;

    /**
     * 颜色属性名
     */
    public String colorAttrName() default "";

    /**
     * 颜色类型
     */
    ColorType colorType() default ColorType.GREEN_STYLE;

    /**
     * 字段是否有CSS样式
     */
    public boolean hasRowspan() default false;

    /**
     * 另一个类中的属性名称,支持多级获取,以小数点隔开
     */
    public String rowspanAttrName() default "";

    public enum CompareType {
        LSS(0), GTR(1), CPK(3), CMK(4), TIME_WARN(5), ONLINE_RATING(6), GOLD_REACH_TARGET(7),BASIC_ABILITY_RESULT(8);

        private final int value;

        CompareType(int value) {
            this.value = value;
        }

        public int value() {
            return this.value;
        }
    }

    public enum ColumnType {
        NUMERIC(0), STRING(1);

        private final int value;

        ColumnType(int value) {
            this.value = value;
        }

        public int value() {
            return this.value;
        }
    }

    public enum DayType {
        DAY_0(0), DAY_1(1), DAY_2(2), DAY_3(3), DAY_4(4), DAY_5(5), DAY_6(6), TODAY(9),
        MONTH_0(10), MONTH_1(11), MONTH_2(12), MONTH_3(13),
        WEEK_0(30), WEEK_1(31), WEEK_2(32), WEEK_3(33)
        ;

        private final int value;

        DayType(int value) {
            this.value = value;
        }

        public int value() {
            return this.value;
        }
    }

    public enum ColorType{
        RED_STYLE("style=\"background-color: #FF0000;color: white;\""), BLUE_STYLE("style=\"background-color: #0000FF;color: white;\""),
        GREEN_STYLE("style=\"background-color: #00FF00;\""), YELLOW_STYLE("style=\"background-color: #dbf10e;\""),WHITE_STYLE("style=\"background-color: #fff;\"");

        private final String value;

        ColorType(String value){
            this.value = value;
        }

        public String value(){
            return this.value;
        }
    }
}
