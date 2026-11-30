public abstract class Student {
    protected String name;                    // 姓名
    protected String[] courses;               // 课程
    protected double[] scores;                // 各课程成绩

    public Student(String name, String[] courses, double[] scores) {
        this.name = name;
        this.courses = courses;
        this.scores = scores;
    }

    public double average() {                 // 平均成绩（父类统一计算）
        double sum = 0;
        for (double s : scores) {
            sum += s;
        }
        return sum / scores.length;
    }

    public abstract String getType();         // 学生类别，由子类给出

    public abstract String getLevel(double avg);  // 等级标准，由子类决定

    @Override
    public String toString() {
        return name + "（" + getType() + "）平均分：" + Math.round(average() * 100) / 100.0
                + "，等级：" + getLevel(average());
    }
}
