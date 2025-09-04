//敌人飞行物的最大特点是消灭可以得分
//感觉接口就是把原来的类的共性提取出来，只能用这个方法
public interface Enemy {
    /** 敌人的分数 */
    int getScore();
}
