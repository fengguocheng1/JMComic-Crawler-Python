public interface InterfaceB {
    default void hello() {
        System.out.println("B 的默认实现");
    }
}
