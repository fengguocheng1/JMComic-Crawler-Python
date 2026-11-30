import java.util.Scanner;

public class TestStudent {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student[] stus = new Student[4];      // 父类数组存两种子类对象
        for (int i = 0; i < stus.length; i++) {
            System.out.println("请输入第 " + (i + 1) + " 名学生信息：");
            System.out.print("姓名：");
            String name = sc.next();
            System.out.print("类别（1本科生 2研究生）：");
            int t = sc.nextInt();
            String[] courses = new String[3];
            double[] scores = new double[3];
            for (int j = 0; j < 3; j++) {
                System.out.print("课程" + (j + 1) + "名称：");
                courses[j] = sc.next();
                System.out.print("成绩：");
                scores[j] = sc.nextDouble();
            }
            // 抽象类不能 new，只能 new 子类对象存入父类数组
            stus[i] = (t == 1)
                    ? new Undergraduate(name, courses, scores)
                    : new Postgraduate(name, courses, scores);
        }
        System.out.println("\n========== 班级学生成绩等级 ==========");
        for (Student s : stus) {              // 运行时自动调用各自的 getLevel（多态）
            System.out.println(s);
        }
        sc.close();
    }
}
