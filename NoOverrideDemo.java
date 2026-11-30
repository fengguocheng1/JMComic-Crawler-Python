// 反面验证：不重写 hello()，观察编译器的报错
public class NoOverrideDemo implements InterfaceA, InterfaceB {
    public static void main(String[] args) {
        new NoOverrideDemo().hello();
    }
}
