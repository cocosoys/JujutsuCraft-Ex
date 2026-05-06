package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;

public class SimpleDomainEffectExpiresProcedure {
  public static void execute(Entity entity, double amplifier) {
    // Byte code:
    //   0: aload_0
    //   1: ifnonnull -> 5
    //   4: return
    //   5: aload_0
    //   6: instanceof net/minecraft/world/entity/LivingEntity
    //   9: ifeq -> 33
    //   12: aload_0
    //   13: checkcast net/minecraft/world/entity/LivingEntity
    //   16: astore_3
    //   17: aload_3
    //   18: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   21: invokevirtual get : ()Ljava/lang/Object;
    //   24: checkcast net/minecraft/world/effect/MobEffect
    //   27: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   30: ifne -> 88
    //   33: dload_1
    //   34: dconst_0
    //   35: dcmpl
    //   36: ifle -> 88
    //   39: aload_0
    //   40: instanceof net/minecraft/world/entity/LivingEntity
    //   43: ifeq -> 88
    //   46: aload_0
    //   47: checkcast net/minecraft/world/entity/LivingEntity
    //   50: astore #4
    //   52: aload #4
    //   54: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   57: invokevirtual m_5776_ : ()Z
    //   60: ifne -> 88
    //   63: aload #4
    //   65: new net/minecraft/world/effect/MobEffectInstance
    //   68: dup
    //   69: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   72: invokevirtual get : ()Ljava/lang/Object;
    //   75: checkcast net/minecraft/world/effect/MobEffect
    //   78: bipush #60
    //   80: iconst_0
    //   81: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;II)V
    //   84: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   87: pop
    //   88: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #11	-> 0
    //   #12	-> 4
    //   #13	-> 5
    //   #14	-> 33
    //   #15	-> 39
    //   #16	-> 63
    //   #19	-> 88
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   17	16	3	_livEnt0	Lnet/minecraft/world/entity/LivingEntity;
    //   52	36	4	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	89	0	entity	Lnet/minecraft/world/entity/Entity;
    //   0	89	1	amplifier	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SimpleDomainEffectExpiresProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */