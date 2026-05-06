package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;

public class EntityUseProjectionSorceryProcedure {
  public static void execute(Entity entity) {
    // Byte code:
    //   0: aload_0
    //   1: ifnonnull -> 5
    //   4: return
    //   5: aload_0
    //   6: instanceof net/minecraft/world/entity/Mob
    //   9: ifeq -> 24
    //   12: aload_0
    //   13: checkcast net/minecraft/world/entity/Mob
    //   16: astore_1
    //   17: aload_1
    //   18: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   21: goto -> 25
    //   24: aconst_null
    //   25: instanceof net/minecraft/world/entity/LivingEntity
    //   28: ifeq -> 291
    //   31: aload_0
    //   32: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   35: ifeq -> 291
    //   38: aload_0
    //   39: instanceof net/minecraft/world/entity/Mob
    //   42: ifeq -> 57
    //   45: aload_0
    //   46: checkcast net/minecraft/world/entity/Mob
    //   49: astore_2
    //   50: aload_2
    //   51: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   54: goto -> 58
    //   57: aconst_null
    //   58: astore #7
    //   60: aload #7
    //   62: instanceof net/minecraft/world/entity/LivingEntity
    //   65: ifeq -> 90
    //   68: aload #7
    //   70: checkcast net/minecraft/world/entity/LivingEntity
    //   73: astore_3
    //   74: aload_3
    //   75: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PROJECTION_SORCERY : Lnet/minecraftforge/registries/RegistryObject;
    //   78: invokevirtual get : ()Ljava/lang/Object;
    //   81: checkcast net/minecraft/world/effect/MobEffect
    //   84: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   87: ifne -> 291
    //   90: aload_0
    //   91: instanceof net/minecraft/world/entity/Mob
    //   94: ifeq -> 111
    //   97: aload_0
    //   98: checkcast net/minecraft/world/entity/Mob
    //   101: astore #4
    //   103: aload #4
    //   105: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   108: goto -> 112
    //   111: aconst_null
    //   112: astore #7
    //   114: aload #7
    //   116: instanceof net/minecraft/world/entity/LivingEntity
    //   119: ifeq -> 146
    //   122: aload #7
    //   124: checkcast net/minecraft/world/entity/LivingEntity
    //   127: astore #5
    //   129: aload #5
    //   131: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INFINITY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   134: invokevirtual get : ()Ljava/lang/Object;
    //   137: checkcast net/minecraft/world/effect/MobEffect
    //   140: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   143: ifne -> 291
    //   146: aload_0
    //   147: instanceof net/minecraft/world/entity/Mob
    //   150: ifeq -> 167
    //   153: aload_0
    //   154: checkcast net/minecraft/world/entity/Mob
    //   157: astore #6
    //   159: aload #6
    //   161: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   164: goto -> 168
    //   167: aconst_null
    //   168: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   171: ldc 'select'
    //   173: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   176: dconst_0
    //   177: dcmpl
    //   178: ifne -> 291
    //   181: aload_0
    //   182: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   185: ldc2_w 4.0
    //   188: dcmpg
    //   189: ifge -> 291
    //   192: aload_0
    //   193: instanceof net/minecraft/world/entity/LivingEntity
    //   196: ifeq -> 214
    //   199: aload_0
    //   200: checkcast net/minecraft/world/entity/LivingEntity
    //   203: astore #7
    //   205: aload #7
    //   207: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   210: iconst_1
    //   211: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   214: aload_0
    //   215: instanceof net/minecraft/world/entity/Mob
    //   218: ifeq -> 235
    //   221: aload_0
    //   222: checkcast net/minecraft/world/entity/Mob
    //   225: astore #7
    //   227: aload #7
    //   229: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   232: goto -> 236
    //   235: aconst_null
    //   236: astore #9
    //   238: aload #9
    //   240: instanceof net/minecraft/world/entity/LivingEntity
    //   243: ifeq -> 291
    //   246: aload #9
    //   248: checkcast net/minecraft/world/entity/LivingEntity
    //   251: astore #8
    //   253: aload #8
    //   255: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   258: invokevirtual m_5776_ : ()Z
    //   261: ifne -> 291
    //   264: aload #8
    //   266: new net/minecraft/world/effect/MobEffectInstance
    //   269: dup
    //   270: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PROJECTION_SORCERY : Lnet/minecraftforge/registries/RegistryObject;
    //   273: invokevirtual get : ()Ljava/lang/Object;
    //   276: checkcast net/minecraft/world/effect/MobEffect
    //   279: bipush #50
    //   281: iconst_0
    //   282: iconst_1
    //   283: iconst_1
    //   284: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   287: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   290: pop
    //   291: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #13	-> 0
    //   #14	-> 4
    //   #15	-> 5
    //   #16	-> 31
    //   #17	-> 38
    //   #18	-> 90
    //   #19	-> 146
    //   #20	-> 192
    //   #21	-> 205
    //   #22	-> 214
    //   #23	-> 264
    //   #27	-> 291
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   17	7	1	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   50	7	2	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   74	16	3	_livEnt3	Lnet/minecraft/world/entity/LivingEntity;
    //   103	8	4	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   129	17	5	_livEnt5	Lnet/minecraft/world/entity/LivingEntity;
    //   159	8	6	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   205	9	7	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   227	8	7	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   253	38	8	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	292	0	entity	Lnet/minecraft/world/entity/Entity;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\EntityUseProjectionSorceryProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */