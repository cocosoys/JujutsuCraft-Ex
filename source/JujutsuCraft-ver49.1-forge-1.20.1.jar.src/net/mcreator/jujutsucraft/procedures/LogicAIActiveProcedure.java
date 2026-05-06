package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;

public class LogicAIActiveProcedure {
  public static boolean execute(Entity entity) {
    // Byte code:
    //   0: aload_0
    //   1: ifnonnull -> 6
    //   4: iconst_0
    //   5: ireturn
    //   6: iconst_0
    //   7: istore_1
    //   8: iconst_1
    //   9: istore_1
    //   10: aload_0
    //   11: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
    //   14: ifeq -> 62
    //   17: aload_0
    //   18: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
    //   21: ifeq -> 52
    //   24: aload_0
    //   25: checkcast net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
    //   28: astore_2
    //   29: aload_2
    //   30: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   33: getstatic net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity.DATA_dying : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   36: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   39: checkcast java/lang/Boolean
    //   42: invokevirtual booleanValue : ()Z
    //   45: ifeq -> 52
    //   48: iconst_1
    //   49: goto -> 53
    //   52: iconst_0
    //   53: ifne -> 60
    //   56: iconst_1
    //   57: goto -> 61
    //   60: iconst_0
    //   61: istore_1
    //   62: iload_1
    //   63: ireturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #9	-> 0
    //   #10	-> 4
    //   #11	-> 6
    //   #12	-> 8
    //   #13	-> 10
    //   #14	-> 17
    //   #16	-> 62
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   29	23	2	_datEntL1	Lnet/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity;
    //   0	64	0	entity	Lnet/minecraft/world/entity/Entity;
    //   8	56	1	logic_a	Z
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\LogicAIActiveProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */