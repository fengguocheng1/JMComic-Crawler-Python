// 思考题2：同时实现两个含重名 default 方法的接口
// 编译器无法在 A.hello() 和 B.hello() 之间替你选择，
// 会直接报编译错误：class ConflictDemo inherits unrelated defaults for hello()
// 解决办法：实现类必须重写该方法，可用 接口名.super.方法名() 显式选用某个默认实现。
public class ConflictDemo implements InterfaceA, InterfaceB {
    @Override
    public void hello() {
        InterfaceA.super.hello();       // 选用 A 的默认实现
        InterfaceB.super.hello();       // 也可以同时调用两者
        System.out.println("自己的重写实现");
    }

    public static void main(String[] args) {
        new ConflictDemo().hello();
    }
}
