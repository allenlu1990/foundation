package com.demandplatform.common.utils.email.demo;

import com.demandplatform.framework.aspectj.lang.annotation.Email;

/**
 * @author allen
 * @date 2021年08月30日 14:08
 */
public class TestEmailBean {

    @Email(name = "姓名", rowspan = 2)
    private String name;
    @Email(name = "年龄", rowspan = 2)
    private Integer age;

    @Email(name = "day1", dayType = Email.DayType.DAY_1, colspan = 3)
    private Score score1;

    @Email(name = "day2", dayType = Email.DayType.MONTH_0, colspan = 3)
    private Score score2;


    class Score {
        @Email(name = "分数", isHaveCSS = true, compareWithAttrName = "target", compareType = Email.CompareType.GTR)
        private Integer score;
        @Email(name = "目标")
        private Integer target;
        @Email(name = "下一目标")
        private Integer target22;
        @Email(name = "备注")
        private String remark;

        public Score(Integer score, Integer target) {
            this.score = score;
            this.target = target;
            this.target22 = target;
            this.remark = "";
        }

        public Integer getScore() {
            return score;
        }

        public void setScore(Integer score) {
            this.score = score;
        }

        public Integer getTarget() {
            return target;
        }

        public void setTarget(Integer target) {
            this.target = target;
        }

        @Override
        public String toString() {
            return "Score{" +
                    "score=" + score +
                    ", target=" + target +
                    '}';
        }
    }


    public TestEmailBean(String name, Integer age, Integer score, Integer target) {
        this.name = name;
        this.age = age;
        this.score1 = new Score(score, target);
        this.score2 = new Score(score, target);
    }

    public Score getScore1() {
        return score1;
    }

    public void setScore1(Score score1) {
        this.score1 = score1;
    }

    public Score getScore2() {
        return score2;
    }

    public void setScore2(Score score2) {
        this.score2 = score2;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }


}
