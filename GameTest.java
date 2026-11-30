public class GameTest {
    public static void main(String[] args) {
        Role[] roles = {                 // 父类数组存三种子类对象
            new RoleA(1, 100),
            new RoleB(2, 90),
            new RoleC(3, 80)
        };
        for (Role r : roles) {
            System.out.println("ID=" + r.getId() + "，血量=" + r.getHp());
            r.move();
            r.skill();                   // 多态：自动调用各自必杀技
            r.setHp(r.getHp() - 10);     // 演示血量设置
            System.out.println("受伤后血量=" + r.getHp());
            System.out.println("----------");
        }
    }
}
