public interface InterfaceA {
    default void hello() {
        System.out.println("A 的默认实现");
    }
}
