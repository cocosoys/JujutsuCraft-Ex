package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class EntityAutoGuardProcedure {
  public static void execute(LevelAccessor world, Entity entity, Entity sourceentity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnull -> 8
    //   4: aload_2
    //   5: ifnonnull -> 9
    //   8: return
    //   9: dconst_0
    //   10: dstore_3
    //   11: dconst_0
    //   12: dstore #5
    //   14: dconst_0
    //   15: dstore #7
    //   17: dconst_0
    //   18: dstore #9
    //   20: aload_1
    //   21: instanceof net/minecraft/world/entity/player/Player
    //   24: ifne -> 434
    //   27: aload_1
    //   28: instanceof net/minecraft/world/entity/LivingEntity
    //   31: ifeq -> 57
    //   34: aload_1
    //   35: checkcast net/minecraft/world/entity/LivingEntity
    //   38: astore #11
    //   40: aload #11
    //   42: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   45: invokevirtual get : ()Ljava/lang/Object;
    //   48: checkcast net/minecraft/world/effect/MobEffect
    //   51: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   54: ifne -> 434
    //   57: aload_1
    //   58: instanceof net/minecraft/world/entity/LivingEntity
    //   61: ifeq -> 87
    //   64: aload_1
    //   65: checkcast net/minecraft/world/entity/LivingEntity
    //   68: astore #12
    //   70: aload #12
    //   72: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.STUN : Lnet/minecraftforge/registries/RegistryObject;
    //   75: invokevirtual get : ()Ljava/lang/Object;
    //   78: checkcast net/minecraft/world/effect/MobEffect
    //   81: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   84: ifne -> 434
    //   87: aload_1
    //   88: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   91: ldc 'jjkChara'
    //   93: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   96: ifeq -> 434
    //   99: aload_1
    //   100: instanceof software/bernie/geckolib/animatable/GeoEntity
    //   103: ifeq -> 434
    //   106: aload_1
    //   107: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   110: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   113: new net/minecraft/resources/ResourceLocation
    //   116: dup
    //   117: ldc 'jujutsucraft:no_guard'
    //   119: invokespecial <init> : (Ljava/lang/String;)V
    //   122: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   125: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   128: ifne -> 434
    //   131: aload_1
    //   132: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   135: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   138: new net/minecraft/resources/ResourceLocation
    //   141: dup
    //   142: ldc 'forge:ranged_ammo'
    //   144: invokespecial <init> : (Ljava/lang/String;)V
    //   147: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   150: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   153: ifne -> 434
    //   156: aload_1
    //   157: instanceof net/minecraft/world/entity/Mob
    //   160: ifeq -> 177
    //   163: aload_1
    //   164: checkcast net/minecraft/world/entity/Mob
    //   167: astore #13
    //   169: aload #13
    //   171: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   174: goto -> 178
    //   177: aconst_null
    //   178: instanceof net/minecraft/world/entity/LivingEntity
    //   181: ifeq -> 434
    //   184: aload_2
    //   185: instanceof net/minecraft/world/entity/LivingEntity
    //   188: ifeq -> 252
    //   191: aload_2
    //   192: checkcast net/minecraft/world/entity/LivingEntity
    //   195: astore #15
    //   197: aload #15
    //   199: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   202: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   205: ifeq -> 252
    //   208: aload_2
    //   209: instanceof net/minecraft/world/entity/LivingEntity
    //   212: ifeq -> 246
    //   215: aload_2
    //   216: checkcast net/minecraft/world/entity/LivingEntity
    //   219: astore #14
    //   221: aload #14
    //   223: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   226: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   229: ifeq -> 246
    //   232: aload #14
    //   234: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   237: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   240: invokevirtual m_19564_ : ()I
    //   243: goto -> 247
    //   246: iconst_0
    //   247: iconst_1
    //   248: iadd
    //   249: goto -> 253
    //   252: iconst_0
    //   253: i2d
    //   254: dstore #5
    //   256: aload_1
    //   257: instanceof net/minecraft/world/entity/LivingEntity
    //   260: ifeq -> 324
    //   263: aload_1
    //   264: checkcast net/minecraft/world/entity/LivingEntity
    //   267: astore #15
    //   269: aload #15
    //   271: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   274: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   277: ifeq -> 324
    //   280: aload_1
    //   281: instanceof net/minecraft/world/entity/LivingEntity
    //   284: ifeq -> 318
    //   287: aload_1
    //   288: checkcast net/minecraft/world/entity/LivingEntity
    //   291: astore #14
    //   293: aload #14
    //   295: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   298: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   301: ifeq -> 318
    //   304: aload #14
    //   306: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   309: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   312: invokevirtual m_19564_ : ()I
    //   315: goto -> 319
    //   318: iconst_0
    //   319: iconst_1
    //   320: iadd
    //   321: goto -> 325
    //   324: iconst_0
    //   325: i2d
    //   326: dstore #7
    //   328: dload #7
    //   330: dload #5
    //   332: dsub
    //   333: ldc2_w 10.0
    //   336: dmul
    //   337: dconst_0
    //   338: invokestatic max : (DD)D
    //   341: dstore #9
    //   343: aload_1
    //   344: aload_2
    //   345: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)D
    //   348: dstore_3
    //   349: aload_1
    //   350: instanceof net/minecraft/world/entity/Mob
    //   353: ifeq -> 370
    //   356: aload_1
    //   357: checkcast net/minecraft/world/entity/Mob
    //   360: astore #14
    //   362: aload #14
    //   364: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   367: goto -> 371
    //   370: aconst_null
    //   371: aload_2
    //   372: if_acmpne -> 388
    //   375: dload #9
    //   377: dload_3
    //   378: ldc2_w 3.0
    //   381: dmul
    //   382: dadd
    //   383: dstore #9
    //   385: goto -> 406
    //   388: dload #9
    //   390: ldc2_w 100.0
    //   393: dload_3
    //   394: ldc2_w 3.0
    //   397: dmul
    //   398: dsub
    //   399: dconst_0
    //   400: invokestatic max : (DD)D
    //   403: dadd
    //   404: dstore #9
    //   406: dload #9
    //   408: dconst_0
    //   409: dcmpl
    //   410: ifle -> 434
    //   413: dload #9
    //   415: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   418: dconst_0
    //   419: ldc2_w 100.0
    //   422: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   425: dcmpl
    //   426: ifle -> 434
    //   429: aload_0
    //   430: aload_1
    //   431: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   434: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #21	-> 0
    //   #22	-> 8
    //   #23	-> 9
    //   #24	-> 11
    //   #25	-> 14
    //   #26	-> 17
    //   #27	-> 20
    //   #28	-> 64
    //   #29	-> 87
    //   #30	-> 132
    //   #31	-> 156
    //   #32	-> 184
    //   #33	-> 208
    //   #34	-> 252
    //   #35	-> 256
    //   #36	-> 280
    //   #37	-> 324
    //   #38	-> 328
    //   #39	-> 343
    //   #40	-> 349
    //   #41	-> 375
    //   #43	-> 388
    //   #45	-> 406
    //   #46	-> 413
    //   #47	-> 429
    //   #53	-> 434
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   40	17	11	_livEnt1	Lnet/minecraft/world/entity/LivingEntity;
    //   70	17	12	_livEnt2	Lnet/minecraft/world/entity/LivingEntity;
    //   169	8	13	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   221	25	14	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   197	55	15	_livEnt9	Lnet/minecraft/world/entity/LivingEntity;
    //   293	25	14	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   269	55	15	_livEnt11	Lnet/minecraft/world/entity/LivingEntity;
    //   362	8	14	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   0	435	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	435	1	entity	Lnet/minecraft/world/entity/Entity;
    //   0	435	2	sourceentity	Lnet/minecraft/world/entity/Entity;
    //   11	424	3	distance	D
    //   14	421	5	attacker_lv	D
    //   17	418	7	defender_lv	D
    //   20	415	9	guard_chance	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\EntityAutoGuardProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */