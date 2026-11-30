public class RoleC extends Role {      // 使用一阳指的角色
    public RoleC(int id, int hp) { super(id, hp); }

    @Override
    public void skill() {
        System.out.println("角色" + getId() + " 释放必杀技：一阳指(oneSunFinger)");
    }
}
