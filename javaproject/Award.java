/**
 * 奖励
 */
public interface Award {
    int DOUBLE_FIRE = 0; // 如果getType得到0，给双倍火力
    int LIFE = 1; // 1条命

    /** 获得奖励类型 */
    int getType();
}
