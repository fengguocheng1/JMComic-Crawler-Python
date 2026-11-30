public class Outer {
    class Inner {                                   // 成员内部类
        public void say() {
            System.out.println("HelloWorld!");
        }
    }

    public void greet() {                           // 外部类方法调用内部类方法
        new Inner().say();
    }

    public static void main(String[] args) {
        new Outer().greet();                        // 方式一：借助外部类方法
        Outer.Inner in = new Outer().new Inner();   // 方式二：直接创建内部类对象
        in.say();
    }
}
