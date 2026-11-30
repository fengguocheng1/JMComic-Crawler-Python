public class RoleB extends Role {      // 使用六脉剑的角色
    public RoleB(int id, int hp) { super(id, hp); }

    @Override
    public void skill() {
        System.out.println("角色" + getId() + " 释放必杀技：六脉剑(sixPulseSword)");
    }
}
