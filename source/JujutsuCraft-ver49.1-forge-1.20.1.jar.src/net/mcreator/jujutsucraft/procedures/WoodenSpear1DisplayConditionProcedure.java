package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;

public class WoodenSpear1DisplayConditionProcedure {
  public static boolean execute(Entity entity) {
    // Byte code:
    //   0: aload_0
    //   1: ifnonnull -> 6
    //   4: iconst_0
    //   5: ireturn
    //   6: aload_0
    //   7: instanceof net/mcreator/jujutsucraft/entity/WoodenSpear1Entity
    //   10: ifeq -> 39
    //   13: aload_0
    //   14: checkcast net/mcreator/jujutsucraft/entity/WoodenSpear1Entity
    //   17: astore #4
    //   19: aload #4
    //   21: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   24: getstatic net/mcreator/jujutsucraft/entity/WoodenSpear1Entity.DATA_stone : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   27: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   30: checkcast java/lang/Boolean
    //   33: invokevirtual booleanValue : ()Z
    //   36: ifne -> 132
    //   39: aload_0
    //   40: instanceof net/mcreator/jujutsucraft/entity/WoodenSpear2Entity
    //   43: ifeq -> 70
    //   46: aload_0
    //   47: checkcast net/mcreator/jujutsucraft/entity/WoodenSpear2Entity
    //   50: astore_3
    //   51: aload_3
    //   52: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   55: getstatic net/mcreator/jujutsucraft/entity/WoodenSpear2Entity.DATA_stone : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   58: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   61: checkcast java/lang/Boolean
    //   64: invokevirtual booleanValue : ()Z
    //   67: ifne -> 132
    //   70: aload_0
    //   71: instanceof net/mcreator/jujutsucraft/entity/RockFragmentEntity
    //   74: ifeq -> 101
    //   77: aload_0
    //   78: checkcast net/mcreator/jujutsucraft/entity/RockFragmentEntity
    //   81: astore_2
    //   82: aload_2
    //   83: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   86: getstatic net/mcreator/jujutsucraft/entity/RockFragmentEntity.DATA_Magma : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   89: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   92: checkcast java/lang/Boolean
    //   95: invokevirtual booleanValue : ()Z
    //   98: ifne -> 132
    //   101: aload_0
    //   102: instanceof net/mcreator/jujutsucraft/entity/EntityHandEntity
    //   105: ifeq -> 136
    //   108: aload_0
    //   109: checkcast net/mcreator/jujutsucraft/entity/EntityHandEntity
    //   112: astore_1
    //   113: aload_1
    //   114: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   117: getstatic net/mcreator/jujutsucraft/entity/EntityHandEntity.DATA_Magma : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   120: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   123: checkcast java/lang/Boolean
    //   126: invokevirtual booleanValue : ()Z
    //   129: ifeq -> 136
    //   132: iconst_1
    //   133: goto -> 137
    //   136: iconst_0
    //   137: ireturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #12	-> 0
    //   #13	-> 4
    //   #15	-> 6
    //   #14	-> 13
    //   #15	-> 77
    //   #14	-> 137
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   19	20	4	_datEntL0	Lnet/mcreator/jujutsucraft/entity/WoodenSpear1Entity;
    //   51	19	3	_datEntL1	Lnet/mcreator/jujutsucraft/entity/WoodenSpear2Entity;
    //   82	19	2	_datEntL2	Lnet/mcreator/jujutsucraft/entity/RockFragmentEntity;
    //   113	19	1	_datEntL3	Lnet/mcreator/jujutsucraft/entity/EntityHandEntity;
    //   0	138	0	entity	Lnet/minecraft/world/entity/Entity;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\WoodenSpear1DisplayConditionProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */