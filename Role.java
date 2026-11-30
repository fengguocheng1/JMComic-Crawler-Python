public abstract class Role implements Skill {
    protected int id;             // ID号
    protected int hp;             // 血量

    public Role(int id, int hp) {
        this.id = id;
        this.hp = hp;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getHp() { return hp; }
    public void setHp(int hp) { this.hp = hp; }

    public void move() {          // 所有角色相同的移动
        System.out.println("角色" + id + " 正在移动");
    }
    // skill() 保持抽象，由具体角色实现（抽象类实现接口但不实现方法）
}
