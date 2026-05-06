package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;

public class EffectKirinOnEffectActiveTickProcedure {
  public static void execute(Entity entity) {
    // Byte code:
    //   0: aload_0
    //   1: ifnonnull -> 5
    //   4: return
    //   5: dconst_0
    //   6: dstore_1
    //   7: dconst_0
    //   8: dstore_3
    //   9: dconst_0
    //   10: dstore #5
    //   12: aload_0
    //   13: invokevirtual m_6084_ : ()Z
    //   16: ifeq -> 107
    //   19: aload_0
    //   20: instanceof net/minecraft/world/entity/LivingEntity
    //   23: ifeq -> 49
    //   26: aload_0
    //   27: checkcast net/minecraft/world/entity/LivingEntity
    //   30: astore #7
    //   32: aload #7
    //   34: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   37: invokevirtual get : ()Ljava/lang/Object;
    //   40: checkcast net/minecraft/world/effect/MobEffect
    //   43: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   46: ifne -> 79
    //   49: aload_0
    //   50: instanceof net/minecraft/world/entity/LivingEntity
    //   53: ifeq -> 107
    //   56: aload_0
    //   57: checkcast net/minecraft/world/entity/LivingEntity
    //   60: astore #8
    //   62: aload #8
    //   64: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_AMPLIFICATION : Lnet/minecraftforge/registries/RegistryObject;
    //   67: invokevirtual get : ()Ljava/lang/Object;
    //   70: checkcast net/minecraft/world/effect/MobEffect
    //   73: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   76: ifeq -> 107
    //   79: aload_0
    //   80: instanceof net/minecraft/world/entity/LivingEntity
    //   83: ifeq -> 107
    //   86: aload_0
    //   87: checkcast net/minecraft/world/entity/LivingEntity
    //   90: astore #9
    //   92: aload #9
    //   94: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.EFFECT_KIRIN : Lnet/minecraftforge/registries/RegistryObject;
    //   97: invokevirtual get : ()Ljava/lang/Object;
    //   100: checkcast net/minecraft/world/effect/MobEffect
    //   103: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   106: pop
    //   107: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #10	-> 0
    //   #11	-> 4
    //   #12	-> 5
    //   #13	-> 7
    //   #14	-> 9
    //   #15	-> 12
    //   #16	-> 19
    //   #17	-> 79
    //   #18	-> 92
    //   #21	-> 107
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   32	17	7	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   62	17	8	_livEnt2	Lnet/minecraft/world/entity/LivingEntity;
    //   92	15	9	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	108	0	entity	Lnet/minecraft/world/entity/Entity;
    //   7	101	1	NUM2	D
    //   9	99	3	tick	D
    //   12	96	5	NUM1	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\EffectKirinOnEffectActiveTickProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */