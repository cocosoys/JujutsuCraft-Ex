package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;

public class GetPowerFixProcedure {
  public static void execute(Entity entity) {
    // Byte code:
    //   0: aload_0
    //   1: ifnonnull -> 5
    //   4: return
    //   5: dconst_0
    //   6: dstore_1
    //   7: dconst_0
    //   8: dstore_3
    //   9: iconst_0
    //   10: istore #5
    //   12: aload_0
    //   13: instanceof net/minecraft/world/entity/LivingEntity
    //   16: ifeq -> 84
    //   19: aload_0
    //   20: checkcast net/minecraft/world/entity/LivingEntity
    //   23: astore #6
    //   25: aload #6
    //   27: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   30: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   33: ifeq -> 84
    //   36: aload_0
    //   37: instanceof net/minecraft/world/entity/LivingEntity
    //   40: ifeq -> 74
    //   43: aload_0
    //   44: checkcast net/minecraft/world/entity/LivingEntity
    //   47: astore #7
    //   49: aload #7
    //   51: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   54: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   57: ifeq -> 74
    //   60: aload #7
    //   62: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   65: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   68: invokevirtual m_19564_ : ()I
    //   71: goto -> 75
    //   74: iconst_0
    //   75: iconst_1
    //   76: iadd
    //   77: bipush #15
    //   79: invokestatic min : (II)I
    //   82: i2d
    //   83: dstore_1
    //   84: ldc2_w 0.75
    //   87: dload_1
    //   88: ldc2_w 30.0
    //   91: ddiv
    //   92: dadd
    //   93: dstore_3
    //   94: aload_0
    //   95: invokevirtual m_20072_ : ()Z
    //   98: ifeq -> 230
    //   101: aload_0
    //   102: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   105: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   108: new net/minecraft/resources/ResourceLocation
    //   111: dup
    //   112: ldc 'jujutsucraft:swim_attackable'
    //   114: invokespecial <init> : (Ljava/lang/String;)V
    //   117: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   120: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   123: ifne -> 230
    //   126: dload_3
    //   127: ldc2_w 0.5
    //   130: dmul
    //   131: aload_0
    //   132: instanceof net/minecraft/world/entity/LivingEntity
    //   135: ifeq -> 227
    //   138: aload_0
    //   139: checkcast net/minecraft/world/entity/LivingEntity
    //   142: astore #7
    //   144: aload #7
    //   146: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   149: getstatic net/minecraftforge/common/ForgeMod.SWIM_SPEED : Lnet/minecraftforge/registries/RegistryObject;
    //   152: invokevirtual get : ()Ljava/lang/Object;
    //   155: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   158: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   161: ifeq -> 227
    //   164: aload_0
    //   165: instanceof net/minecraft/world/entity/LivingEntity
    //   168: ifeq -> 217
    //   171: aload_0
    //   172: checkcast net/minecraft/world/entity/LivingEntity
    //   175: astore #6
    //   177: aload #6
    //   179: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   182: getstatic net/minecraftforge/common/ForgeMod.SWIM_SPEED : Lnet/minecraftforge/registries/RegistryObject;
    //   185: invokevirtual get : ()Ljava/lang/Object;
    //   188: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   191: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   194: ifeq -> 217
    //   197: aload #6
    //   199: getstatic net/minecraftforge/common/ForgeMod.SWIM_SPEED : Lnet/minecraftforge/registries/RegistryObject;
    //   202: invokevirtual get : ()Ljava/lang/Object;
    //   205: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   208: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   211: invokevirtual m_22135_ : ()D
    //   214: goto -> 218
    //   217: dconst_0
    //   218: ldc2_w 2.0
    //   221: invokestatic min : (DD)D
    //   224: goto -> 228
    //   227: dconst_1
    //   228: dmul
    //   229: dstore_3
    //   230: aload_0
    //   231: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   234: ldc 'x_power'
    //   236: aload_0
    //   237: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   240: ldc 'x_power'
    //   242: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   245: dload_3
    //   246: dmul
    //   247: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   250: aload_0
    //   251: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   254: ldc 'y_power'
    //   256: aload_0
    //   257: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   260: ldc 'y_power'
    //   262: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   265: dload_3
    //   266: dmul
    //   267: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   270: aload_0
    //   271: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   274: ldc 'z_power'
    //   276: aload_0
    //   277: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   280: ldc 'z_power'
    //   282: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   285: dload_3
    //   286: dmul
    //   287: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   290: aload_0
    //   291: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   294: ldc 'canFly'
    //   296: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   299: ifeq -> 315
    //   302: aload_0
    //   303: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   306: ldc 'canFly'
    //   308: iconst_0
    //   309: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   312: goto -> 476
    //   315: aload_0
    //   316: instanceof net/minecraft/world/entity/LivingEntity
    //   319: ifeq -> 452
    //   322: aload_0
    //   323: checkcast net/minecraft/world/entity/LivingEntity
    //   326: astore #6
    //   328: aload #6
    //   330: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   333: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   336: ifeq -> 452
    //   339: dconst_1
    //   340: ldc2_w 0.15
    //   343: aload_0
    //   344: instanceof net/minecraft/world/entity/LivingEntity
    //   347: ifeq -> 381
    //   350: aload_0
    //   351: checkcast net/minecraft/world/entity/LivingEntity
    //   354: astore #7
    //   356: aload #7
    //   358: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   361: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   364: ifeq -> 381
    //   367: aload #7
    //   369: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   372: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   375: invokevirtual m_19564_ : ()I
    //   378: goto -> 382
    //   381: iconst_0
    //   382: iconst_1
    //   383: iadd
    //   384: i2d
    //   385: dmul
    //   386: dsub
    //   387: dconst_0
    //   388: invokestatic max : (DD)D
    //   391: dstore_3
    //   392: aload_0
    //   393: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   396: ldc 'x_power'
    //   398: aload_0
    //   399: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   402: ldc 'x_power'
    //   404: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   407: dload_3
    //   408: dmul
    //   409: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   412: aload_0
    //   413: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   416: ldc 'y_power'
    //   418: aload_0
    //   419: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   422: ldc 'y_power'
    //   424: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   427: dload_3
    //   428: dmul
    //   429: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   432: aload_0
    //   433: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   436: ldc 'z_power'
    //   438: aload_0
    //   439: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   442: ldc 'z_power'
    //   444: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   447: dload_3
    //   448: dmul
    //   449: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   452: aload_0
    //   453: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   456: ldc 'y_power'
    //   458: aload_0
    //   459: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   462: ldc 'y_power'
    //   464: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   467: ldc2_w 1.5
    //   470: invokestatic min : (DD)D
    //   473: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   476: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #14	-> 0
    //   #15	-> 4
    //   #16	-> 5
    //   #17	-> 7
    //   #18	-> 9
    //   #19	-> 12
    //   #20	-> 36
    //   #22	-> 84
    //   #23	-> 94
    //   #24	-> 101
    //   #26	-> 126
    //   #27	-> 164
    //   #28	-> 227
    //   #31	-> 230
    //   #32	-> 250
    //   #33	-> 270
    //   #34	-> 290
    //   #35	-> 302
    //   #37	-> 315
    //   #38	-> 339
    //   #39	-> 392
    //   #40	-> 412
    //   #41	-> 432
    //   #43	-> 452
    //   #45	-> 476
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   49	25	7	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   25	59	6	_livEnt0	Lnet/minecraft/world/entity/LivingEntity;
    //   177	40	6	_livingEntity5	Lnet/minecraft/world/entity/LivingEntity;
    //   144	83	7	_livingEntity4	Lnet/minecraft/world/entity/LivingEntity;
    //   356	25	7	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   328	124	6	_livEnt14	Lnet/minecraft/world/entity/LivingEntity;
    //   0	477	0	entity	Lnet/minecraft/world/entity/Entity;
    //   7	470	1	playerLevel	D
    //   9	468	3	fix	D
    //   12	465	5	logic_fix	Z
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\GetPowerFixProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */