// 思考题3：用匿名内部类改写题2中的 RoleB（六脉剑角色）
// Role 是抽象类且含构造参数，匿名内部类写法：new Role(id, hp) { 方法体 }
public class AnonymousRoleTest {
    public static void main(String[] args) {
        // 原来：class RoleB extends Role { ... } 再 new RoleB(2, 90)
        // 现在：跳过命名类，直接就地创建 Role 的匿名子类
        Role roleB = new Role(2, 90) {
            @Override
            public void skill() {
                System.out.println("角色" + getId() + " 释放必杀技：六脉剑(sixPulseSword)【匿名内部类版】");
            }
        };
        roleB.move();
        roleB.skill();

        // 接口类型同样可以接收匿名实现（Skill 只有一个抽象方法）
        Skill quickSkill = new Skill() {
            @Override
            public void skill() {
                System.out.println("临时角色释放了一招通用技能");
            }
        };
        quickSkill.skill();
    }
}
