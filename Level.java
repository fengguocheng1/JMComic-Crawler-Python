// 题1 纯接口版本
public interface Level {
    String getName();
    String[] getCourses();
    double[] getScores();
    String getType();
    String getLevel(double avg);

    // default 方法实现公共算法（Java 8+）
    default double average() {
        double sum = 0;
        for (double s : getScores()) sum += s;
        return sum / getScores().length;
    }

    default String toDisplay() {
        return getName() + "（" + getType() + "）平均分：" + average()
                + "，等级：" + getLevel(average());
    }
}
