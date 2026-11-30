// 题1 接口版：本科生实现
public class UndergradByInterface implements Level {
    private final String name;
    private final String[] courses;
    private final double[] scores;

    public UndergradByInterface(String name, String[] courses, double[] scores) {
        this.name = name;
        this.courses = courses;
        this.scores = scores;
    }

    public String getName() { return name; }
    public String[] getCourses() { return courses; }
    public double[] getScores() { return scores; }
    public String getType() { return "本科生"; }
    public String getLevel(double avg) {
        if (avg >= 80) return "优秀";
        if (avg >= 70) return "良好";
        if (avg >= 60) return "一般";
        if (avg >= 50) return "及格";
        return "不及格";
    }
}
