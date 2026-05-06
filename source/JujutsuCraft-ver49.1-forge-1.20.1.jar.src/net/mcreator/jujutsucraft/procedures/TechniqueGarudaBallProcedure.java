/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ 
/*     */ public class TechniqueGarudaBallProcedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*     */     // Byte code:
/*     */     //   0: aload #7
/*     */     //   2: ifnonnull -> 6
/*     */     //   5: return
/*     */     //   6: iconst_0
/*     */     //   7: istore #8
/*     */     //   9: iconst_0
/*     */     //   10: istore #9
/*     */     //   12: iconst_0
/*     */     //   13: istore #10
/*     */     //   15: dconst_0
/*     */     //   16: dstore #11
/*     */     //   18: dconst_0
/*     */     //   19: dstore #13
/*     */     //   21: dconst_0
/*     */     //   22: dstore #15
/*     */     //   24: dconst_0
/*     */     //   25: dstore #17
/*     */     //   27: dconst_0
/*     */     //   28: dstore #19
/*     */     //   30: dconst_0
/*     */     //   31: dstore #21
/*     */     //   33: dconst_0
/*     */     //   34: dstore #23
/*     */     //   36: dconst_0
/*     */     //   37: dstore #25
/*     */     //   39: dconst_0
/*     */     //   40: dstore #27
/*     */     //   42: dconst_0
/*     */     //   43: dstore #29
/*     */     //   45: aload #7
/*     */     //   47: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   50: ldc 'cnt1'
/*     */     //   52: aload #7
/*     */     //   54: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   57: ldc 'cnt1'
/*     */     //   59: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   62: dconst_1
/*     */     //   63: dadd
/*     */     //   64: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   67: aload #7
/*     */     //   69: instanceof net/minecraft/world/entity/Mob
/*     */     //   72: ifeq -> 90
/*     */     //   75: aload #7
/*     */     //   77: checkcast net/minecraft/world/entity/Mob
/*     */     //   80: astore #31
/*     */     //   82: aload #31
/*     */     //   84: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   87: goto -> 91
/*     */     //   90: aconst_null
/*     */     //   91: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   94: ifeq -> 228
/*     */     //   97: aload #7
/*     */     //   99: instanceof net/minecraft/world/entity/Mob
/*     */     //   102: ifeq -> 120
/*     */     //   105: aload #7
/*     */     //   107: checkcast net/minecraft/world/entity/Mob
/*     */     //   110: astore #32
/*     */     //   112: aload #32
/*     */     //   114: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   117: goto -> 121
/*     */     //   120: aconst_null
/*     */     //   121: invokevirtual m_20185_ : ()D
/*     */     //   124: dstore #13
/*     */     //   126: aload #7
/*     */     //   128: instanceof net/minecraft/world/entity/Mob
/*     */     //   131: ifeq -> 149
/*     */     //   134: aload #7
/*     */     //   136: checkcast net/minecraft/world/entity/Mob
/*     */     //   139: astore #33
/*     */     //   141: aload #33
/*     */     //   143: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   146: goto -> 150
/*     */     //   149: aconst_null
/*     */     //   150: invokevirtual m_20186_ : ()D
/*     */     //   153: aload #7
/*     */     //   155: instanceof net/minecraft/world/entity/Mob
/*     */     //   158: ifeq -> 176
/*     */     //   161: aload #7
/*     */     //   163: checkcast net/minecraft/world/entity/Mob
/*     */     //   166: astore #32
/*     */     //   168: aload #32
/*     */     //   170: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   173: goto -> 177
/*     */     //   176: aconst_null
/*     */     //   177: invokevirtual m_20206_ : ()F
/*     */     //   180: f2d
/*     */     //   181: ldc2_w 0.5
/*     */     //   184: dmul
/*     */     //   185: dadd
/*     */     //   186: dstore #15
/*     */     //   188: aload #7
/*     */     //   190: instanceof net/minecraft/world/entity/Mob
/*     */     //   193: ifeq -> 211
/*     */     //   196: aload #7
/*     */     //   198: checkcast net/minecraft/world/entity/Mob
/*     */     //   201: astore #32
/*     */     //   203: aload #32
/*     */     //   205: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   208: goto -> 212
/*     */     //   211: aconst_null
/*     */     //   212: invokevirtual m_20189_ : ()D
/*     */     //   215: dstore #17
/*     */     //   217: dload #13
/*     */     //   219: dload #15
/*     */     //   221: dload #17
/*     */     //   223: aload #7
/*     */     //   225: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
/*     */     //   228: aload #7
/*     */     //   230: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   233: ldc 'x_power'
/*     */     //   235: aload #7
/*     */     //   237: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   240: getfield f_82479_ : D
/*     */     //   243: ldc2_w 3.0
/*     */     //   246: dmul
/*     */     //   247: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   250: aload #7
/*     */     //   252: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   255: ldc 'y_power'
/*     */     //   257: aload #7
/*     */     //   259: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   262: getfield f_82480_ : D
/*     */     //   265: ldc2_w 3.0
/*     */     //   268: dmul
/*     */     //   269: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   272: aload #7
/*     */     //   274: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   277: ldc 'z_power'
/*     */     //   279: aload #7
/*     */     //   281: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   284: getfield f_82481_ : D
/*     */     //   287: ldc2_w 3.0
/*     */     //   290: dmul
/*     */     //   291: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   294: aload #7
/*     */     //   296: invokevirtual m_146908_ : ()F
/*     */     //   299: ldc 90.0
/*     */     //   301: fadd
/*     */     //   302: f2d
/*     */     //   303: invokestatic toRadians : (D)D
/*     */     //   306: dstore #19
/*     */     //   308: aload #7
/*     */     //   310: invokevirtual m_146909_ : ()F
/*     */     //   313: f2d
/*     */     //   314: invokestatic toRadians : (D)D
/*     */     //   317: dstore #25
/*     */     //   319: fconst_2
/*     */     //   320: aload #7
/*     */     //   322: invokevirtual m_20205_ : ()F
/*     */     //   325: fadd
/*     */     //   326: f2d
/*     */     //   327: dstore #27
/*     */     //   329: aload #7
/*     */     //   331: invokevirtual m_20185_ : ()D
/*     */     //   334: dload #19
/*     */     //   336: invokestatic cos : (D)D
/*     */     //   339: dload #25
/*     */     //   341: invokestatic cos : (D)D
/*     */     //   344: dmul
/*     */     //   345: dload #27
/*     */     //   347: dmul
/*     */     //   348: dadd
/*     */     //   349: dstore #13
/*     */     //   351: aload #7
/*     */     //   353: invokevirtual m_20186_ : ()D
/*     */     //   356: aload #7
/*     */     //   358: invokevirtual m_20206_ : ()F
/*     */     //   361: f2d
/*     */     //   362: ldc2_w 0.75
/*     */     //   365: dmul
/*     */     //   366: dadd
/*     */     //   367: dload #25
/*     */     //   369: invokestatic sin : (D)D
/*     */     //   372: ldc2_w -1.0
/*     */     //   375: dmul
/*     */     //   376: dload #27
/*     */     //   378: dmul
/*     */     //   379: dadd
/*     */     //   380: dstore #15
/*     */     //   382: aload #7
/*     */     //   384: invokevirtual m_20189_ : ()D
/*     */     //   387: dload #19
/*     */     //   389: invokestatic sin : (D)D
/*     */     //   392: dload #25
/*     */     //   394: invokestatic cos : (D)D
/*     */     //   397: dmul
/*     */     //   398: dload #27
/*     */     //   400: dmul
/*     */     //   401: dadd
/*     */     //   402: dstore #17
/*     */     //   404: aload #7
/*     */     //   406: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   409: ldc 'friend_num'
/*     */     //   411: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   414: dconst_0
/*     */     //   415: dcmpl
/*     */     //   416: ifne -> 432
/*     */     //   419: aload #7
/*     */     //   421: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   424: ldc 'friend_num'
/*     */     //   426: invokestatic random : ()D
/*     */     //   429: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   432: aload #7
/*     */     //   434: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   437: ldc 'cnt4'
/*     */     //   439: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   442: dconst_0
/*     */     //   443: dcmpl
/*     */     //   444: ifne -> 572
/*     */     //   447: aload #7
/*     */     //   449: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   452: ldc 'cnt4'
/*     */     //   454: dconst_1
/*     */     //   455: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   458: aload #7
/*     */     //   460: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   463: ifeq -> 513
/*     */     //   466: aload #7
/*     */     //   468: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   471: astore #31
/*     */     //   473: aload #31
/*     */     //   475: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*     */     //   478: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   481: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   484: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   487: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*     */     //   490: ifeq -> 513
/*     */     //   493: aload #31
/*     */     //   495: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   498: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   501: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   504: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*     */     //   507: ldc2_w 215.0
/*     */     //   510: invokevirtual m_22100_ : (D)V
/*     */     //   513: aload #7
/*     */     //   515: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   518: ifeq -> 566
/*     */     //   521: aload #7
/*     */     //   523: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   526: astore #31
/*     */     //   528: aload #31
/*     */     //   530: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*     */     //   533: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   536: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   539: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   542: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*     */     //   545: ifeq -> 566
/*     */     //   548: aload #31
/*     */     //   550: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   553: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   556: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   559: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*     */     //   562: dconst_0
/*     */     //   563: invokevirtual m_22100_ : (D)V
/*     */     //   566: aload_0
/*     */     //   567: aload #7
/*     */     //   569: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   572: aload #7
/*     */     //   574: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   577: ifeq -> 634
/*     */     //   580: aload #7
/*     */     //   582: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   585: astore #31
/*     */     //   587: aload #31
/*     */     //   589: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   592: invokevirtual m_5776_ : ()Z
/*     */     //   595: ifne -> 634
/*     */     //   598: aload #31
/*     */     //   600: new net/minecraft/world/effect/MobEffectInstance
/*     */     //   603: dup
/*     */     //   604: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   607: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   610: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   613: aload #7
/*     */     //   615: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   618: ldc 'COOLDOWN_TICKS'
/*     */     //   620: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   623: d2i
/*     */     //   624: iconst_0
/*     */     //   625: iconst_0
/*     */     //   626: iconst_0
/*     */     //   627: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*     */     //   630: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*     */     //   633: pop
/*     */     //   634: aload #7
/*     */     //   636: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   639: ifeq -> 680
/*     */     //   642: aload #7
/*     */     //   644: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   647: astore #31
/*     */     //   649: aload #31
/*     */     //   651: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   654: invokevirtual m_5776_ : ()Z
/*     */     //   657: ifne -> 680
/*     */     //   660: aload #31
/*     */     //   662: new net/minecraft/world/effect/MobEffectInstance
/*     */     //   665: dup
/*     */     //   666: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   669: iconst_5
/*     */     //   670: iconst_4
/*     */     //   671: iconst_0
/*     */     //   672: iconst_0
/*     */     //   673: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*     */     //   676: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*     */     //   679: pop
/*     */     //   680: aload #7
/*     */     //   682: instanceof net/minecraft/world/entity/Mob
/*     */     //   685: ifeq -> 703
/*     */     //   688: aload #7
/*     */     //   690: checkcast net/minecraft/world/entity/Mob
/*     */     //   693: astore #31
/*     */     //   695: aload #31
/*     */     //   697: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   700: goto -> 704
/*     */     //   703: aconst_null
/*     */     //   704: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   707: ifeq -> 757
/*     */     //   710: aload #7
/*     */     //   712: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   715: ifeq -> 757
/*     */     //   718: aload #7
/*     */     //   720: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   723: astore #32
/*     */     //   725: aload #32
/*     */     //   727: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   730: invokevirtual m_5776_ : ()Z
/*     */     //   733: ifne -> 757
/*     */     //   736: aload #32
/*     */     //   738: new net/minecraft/world/effect/MobEffectInstance
/*     */     //   741: dup
/*     */     //   742: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   745: iconst_5
/*     */     //   746: bipush #9
/*     */     //   748: iconst_0
/*     */     //   749: iconst_0
/*     */     //   750: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*     */     //   753: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*     */     //   756: pop
/*     */     //   757: aload #7
/*     */     //   759: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   762: ldc 'cnt1'
/*     */     //   764: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   767: ldc2_w 20.0
/*     */     //   770: dcmpg
/*     */     //   771: ifgt -> 1314
/*     */     //   774: aload #7
/*     */     //   776: instanceof net/minecraft/world/entity/Mob
/*     */     //   779: ifeq -> 797
/*     */     //   782: aload #7
/*     */     //   784: checkcast net/minecraft/world/entity/Mob
/*     */     //   787: astore #31
/*     */     //   789: aload #31
/*     */     //   791: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   794: goto -> 798
/*     */     //   797: aconst_null
/*     */     //   798: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   801: ifeq -> 1032
/*     */     //   804: aload #7
/*     */     //   806: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   809: ldc 'PRESS_Z'
/*     */     //   811: iconst_0
/*     */     //   812: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   815: aload_0
/*     */     //   816: aload #7
/*     */     //   818: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
/*     */     //   821: ldc2_w 8.0
/*     */     //   824: dcmpl
/*     */     //   825: ifle -> 985
/*     */     //   828: aload #7
/*     */     //   830: instanceof net/minecraft/world/entity/Mob
/*     */     //   833: ifeq -> 851
/*     */     //   836: aload #7
/*     */     //   838: checkcast net/minecraft/world/entity/Mob
/*     */     //   841: astore #32
/*     */     //   843: aload #32
/*     */     //   845: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   848: goto -> 852
/*     */     //   851: aconst_null
/*     */     //   852: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   855: ldc 'skill'
/*     */     //   857: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   860: dconst_0
/*     */     //   861: dcmpl
/*     */     //   862: ifeq -> 974
/*     */     //   865: aload #7
/*     */     //   867: instanceof net/minecraft/world/entity/Mob
/*     */     //   870: ifeq -> 888
/*     */     //   873: aload #7
/*     */     //   875: checkcast net/minecraft/world/entity/Mob
/*     */     //   878: astore #33
/*     */     //   880: aload #33
/*     */     //   882: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   885: goto -> 889
/*     */     //   888: aconst_null
/*     */     //   889: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   892: ldc 'skill'
/*     */     //   894: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   897: dconst_0
/*     */     //   898: dcmpl
/*     */     //   899: ifeq -> 937
/*     */     //   902: aload #7
/*     */     //   904: instanceof net/minecraft/world/entity/Mob
/*     */     //   907: ifeq -> 925
/*     */     //   910: aload #7
/*     */     //   912: checkcast net/minecraft/world/entity/Mob
/*     */     //   915: astore #34
/*     */     //   917: aload #34
/*     */     //   919: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   922: goto -> 926
/*     */     //   925: aconst_null
/*     */     //   926: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   929: ldc 'attack'
/*     */     //   931: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   934: ifne -> 974
/*     */     //   937: aload #7
/*     */     //   939: instanceof net/minecraft/world/entity/Mob
/*     */     //   942: ifeq -> 960
/*     */     //   945: aload #7
/*     */     //   947: checkcast net/minecraft/world/entity/Mob
/*     */     //   950: astore #35
/*     */     //   952: aload #35
/*     */     //   954: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   957: goto -> 961
/*     */     //   960: aconst_null
/*     */     //   961: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   964: ldc 'Damage'
/*     */     //   966: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   969: dconst_0
/*     */     //   970: dcmpl
/*     */     //   971: ifne -> 985
/*     */     //   974: aload #7
/*     */     //   976: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   979: ldc 'PRESS_Z'
/*     */     //   981: iconst_1
/*     */     //   982: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   985: aload #7
/*     */     //   987: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   990: ldc 'cnt6'
/*     */     //   992: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   995: ldc2_w 5.0
/*     */     //   998: dcmpl
/*     */     //   999: iflt -> 1013
/*     */     //   1002: aload #7
/*     */     //   1004: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1007: ldc 'PRESS_Z'
/*     */     //   1009: iconst_0
/*     */     //   1010: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   1013: iconst_0
/*     */     //   1014: istore #8
/*     */     //   1016: iload #8
/*     */     //   1018: ifne -> 1032
/*     */     //   1021: aload #7
/*     */     //   1023: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1026: ldc 'PRESS_Z'
/*     */     //   1028: iconst_0
/*     */     //   1029: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   1032: aload #7
/*     */     //   1034: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1037: ldc 'PRESS_Z'
/*     */     //   1039: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   1042: ifeq -> 1071
/*     */     //   1045: aload #7
/*     */     //   1047: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1050: ldc 'cnt1'
/*     */     //   1052: aload #7
/*     */     //   1054: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1057: ldc 'cnt1'
/*     */     //   1059: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1062: ldc2_w 19.0
/*     */     //   1065: invokestatic min : (DD)D
/*     */     //   1068: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1071: aload #7
/*     */     //   1073: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1076: ldc 'cnt6'
/*     */     //   1078: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1081: ldc2_w 5.0
/*     */     //   1084: dcmpl
/*     */     //   1085: iflt -> 1098
/*     */     //   1088: aload_0
/*     */     //   1089: aload #7
/*     */     //   1091: dconst_1
/*     */     //   1092: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
/*     */     //   1095: goto -> 1163
/*     */     //   1098: aload_0
/*     */     //   1099: aload #7
/*     */     //   1101: dconst_0
/*     */     //   1102: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
/*     */     //   1105: aload #7
/*     */     //   1107: instanceof net/minecraft/world/entity/player/Player
/*     */     //   1110: ifeq -> 1163
/*     */     //   1113: aload #7
/*     */     //   1115: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*     */     //   1118: aconst_null
/*     */     //   1119: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*     */     //   1122: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   1125: dup
/*     */     //   1126: invokespecial <init> : ()V
/*     */     //   1129: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   1132: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   1135: getfield PlayerCursePowerChange : D
/*     */     //   1138: dconst_1
/*     */     //   1139: dsub
/*     */     //   1140: dstore #31
/*     */     //   1142: aload #7
/*     */     //   1144: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*     */     //   1147: aconst_null
/*     */     //   1148: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*     */     //   1151: dload #31
/*     */     //   1153: aload #7
/*     */     //   1155: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
/*     */     //   1160: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
/*     */     //   1163: aload #7
/*     */     //   1165: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1168: ldc 'cnt6'
/*     */     //   1170: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1173: ldc2_w 5.0
/*     */     //   1176: dcmpg
/*     */     //   1177: ifge -> 1314
/*     */     //   1180: aload #7
/*     */     //   1182: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1185: ldc 'cnt6'
/*     */     //   1187: aload #7
/*     */     //   1189: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1192: ldc 'cnt6'
/*     */     //   1194: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1197: ldc2_w 0.1
/*     */     //   1200: dadd
/*     */     //   1201: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1204: aload #7
/*     */     //   1206: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1209: ldc 'cnt6'
/*     */     //   1211: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1214: ldc2_w 5.0
/*     */     //   1217: dcmpl
/*     */     //   1218: iflt -> 1314
/*     */     //   1221: aload #7
/*     */     //   1223: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1226: ldc 'cnt6'
/*     */     //   1228: ldc2_w 5.0
/*     */     //   1231: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1234: aload_0
/*     */     //   1235: instanceof net/minecraft/world/level/Level
/*     */     //   1238: ifeq -> 1272
/*     */     //   1241: aload_0
/*     */     //   1242: checkcast net/minecraft/world/level/Level
/*     */     //   1245: astore #31
/*     */     //   1247: aload #31
/*     */     //   1249: invokevirtual m_5776_ : ()Z
/*     */     //   1252: ifne -> 1272
/*     */     //   1255: aload #31
/*     */     //   1257: aconst_null
/*     */     //   1258: dload #13
/*     */     //   1260: dload #15
/*     */     //   1262: dload #17
/*     */     //   1264: fconst_0
/*     */     //   1265: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
/*     */     //   1268: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
/*     */     //   1271: pop
/*     */     //   1272: aload_0
/*     */     //   1273: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   1276: ifeq -> 1314
/*     */     //   1279: aload_0
/*     */     //   1280: checkcast net/minecraft/server/level/ServerLevel
/*     */     //   1283: astore #31
/*     */     //   1285: aload #31
/*     */     //   1287: getstatic net/minecraft/core/particles/ParticleTypes.f_123808_ : Lnet/minecraft/core/particles/SimpleParticleType;
/*     */     //   1290: dload #13
/*     */     //   1292: dload #15
/*     */     //   1294: dload #17
/*     */     //   1296: bipush #20
/*     */     //   1298: ldc2_w 0.25
/*     */     //   1301: ldc2_w 0.25
/*     */     //   1304: ldc2_w 0.25
/*     */     //   1307: ldc2_w 1.5
/*     */     //   1310: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
/*     */     //   1313: pop
/*     */     //   1314: aload #7
/*     */     //   1316: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1319: ldc 'cnt1'
/*     */     //   1321: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1324: ldc2_w 20.0
/*     */     //   1327: dcmpl
/*     */     //   1328: ifne -> 2160
/*     */     //   1331: aload #7
/*     */     //   1333: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1336: ifeq -> 1379
/*     */     //   1339: aload #7
/*     */     //   1341: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1344: astore #31
/*     */     //   1346: aload #31
/*     */     //   1348: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   1351: invokevirtual m_5776_ : ()Z
/*     */     //   1354: ifne -> 1379
/*     */     //   1357: aload #31
/*     */     //   1359: new net/minecraft/world/effect/MobEffectInstance
/*     */     //   1362: dup
/*     */     //   1363: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   1366: bipush #20
/*     */     //   1368: bipush #9
/*     */     //   1370: iconst_0
/*     */     //   1371: iconst_0
/*     */     //   1372: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*     */     //   1375: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*     */     //   1378: pop
/*     */     //   1379: aload #7
/*     */     //   1381: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1384: ifeq -> 1434
/*     */     //   1387: aload #7
/*     */     //   1389: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1392: astore #31
/*     */     //   1394: aload #31
/*     */     //   1396: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*     */     //   1399: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1402: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1405: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   1408: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*     */     //   1411: ifeq -> 1434
/*     */     //   1414: aload #31
/*     */     //   1416: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1419: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1422: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   1425: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*     */     //   1428: ldc2_w -6.0
/*     */     //   1431: invokevirtual m_22100_ : (D)V
/*     */     //   1434: aload #7
/*     */     //   1436: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1439: ifeq -> 1489
/*     */     //   1442: aload #7
/*     */     //   1444: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1447: astore #31
/*     */     //   1449: aload #31
/*     */     //   1451: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*     */     //   1454: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1457: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1460: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   1463: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*     */     //   1466: ifeq -> 1489
/*     */     //   1469: aload #31
/*     */     //   1471: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1474: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1477: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   1480: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*     */     //   1483: ldc2_w 2.0
/*     */     //   1486: invokevirtual m_22100_ : (D)V
/*     */     //   1489: aload_0
/*     */     //   1490: aload #7
/*     */     //   1492: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   1495: aload #7
/*     */     //   1497: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1500: ifeq -> 1519
/*     */     //   1503: aload #7
/*     */     //   1505: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1508: astore #31
/*     */     //   1510: aload #31
/*     */     //   1512: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
/*     */     //   1515: iconst_1
/*     */     //   1516: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
/*     */     //   1519: aload #7
/*     */     //   1521: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1524: ifeq -> 1542
/*     */     //   1527: aload #7
/*     */     //   1529: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1532: astore #31
/*     */     //   1534: aload #31
/*     */     //   1536: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   1539: goto -> 1545
/*     */     //   1542: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   1545: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*     */     //   1548: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.GARUDA_ITEM_BALL : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1551: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1554: if_acmpne -> 1622
/*     */     //   1557: aload #7
/*     */     //   1559: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1562: ifeq -> 1619
/*     */     //   1565: aload #7
/*     */     //   1567: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1570: astore #33
/*     */     //   1572: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   1575: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   1578: astore #34
/*     */     //   1580: aload #34
/*     */     //   1582: iconst_1
/*     */     //   1583: invokevirtual m_41764_ : (I)V
/*     */     //   1586: aload #33
/*     */     //   1588: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
/*     */     //   1591: aload #34
/*     */     //   1593: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
/*     */     //   1596: aload #33
/*     */     //   1598: instanceof net/minecraft/world/entity/player/Player
/*     */     //   1601: ifeq -> 1619
/*     */     //   1604: aload #33
/*     */     //   1606: checkcast net/minecraft/world/entity/player/Player
/*     */     //   1609: astore #35
/*     */     //   1611: aload #35
/*     */     //   1613: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   1616: invokevirtual m_6596_ : ()V
/*     */     //   1619: goto -> 1722
/*     */     //   1622: aload #7
/*     */     //   1624: instanceof net/minecraft/world/entity/player/Player
/*     */     //   1627: ifeq -> 1722
/*     */     //   1630: aload #7
/*     */     //   1632: checkcast net/minecraft/world/entity/player/Player
/*     */     //   1635: astore #32
/*     */     //   1637: aload #32
/*     */     //   1639: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   1642: new net/minecraft/world/item/ItemStack
/*     */     //   1645: dup
/*     */     //   1646: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.GARUDA_ITEM_BALL : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1649: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1652: checkcast net/minecraft/world/level/ItemLike
/*     */     //   1655: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
/*     */     //   1658: invokevirtual m_36063_ : (Lnet/minecraft/world/item/ItemStack;)Z
/*     */     //   1661: ifeq -> 1722
/*     */     //   1664: aload #7
/*     */     //   1666: instanceof net/minecraft/world/entity/player/Player
/*     */     //   1669: ifeq -> 1722
/*     */     //   1672: aload #7
/*     */     //   1674: checkcast net/minecraft/world/entity/player/Player
/*     */     //   1677: astore #33
/*     */     //   1679: new net/minecraft/world/item/ItemStack
/*     */     //   1682: dup
/*     */     //   1683: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.GARUDA_ITEM_BALL : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1686: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1689: checkcast net/minecraft/world/level/ItemLike
/*     */     //   1692: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
/*     */     //   1695: astore #34
/*     */     //   1697: aload #33
/*     */     //   1699: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   1702: aload #34
/*     */     //   1704: <illegal opcode> test : (Lnet/minecraft/world/item/ItemStack;)Ljava/util/function/Predicate;
/*     */     //   1709: iconst_1
/*     */     //   1710: aload #33
/*     */     //   1712: getfield f_36095_ : Lnet/minecraft/world/inventory/InventoryMenu;
/*     */     //   1715: invokevirtual m_39730_ : ()Lnet/minecraft/world/inventory/CraftingContainer;
/*     */     //   1718: invokevirtual m_36022_ : (Ljava/util/function/Predicate;ILnet/minecraft/world/Container;)I
/*     */     //   1721: pop
/*     */     //   1722: aload_0
/*     */     //   1723: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   1726: ifeq -> 2118
/*     */     //   1729: aload_0
/*     */     //   1730: checkcast net/minecraft/server/level/ServerLevel
/*     */     //   1733: astore #31
/*     */     //   1735: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.GARUDA_BALL : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1738: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1741: checkcast net/minecraft/world/entity/EntityType
/*     */     //   1744: aload #31
/*     */     //   1746: aconst_null
/*     */     //   1747: aconst_null
/*     */     //   1748: dload #13
/*     */     //   1750: dload #15
/*     */     //   1752: dload #17
/*     */     //   1754: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   1757: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
/*     */     //   1760: iconst_0
/*     */     //   1761: iconst_0
/*     */     //   1762: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
/*     */     //   1765: astore #32
/*     */     //   1767: aload #32
/*     */     //   1769: ifnull -> 2118
/*     */     //   1772: aload #32
/*     */     //   1774: aload_0
/*     */     //   1775: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
/*     */     //   1780: invokeinterface m_188501_ : ()F
/*     */     //   1785: ldc_w 360.0
/*     */     //   1788: fmul
/*     */     //   1789: invokevirtual m_146922_ : (F)V
/*     */     //   1792: aload #7
/*     */     //   1794: aload #32
/*     */     //   1796: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   1799: aload #7
/*     */     //   1801: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1804: ldc_w 'GARUDA_UUID'
/*     */     //   1807: aload #32
/*     */     //   1809: invokevirtual m_20149_ : ()Ljava/lang/String;
/*     */     //   1812: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
/*     */     //   1815: aload #32
/*     */     //   1817: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1820: ldc_w 'OWNER_UUID'
/*     */     //   1823: aload #7
/*     */     //   1825: invokevirtual m_20149_ : ()Ljava/lang/String;
/*     */     //   1828: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
/*     */     //   1831: aload #32
/*     */     //   1833: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1836: ldc 'friend_num'
/*     */     //   1838: aload #7
/*     */     //   1840: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1843: ldc 'friend_num'
/*     */     //   1845: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1848: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1851: aload #32
/*     */     //   1853: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1856: ldc_w 'friend_num_worker'
/*     */     //   1859: aload #7
/*     */     //   1861: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1864: ldc 'friend_num'
/*     */     //   1866: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1869: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1872: aload #32
/*     */     //   1874: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1877: ldc_w 'Strength'
/*     */     //   1880: aload #7
/*     */     //   1882: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1885: ifeq -> 1921
/*     */     //   1888: aload #7
/*     */     //   1890: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1893: astore #33
/*     */     //   1895: aload #33
/*     */     //   1897: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   1900: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   1903: ifeq -> 1921
/*     */     //   1906: aload #33
/*     */     //   1908: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   1911: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*     */     //   1914: invokevirtual m_19564_ : ()I
/*     */     //   1917: i2d
/*     */     //   1918: goto -> 1922
/*     */     //   1921: dconst_0
/*     */     //   1922: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1925: aload #32
/*     */     //   1927: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1930: ldc_w 'JujutsuSorcerer'
/*     */     //   1933: aload #7
/*     */     //   1935: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1938: ldc_w 'JujutsuSorcerer'
/*     */     //   1941: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   1944: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   1947: aload #32
/*     */     //   1949: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1952: ldc_w 'CurseUser'
/*     */     //   1955: aload #7
/*     */     //   1957: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1960: ldc_w 'CurseUser'
/*     */     //   1963: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   1966: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   1969: aload #32
/*     */     //   1971: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1974: ldc_w 'Player'
/*     */     //   1977: aload #7
/*     */     //   1979: instanceof net/minecraft/world/entity/player/Player
/*     */     //   1982: ifne -> 1999
/*     */     //   1985: aload #7
/*     */     //   1987: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1990: ldc_w 'Player'
/*     */     //   1993: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   1996: ifeq -> 2003
/*     */     //   1999: iconst_1
/*     */     //   2000: goto -> 2004
/*     */     //   2003: iconst_0
/*     */     //   2004: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   2007: aload #32
/*     */     //   2009: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2012: ldc_w 'Shikigami'
/*     */     //   2015: iconst_1
/*     */     //   2016: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   2019: aload #32
/*     */     //   2021: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2024: ldc 'skill'
/*     */     //   2026: dconst_1
/*     */     //   2027: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   2030: aload #32
/*     */     //   2032: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2035: ldc 'cnt6'
/*     */     //   2037: aload #7
/*     */     //   2039: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2042: ldc 'cnt6'
/*     */     //   2044: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2047: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   2050: aload #32
/*     */     //   2052: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2055: ldc 'x_power'
/*     */     //   2057: aload #7
/*     */     //   2059: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2062: ldc 'x_power'
/*     */     //   2064: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2067: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   2070: aload #32
/*     */     //   2072: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2075: ldc 'y_power'
/*     */     //   2077: aload #7
/*     */     //   2079: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2082: ldc 'y_power'
/*     */     //   2084: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2087: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   2090: aload #32
/*     */     //   2092: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2095: ldc 'z_power'
/*     */     //   2097: aload #7
/*     */     //   2099: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2102: ldc 'z_power'
/*     */     //   2104: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2107: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   2110: aload #31
/*     */     //   2112: aload #32
/*     */     //   2114: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
/*     */     //   2117: pop
/*     */     //   2118: aload #7
/*     */     //   2120: instanceof net/minecraft/world/entity/player/Player
/*     */     //   2123: ifeq -> 2160
/*     */     //   2126: iconst_1
/*     */     //   2127: istore #31
/*     */     //   2129: aload #7
/*     */     //   2131: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*     */     //   2134: aconst_null
/*     */     //   2135: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*     */     //   2138: iload #31
/*     */     //   2140: aload #7
/*     */     //   2142: <illegal opcode> accept : (ZLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
/*     */     //   2147: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
/*     */     //   2150: aload_0
/*     */     //   2151: dload_1
/*     */     //   2152: dload_3
/*     */     //   2153: dload #5
/*     */     //   2155: aload #7
/*     */     //   2157: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
/*     */     //   2160: aload #7
/*     */     //   2162: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2165: ldc 'cnt1'
/*     */     //   2167: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2170: ldc2_w 40.0
/*     */     //   2173: dcmpl
/*     */     //   2174: ifle -> 2188
/*     */     //   2177: aload #7
/*     */     //   2179: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2182: ldc 'skill'
/*     */     //   2184: dconst_0
/*     */     //   2185: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   2188: return
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #26	-> 0
/*     */     //   #27	-> 5
/*     */     //   #28	-> 6
/*     */     //   #29	-> 9
/*     */     //   #30	-> 12
/*     */     //   #31	-> 15
/*     */     //   #32	-> 18
/*     */     //   #33	-> 21
/*     */     //   #34	-> 24
/*     */     //   #35	-> 27
/*     */     //   #36	-> 30
/*     */     //   #37	-> 33
/*     */     //   #38	-> 36
/*     */     //   #39	-> 39
/*     */     //   #40	-> 42
/*     */     //   #41	-> 45
/*     */     //   #42	-> 67
/*     */     //   #43	-> 97
/*     */     //   #44	-> 126
/*     */     //   #45	-> 188
/*     */     //   #46	-> 217
/*     */     //   #48	-> 228
/*     */     //   #49	-> 250
/*     */     //   #50	-> 272
/*     */     //   #51	-> 294
/*     */     //   #52	-> 308
/*     */     //   #53	-> 319
/*     */     //   #54	-> 329
/*     */     //   #55	-> 351
/*     */     //   #56	-> 382
/*     */     //   #57	-> 404
/*     */     //   #58	-> 419
/*     */     //   #60	-> 432
/*     */     //   #61	-> 447
/*     */     //   #62	-> 458
/*     */     //   #63	-> 493
/*     */     //   #64	-> 513
/*     */     //   #65	-> 548
/*     */     //   #66	-> 566
/*     */     //   #68	-> 572
/*     */     //   #69	-> 598
/*     */     //   #70	-> 634
/*     */     //   #71	-> 660
/*     */     //   #72	-> 680
/*     */     //   #73	-> 710
/*     */     //   #74	-> 736
/*     */     //   #76	-> 757
/*     */     //   #77	-> 774
/*     */     //   #78	-> 804
/*     */     //   #79	-> 815
/*     */     //   #80	-> 828
/*     */     //   #81	-> 865
/*     */     //   #82	-> 902
/*     */     //   #83	-> 937
/*     */     //   #84	-> 974
/*     */     //   #87	-> 985
/*     */     //   #88	-> 1002
/*     */     //   #90	-> 1013
/*     */     //   #91	-> 1016
/*     */     //   #92	-> 1021
/*     */     //   #95	-> 1032
/*     */     //   #96	-> 1045
/*     */     //   #98	-> 1071
/*     */     //   #99	-> 1088
/*     */     //   #101	-> 1098
/*     */     //   #102	-> 1105
/*     */     //   #104	-> 1113
/*     */     //   #105	-> 1142
/*     */     //   #112	-> 1163
/*     */     //   #113	-> 1180
/*     */     //   #114	-> 1204
/*     */     //   #115	-> 1221
/*     */     //   #116	-> 1234
/*     */     //   #117	-> 1255
/*     */     //   #118	-> 1272
/*     */     //   #119	-> 1285
/*     */     //   #123	-> 1314
/*     */     //   #124	-> 1331
/*     */     //   #125	-> 1357
/*     */     //   #126	-> 1379
/*     */     //   #127	-> 1414
/*     */     //   #128	-> 1434
/*     */     //   #129	-> 1469
/*     */     //   #130	-> 1489
/*     */     //   #131	-> 1495
/*     */     //   #132	-> 1510
/*     */     //   #133	-> 1519
/*     */     //   #134	-> 1557
/*     */     //   #135	-> 1572
/*     */     //   #136	-> 1580
/*     */     //   #137	-> 1586
/*     */     //   #138	-> 1596
/*     */     //   #139	-> 1611
/*     */     //   #140	-> 1619
/*     */     //   #141	-> 1622
/*     */     //   #142	-> 1664
/*     */     //   #143	-> 1679
/*     */     //   #144	-> 1697
/*     */     //   #147	-> 1722
/*     */     //   #148	-> 1735
/*     */     //   #149	-> 1767
/*     */     //   #150	-> 1772
/*     */     //   #151	-> 1792
/*     */     //   #152	-> 1799
/*     */     //   #153	-> 1815
/*     */     //   #154	-> 1831
/*     */     //   #155	-> 1851
/*     */     //   #156	-> 1872
/*     */     //   #157	-> 1925
/*     */     //   #158	-> 1947
/*     */     //   #159	-> 1969
/*     */     //   #160	-> 2007
/*     */     //   #161	-> 2019
/*     */     //   #162	-> 2030
/*     */     //   #163	-> 2050
/*     */     //   #164	-> 2070
/*     */     //   #165	-> 2090
/*     */     //   #166	-> 2110
/*     */     //   #169	-> 2118
/*     */     //   #171	-> 2126
/*     */     //   #172	-> 2129
/*     */     //   #177	-> 2150
/*     */     //   #180	-> 2160
/*     */     //   #181	-> 2177
/*     */     //   #183	-> 2188
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   82	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   112	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   141	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   168	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   203	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   473	40	31	_livingEntity29	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   528	38	31	_livingEntity30	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   587	47	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   649	31	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   695	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   725	32	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   789	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   843	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   880	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   917	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   952	8	35	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   1142	21	31	_setval	D
/*     */     //   1247	25	31	_level	Lnet/minecraft/world/level/Level;
/*     */     //   1285	29	31	_level	Lnet/minecraft/server/level/ServerLevel;
/*     */     //   1346	33	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1394	40	31	_livingEntity67	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1449	40	31	_livingEntity68	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1510	9	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1534	8	31	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1611	8	35	_player	Lnet/minecraft/world/entity/player/Player;
/*     */     //   1580	39	34	_setstack	Lnet/minecraft/world/item/ItemStack;
/*     */     //   1572	47	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1697	25	34	_stktoremove	Lnet/minecraft/world/item/ItemStack;
/*     */     //   1679	43	33	_player	Lnet/minecraft/world/entity/player/Player;
/*     */     //   1637	85	32	_playerHasItem	Lnet/minecraft/world/entity/player/Player;
/*     */     //   1895	26	33	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1767	351	32	entityinstance	Lnet/minecraft/world/entity/Entity;
/*     */     //   1735	383	31	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
/*     */     //   2129	21	31	_setval	Z
/*     */     //   0	2189	0	world	Lnet/minecraft/world/level/LevelAccessor;
/*     */     //   0	2189	1	x	D
/*     */     //   0	2189	3	y	D
/*     */     //   0	2189	5	z	D
/*     */     //   0	2189	7	entity	Lnet/minecraft/world/entity/Entity;
/*     */     //   9	2180	8	logic_a	Z
/*     */     //   12	2177	9	noControl	Z
/*     */     //   15	2174	10	summon	Z
/*     */     //   18	2171	11	dis	D
/*     */     //   21	2168	13	x_pos	D
/*     */     //   24	2165	15	y_pos	D
/*     */     //   27	2162	17	z_pos	D
/*     */     //   30	2159	19	yaw	D
/*     */     //   33	2156	21	picth	D
/*     */     //   36	2153	23	HP	D
/*     */     //   39	2150	25	pitch	D
/*     */     //   42	2147	27	distance	D
/*     */     //   45	2144	29	CNT6	D
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueGarudaBallProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */