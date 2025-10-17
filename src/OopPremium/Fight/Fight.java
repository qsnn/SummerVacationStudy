package OopPremium.Fight;

import java.util.Arrays;

public class Fight {
    public static void main(String[] args) {
        FightData f1 = new FightData("Jerry",120,18,'男');
        FightData f2 = new FightData();
        f2.setName("Tom");
        f2.setBlood(107);
        f2.setDamage(20);
        f2.setGender('女');
        f2.setFace();
        f1.show();
        f2.show();
        while(true) {
            f1.attach(f2);
            if(f2.getBlood() <= 0) {
                System.out.println(f2.getName() + "血已耗尽，战败");
                System.out.println(f1.getName() + "胜利");
                break;
            }
            f2.attach(f1);
            if (f1.getBlood () <= 0) {
                System.out.println(f1.getName() + "血已耗尽，战败");
                System.out.println(f2.getName() + "胜利");
                break;
            }
        }
    }
}
