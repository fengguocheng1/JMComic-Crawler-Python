public class Undergraduate extends Student {
    public Undergraduate(String name, String[] courses, double[] scores) {
        super(name, courses, scores);
    }

    @Override
    public String getType() {
        return "本科生";
    }

    @Override
    public String getLevel(double avg) {      // 表1 左列：本科生标准
        if (avg >= 80) return "优秀";
        if (avg >= 70) return "良好";
        if (avg >= 60) return "一般";
        if (avg >= 50) return "及格";
        return "不及格";
    }
}
