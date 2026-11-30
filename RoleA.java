public class RoleA extends Role {      // 使用降龙掌的角色
    public RoleA(int id, int hp) { super(id, hp); }

    @Override
    public void skill() {
        System.out.println("角色" + getId() + " 释放必杀技：降龙掌(surDragonPalm)");
    }
}
