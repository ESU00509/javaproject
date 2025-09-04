//一个源文件中只能有一个 public 类，源文件的名称应该和 public 类的类名保持一致

import java.util.Random; //引入一个生成随机数的工具库

//敌飞机: 是飞行物，也是敌人
//定义一个类Airplane继承了FlyingObject
public class Airplane extends FlyingObject implements Enemy {
    // 成员变量private
    private int speed = 3; // 移动步骤

    /** 初始化数据 */
    // Airplane类中的构造方法Airplane，构造方法必须与类同名，必须有，用这个类创建对象的时候就用构造方法，这个对象没有参数
    public Airplane() {
        this.image = ShootGame.airplane;
        width = image.getWidth();
        height = image.getHeight();
        y = -height;
        Random rand = new Random();
        x = rand.nextInt(ShootGame.WIDTH - width);
    }

    /** 获取分数 */
    // 创建Airplane类的对象之后，int score = 对象.getscore() score即为5
    // @Override说明重写了父类的方法，便于编译器检查
    @Override
    public int getScore() {
        return 5;
    }

    /** //越界处理 */
    @Override
    public boolean outOfBounds() {
        return y > ShootGame.HEIGHT;
    }

    /** 移动 */
    @Override
    public void step() {
        y += speed;
    }
}
