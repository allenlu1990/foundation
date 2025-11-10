package com.demandplatform.common.utils.email;

import com.demandplatform.common.utils.StringUtils;
import com.demandplatform.common.utils.email.domain.AttachmentFile;
import com.demandplatform.common.utils.email.domain.EmailTableBean;
import com.demandplatform.framework.aspectj.lang.annotation.Email;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.springframework.stereotype.Component;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static com.demandplatform.common.utils.DateUtils.*;
import static com.demandplatform.common.utils.StringUtils.isNumeric;

/**
 * @author allen
 * @date 2021年08月25日 9:15
 */
@Component
public class EmailUtils {

    private final static String RED_STYLE = "style=\"background-color: #FF0000;color: white;\"";
    private final static String BLUE_STYLE = "style=\"background-color: #0000FF;color: white;\"";
    private final static String GREEN_STYLE = "style=\"background-color: #00FF00;\"";
    private final static String YELLOW_STYLE = "style=\"background-color: #dbf10e;\"";
    private final static String headHtml = "<!DOCTYPE html><html lang=\"en\" style=\"width: 1200;\"><head>\n" +
            "<meta http-equiv=\"Content-Type\" content=\"text/html; charset=utf-8\"><title>Table_Simple CSS for HTML tables</title>\n" +
            "<meta name=\"viewport\" content=\"width=device-width, initial-scale=1\">\n" +
            "<style type=\"text/css\">\n" +
            "html {\n" +
            "    font-family: 黑体;\n" +
            "    -ms-text-size-adjust: 100%;\n" +
            "    -webkit-text-size-adjust: 100%;\n" +
            "}\n" +
            " \n" +
            "body {\n" +
            "    margin: 10px;\n" +
            "}\n" +
            "table {\n" +
            "    border-collapse: collapse;\n" +
            "    border-spacing: 0;\n" +
            "    border: 1;\n" +
            "}\n" +
            " \n" +
            "TD {\n" +
            "\tWHITE-SPACE: nowrap; WORD-BREAK: keep-all; PADDING-BOTTOM: 0px;  PADDING-TOP: 0px; PADDING-LEFT: 0px; PADDING-RIGHT: 0px;\tvertical-align:middle; \n" +
            "\ttext-align:center;\n" +
            "}\n" +
            "TH {\n" +
            "\tWHITE-SPACE: nowrap; WORD-BREAK: keep-all; PADDING-BOTTOM: 0px; font-weight: bold; PADDING-TOP: 0px; PADDING-LEFT: 0px; PADDING-RIGHT: 0px;\tvertical-align:middle; \n" +
            "\ttext-align:center;\n" +
            "}\n" +
            ".pure-table {\n" +
            "\tBORDER-TOP: #1f2022 1px solid; BORDER-RIGHT: #1f2022 1px solid; BORDER-COLLAPSE: collapse; BORDER-BOTTOM: #1f2022 1px solid; EMPTY-CELLS: show; BORDER-SPACING: 0; BORDER-LEFT: #1f2022 1px solid\n" +
            "}\n" +
            ".pure-table CAPTION {\n" +
            "\tCOLOR: #000; TEXT-ALIGN: center; FONT: italic 85%/1 arial,sans-serif\n" +
            "}\n" +
            ".pure-table TD {\n" +
            "\tOVERFLOW: visible; PADDING-BOTTOM: 0.1em; PADDING-TOP: 0.1em; PADDING-LEFT: 1em; BORDER-LEFT: #121412 1px solid; PADDING-RIGHT: 1em\n" +
            "}\n" +
            ".pure-table TH {\n" +
            "\tOVERFLOW: visible; PADDING-BOTTOM: 0.1em; PADDING-TOP: 0.1em; PADDING-LEFT: 1em; BORDER-LEFT: #121412 1px solid; PADDING-RIGHT: 1em\n" +
            "}\n" +
            ".pure-table THEAD {\n" +
            "\tFONT-SIZE: 12px; VERTICAL-ALIGN: bottom; COLOR: #000; TEXT-ALIGN: left; BACKGROUND-COLOR:#EEEFF3\n" +
            "}\n" +
            ".pure-table TD {\n" +
            "\tFONT-SIZE: 12px; BACKGROUND-COLOR: transparent\n" +
            "}\n" +
            ".green {\n" +
            "\tBACKGROUND-COLOR: #00FF00\n" +
            "}\n" +
            ".red {\n" +
            "\tBACKGROUND-COLOR: #FF0000;color: white;\n" +
            "}\n" +
            ".yellow {\n" +
            "\tBACKGROUND-COLOR: #dbf10e\n" +
            "}\n" +
            "\n" +
            ".contentexplain2{\n" +
            "    margin-top: 20px;\n" +
            "}\n" +
            ".containex{\n" +
            "    position: relative;\n" +
            "}\n" +
            "</style>\n" +
            "</head>\n" +
            "<body>\n" +
            "<div style=\"width:100%;border:1px solid white;display:table-cell;vertical-align:middle;\" align=\"left\">  \n" +
            "<div align=\"left\" >\n" +
            "    <div style=\"margin:6px;margin-left:500px\">\n" +
            "        <span style=\"FONT-SIZE: 20px; FONT-WEIGHT: bold; COLOR: blue\">";
    private final static String headHtml2 =
            "</span>\n" +
                    "<div style=\"margin-left: 50px;\" id=\"contentexplain1\">\n" +
                    "   <span style=\"FONT-SIZE: 14px; FONT-WEIGHT: bold; COLOR: red\">注意：具体应用说明见左下角</span>\n" +
                    "</div>\n" +
                    "</div>\n";

    private final static String signatureHtml = "<div style=\"margin-top:14pt;margin-bottom:12pt;margin-left:7.5pt;\"><font color=\"#0060A0\"><b>智能制造推进部</b></font><font size=\"2\" color=\"#0060A0\"><span style=\"font-size:10pt;\" lang=\"en-US\"><br>\n" +
            "\n" +
            "Mobile: (86) 17321585143/5143</span></font><font size=\"2\" color=\"#0060A0\"><span style=\"font-size:10pt;\" lang=\"en-US\"><br>\n" +
            "\n" +
            "</span></font><font size=\"2\" color=\"#0060A0\"><span style=\"font-size:10pt;\">地址：南通高新区希望大道</span></font><font size=\"2\" color=\"#0060A0\"><span style=\"font-size:10pt;\" lang=\"en-US\">168</span></font><font size=\"2\" color=\"#0060A0\"><span style=\"font-size:10pt;\">号</span></font><font size=\"2\" color=\"#0060A0\"><span style=\"font-size:10pt;\" lang=\"en-US\"><br>\n" +
            "\n" +
            "E-mail: </span></font><a href=\"mailto:dingling@scc.com.cn\" target=\"_blank\" rel=\"noopener noreferrer\"><font size=\"2\"><span style=\"font-size:10pt;\" lang=\"en-US\"><font color=\"blue\">dingling@scc.com.cn</font></span></font></a><font size=\"2\" color=\"#0060A0\"><span style=\"font-size:10pt;\" lang=\"en-US\">\n" +
            "</span></font><font size=\"2\" color=\"#0060A0\"><span style=\"font-size:10pt;\" lang=\"en-US\"><br>\n" +
            "\n" +
            "</span></font><font size=\"2\" color=\"#0060A0\"><span style=\"font-size:10pt;\">本邮件包含信息归发件人及发件人所在组织所有。请接收者注意保密，未经发件人书面许可，不得向任何第三方组织和个人透露本邮件所含信息的全部或部分。如果您错收本邮件，请您立即电话或邮件通知发件人并删除本邮件。</span></font><font size=\"2\" color=\"#0060A0\"><span style=\"font-size:10pt;\" lang=\"en-US\">\n" +
            "</span></font><font size=\"2\" color=\"#0060A0\"><span style=\"font-size:10pt;\" lang=\"en-US\"><br>\n" +
            "\n" +
            "</span></font><font size=\"2\" color=\"#0060A0\"><span style=\"font-size:10pt;\" lang=\"en-US\"><br>\n" +
            "\n" +
            "This email and any files transmitted with it are confidential and intended solely for the use of the individual or entity to whom they are addressed. If you have received this email in error please notify the originator of the message.</span></font></div>";

    private final static String endHtml = "</div>\n</body>\n</html>";

    private String title;
    private String html;
    private List<String> receiverEmails;
    private List<AttachmentFile> attachmentFiles;

    public EmailUtils init(String title, List<String> summaryList, List<EmailTableBean> tables, List<String> receiverEmails, List<String> remindList) {
        return init(title, summaryList, tables, receiverEmails, remindList, null);
    }

