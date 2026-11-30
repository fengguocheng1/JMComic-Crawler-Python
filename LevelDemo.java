// 题1 接口版测试
public class LevelDemo {
    public static void main(String[] args) {
        Level[] stus = {
            new UndergradByInterface("张三", new String[]{"高数","英语","Java"}, new double[]{85,72,90}),
            new UndergradByInterface("李四", new String[]{"高数","英语","Java"}, new double[]{65,58,71})
        };
        for (Level s : stus) System.out.println(s.toDisplay());
    }
}
