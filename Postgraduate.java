public class Postgraduate extends Student {
    public Postgraduate(String name, String[] courses, double[] scores) {
        super(name, courses, scores);
    }

    @Override
    public String getType() {
        return "研究生";
    }

    @Override
    public String getLevel(double avg) {      // 表1 右列：研究生标准更高
        if (avg >= 90) return "优秀";
        if (avg >= 80) return "良好";
        if (avg >= 70) return "一般";
        if (avg >= 60) return "及格";
        return "不及格";
    }
}