    public EmailUtils init(String title, List<String> summaryList, List<EmailTableBean> tables, List<String> remindList) {
        return init(title, summaryList, tables, null, remindList, null);
    }

    public EmailUtils init(String title, List<String> summaryList, List<EmailTableBean> tables, List<String> receiverEmails, List<String> remindList, List<AttachmentFile> attachmentFiles) {
        this.title = title;
        this.receiverEmails = receiverEmails;
        this.attachmentFiles = attachmentFiles;
        this.html = headHtml + title + headHtml2
                + generateSummaryHtml(summaryList)
                + generateTableHtml(tables)
                + generateRemindHtml(remindList)
                +signatureHtml
                + endHtml;
        return this;
    }

    public EmailUtils init(String title, List<String> summaryList, String tableHtml, List<String> remindList) {
        this.title = title;
        this.html = headHtml + title + headHtml2
                + generateSummaryHtml(summaryList)
                + tableHtml
                + generateRemindHtml(remindList)
                + signatureHtml
                + endHtml;
        return this;
    }

    private String generateRemindHtml(List<String> remindList) {
        if (remindList != null && remindList.size() > 0) {
            StringBuilder remind = new StringBuilder();
            remind.append("<div style=\"margin-top: 20px;\"  align=\"left\" id=\"contentexplain\">\n" +
                    "        <div  class=\"contentexplain2\"  style=\" width: 80%;\">\n" +
                    "            <span style=\"FONT-SIZE:14px; margin-top: 20px; FONT-WEIGHT: bold; COLOR:gray\">--------------------字段说明及使用-------------------</span>\n" +
                    "            <br>");
            remindList.forEach(s -> remind.append("    <span style=\" FONT-SIZE:12px;  COLOR: blue\">" + s + "</span>\n <br>"));
            remind.append("</div></div>\n");
            return remind.toString();
        } else {
            return "";
        }
    }

    private String generateTableHtml(List<EmailTableBean> tables) {
        ArrayList<String> tableStrings = new ArrayList<>();
        tableStrings.add("<div>\n");
        for (EmailTableBean table : tables) {
            tableStrings.add(" <div style=\"display: inline-block; margin-right: 50px;\">\n" +
                    "    <span style=\"font-size: 16px;font-weight: bold;\" >" + table.tableTitle + "</span>\n");
            if (StringUtils.isEmpty(table.tableHtml)) {
                tableStrings.add(generateTableHtml(table.tableDatas, table.clazz, table.tableTitle, table.width));
            } else {
                tableStrings.add(table.tableHtml);
            }

            tableStrings.add(" </div>\n");
        }
        tableStrings.add("\n</div>");
        return tableStrings.stream().collect(Collectors.joining("\n"));
    }

    public <T> String generateTableHtml(List<T> list, Class<T> clazz, String tableTitle, Integer width) {
        // 将list需要合并的列分组
        groupList(list, clazz);

        List<FieldInfo> fields = new ArrayList<FieldInfo>();
        List<Field> tempFields = new ArrayList<>();
        tempFields.addAll(Arrays.asList(clazz.getSuperclass().getDeclaredFields()));
        tempFields.addAll(Arrays.asList(clazz.getDeclaredFields()));
        for (Field field : tempFields) {
            if (field.isAnnotationPresent(Email.class)) {
                Email attr = field.getAnnotation(Email.class);
                if (attr != null) {
                    fields.add(new FieldInfo(field, attr));
                }
            }
        }
        StringBuilder tableHeader = new StringBuilder();
        tableHeader.append(
                "    <table class=\"pure-table\" border=\"1\" style=\"border-collapse:collapse;width:" + width + "px;\">\n" +
                "        <thead>\n");
        tableHeader.append(generateTableHeaderHtml(fields));
        tableHeader.append("        </thead>\n");

        tableHeader.append("        <tbody>\n");
        list.forEach(d -> {
            tableHeader.append("          <tr>\n");
            tableHeader.append(generateTableBodyHtml(d, fields));
            tableHeader.append("          </tr>\n");
        });
        tableHeader.append("    </tbody>\n" + "    </table>\n");
        return tableHeader.toString();
    }

    private String generateTableHeaderHtml(List<FieldInfo> fields) {
        StringBuilder tableHeader = new StringBuilder();
        List<FieldInfo> showFields = fields.stream().filter(field -> field.email.rowspan() > 0).collect(Collectors.toList());
        if (showFields.size() > 0) {
            tableHeader.append("               <tr>\n");
            showFields.forEach(v -> {
                Email attr = v.email;
                if (attr.dayType() != Email.DayType.DAY_0) {
                    tableHeader.append("                <th rowSpan=\"" + attr.rowspan() + "\" colSpan=\"" + attr.colspan() + "\" >" + generateDateTime(attr.dayType()) + "</th>\n");
                } else {
                    tableHeader.append("                <th rowSpan=\"" + attr.rowspan() + "\" colSpan=\"" + attr.colspan() + "\" >" + attr.name() + "</th>\n");
                }
            });
            tableHeader.append("               </tr>\n");
        }

        List<FieldInfo> childFields = new ArrayList<>();
        List<FieldInfo> withColSpan = fields.stream().filter(v -> v.email.colspan() > 1).collect(Collectors.toList());
        withColSpan.forEach(o -> {
            Class oClazz = o.field.getType();
            Field[] declaredFields = oClazz.getDeclaredFields();
            List<Field> oFields = Arrays.stream(declaredFields).filter(f -> f.isAnnotationPresent(Email.class)).collect(Collectors.toList());
            oFields.forEach(filed -> {
                Email attr = filed.getAnnotation(Email.class);
                if (attr != null) {
                    childFields.add(new FieldInfo(filed, attr));
                }
            });
        });
        if (childFields.size() > 0) {
            tableHeader.append(generateTableHeaderHtml(childFields));
        }
        return tableHeader.toString();
    }

    private <T> String generateTableBodyHtml(T item, List<FieldInfo> fields) {
        StringBuilder tableBody = new StringBuilder();
        try {
            T vo = (T) item;
            for (FieldInfo os : fields) {
                Field field = os.field;
                Email email = os.email;
                field.setAccessible(true);
                Object value = field.get(vo);
                if (email.colspan() == 1) {

                    // 是否为需要合并的行
                    if (email.hasRowspan()) {
                        String targetAttrName = email.rowspanAttrName();
                        Field targetFiled = vo.getClass().getDeclaredField(targetAttrName);
                        targetFiled.setAccessible(true);
                        Object targetValue = targetFiled.get(vo);
                        if (targetValue == null) {
                            tableBody.append("          <td");
                        } else {
                            if (Integer.parseInt(targetValue.toString()) > 0) {
                                tableBody.append("          <td rowSpan=\"" + targetValue + "\"");
                            } else {
                                continue;
                            }
                        }
                    } else {
                        tableBody.append("          <td");
                    }
                    if (value == null) {
                        tableBody.append("></td>\n");
                    } else {
                        if (email.isHaveCSS()) {
                            if (isNumeric(value.toString())) {
                                String colorAttrName = email.colorAttrName();
                                if (colorAttrName.equals("")) {
                                    if (email.compareType() == Email.CompareType.CPK) {
                                        tableBody.append(" " + chooseCpkClass(Double.parseDouble(value.toString())) + " >" + value.toString() + "</td>\n");
                                    } else if (email.compareType() == Email.CompareType.CMK) {
                                        tableBody.append(" " + chooseCmkClass(Double.parseDouble(value.toString())) + " >" + value.toString() + "</td>\n");
                                    } else if (email.compareType() == Email.CompareType.ONLINE_RATING) {
                                        tableBody.append(" " + chooseOnLineRatingClass(Double.parseDouble(value.toString())) + " >" + value.toString() + "</td>\n");
                                    } else {
                                        String targetAttrName = email.compareWithAttrName();
                                        Field targetFiled = vo.getClass().getDeclaredField(targetAttrName);
                                        targetFiled.setAccessible(true);
                                        Object targetValue = targetFiled.get(vo);
                                        if (targetValue == null) {
                                            tableBody.append(">" + value.toString() + "</td>\n");
                                        } else {
                                            if (email.compareType() == Email.CompareType.LSS) {
                                                tableBody.append(" " + chooseClass(Double.parseDouble(value.toString()), Double.parseDouble(targetValue.toString()), 0) + " >" + value.toString() + "</td>\n");
                                            } else {
                                                tableBody.append(" " + chooseClass(Double.parseDouble(value.toString()), Double.parseDouble(targetValue.toString()), 1) + " >" + value.toString() + "</td>\n");
                                            }
                                        }
                                    }
                                } else {
                                    Field colorTypeField = vo.getClass().getDeclaredField(colorAttrName);
                                    colorTypeField.setAccessible(true);
                                    Email.ColorType colorType = (Email.ColorType) colorTypeField.get(vo);
                                    if (colorType == null) {
                                        tableBody.append(">" + value.toString() + "</td>\n");
                                    } else {
                                        tableBody.append(" " + colorType.value() + " >" + value.toString() + "</td>\n");
                                    }
                                }
                            } else {
                                String colorAttrName = email.colorAttrName();
                                if (colorAttrName.equals("")) {
                                    if (email.compareType() == Email.CompareType.TIME_WARN) {
                                        tableBody.append(" " + chooseTimeWarnClass(value.toString()) + " >" + value.toString() + "</td>\n");
                                    } else if (email.compareType() == Email.CompareType.BASIC_ABILITY_RESULT) {
                                        tableBody.append(" " + RED_STYLE + " >" + value.toString() + "</td>\n");
                                    } else {
                                        if (value.toString().contains("是")) {
                                            tableBody.append(" " + RED_STYLE + " >" + value.toString() + "</td>\n");
                                        } else if (value.toString().contains("否")) {
                                            tableBody.append(" " + GREEN_STYLE + " >" + value.toString() + "</td>\n");
                                        } else {
                                            tableBody.append(">" + value.toString() + "</td>\n");
                                        }
                                    }
                                } else {
                                    Field colorTypeField = vo.getClass().getDeclaredField(colorAttrName);
                                    colorTypeField.setAccessible(true);
                                    Email.ColorType colorType = (Email.ColorType) colorTypeField.get(vo);
                                    if (colorType == null) {
                                        tableBody.append(">" + value.toString() + "</td>\n");
                                    } else {
                                        tableBody.append(" " + colorType.value() + " >" + value.toString() + "</td>\n");
                                    }
                                }
                            }
                        } else {
                            tableBody.append(">" + value.toString() + "</td>\n");
                        }
                    }
                }

                if (email.colspan() > 1) {
                    List<FieldInfo> childFields = new ArrayList<>();
                    Class oClazz = field.getType();
                    Field[] declaredFields = oClazz.getDeclaredFields();
                    List<Field> oFields = Arrays.stream(declaredFields).filter(f -> f.isAnnotationPresent(Email.class)).collect(Collectors.toList());
                    oFields.forEach(filed -> {
                        Email attr = filed.getAnnotation(Email.class);
                        if (attr != null) {
                            childFields.add(new FieldInfo(filed, attr));
                        }
                    });
                    tableBody.append(generateTableBodyHtml(value, childFields));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return tableBody.toString();
    }

    private String generateSummaryHtml(List<String> summaryList) {
        if (summaryList != null && summaryList.size() > 0) {
            StringBuilder summary = new StringBuilder();
            summary.append("<div style=\"background-color:#EEEFF3;\" align=\"left\" >\n");
            summaryList.forEach(s -> summary.append("    <span style=\"FONT-SIZE: 14px; FONT-WEIGHT: bold; COLOR: black\">" + s + "</span>\n <br>"));
            summary.append("</div>");
            summary.append("</div>");
            return summary.toString();
        } else{
            return "";
        }
    }

    /**
     * 将需要合并的列分组设值
     * @param list
     * @param clazz
     * @return
     */
    private <T> void groupList(List<T> list, Class<T> clazz) {
        List<Field> fields = new ArrayList<>();
        fields.addAll(Arrays.asList(clazz.getSuperclass().getDeclaredFields()));
        fields.addAll(Arrays.asList(clazz.getDeclaredFields()));
        for (Field field : fields) {
            if (field.isAnnotationPresent(Email.class)) {
                Email attr = field.getAnnotation(Email.class);
                if (attr != null) {
                    if (attr.colspan() == 1 && attr.hasRowspan() && StringUtils.isNotEmpty(attr.rowspanAttrName())) {
                        groupListByParams(list, field, attr.rowspanAttrName());
                    } else if (attr.colspan() > 1) {
                        field.setAccessible(true);
                        List<T> detailList = list.stream().map(object -> {
                            try {
                                return (T)field.get(object);
                            } catch (IllegalAccessException e) {
                                e.printStackTrace();
                                return null;
                            }
                        }).collect(Collectors.toList());
                        groupList(detailList, (Class<T>)field.getType());
                    }
                }
            }
        }
    }

    /**
     * 设置主对象的需要合并列的参数
     * @param list
     * @param field
     * @param rowspanAttrName
     * @param <T>
     */
    private <T> void groupListByParams(List<T> list, Field field, String rowspanAttrName) {
        if (list.size() > 0) {
            int lastPoint = 0;
            try {
                field.setAccessible(true);
                Method setParam = list.get(0).getClass().getMethod("set" + org.apache.commons.lang3.StringUtils.capitalize(rowspanAttrName), Integer.class);
                for (int i = 1; i < list.size(); i++) {
                    Object lastValue = field.get(list.get(lastPoint));
                    Object value = field.get(list.get(i));
                    if (lastValue == null || value == null) {
                        if (lastValue == value) {
                            setParam.invoke(list.get(i), 0);
                            continue;
                        }
                    } else {
                        if (lastValue.equals(value)) {
                            setParam.invoke(list.get(i), 0);
                            continue;
                        }
                    }
                    setParam.invoke(list.get(lastPoint), i - lastPoint);
                    lastPoint = i;
                }
                setParam.invoke(list.get(lastPoint), list.size() - lastPoint);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private String chooseClass(Double value, Double target, Integer ruleType) {
        if (ruleType == 0) {
            return value > target ? RED_STYLE : GREEN_STYLE;
        } else {
            return value >= target ? GREEN_STYLE : RED_STYLE;
        }
    }

    private String chooseCpkClass(Double value) {
        if (Double.valueOf(value) > 1.33) {
            return GREEN_STYLE;
        } else if (Double.valueOf(value) < 1.0) {
            return RED_STYLE;
        } else {
            return YELLOW_STYLE;
        }
    }

    private String chooseCmkClass(Double value) {
        if (Double.valueOf(value) > 1.67) {
            return GREEN_STYLE;
        } else if (Double.valueOf(value) < 1.0) {
            return RED_STYLE;
        } else {
            return YELLOW_STYLE;
        }
    }

    private String chooseTimeWarnClass(String value) {
        long dateSecondPoor = getDateSecondPoor(parseDate(value), getNowDate());
        if (dateSecondPoor > 60 * 60 * 24 * 3) {
            return GREEN_STYLE;
        } else if (dateSecondPoor < 0) {
            return RED_STYLE;
        } else {
            return YELLOW_STYLE;
        }
    }

    private String chooseOnLineRatingClass(Double value) {
        if (value < 80) {
            return RED_STYLE;
        }
        if (value < 90) {
            return YELLOW_STYLE;
        }
        if (value < 100) {
            return GREEN_STYLE;
        }
        return BLUE_STYLE;
    }

    private String generateDateTime(Email.DayType type) {
        switch (type) {
            case TODAY:
                return getDate();
            case DAY_1:
                return getLastSixDayTime().get(5);
            case DAY_2:
                return getLastSixDayTime().get(4);
            case DAY_3:
                return getLastSixDayTime().get(3);
            case DAY_4:
                return getLastSixDayTime().get(2);
            case DAY_5:
                return getLastSixDayTime().get(1);
            case DAY_6:
                return getLastSixDayTime().get(0);
            case MONTH_0:
                return DateFormatUtils.format(getCurrentTime(), "yyyy-MM");
            case MONTH_1:
                return getLastNMonth(getDate(), 1);
            case MONTH_2:
                return getLastNMonth(getDate(), 2);
            case MONTH_3:
                return getLastNMonth(getDate(), 3);
            case WEEK_0:
                return getLastNWeekList(getDate(), 4).get(3);
            case WEEK_1:
                return getLastNWeekList(getDate(), 4).get(2);
            case WEEK_2:
                return getLastNWeekList(getDate(), 4).get(1);
            case WEEK_3:
                return getLastNWeekList(getDate(), 4).get(0);
            default:
                return "";
        }
    }

    public List<String> getReceiverEmails() {
        return receiverEmails;
    }

    public void setReceiverEmails(List<String> receiverEmails) {
        this.receiverEmails = receiverEmails;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getHtml() {
        return html;
    }

    public void setHtml(String html) {
        this.html = html;
    }

    public List<AttachmentFile> getAttachmentFiles() {
        return attachmentFiles;
    }

    public void setAttachmentFiles(List<AttachmentFile> attachmentFiles) {
        this.attachmentFiles = attachmentFiles;
    }

    class FieldInfo {
        protected Field field;
        protected Email email;

        public FieldInfo(Field field, Email email) {
            this.field = field;
            this.email = email;
        }
    }

}
