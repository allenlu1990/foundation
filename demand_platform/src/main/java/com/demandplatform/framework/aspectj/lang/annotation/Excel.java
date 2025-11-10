package com.demandplatform.framework.aspectj.lang.annotation;

import org.apache.poi.ss.usermodel.IndexedColors;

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
public @interface Excel {
    /**
     * 导出到Excel中的名字.
     */
    public String name() default "";

    /**
     * 日期格式, 如: yyyy-MM-dd
     */
    public String dateFormat() default "";

    /**
     * 读取内容转表达式 (如: 0=男,1=女,2=未知)
     */
    public String readConverterExp() default "";

    /**
     * 导出类型（0数字 1字符串）
     */
    public ColumnType cellType() default ColumnType.STRING;

    /**
     * 导出时在excel中每个列的高度 单位为字符
     */
    public double height() default 14;

    /**
     * 导出时在excel中每个列的宽 单位为字符
     */
    public double width() default 16;

    /**
     * 文字后缀,如% 90 变成90%
     */
    public String suffix() default "";

    /**
     * 当值为空时,字段的默认值
     */
    public String defaultValue() default "";

    /**
     * 提示信息
     */
    public String prompt() default "";

    /**
     * 设置只能选择不能输入的列内容.
     */
    public String[] combo() default {};

    /**
     * 是否导出数据,应对需求:有时我们需要导出一份模板,这是标题需要但内容需要用户手工填写.
     */
    public boolean isExport() default true;

    /**
     * 另一个类中的属性名称,支持多级获取,以小数点隔开
     */
    public String targetAttr() default "";

    /**
     * 字段类型（0：导出导入；1：仅导出；2：仅导入）
     */
    Type type() default Type.ALL;

    /**
     * 当前元素表头的层级 如("A,B") A为第一层表头，B为第二层表头即当前元素name
     * @return
     */
    String groupNames() default "";

    /**
     * 当前元素的排序
     * @return
     */
    int orderNum() default 0;

    /**
     * 是否是List (如: true=是,false=否)
     */
    boolean isList() default false;

    ListDataShowType listDataShowType() default ListDataShowType.ALL_LABEL;

    /**
     * 数据属性 (如: 0=标题,1=值) (List内元素专用)
     */
    DataAttr dataAttr() default DataAttr.VALUE;

    // 单元格颜色设置
    /**
     * 字段颜色样式的类别
     */
    ColorStyleType colorStyleType() default ColorStyleType.NO_COLOR;

    /**
     * 另一个类中的属性名称,支持多级获取,以小数点隔开
     */
    String compareWithAttrName() default "";

    /**
     * 字段类型（0：小于；1：大于）
     */
    CompareType compareType() default CompareType.LSS;

    /**
     * 统一设置一列单元格的颜色
     */
    IndexedColors colColor() default IndexedColors.AQUA;

    public enum Type {
        ALL(0), EXPORT(1), IMPORT(2);

        private final int value;

        Type(int value) {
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

    enum ListDataShowType {
        TITLE_LABEL(0), VALUE_LABEL(1), ALL_LABEL(2);

        private final int value;

        ListDataShowType(int value) {
            this.value = value;
        }

        public int value() {
            return this.value;
        }
    }

    enum DataAttr {
        TITLE(0), VALUE(1);

        private final int value;

        DataAttr(int value) {
            this.value = value;
        }

        public int value() {
            return this.value;
        }
    }

    enum ColorStyleType {
        NO_COLOR(0), COMPARE_COLOR(1), COL_COLOR(2);

        private final int value;

        ColorStyleType(int value) {
            this.value = value;
        }

        public int value() {
            return this.value;
        }
    }

    enum CompareType {
        LSS(0), GTR(1);

        private final int value;

        CompareType(int value) {
            this.value = value;
        }

        public int value() {
            return this.value;
        }
    }

}