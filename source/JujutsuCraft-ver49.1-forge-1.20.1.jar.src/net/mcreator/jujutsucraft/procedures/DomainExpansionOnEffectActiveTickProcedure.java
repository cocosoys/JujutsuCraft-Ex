/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModMobEffects;
/*     */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*     */ import net.minecraft.world.effect.MobEffect;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.LivingEntity;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ 
/*     */ public class DomainExpansionOnEffectActiveTickProcedure {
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
/*     */     //   15: iconst_0
/*     */     //   16: istore #11
/*     */     //   18: iconst_0
/*     */     //   19: istore #12
/*     */     //   21: iconst_0
/*     */     //   22: istore #13
/*     */     //   24: iconst_0
/*     */     //   25: istore #14
/*     */     //   27: dconst_0
/*     */     //   28: dstore #15
/*     */     //   30: dconst_0
/*     */     //   31: dstore #17
/*     */     //   33: dconst_0
/*     */     //   34: dstore #19
/*     */     //   36: dconst_0
/*     */     //   37: dstore #21
/*     */     //   39: dconst_0
/*     */     //   40: dstore #23
/*     */     //   42: dconst_0
/*     */     //   43: dstore #25
/*     */     //   45: dconst_0
/*     */     //   46: dstore #27
/*     */     //   48: dconst_0
/*     */     //   49: dstore #29
/*     */     //   51: dconst_0
/*     */     //   52: dstore #31
/*     */     //   54: dconst_0
/*     */     //   55: dstore #33
/*     */     //   57: dconst_0
/*     */     //   58: dstore #35
/*     */     //   60: dconst_0
/*     */     //   61: dstore #37
/*     */     //   63: dconst_0
/*     */     //   64: dstore #39
/*     */     //   66: dconst_0
/*     */     //   67: dstore #41
/*     */     //   69: dconst_0
/*     */     //   70: dstore #43
/*     */     //   72: dconst_0
/*     */     //   73: dstore #45
/*     */     //   75: aload #7
/*     */     //   77: invokevirtual m_6084_ : ()Z
/*     */     //   80: ifeq -> 4155
/*     */     //   83: aload #7
/*     */     //   85: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   88: ifeq -> 136
/*     */     //   91: aload #7
/*     */     //   93: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   96: astore #47
/*     */     //   98: aload #47
/*     */     //   100: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   103: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   106: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   109: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   112: ifeq -> 136
/*     */     //   115: aload #47
/*     */     //   117: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   120: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   123: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   126: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*     */     //   129: invokevirtual m_19557_ : ()I
/*     */     //   132: i2d
/*     */     //   133: goto -> 137
/*     */     //   136: dconst_0
/*     */     //   137: dstore #27
/*     */     //   139: aload #7
/*     */     //   141: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   144: ifeq -> 179
/*     */     //   147: aload #7
/*     */     //   149: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   152: astore #47
/*     */     //   154: aload #47
/*     */     //   156: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   159: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   162: ifeq -> 179
/*     */     //   165: aload #47
/*     */     //   167: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   170: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*     */     //   173: invokevirtual m_19564_ : ()I
/*     */     //   176: goto -> 180
/*     */     //   179: iconst_0
/*     */     //   180: bipush #10
/*     */     //   182: iadd
/*     */     //   183: i2d
/*     */     //   184: dstore #39
/*     */     //   186: aload #7
/*     */     //   188: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   191: ifeq -> 238
/*     */     //   194: aload #7
/*     */     //   196: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   199: astore #47
/*     */     //   201: aload #47
/*     */     //   203: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   206: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   209: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   212: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   215: ifeq -> 238
/*     */     //   218: aload #47
/*     */     //   220: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   223: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   226: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   229: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*     */     //   232: invokevirtual m_19564_ : ()I
/*     */     //   235: goto -> 239
/*     */     //   238: iconst_0
/*     */     //   239: ifle -> 250
/*     */     //   242: dload #39
/*     */     //   244: ldc2_w 1.15
/*     */     //   247: dmul
/*     */     //   248: dstore #39
/*     */     //   250: aload #7
/*     */     //   252: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   255: ldc 'select'
/*     */     //   257: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   260: ldc2_w 27.0
/*     */     //   263: dcmpl
/*     */     //   264: ifeq -> 284
/*     */     //   267: aload #7
/*     */     //   269: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   272: ldc 'skill_domain'
/*     */     //   274: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   277: ldc2_w 27.0
/*     */     //   280: dcmpl
/*     */     //   281: ifne -> 295
/*     */     //   284: dload #39
/*     */     //   286: ldc2_w 1.5
/*     */     //   289: dmul
/*     */     //   290: dstore #39
/*     */     //   292: goto -> 337
/*     */     //   295: aload #7
/*     */     //   297: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   300: ldc 'select'
/*     */     //   302: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   305: ldc2_w 29.0
/*     */     //   308: dcmpl
/*     */     //   309: ifeq -> 329
/*     */     //   312: aload #7
/*     */     //   314: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   317: ldc 'skill_domain'
/*     */     //   319: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   322: ldc2_w 29.0
/*     */     //   325: dcmpl
/*     */     //   326: ifne -> 337
/*     */     //   329: dload #39
/*     */     //   331: ldc2_w 2.0
/*     */     //   334: dmul
/*     */     //   335: dstore #39
/*     */     //   337: aload #7
/*     */     //   339: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   342: ldc 'skill_domain'
/*     */     //   344: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   347: dconst_0
/*     */     //   348: dcmpl
/*     */     //   349: ifne -> 401
/*     */     //   352: aload #7
/*     */     //   354: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   357: ldc 'skill'
/*     */     //   359: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   362: dconst_0
/*     */     //   363: dcmpl
/*     */     //   364: ifne -> 401
/*     */     //   367: aload #7
/*     */     //   369: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   372: ldc 'skill_domain'
/*     */     //   374: aload #7
/*     */     //   376: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   379: ldc 'select'
/*     */     //   381: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   384: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   387: aload #7
/*     */     //   389: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   392: ldc 'select'
/*     */     //   394: dconst_0
/*     */     //   395: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   398: iconst_1
/*     */     //   399: istore #12
/*     */     //   401: aload #7
/*     */     //   403: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   406: ldc 'skill_domain'
/*     */     //   408: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   411: dconst_0
/*     */     //   412: dcmpl
/*     */     //   413: ifle -> 504
/*     */     //   416: iload #12
/*     */     //   418: ifne -> 431
/*     */     //   421: aload_0
/*     */     //   422: dload_1
/*     */     //   423: dload_3
/*     */     //   424: dload #5
/*     */     //   426: aload #7
/*     */     //   428: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
/*     */     //   431: aload_0
/*     */     //   432: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
/*     */     //   435: getfield DomainExpansionRadius : D
/*     */     //   438: aload #7
/*     */     //   440: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   443: ifeq -> 490
/*     */     //   446: aload #7
/*     */     //   448: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   451: astore #47
/*     */     //   453: aload #47
/*     */     //   455: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   458: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   461: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   464: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   467: ifeq -> 490
/*     */     //   470: aload #47
/*     */     //   472: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   475: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   478: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   481: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*     */     //   484: invokevirtual m_19564_ : ()I
/*     */     //   487: goto -> 491
/*     */     //   490: iconst_0
/*     */     //   491: ifle -> 499
/*     */     //   494: bipush #18
/*     */     //   496: goto -> 500
/*     */     //   499: iconst_2
/*     */     //   500: i2d
/*     */     //   501: dmul
/*     */     //   502: dstore #15
/*     */     //   504: aload #7
/*     */     //   506: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   509: ldc 'skill'
/*     */     //   511: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   514: dstore #33
/*     */     //   516: aload #7
/*     */     //   518: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   521: ldc 'skill'
/*     */     //   523: dconst_0
/*     */     //   524: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   527: dload #27
/*     */     //   529: ldc2_w 10.0
/*     */     //   532: drem
/*     */     //   533: dconst_0
/*     */     //   534: dcmpl
/*     */     //   535: ifeq -> 543
/*     */     //   538: iload #12
/*     */     //   540: ifeq -> 1269
/*     */     //   543: iconst_0
/*     */     //   544: istore #9
/*     */     //   546: new net/minecraft/world/phys/Vec3
/*     */     //   549: dup
/*     */     //   550: aload #7
/*     */     //   552: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   555: ldc 'x_pos_doma'
/*     */     //   557: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   560: aload #7
/*     */     //   562: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   565: ldc 'y_pos_doma'
/*     */     //   567: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   570: aload #7
/*     */     //   572: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   575: ldc 'z_pos_doma'
/*     */     //   577: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   580: invokespecial <init> : (DDD)V
/*     */     //   583: astore #47
/*     */     //   585: aload_0
/*     */     //   586: ldc net/minecraft/world/entity/Entity
/*     */     //   588: new net/minecraft/world/phys/AABB
/*     */     //   591: dup
/*     */     //   592: aload #47
/*     */     //   594: aload #47
/*     */     //   596: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
/*     */     //   599: dload #15
/*     */     //   601: ldc2_w 2.0
/*     */     //   604: ddiv
/*     */     //   605: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
/*     */     //   608: <illegal opcode> test : ()Ljava/util/function/Predicate;
/*     */     //   613: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
/*     */     //   618: astore #48
/*     */     //   620: aload #48
/*     */     //   622: invokeinterface iterator : ()Ljava/util/Iterator;
/*     */     //   627: astore #49
/*     */     //   629: aload #49
/*     */     //   631: invokeinterface hasNext : ()Z
/*     */     //   636: ifeq -> 1163
/*     */     //   639: aload #49
/*     */     //   641: invokeinterface next : ()Ljava/lang/Object;
/*     */     //   646: checkcast net/minecraft/world/entity/Entity
/*     */     //   649: astore #50
/*     */     //   651: aload #7
/*     */     //   653: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   656: ldc 'x_pos_doma'
/*     */     //   658: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   661: aload #50
/*     */     //   663: invokevirtual m_20185_ : ()D
/*     */     //   666: dsub
/*     */     //   667: dstore #41
/*     */     //   669: aload #7
/*     */     //   671: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   674: ldc 'y_pos_doma'
/*     */     //   676: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   679: aload #50
/*     */     //   681: invokevirtual m_20186_ : ()D
/*     */     //   684: aload #50
/*     */     //   686: invokevirtual m_20206_ : ()F
/*     */     //   689: f2d
/*     */     //   690: ldc2_w 0.5
/*     */     //   693: dmul
/*     */     //   694: dadd
/*     */     //   695: dsub
/*     */     //   696: dstore #43
/*     */     //   698: aload #7
/*     */     //   700: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   703: ldc 'z_pos_doma'
/*     */     //   705: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   708: aload #50
/*     */     //   710: invokevirtual m_20189_ : ()D
/*     */     //   713: dsub
/*     */     //   714: dstore #45
/*     */     //   716: dload #41
/*     */     //   718: dload #41
/*     */     //   720: dmul
/*     */     //   721: dload #43
/*     */     //   723: dload #43
/*     */     //   725: dmul
/*     */     //   726: dadd
/*     */     //   727: dload #45
/*     */     //   729: dload #45
/*     */     //   731: dmul
/*     */     //   732: dadd
/*     */     //   733: dstore #31
/*     */     //   735: dload #31
/*     */     //   737: dload #15
/*     */     //   739: ldc2_w 0.5
/*     */     //   742: dmul
/*     */     //   743: dload #15
/*     */     //   745: dmul
/*     */     //   746: ldc2_w 0.5
/*     */     //   749: dmul
/*     */     //   750: dcmpg
/*     */     //   751: ifge -> 1160
/*     */     //   754: aload #7
/*     */     //   756: aload #50
/*     */     //   758: if_acmpne -> 767
/*     */     //   761: iconst_1
/*     */     //   762: istore #9
/*     */     //   764: goto -> 1160
/*     */     //   767: aload #50
/*     */     //   769: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   772: ifeq -> 1027
/*     */     //   775: aload #50
/*     */     //   777: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   780: astore #51
/*     */     //   782: aload #51
/*     */     //   784: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   787: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   790: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   793: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   796: ifeq -> 1027
/*     */     //   799: aload #50
/*     */     //   801: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   804: ifeq -> 852
/*     */     //   807: aload #50
/*     */     //   809: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   812: astore #52
/*     */     //   814: aload #52
/*     */     //   816: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   819: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   822: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   825: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   828: ifeq -> 852
/*     */     //   831: aload #52
/*     */     //   833: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   836: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   839: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   842: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*     */     //   845: invokevirtual m_19564_ : ()I
/*     */     //   848: i2d
/*     */     //   849: goto -> 853
/*     */     //   852: dconst_0
/*     */     //   853: dstore #17
/*     */     //   855: aload #50
/*     */     //   857: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   860: ifeq -> 908
/*     */     //   863: aload #50
/*     */     //   865: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   868: astore #52
/*     */     //   870: aload #52
/*     */     //   872: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   875: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   878: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   881: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   884: ifeq -> 908
/*     */     //   887: aload #52
/*     */     //   889: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   892: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   895: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   898: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*     */     //   901: invokevirtual m_19557_ : ()I
/*     */     //   904: i2d
/*     */     //   905: goto -> 909
/*     */     //   908: dconst_0
/*     */     //   909: dstore #19
/*     */     //   911: dload #19
/*     */     //   913: dload #39
/*     */     //   915: dconst_1
/*     */     //   916: dadd
/*     */     //   917: invokestatic sqrt : (D)D
/*     */     //   920: ldc2_w 10.0
/*     */     //   923: dmul
/*     */     //   924: invokestatic round : (D)J
/*     */     //   927: l2d
/*     */     //   928: dsub
/*     */     //   929: dstore #19
/*     */     //   931: aload #50
/*     */     //   933: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   936: ifeq -> 961
/*     */     //   939: aload #50
/*     */     //   941: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   944: astore #52
/*     */     //   946: aload #52
/*     */     //   948: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   951: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   954: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   957: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   960: pop
/*     */     //   961: dload #17
/*     */     //   963: dconst_0
/*     */     //   964: dcmpl
/*     */     //   965: iflt -> 1046
/*     */     //   968: aload #50
/*     */     //   970: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   973: ifeq -> 1024
/*     */     //   976: aload #50
/*     */     //   978: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   981: astore #52
/*     */     //   983: aload #52
/*     */     //   985: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   988: invokevirtual m_5776_ : ()Z
/*     */     //   991: ifne -> 1024
/*     */     //   994: aload #52
/*     */     //   996: new net/minecraft/world/effect/MobEffectInstance
/*     */     //   999: dup
/*     */     //   1000: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIMPLE_DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1003: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1006: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   1009: dload #19
/*     */     //   1011: d2i
/*     */     //   1012: dload #17
/*     */     //   1014: d2i
/*     */     //   1015: iconst_1
/*     */     //   1016: iconst_1
/*     */     //   1017: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*     */     //   1020: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*     */     //   1023: pop
/*     */     //   1024: goto -> 1046
/*     */     //   1027: dload #27
/*     */     //   1029: ldc2_w 20.0
/*     */     //   1032: drem
/*     */     //   1033: dconst_0
/*     */     //   1034: dcmpl
/*     */     //   1035: ifne -> 1046
/*     */     //   1038: aload_0
/*     */     //   1039: aload #7
/*     */     //   1041: aload #50
/*     */     //   1043: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   1046: aload #50
/*     */     //   1048: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1051: ifeq -> 1078
/*     */     //   1054: aload #50
/*     */     //   1056: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1059: astore #51
/*     */     //   1061: aload #51
/*     */     //   1063: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1066: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1069: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   1072: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   1075: ifne -> 1160
/*     */     //   1078: aload #50
/*     */     //   1080: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1083: ldc 'select'
/*     */     //   1085: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1088: dconst_0
/*     */     //   1089: dcmpl
/*     */     //   1090: ifne -> 1160
/*     */     //   1093: aload #50
/*     */     //   1095: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1098: ifeq -> 1160
/*     */     //   1101: aload #50
/*     */     //   1103: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1106: astore #52
/*     */     //   1108: aload #52
/*     */     //   1110: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   1113: invokevirtual m_5776_ : ()Z
/*     */     //   1116: ifne -> 1160
/*     */     //   1119: aload #52
/*     */     //   1121: new net/minecraft/world/effect/MobEffectInstance
/*     */     //   1124: dup
/*     */     //   1125: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1128: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1131: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   1134: bipush #20
/*     */     //   1136: aload #7
/*     */     //   1138: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1141: ldc 'skill_domain'
/*     */     //   1143: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1146: ldc2_w 10.0
/*     */     //   1149: dadd
/*     */     //   1150: d2i
/*     */     //   1151: iconst_0
/*     */     //   1152: iconst_0
/*     */     //   1153: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*     */     //   1156: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*     */     //   1159: pop
/*     */     //   1160: goto -> 629
/*     */     //   1163: iload #9
/*     */     //   1165: ifne -> 1269
/*     */     //   1168: aload #7
/*     */     //   1170: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1173: ldc 'skill_domain'
/*     */     //   1175: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1178: dconst_0
/*     */     //   1179: dcmpl
/*     */     //   1180: ifle -> 1269
/*     */     //   1183: aload #7
/*     */     //   1185: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1188: ifeq -> 1235
/*     */     //   1191: aload #7
/*     */     //   1193: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1196: astore #47
/*     */     //   1198: aload #47
/*     */     //   1200: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1203: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1206: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   1209: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   1212: ifeq -> 1235
/*     */     //   1215: aload #47
/*     */     //   1217: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1220: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1223: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   1226: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*     */     //   1229: invokevirtual m_19564_ : ()I
/*     */     //   1232: goto -> 1236
/*     */     //   1235: iconst_0
/*     */     //   1236: ifne -> 1269
/*     */     //   1239: aload #7
/*     */     //   1241: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1244: ifeq -> 1269
/*     */     //   1247: aload #7
/*     */     //   1249: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1252: astore #48
/*     */     //   1254: aload #48
/*     */     //   1256: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1259: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1262: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   1265: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   1268: pop
/*     */     //   1269: aload #7
/*     */     //   1271: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1274: ldc 'oldHealth'
/*     */     //   1276: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1279: aload #7
/*     */     //   1281: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1284: ifeq -> 1302
/*     */     //   1287: aload #7
/*     */     //   1289: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1292: astore #47
/*     */     //   1294: aload #47
/*     */     //   1296: invokevirtual m_21223_ : ()F
/*     */     //   1299: goto -> 1304
/*     */     //   1302: ldc -1.0
/*     */     //   1304: f2d
/*     */     //   1305: dcmpl
/*     */     //   1306: ifeq -> 1472
/*     */     //   1309: aload #7
/*     */     //   1311: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1314: ldc 'oldHealth'
/*     */     //   1316: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1319: aload #7
/*     */     //   1321: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1324: ifeq -> 1342
/*     */     //   1327: aload #7
/*     */     //   1329: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1332: astore #48
/*     */     //   1334: aload #48
/*     */     //   1336: invokevirtual m_21223_ : ()F
/*     */     //   1339: goto -> 1344
/*     */     //   1342: ldc -1.0
/*     */     //   1344: f2d
/*     */     //   1345: dcmpl
/*     */     //   1346: ifle -> 1410
/*     */     //   1349: aload #7
/*     */     //   1351: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1354: ldc 'totalDamage'
/*     */     //   1356: aload #7
/*     */     //   1358: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1361: ldc 'totalDamage'
/*     */     //   1363: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1366: aload #7
/*     */     //   1368: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1371: ldc 'oldHealth'
/*     */     //   1373: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1376: dadd
/*     */     //   1377: aload #7
/*     */     //   1379: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1382: ifeq -> 1400
/*     */     //   1385: aload #7
/*     */     //   1387: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1390: astore #49
/*     */     //   1392: aload #49
/*     */     //   1394: invokevirtual m_21223_ : ()F
/*     */     //   1397: goto -> 1402
/*     */     //   1400: ldc -1.0
/*     */     //   1402: f2d
/*     */     //   1403: dsub
/*     */     //   1404: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1407: goto -> 1472
/*     */     //   1410: aload #7
/*     */     //   1412: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1415: ldc 'totalDamage'
/*     */     //   1417: aload #7
/*     */     //   1419: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1422: ldc 'totalDamage'
/*     */     //   1424: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1427: aload #7
/*     */     //   1429: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1432: ldc 'oldHealth'
/*     */     //   1434: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1437: aload #7
/*     */     //   1439: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1442: ifeq -> 1460
/*     */     //   1445: aload #7
/*     */     //   1447: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1450: astore #49
/*     */     //   1452: aload #49
/*     */     //   1454: invokevirtual m_21223_ : ()F
/*     */     //   1457: goto -> 1462
/*     */     //   1460: ldc -1.0
/*     */     //   1462: f2d
/*     */     //   1463: dsub
/*     */     //   1464: ldc2_w 0.5
/*     */     //   1467: dmul
/*     */     //   1468: dadd
/*     */     //   1469: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1472: aload #7
/*     */     //   1474: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1477: ldc 'oldHealth'
/*     */     //   1479: aload #7
/*     */     //   1481: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1484: ifeq -> 1503
/*     */     //   1487: aload #7
/*     */     //   1489: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1492: astore #47
/*     */     //   1494: aload #47
/*     */     //   1496: invokevirtual m_21223_ : ()F
/*     */     //   1499: f2d
/*     */     //   1500: goto -> 1506
/*     */     //   1503: ldc2_w -1.0
/*     */     //   1506: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1509: dload #27
/*     */     //   1511: ldc2_w 20.0
/*     */     //   1514: drem
/*     */     //   1515: dconst_0
/*     */     //   1516: dcmpl
/*     */     //   1517: ifeq -> 1525
/*     */     //   1520: iload #12
/*     */     //   1522: ifeq -> 3155
/*     */     //   1525: aload #7
/*     */     //   1527: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1530: ldc 'select'
/*     */     //   1532: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1535: dconst_0
/*     */     //   1536: dcmpl
/*     */     //   1537: ifne -> 3155
/*     */     //   1540: dload #39
/*     */     //   1542: aload #7
/*     */     //   1544: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1547: ifeq -> 1565
/*     */     //   1550: aload #7
/*     */     //   1552: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1555: astore #48
/*     */     //   1557: aload #48
/*     */     //   1559: invokevirtual m_21233_ : ()F
/*     */     //   1562: goto -> 1567
/*     */     //   1565: ldc -1.0
/*     */     //   1567: fconst_1
/*     */     //   1568: invokestatic max : (FF)F
/*     */     //   1571: f2d
/*     */     //   1572: aload #7
/*     */     //   1574: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1577: ldc 'totalDamage'
/*     */     //   1579: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1582: dconst_0
/*     */     //   1583: invokestatic max : (DD)D
/*     */     //   1586: ldc2_w 2.0
/*     */     //   1589: dmul
/*     */     //   1590: dsub
/*     */     //   1591: dconst_0
/*     */     //   1592: invokestatic max : (DD)D
/*     */     //   1595: aload #7
/*     */     //   1597: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1600: ifeq -> 1618
/*     */     //   1603: aload #7
/*     */     //   1605: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1608: astore #47
/*     */     //   1610: aload #47
/*     */     //   1612: invokevirtual m_21233_ : ()F
/*     */     //   1615: goto -> 1620
/*     */     //   1618: ldc -1.0
/*     */     //   1620: fconst_1
/*     */     //   1621: invokestatic max : (FF)F
/*     */     //   1624: f2d
/*     */     //   1625: ddiv
/*     */     //   1626: dmul
/*     */     //   1627: dload #27
/*     */     //   1629: ldc2_w 1200.0
/*     */     //   1632: invokestatic min : (DD)D
/*     */     //   1635: ldc2_w 2400.0
/*     */     //   1638: ddiv
/*     */     //   1639: ldc2_w 0.5
/*     */     //   1642: dadd
/*     */     //   1643: dconst_1
/*     */     //   1644: invokestatic min : (DD)D
/*     */     //   1647: dmul
/*     */     //   1648: dstore #35
/*     */     //   1650: iconst_0
/*     */     //   1651: istore #8
/*     */     //   1653: iconst_0
/*     */     //   1654: istore #9
/*     */     //   1656: iconst_0
/*     */     //   1657: istore #10
/*     */     //   1659: iconst_0
/*     */     //   1660: istore #47
/*     */     //   1662: iload #47
/*     */     //   1664: iconst_2
/*     */     //   1665: if_icmpge -> 3152
/*     */     //   1668: new net/minecraft/world/phys/Vec3
/*     */     //   1671: dup
/*     */     //   1672: aload #7
/*     */     //   1674: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1677: ldc 'x_pos_doma'
/*     */     //   1679: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1682: aload #7
/*     */     //   1684: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1687: ldc 'y_pos_doma'
/*     */     //   1689: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1692: aload #7
/*     */     //   1694: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1697: ldc 'z_pos_doma'
/*     */     //   1699: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1702: invokespecial <init> : (DDD)V
/*     */     //   1705: astore #48
/*     */     //   1707: aload_0
/*     */     //   1708: ldc net/minecraft/world/entity/Entity
/*     */     //   1710: new net/minecraft/world/phys/AABB
/*     */     //   1713: dup
/*     */     //   1714: aload #48
/*     */     //   1716: aload #48
/*     */     //   1718: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
/*     */     //   1721: dload #15
/*     */     //   1723: ldc2_w 2.0
/*     */     //   1726: ddiv
/*     */     //   1727: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
/*     */     //   1730: <illegal opcode> test : ()Ljava/util/function/Predicate;
/*     */     //   1735: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
/*     */     //   1740: astore #49
/*     */     //   1742: aload #49
/*     */     //   1744: invokeinterface iterator : ()Ljava/util/Iterator;
/*     */     //   1749: astore #50
/*     */     //   1751: aload #50
/*     */     //   1753: invokeinterface hasNext : ()Z
/*     */     //   1758: ifeq -> 3138
/*     */     //   1761: aload #50
/*     */     //   1763: invokeinterface next : ()Ljava/lang/Object;
/*     */     //   1768: checkcast net/minecraft/world/entity/Entity
/*     */     //   1771: astore #51
/*     */     //   1773: aload #7
/*     */     //   1775: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1778: ifeq -> 1825
/*     */     //   1781: aload #7
/*     */     //   1783: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1786: astore #53
/*     */     //   1788: aload #53
/*     */     //   1790: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1793: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1796: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   1799: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   1802: ifeq -> 1825
/*     */     //   1805: aload #53
/*     */     //   1807: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1810: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1813: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   1816: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*     */     //   1819: invokevirtual m_19564_ : ()I
/*     */     //   1822: goto -> 1826
/*     */     //   1825: iconst_0
/*     */     //   1826: ifle -> 1889
/*     */     //   1829: aload #51
/*     */     //   1831: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1834: ifeq -> 1881
/*     */     //   1837: aload #51
/*     */     //   1839: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1842: astore #52
/*     */     //   1844: aload #52
/*     */     //   1846: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1849: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1852: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   1855: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   1858: ifeq -> 1881
/*     */     //   1861: aload #52
/*     */     //   1863: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1866: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1869: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   1872: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*     */     //   1875: invokevirtual m_19564_ : ()I
/*     */     //   1878: goto -> 1882
/*     */     //   1881: iconst_0
/*     */     //   1882: ifne -> 1889
/*     */     //   1885: iconst_1
/*     */     //   1886: goto -> 1890
/*     */     //   1889: iconst_0
/*     */     //   1890: istore #11
/*     */     //   1892: aload #7
/*     */     //   1894: aload #51
/*     */     //   1896: if_acmpeq -> 3135
/*     */     //   1899: aload #51
/*     */     //   1901: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1904: ifeq -> 1931
/*     */     //   1907: aload #51
/*     */     //   1909: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1912: astore #52
/*     */     //   1914: aload #52
/*     */     //   1916: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1919: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1922: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   1925: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   1928: ifne -> 1946
/*     */     //   1931: aload #51
/*     */     //   1933: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1936: ldc 'select'
/*     */     //   1938: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1941: dconst_0
/*     */     //   1942: dcmpl
/*     */     //   1943: ifeq -> 3135
/*     */     //   1946: aload #7
/*     */     //   1948: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1951: ldc 'x_pos_doma'
/*     */     //   1953: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1956: aload #51
/*     */     //   1958: invokevirtual m_20185_ : ()D
/*     */     //   1961: dsub
/*     */     //   1962: dstore #41
/*     */     //   1964: aload #7
/*     */     //   1966: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1969: ldc 'y_pos_doma'
/*     */     //   1971: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1974: aload #51
/*     */     //   1976: invokevirtual m_20186_ : ()D
/*     */     //   1979: aload #51
/*     */     //   1981: invokevirtual m_20206_ : ()F
/*     */     //   1984: f2d
/*     */     //   1985: ldc2_w 0.5
/*     */     //   1988: dmul
/*     */     //   1989: dadd
/*     */     //   1990: dsub
/*     */     //   1991: dstore #43
/*     */     //   1993: aload #7
/*     */     //   1995: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1998: ldc 'z_pos_doma'
/*     */     //   2000: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2003: aload #51
/*     */     //   2005: invokevirtual m_20189_ : ()D
/*     */     //   2008: dsub
/*     */     //   2009: dstore #45
/*     */     //   2011: dload #41
/*     */     //   2013: dload #41
/*     */     //   2015: dmul
/*     */     //   2016: dload #43
/*     */     //   2018: dload #43
/*     */     //   2020: dmul
/*     */     //   2021: dadd
/*     */     //   2022: dload #45
/*     */     //   2024: dload #45
/*     */     //   2026: dmul
/*     */     //   2027: dadd
/*     */     //   2028: dstore #31
/*     */     //   2030: dload #31
/*     */     //   2032: dload #15
/*     */     //   2034: ldc2_w 0.5
/*     */     //   2037: dmul
/*     */     //   2038: dload #15
/*     */     //   2040: dmul
/*     */     //   2041: ldc2_w 0.5
/*     */     //   2044: dmul
/*     */     //   2045: dcmpg
/*     */     //   2046: ifge -> 3135
/*     */     //   2049: aload #51
/*     */     //   2051: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2054: ifeq -> 2089
/*     */     //   2057: aload #51
/*     */     //   2059: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2062: astore #53
/*     */     //   2064: aload #53
/*     */     //   2066: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   2069: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   2072: ifeq -> 2089
/*     */     //   2075: aload #53
/*     */     //   2077: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   2080: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*     */     //   2083: invokevirtual m_19564_ : ()I
/*     */     //   2086: goto -> 2090
/*     */     //   2089: iconst_0
/*     */     //   2090: bipush #10
/*     */     //   2092: iadd
/*     */     //   2093: i2d
/*     */     //   2094: dstore #37
/*     */     //   2096: aload #51
/*     */     //   2098: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2101: ifeq -> 2148
/*     */     //   2104: aload #51
/*     */     //   2106: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2109: astore #53
/*     */     //   2111: aload #53
/*     */     //   2113: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   2116: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   2119: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   2122: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   2125: ifeq -> 2148
/*     */     //   2128: aload #53
/*     */     //   2130: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   2133: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   2136: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   2139: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*     */     //   2142: invokevirtual m_19564_ : ()I
/*     */     //   2145: goto -> 2149
/*     */     //   2148: iconst_0
/*     */     //   2149: ifle -> 2160
/*     */     //   2152: dload #37
/*     */     //   2154: ldc2_w 1.15
/*     */     //   2157: dmul
/*     */     //   2158: dstore #37
/*     */     //   2160: aload #51
/*     */     //   2162: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2165: ldc 'select'
/*     */     //   2167: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2170: ldc2_w 27.0
/*     */     //   2173: dcmpl
/*     */     //   2174: ifeq -> 2194
/*     */     //   2177: aload #51
/*     */     //   2179: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2182: ldc 'skill_domain'
/*     */     //   2184: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2187: ldc2_w 27.0
/*     */     //   2190: dcmpl
/*     */     //   2191: ifne -> 2205
/*     */     //   2194: dload #37
/*     */     //   2196: ldc2_w 1.5
/*     */     //   2199: dmul
/*     */     //   2200: dstore #37
/*     */     //   2202: goto -> 2247
/*     */     //   2205: aload #51
/*     */     //   2207: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2210: ldc 'select'
/*     */     //   2212: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2215: ldc2_w 29.0
/*     */     //   2218: dcmpl
/*     */     //   2219: ifeq -> 2239
/*     */     //   2222: aload #51
/*     */     //   2224: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2227: ldc 'skill_domain'
/*     */     //   2229: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2232: ldc2_w 29.0
/*     */     //   2235: dcmpl
/*     */     //   2236: ifne -> 2247
/*     */     //   2239: dload #37
/*     */     //   2241: ldc2_w 2.0
/*     */     //   2244: dmul
/*     */     //   2245: dstore #37
/*     */     //   2247: aload #51
/*     */     //   2249: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2252: ldc 'select'
/*     */     //   2254: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2257: dconst_0
/*     */     //   2258: dcmpl
/*     */     //   2259: ifne -> 2431
/*     */     //   2262: aload #51
/*     */     //   2264: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2267: ifeq -> 2315
/*     */     //   2270: aload #51
/*     */     //   2272: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2275: astore #53
/*     */     //   2277: aload #53
/*     */     //   2279: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   2282: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   2285: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   2288: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   2291: ifeq -> 2315
/*     */     //   2294: aload #53
/*     */     //   2296: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   2299: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   2302: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   2305: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*     */     //   2308: invokevirtual m_19557_ : ()I
/*     */     //   2311: i2d
/*     */     //   2312: goto -> 2316
/*     */     //   2315: dconst_0
/*     */     //   2316: dstore #29
/*     */     //   2318: dload #37
/*     */     //   2320: aload #51
/*     */     //   2322: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2325: ifeq -> 2343
/*     */     //   2328: aload #51
/*     */     //   2330: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2333: astore #54
/*     */     //   2335: aload #54
/*     */     //   2337: invokevirtual m_21233_ : ()F
/*     */     //   2340: goto -> 2345
/*     */     //   2343: ldc -1.0
/*     */     //   2345: fconst_1
/*     */     //   2346: invokestatic max : (FF)F
/*     */     //   2349: f2d
/*     */     //   2350: aload #51
/*     */     //   2352: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2355: ldc 'totalDamage'
/*     */     //   2357: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2360: dconst_0
/*     */     //   2361: invokestatic max : (DD)D
/*     */     //   2364: ldc2_w 2.0
/*     */     //   2367: dmul
/*     */     //   2368: dsub
/*     */     //   2369: dconst_0
/*     */     //   2370: invokestatic max : (DD)D
/*     */     //   2373: aload #51
/*     */     //   2375: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2378: ifeq -> 2396
/*     */     //   2381: aload #51
/*     */     //   2383: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2386: astore #53
/*     */     //   2388: aload #53
/*     */     //   2390: invokevirtual m_21233_ : ()F
/*     */     //   2393: goto -> 2398
/*     */     //   2396: ldc -1.0
/*     */     //   2398: fconst_1
/*     */     //   2399: invokestatic max : (FF)F
/*     */     //   2402: f2d
/*     */     //   2403: ddiv
/*     */     //   2404: dmul
/*     */     //   2405: dload #29
/*     */     //   2407: ldc2_w 1200.0
/*     */     //   2410: invokestatic min : (DD)D
/*     */     //   2413: ldc2_w 2400.0
/*     */     //   2416: ddiv
/*     */     //   2417: ldc2_w 0.5
/*     */     //   2420: dadd
/*     */     //   2421: dconst_1
/*     */     //   2422: invokestatic min : (DD)D
/*     */     //   2425: dmul
/*     */     //   2426: dstore #37
/*     */     //   2428: goto -> 2436
/*     */     //   2431: ldc2_w 1200.0
/*     */     //   2434: dstore #29
/*     */     //   2436: dload #35
/*     */     //   2438: dload #37
/*     */     //   2440: dsub
/*     */     //   2441: ldc2_w 10.0
/*     */     //   2444: dcmpl
/*     */     //   2445: ifge -> 2509
/*     */     //   2448: iload #9
/*     */     //   2450: ifeq -> 2697
/*     */     //   2453: aload #51
/*     */     //   2455: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2458: ifeq -> 2505
/*     */     //   2461: aload #51
/*     */     //   2463: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2466: astore #53
/*     */     //   2468: aload #53
/*     */     //   2470: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   2473: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   2476: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   2479: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   2482: ifeq -> 2505
/*     */     //   2485: aload #53
/*     */     //   2487: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   2490: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   2493: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   2496: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*     */     //   2499: invokevirtual m_19564_ : ()I
/*     */     //   2502: goto -> 2506
/*     */     //   2505: iconst_0
/*     */     //   2506: ifgt -> 2697
/*     */     //   2509: aload #51
/*     */     //   2511: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2514: ifeq -> 2697
/*     */     //   2517: aload #51
/*     */     //   2519: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2522: astore #54
/*     */     //   2524: aload #54
/*     */     //   2526: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   2529: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   2532: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   2535: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   2538: ifeq -> 2697
/*     */     //   2541: iconst_0
/*     */     //   2542: istore #8
/*     */     //   2544: iconst_1
/*     */     //   2545: istore #10
/*     */     //   2547: aload #51
/*     */     //   2549: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2552: ldc_w 'Failed'
/*     */     //   2555: iconst_0
/*     */     //   2556: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   2559: aload #51
/*     */     //   2561: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2564: ldc_w 'DomainDefeated'
/*     */     //   2567: iload #11
/*     */     //   2569: ifne -> 2576
/*     */     //   2572: iconst_1
/*     */     //   2573: goto -> 2577
/*     */     //   2576: iconst_0
/*     */     //   2577: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   2580: aload #51
/*     */     //   2582: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2585: ifeq -> 2612
/*     */     //   2588: aload #51
/*     */     //   2590: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2593: astore #55
/*     */     //   2595: aload #55
/*     */     //   2597: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   2600: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   2603: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   2606: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   2609: ifne -> 2664
/*     */     //   2612: aload #51
/*     */     //   2614: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2617: ifeq -> 2664
/*     */     //   2620: aload #51
/*     */     //   2622: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2625: astore #56
/*     */     //   2627: aload #56
/*     */     //   2629: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   2632: invokevirtual m_5776_ : ()Z
/*     */     //   2635: ifne -> 2664
/*     */     //   2638: aload #56
/*     */     //   2640: new net/minecraft/world/effect/MobEffectInstance
/*     */     //   2643: dup
/*     */     //   2644: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   2647: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   2650: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   2653: iconst_5
/*     */     //   2654: iconst_0
/*     */     //   2655: iconst_0
/*     */     //   2656: iconst_0
/*     */     //   2657: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*     */     //   2660: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*     */     //   2663: pop
/*     */     //   2664: aload #51
/*     */     //   2666: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2669: ifeq -> 2694
/*     */     //   2672: aload #51
/*     */     //   2674: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2677: astore #55
/*     */     //   2679: aload #55
/*     */     //   2681: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   2684: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   2687: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   2690: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   2693: pop
/*     */     //   2694: goto -> 3135
/*     */     //   2697: iload #11
/*     */     //   2699: ifeq -> 3071
/*     */     //   2702: dload #27
/*     */     //   2704: dload #29
/*     */     //   2706: dcmpg
/*     */     //   2707: ifgt -> 2722
/*     */     //   2710: dload #29
/*     */     //   2712: ldc2_w 1000.0
/*     */     //   2715: dcmpg
/*     */     //   2716: ifge -> 3071
/*     */     //   2719: goto -> 2731
/*     */     //   2722: dload #27
/*     */     //   2724: ldc2_w 1000.0
/*     */     //   2727: dcmpg
/*     */     //   2728: ifge -> 3071
/*     */     //   2731: aload #51
/*     */     //   2733: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2736: ifeq -> 3071
/*     */     //   2739: aload #51
/*     */     //   2741: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2744: astore #55
/*     */     //   2746: aload #55
/*     */     //   2748: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   2751: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   2754: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   2757: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   2760: ifeq -> 3071
/*     */     //   2763: iconst_1
/*     */     //   2764: istore #9
/*     */     //   2766: aload #51
/*     */     //   2768: instanceof net/minecraft/world/entity/player/Player
/*     */     //   2771: ifeq -> 2838
/*     */     //   2774: aload #51
/*     */     //   2776: instanceof net/minecraft/server/level/ServerPlayer
/*     */     //   2779: ifeq -> 2854
/*     */     //   2782: aload #51
/*     */     //   2784: checkcast net/minecraft/server/level/ServerPlayer
/*     */     //   2787: astore #56
/*     */     //   2789: aload #56
/*     */     //   2791: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   2794: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   2797: ifeq -> 2854
/*     */     //   2800: aload #56
/*     */     //   2802: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
/*     */     //   2805: aload #56
/*     */     //   2807: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
/*     */     //   2810: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
/*     */     //   2813: new net/minecraft/resources/ResourceLocation
/*     */     //   2816: dup
/*     */     //   2817: ldc_w 'jujutsucraft:anti_open_barrier_type_domain'
/*     */     //   2820: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   2823: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
/*     */     //   2826: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
/*     */     //   2829: invokevirtual m_8193_ : ()Z
/*     */     //   2832: ifeq -> 2854
/*     */     //   2835: goto -> 2886
/*     */     //   2838: aload #51
/*     */     //   2840: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2843: ldc_w 'cnt_learn_domain'
/*     */     //   2846: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2849: dconst_0
/*     */     //   2850: dcmpl
/*     */     //   2851: ifgt -> 2886
/*     */     //   2854: aload #51
/*     */     //   2856: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2859: ifeq -> 2892
/*     */     //   2862: aload #51
/*     */     //   2864: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2867: astore #57
/*     */     //   2869: aload #57
/*     */     //   2871: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   2874: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   2877: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   2880: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   2883: ifeq -> 2892
/*     */     //   2886: iconst_0
/*     */     //   2887: istore #9
/*     */     //   2889: goto -> 3063
/*     */     //   2892: aload #51
/*     */     //   2894: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruEntity
/*     */     //   2897: ifne -> 2932
/*     */     //   2900: aload #51
/*     */     //   2902: instanceof net/mcreator/jujutsucraft/entity/HigurumaHiromiEntity
/*     */     //   2905: ifne -> 2932
/*     */     //   2908: aload #51
/*     */     //   2910: instanceof net/mcreator/jujutsucraft/entity/OkkotsuYutaEntity
/*     */     //   2913: ifne -> 2932
/*     */     //   2916: aload #51
/*     */     //   2918: instanceof net/mcreator/jujutsucraft/entity/OkkotsuYutaCullingGameEntity
/*     */     //   2921: ifne -> 2932
/*     */     //   2924: aload #51
/*     */     //   2926: instanceof net/mcreator/jujutsucraft/entity/KenjakuEntity
/*     */     //   2929: ifeq -> 2947
/*     */     //   2932: aload #51
/*     */     //   2934: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2937: ldc_w 'cnt_learn_domain'
/*     */     //   2940: dconst_1
/*     */     //   2941: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   2944: goto -> 3063
/*     */     //   2947: aload #51
/*     */     //   2949: instanceof net/minecraft/world/entity/player/Player
/*     */     //   2952: ifeq -> 3063
/*     */     //   2955: aload #51
/*     */     //   2957: instanceof net/minecraft/server/level/ServerPlayer
/*     */     //   2960: ifeq -> 3063
/*     */     //   2963: aload #51
/*     */     //   2965: checkcast net/minecraft/server/level/ServerPlayer
/*     */     //   2968: astore #58
/*     */     //   2970: aload #58
/*     */     //   2972: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
/*     */     //   2975: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
/*     */     //   2978: new net/minecraft/resources/ResourceLocation
/*     */     //   2981: dup
/*     */     //   2982: ldc_w 'jujutsucraft:anti_open_barrier_type_domain'
/*     */     //   2985: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   2988: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
/*     */     //   2991: astore #59
/*     */     //   2993: aload #58
/*     */     //   2995: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
/*     */     //   2998: aload #59
/*     */     //   3000: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
/*     */     //   3003: astore #60
/*     */     //   3005: aload #60
/*     */     //   3007: invokevirtual m_8193_ : ()Z
/*     */     //   3010: ifne -> 3063
/*     */     //   3013: aload #60
/*     */     //   3015: invokevirtual m_8219_ : ()Ljava/lang/Iterable;
/*     */     //   3018: invokeinterface iterator : ()Ljava/util/Iterator;
/*     */     //   3023: astore #61
/*     */     //   3025: aload #61
/*     */     //   3027: invokeinterface hasNext : ()Z
/*     */     //   3032: ifeq -> 3063
/*     */     //   3035: aload #61
/*     */     //   3037: invokeinterface next : ()Ljava/lang/Object;
/*     */     //   3042: checkcast java/lang/String
/*     */     //   3045: astore #62
/*     */     //   3047: aload #58
/*     */     //   3049: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
/*     */     //   3052: aload #59
/*     */     //   3054: aload #62
/*     */     //   3056: invokevirtual m_135988_ : (Lnet/minecraft/advancements/Advancement;Ljava/lang/String;)Z
/*     */     //   3059: pop
/*     */     //   3060: goto -> 3025
/*     */     //   3063: iload #9
/*     */     //   3065: ifeq -> 3071
/*     */     //   3068: goto -> 3138
/*     */     //   3071: iload #10
/*     */     //   3073: ifne -> 3135
/*     */     //   3076: dload #31
/*     */     //   3078: aload_0
/*     */     //   3079: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
/*     */     //   3082: getfield DomainExpansionRadius : D
/*     */     //   3085: dcmpg
/*     */     //   3086: ifge -> 3104
/*     */     //   3089: aload #7
/*     */     //   3091: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3094: ldc_w 'Failed'
/*     */     //   3097: iconst_1
/*     */     //   3098: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   3101: goto -> 3132
/*     */     //   3104: iconst_1
/*     */     //   3105: istore #14
/*     */     //   3107: aload #7
/*     */     //   3109: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3112: ldc_w 'Failed'
/*     */     //   3115: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   3118: istore #13
/*     */     //   3120: aload #7
/*     */     //   3122: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3125: ldc_w 'Failed'
/*     */     //   3128: iconst_1
/*     */     //   3129: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   3132: iconst_1
/*     */     //   3133: istore #8
/*     */     //   3135: goto -> 1751
/*     */     //   3138: iload #9
/*     */     //   3140: ifne -> 3146
/*     */     //   3143: goto -> 3152
/*     */     //   3146: iinc #47, 1
/*     */     //   3149: goto -> 1662
/*     */     //   3152: goto -> 3158
/*     */     //   3155: iconst_1
/*     */     //   3156: istore #8
/*     */     //   3158: aload #7
/*     */     //   3160: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3163: ldc 'skill'
/*     */     //   3165: dload #33
/*     */     //   3167: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   3170: aload #7
/*     */     //   3172: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3175: ldc_w 'Failed'
/*     */     //   3178: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   3181: ifne -> 3198
/*     */     //   3184: aload #7
/*     */     //   3186: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3189: ldc_w 'Cover'
/*     */     //   3192: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   3195: ifeq -> 3843
/*     */     //   3198: iload #8
/*     */     //   3200: ifne -> 3620
/*     */     //   3203: aload #7
/*     */     //   3205: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3208: ldc_w 'Cover'
/*     */     //   3211: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   3214: ifne -> 3620
/*     */     //   3217: aload #7
/*     */     //   3219: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3222: ldc 'x_pos_doma'
/*     */     //   3224: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   3227: aload #7
/*     */     //   3229: invokevirtual m_20185_ : ()D
/*     */     //   3232: dsub
/*     */     //   3233: dstore #41
/*     */     //   3235: aload #7
/*     */     //   3237: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3240: ldc 'y_pos_doma'
/*     */     //   3242: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   3245: aload #7
/*     */     //   3247: invokevirtual m_20186_ : ()D
/*     */     //   3250: aload #7
/*     */     //   3252: invokevirtual m_20206_ : ()F
/*     */     //   3255: f2d
/*     */     //   3256: ldc2_w 0.5
/*     */     //   3259: dmul
/*     */     //   3260: dadd
/*     */     //   3261: dsub
/*     */     //   3262: dstore #43
/*     */     //   3264: aload #7
/*     */     //   3266: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3269: ldc 'z_pos_doma'
/*     */     //   3271: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   3274: aload #7
/*     */     //   3276: invokevirtual m_20189_ : ()D
/*     */     //   3279: dsub
/*     */     //   3280: dstore #45
/*     */     //   3282: dload #41
/*     */     //   3284: dload #41
/*     */     //   3286: dmul
/*     */     //   3287: dload #43
/*     */     //   3289: dload #43
/*     */     //   3291: dmul
/*     */     //   3292: dadd
/*     */     //   3293: dload #45
/*     */     //   3295: dload #45
/*     */     //   3297: dmul
/*     */     //   3298: dadd
/*     */     //   3299: dstore #31
/*     */     //   3301: dload #31
/*     */     //   3303: aload_0
/*     */     //   3304: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
/*     */     //   3307: getfield DomainExpansionRadius : D
/*     */     //   3310: aload_0
/*     */     //   3311: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
/*     */     //   3314: getfield DomainExpansionRadius : D
/*     */     //   3317: dmul
/*     */     //   3318: dcmpg
/*     */     //   3319: iflt -> 3378
/*     */     //   3322: aload #7
/*     */     //   3324: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   3327: ifeq -> 3374
/*     */     //   3330: aload #7
/*     */     //   3332: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   3335: astore #47
/*     */     //   3337: aload #47
/*     */     //   3339: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   3342: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   3345: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   3348: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   3351: ifeq -> 3374
/*     */     //   3354: aload #47
/*     */     //   3356: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   3359: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   3362: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   3365: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*     */     //   3368: invokevirtual m_19564_ : ()I
/*     */     //   3371: goto -> 3375
/*     */     //   3374: iconst_0
/*     */     //   3375: ifeq -> 3590
/*     */     //   3378: aload #7
/*     */     //   3380: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3383: ldc_w 'cnt_cover'
/*     */     //   3386: dconst_1
/*     */     //   3387: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   3390: iconst_0
/*     */     //   3391: istore #13
/*     */     //   3393: aload #7
/*     */     //   3395: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3398: ldc_w 'Failed'
/*     */     //   3401: iconst_0
/*     */     //   3402: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   3405: aload #7
/*     */     //   3407: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3410: ldc_w 'Cover'
/*     */     //   3413: iconst_1
/*     */     //   3414: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   3417: aload #7
/*     */     //   3419: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   3422: ifeq -> 3527
/*     */     //   3425: aload #7
/*     */     //   3427: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   3430: astore #48
/*     */     //   3432: aload #48
/*     */     //   3434: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   3437: invokevirtual m_5776_ : ()Z
/*     */     //   3440: ifne -> 3527
/*     */     //   3443: aload #48
/*     */     //   3445: new net/minecraft/world/effect/MobEffectInstance
/*     */     //   3448: dup
/*     */     //   3449: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   3452: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   3455: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   3458: dload #27
/*     */     //   3460: ldc2_w 100.0
/*     */     //   3463: dadd
/*     */     //   3464: d2i
/*     */     //   3465: aload #7
/*     */     //   3467: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   3470: ifeq -> 3517
/*     */     //   3473: aload #7
/*     */     //   3475: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   3478: astore #49
/*     */     //   3480: aload #49
/*     */     //   3482: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   3485: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   3488: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   3491: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   3494: ifeq -> 3517
/*     */     //   3497: aload #49
/*     */     //   3499: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   3502: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   3505: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   3508: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*     */     //   3511: invokevirtual m_19564_ : ()I
/*     */     //   3514: goto -> 3518
/*     */     //   3517: iconst_0
/*     */     //   3518: iconst_1
/*     */     //   3519: iconst_0
/*     */     //   3520: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*     */     //   3523: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*     */     //   3526: pop
/*     */     //   3527: aload #7
/*     */     //   3529: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3532: ldc_w 'x_pos_doma2'
/*     */     //   3535: aload #7
/*     */     //   3537: invokevirtual m_20185_ : ()D
/*     */     //   3540: invokestatic round : (D)J
/*     */     //   3543: l2d
/*     */     //   3544: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   3547: aload #7
/*     */     //   3549: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3552: ldc_w 'y_pos_doma2'
/*     */     //   3555: aload #7
/*     */     //   3557: invokevirtual m_20186_ : ()D
/*     */     //   3560: invokestatic round : (D)J
/*     */     //   3563: l2d
/*     */     //   3564: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   3567: aload #7
/*     */     //   3569: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3572: ldc_w 'z_pos_doma2'
/*     */     //   3575: aload #7
/*     */     //   3577: invokevirtual m_20189_ : ()D
/*     */     //   3580: invokestatic round : (D)J
/*     */     //   3583: l2d
/*     */     //   3584: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   3587: goto -> 3620
/*     */     //   3590: aload #7
/*     */     //   3592: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   3595: ifeq -> 3620
/*     */     //   3598: aload #7
/*     */     //   3600: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   3603: astore #48
/*     */     //   3605: aload #48
/*     */     //   3607: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   3610: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   3613: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   3616: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   3619: pop
/*     */     //   3620: aload #7
/*     */     //   3622: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3625: ldc_w 'Cover'
/*     */     //   3628: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   3631: ifeq -> 3673
/*     */     //   3634: aload #7
/*     */     //   3636: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3639: ldc 'x_pos_doma'
/*     */     //   3641: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   3644: dstore #21
/*     */     //   3646: aload #7
/*     */     //   3648: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3651: ldc 'y_pos_doma'
/*     */     //   3653: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   3656: dstore #23
/*     */     //   3658: aload #7
/*     */     //   3660: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3663: ldc 'z_pos_doma'
/*     */     //   3665: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   3668: dstore #25
/*     */     //   3670: goto -> 3694
/*     */     //   3673: aload #7
/*     */     //   3675: invokevirtual m_20185_ : ()D
/*     */     //   3678: dstore #21
/*     */     //   3680: aload #7
/*     */     //   3682: invokevirtual m_20186_ : ()D
/*     */     //   3685: dstore #23
/*     */     //   3687: aload #7
/*     */     //   3689: invokevirtual m_20189_ : ()D
/*     */     //   3692: dstore #25
/*     */     //   3694: aload #7
/*     */     //   3696: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3699: ldc_w 'cnt1'
/*     */     //   3702: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   3705: dstore #33
/*     */     //   3707: aload #7
/*     */     //   3709: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3712: ldc_w 'cnt1'
/*     */     //   3715: dconst_0
/*     */     //   3716: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   3719: aload_0
/*     */     //   3720: dload #21
/*     */     //   3722: dload #23
/*     */     //   3724: dload #25
/*     */     //   3726: aload #7
/*     */     //   3728: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
/*     */     //   3731: aload #7
/*     */     //   3733: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3736: ldc_w 'cnt1'
/*     */     //   3739: dload #33
/*     */     //   3741: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   3744: iload #14
/*     */     //   3746: ifeq -> 3762
/*     */     //   3749: aload #7
/*     */     //   3751: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3754: ldc_w 'Failed'
/*     */     //   3757: iload #13
/*     */     //   3759: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   3762: aload #7
/*     */     //   3764: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3767: ldc_w 'Cover'
/*     */     //   3770: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   3773: ifeq -> 3954
/*     */     //   3776: aload #7
/*     */     //   3778: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3781: ldc_w 'cnt_cover'
/*     */     //   3784: aload #7
/*     */     //   3786: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3789: ldc_w 'cnt_cover'
/*     */     //   3792: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   3795: dconst_1
/*     */     //   3796: dadd
/*     */     //   3797: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   3800: aload #7
/*     */     //   3802: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3805: ldc_w 'cnt_cover'
/*     */     //   3808: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   3811: aload_0
/*     */     //   3812: invokestatic get : (Lnet/minecraft/world/level/LevelAccessor;)Lnet/mcreator/jujutsucraft/network/JujutsucraftModVariables$MapVariables;
/*     */     //   3815: getfield DomainExpansionRadius : D
/*     */     //   3818: ldc2_w 2.0
/*     */     //   3821: dmul
/*     */     //   3822: dconst_1
/*     */     //   3823: dadd
/*     */     //   3824: dcmpl
/*     */     //   3825: ifle -> 3954
/*     */     //   3828: aload #7
/*     */     //   3830: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3833: ldc_w 'Cover'
/*     */     //   3836: iconst_0
/*     */     //   3837: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   3840: goto -> 3954
/*     */     //   3843: aload #7
/*     */     //   3845: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   3848: ifeq -> 3895
/*     */     //   3851: aload #7
/*     */     //   3853: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   3856: astore #47
/*     */     //   3858: aload #47
/*     */     //   3860: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ZONE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   3863: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   3866: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   3869: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   3872: ifeq -> 3895
/*     */     //   3875: aload #47
/*     */     //   3877: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ZONE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   3880: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   3883: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   3886: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*     */     //   3889: invokevirtual m_19557_ : ()I
/*     */     //   3892: goto -> 3896
/*     */     //   3895: iconst_0
/*     */     //   3896: bipush #10
/*     */     //   3898: if_icmpge -> 3954
/*     */     //   3901: aload #7
/*     */     //   3903: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   3906: ifeq -> 3954
/*     */     //   3909: aload #7
/*     */     //   3911: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   3914: astore #48
/*     */     //   3916: aload #48
/*     */     //   3918: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   3921: invokevirtual m_5776_ : ()Z
/*     */     //   3924: ifne -> 3954
/*     */     //   3927: aload #48
/*     */     //   3929: new net/minecraft/world/effect/MobEffectInstance
/*     */     //   3932: dup
/*     */     //   3933: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ZONE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   3936: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   3939: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   3942: bipush #10
/*     */     //   3944: iconst_0
/*     */     //   3945: iconst_0
/*     */     //   3946: iconst_0
/*     */     //   3947: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*     */     //   3950: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*     */     //   3953: pop
/*     */     //   3954: aload #7
/*     */     //   3956: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   3959: ldc_w 'Cover'
/*     */     //   3962: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   3965: ifne -> 4185
/*     */     //   3968: aload #7
/*     */     //   3970: instanceof net/minecraft/world/entity/player/Player
/*     */     //   3973: ifeq -> 4009
/*     */     //   3976: dload #27
/*     */     //   3978: ldc2_w 20.0
/*     */     //   3981: drem
/*     */     //   3982: dconst_0
/*     */     //   3983: dcmpl
/*     */     //   3984: ifne -> 4185
/*     */     //   3987: aload #7
/*     */     //   3989: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*     */     //   3992: aconst_null
/*     */     //   3993: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*     */     //   3996: aload #7
/*     */     //   3998: <illegal opcode> accept : (Lnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
/*     */     //   4003: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
/*     */     //   4006: goto -> 4185
/*     */     //   4009: aload #7
/*     */     //   4011: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   4014: ldc_w 'cnt_target'
/*     */     //   4017: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   4020: ldc2_w 5.0
/*     */     //   4023: dcmpl
/*     */     //   4024: ifle -> 4042
/*     */     //   4027: aload #7
/*     */     //   4029: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   4032: ldc_w 'cnt_domain_cancel'
/*     */     //   4035: dconst_0
/*     */     //   4036: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   4039: goto -> 4185
/*     */     //   4042: aload #7
/*     */     //   4044: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   4047: ldc_w 'cnt_domain_cancel'
/*     */     //   4050: aload #7
/*     */     //   4052: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   4055: ldc_w 'cnt_domain_cancel'
/*     */     //   4058: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   4061: dconst_1
/*     */     //   4062: dadd
/*     */     //   4063: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   4066: aload #7
/*     */     //   4068: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   4071: ldc_w 'cnt_domain_cancel'
/*     */     //   4074: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   4077: aload #7
/*     */     //   4079: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   4082: ifeq -> 4115
/*     */     //   4085: aload #7
/*     */     //   4087: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   4090: astore #47
/*     */     //   4092: aload #47
/*     */     //   4094: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   4097: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   4100: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   4103: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   4106: ifeq -> 4115
/*     */     //   4109: sipush #600
/*     */     //   4112: goto -> 4117
/*     */     //   4115: bipush #100
/*     */     //   4117: i2d
/*     */     //   4118: dcmpl
/*     */     //   4119: ifle -> 4185
/*     */     //   4122: aload #7
/*     */     //   4124: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   4127: ifeq -> 4152
/*     */     //   4130: aload #7
/*     */     //   4132: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   4135: astore #48
/*     */     //   4137: aload #48
/*     */     //   4139: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   4142: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   4145: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   4148: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   4151: pop
/*     */     //   4152: goto -> 4185
/*     */     //   4155: aload #7
/*     */     //   4157: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   4160: ifeq -> 4185
/*     */     //   4163: aload #7
/*     */     //   4165: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   4168: astore #47
/*     */     //   4170: aload #47
/*     */     //   4172: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   4175: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   4178: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   4181: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   4184: pop
/*     */     //   4185: return
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #29	-> 0
/*     */     //   #30	-> 5
/*     */     //   #31	-> 6
/*     */     //   #32	-> 9
/*     */     //   #33	-> 12
/*     */     //   #34	-> 15
/*     */     //   #35	-> 18
/*     */     //   #36	-> 21
/*     */     //   #37	-> 24
/*     */     //   #38	-> 27
/*     */     //   #39	-> 30
/*     */     //   #40	-> 33
/*     */     //   #41	-> 36
/*     */     //   #42	-> 39
/*     */     //   #43	-> 42
/*     */     //   #44	-> 45
/*     */     //   #45	-> 48
/*     */     //   #46	-> 51
/*     */     //   #47	-> 54
/*     */     //   #48	-> 57
/*     */     //   #49	-> 60
/*     */     //   #50	-> 63
/*     */     //   #51	-> 66
/*     */     //   #52	-> 69
/*     */     //   #53	-> 72
/*     */     //   #54	-> 75
/*     */     //   #55	-> 83
/*     */     //   #56	-> 139
/*     */     //   #57	-> 186
/*     */     //   #58	-> 242
/*     */     //   #60	-> 250
/*     */     //   #61	-> 284
/*     */     //   #62	-> 295
/*     */     //   #63	-> 329
/*     */     //   #65	-> 337
/*     */     //   #66	-> 352
/*     */     //   #67	-> 367
/*     */     //   #68	-> 387
/*     */     //   #69	-> 398
/*     */     //   #72	-> 401
/*     */     //   #73	-> 416
/*     */     //   #74	-> 421
/*     */     //   #77	-> 431
/*     */     //   #76	-> 432
/*     */     //   #77	-> 438
/*     */     //   #79	-> 504
/*     */     //   #80	-> 516
/*     */     //   #81	-> 527
/*     */     //   #82	-> 543
/*     */     //   #84	-> 546
/*     */     //   #85	-> 585
/*     */     //   #86	-> 620
/*     */     //   #87	-> 651
/*     */     //   #88	-> 669
/*     */     //   #89	-> 698
/*     */     //   #90	-> 716
/*     */     //   #91	-> 735
/*     */     //   #92	-> 754
/*     */     //   #93	-> 761
/*     */     //   #95	-> 767
/*     */     //   #96	-> 799
/*     */     //   #97	-> 855
/*     */     //   #98	-> 911
/*     */     //   #99	-> 931
/*     */     //   #100	-> 946
/*     */     //   #101	-> 961
/*     */     //   #102	-> 968
/*     */     //   #103	-> 994
/*     */     //   #106	-> 1027
/*     */     //   #107	-> 1038
/*     */     //   #110	-> 1046
/*     */     //   #111	-> 1093
/*     */     //   #112	-> 1119
/*     */     //   #116	-> 1160
/*     */     //   #118	-> 1163
/*     */     //   #119	-> 1183
/*     */     //   #120	-> 1239
/*     */     //   #121	-> 1254
/*     */     //   #125	-> 1269
/*     */     //   #126	-> 1309
/*     */     //   #127	-> 1349
/*     */     //   #129	-> 1410
/*     */     //   #130	-> 1417
/*     */     //   #129	-> 1469
/*     */     //   #133	-> 1472
/*     */     //   #134	-> 1509
/*     */     //   #136	-> 1540
/*     */     //   #135	-> 1542
/*     */     //   #136	-> 1595
/*     */     //   #137	-> 1650
/*     */     //   #138	-> 1653
/*     */     //   #139	-> 1656
/*     */     //   #140	-> 1659
/*     */     //   #142	-> 1668
/*     */     //   #143	-> 1707
/*     */     //   #144	-> 1742
/*     */     //   #145	-> 1773
/*     */     //   #146	-> 1829
/*     */     //   #147	-> 1861
/*     */     //   #148	-> 1881
/*     */     //   #149	-> 1892
/*     */     //   #150	-> 1899
/*     */     //   #151	-> 1946
/*     */     //   #152	-> 1964
/*     */     //   #153	-> 1993
/*     */     //   #154	-> 2011
/*     */     //   #155	-> 2030
/*     */     //   #156	-> 2049
/*     */     //   #157	-> 2096
/*     */     //   #158	-> 2128
/*     */     //   #159	-> 2148
/*     */     //   #160	-> 2152
/*     */     //   #162	-> 2160
/*     */     //   #163	-> 2194
/*     */     //   #164	-> 2205
/*     */     //   #165	-> 2239
/*     */     //   #167	-> 2247
/*     */     //   #168	-> 2262
/*     */     //   #169	-> 2294
/*     */     //   #170	-> 2315
/*     */     //   #174	-> 2318
/*     */     //   #172	-> 2320
/*     */     //   #173	-> 2373
/*     */     //   #174	-> 2410
/*     */     //   #176	-> 2431
/*     */     //   #178	-> 2436
/*     */     //   #179	-> 2485
/*     */     //   #180	-> 2505
/*     */     //   #181	-> 2541
/*     */     //   #182	-> 2544
/*     */     //   #183	-> 2547
/*     */     //   #184	-> 2559
/*     */     //   #185	-> 2580
/*     */     //   #186	-> 2612
/*     */     //   #187	-> 2638
/*     */     //   #189	-> 2664
/*     */     //   #190	-> 2679
/*     */     //   #192	-> 2697
/*     */     //   #193	-> 2763
/*     */     //   #194	-> 2766
/*     */     //   #195	-> 2782
/*     */     //   #196	-> 2802
/*     */     //   #197	-> 2840
/*     */     //   #198	-> 2862
/*     */     //   #199	-> 2886
/*     */     //   #201	-> 2892
/*     */     //   #203	-> 2932
/*     */     //   #204	-> 2947
/*     */     //   #205	-> 2955
/*     */     //   #206	-> 2970
/*     */     //   #207	-> 2993
/*     */     //   #208	-> 3005
/*     */     //   #209	-> 3013
/*     */     //   #210	-> 3047
/*     */     //   #215	-> 3063
/*     */     //   #216	-> 3068
/*     */     //   #219	-> 3071
/*     */     //   #220	-> 3076
/*     */     //   #221	-> 3089
/*     */     //   #223	-> 3104
/*     */     //   #224	-> 3107
/*     */     //   #225	-> 3120
/*     */     //   #227	-> 3132
/*     */     //   #233	-> 3135
/*     */     //   #235	-> 3138
/*     */     //   #236	-> 3143
/*     */     //   #140	-> 3146
/*     */     //   #240	-> 3155
/*     */     //   #242	-> 3158
/*     */     //   #243	-> 3170
/*     */     //   #244	-> 3198
/*     */     //   #245	-> 3217
/*     */     //   #246	-> 3235
/*     */     //   #247	-> 3264
/*     */     //   #248	-> 3282
/*     */     //   #249	-> 3301
/*     */     //   #250	-> 3322
/*     */     //   #251	-> 3378
/*     */     //   #252	-> 3390
/*     */     //   #253	-> 3393
/*     */     //   #254	-> 3405
/*     */     //   #255	-> 3417
/*     */     //   #256	-> 3443
/*     */     //   #257	-> 3465
/*     */     //   #256	-> 3523
/*     */     //   #258	-> 3527
/*     */     //   #259	-> 3547
/*     */     //   #260	-> 3567
/*     */     //   #262	-> 3590
/*     */     //   #263	-> 3605
/*     */     //   #266	-> 3620
/*     */     //   #267	-> 3634
/*     */     //   #268	-> 3646
/*     */     //   #269	-> 3658
/*     */     //   #271	-> 3673
/*     */     //   #272	-> 3680
/*     */     //   #273	-> 3687
/*     */     //   #275	-> 3694
/*     */     //   #276	-> 3707
/*     */     //   #277	-> 3719
/*     */     //   #278	-> 3731
/*     */     //   #279	-> 3744
/*     */     //   #280	-> 3749
/*     */     //   #282	-> 3762
/*     */     //   #283	-> 3776
/*     */     //   #284	-> 3800
/*     */     //   #285	-> 3828
/*     */     //   #289	-> 3843
/*     */     //   #290	-> 3901
/*     */     //   #291	-> 3927
/*     */     //   #294	-> 3954
/*     */     //   #295	-> 3968
/*     */     //   #296	-> 3976
/*     */     //   #297	-> 3987
/*     */     //   #307	-> 4009
/*     */     //   #308	-> 4027
/*     */     //   #310	-> 4042
/*     */     //   #311	-> 4066
/*     */     //   #312	-> 4122
/*     */     //   #313	-> 4137
/*     */     //   #319	-> 4155
/*     */     //   #320	-> 4170
/*     */     //   #322	-> 4185
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   98	38	47	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   154	25	47	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   201	37	47	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   453	37	47	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   814	38	52	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   870	38	52	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   946	15	52	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   983	41	52	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   782	245	51	_livEnt28	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1061	17	51	_livEnt33	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1108	52	52	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   651	509	50	entityiterator	Lnet/minecraft/world/entity/Entity;
/*     */     //   585	578	47	_center	Lnet/minecraft/world/phys/Vec3;
/*     */     //   620	543	48	_entfound	Ljava/util/List;
/*     */     //   1198	37	47	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1254	15	48	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1294	8	47	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1334	8	48	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1392	8	49	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1452	8	49	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1494	9	47	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1557	8	48	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1610	8	47	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1788	37	53	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1844	37	52	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1914	17	52	_livEnt65	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2064	25	53	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2111	37	53	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2277	38	53	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2335	8	54	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2388	8	53	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2468	37	53	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2595	17	55	_livEnt89	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2627	37	56	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2679	15	55	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2524	173	54	_livEnt86	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2789	49	56	_plr94	Lnet/minecraft/server/level/ServerPlayer;
/*     */     //   2869	17	57	_livEnt96	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   3047	13	62	criteria	Ljava/lang/String;
/*     */     //   2993	70	59	_adv	Lnet/minecraft/advancements/Advancement;
/*     */     //   3005	58	60	_ap	Lnet/minecraft/advancements/AdvancementProgress;
/*     */     //   2970	93	58	_player	Lnet/minecraft/server/level/ServerPlayer;
/*     */     //   2746	325	55	_livEnt92	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1773	1362	51	entityiterator	Lnet/minecraft/world/entity/Entity;
/*     */     //   1707	1431	48	_center	Lnet/minecraft/world/phys/Vec3;
/*     */     //   1742	1396	49	_entfound	Ljava/util/List;
/*     */     //   1662	1490	47	index0	I
/*     */     //   3337	37	47	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   3480	37	49	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   3432	95	48	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   3605	15	48	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   3858	37	47	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   3916	38	48	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   4092	23	47	_livEnt158	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   4137	15	48	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   4170	15	47	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   0	4186	0	world	Lnet/minecraft/world/level/LevelAccessor;
/*     */     //   0	4186	1	x	D
/*     */     //   0	4186	3	y	D
/*     */     //   0	4186	5	z	D
/*     */     //   0	4186	7	entity	Lnet/minecraft/world/entity/Entity;
/*     */     //   9	4177	8	failed	Z
/*     */     //   12	4174	9	logic_a	Z
/*     */     //   15	4171	10	logic_b	Z
/*     */     //   18	4168	11	noClosing	Z
/*     */     //   21	4165	12	update1	Z
/*     */     //   24	4162	13	old_failed	Z
/*     */     //   27	4159	14	use_old	Z
/*     */     //   30	4156	15	range	D
/*     */     //   33	4153	17	level	D
/*     */     //   36	4150	19	tick	D
/*     */     //   39	4147	21	x_pos	D
/*     */     //   42	4144	23	y_pos	D
/*     */     //   45	4141	25	z_pos	D
/*     */     //   48	4138	27	tick_1	D
/*     */     //   51	4135	29	tick_2	D
/*     */     //   54	4132	31	distance	D
/*     */     //   57	4129	33	old_skill	D
/*     */     //   60	4126	35	domainPower1	D
/*     */     //   63	4123	37	domainPower2	D
/*     */     //   66	4120	39	str_lv	D
/*     */     //   69	4117	41	x_dis	D
/*     */     //   72	4114	43	y_dis	D
/*     */     //   75	4111	45	z_dis	D
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   620	543	48	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
/*     */     //   1742	1396	49	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\DomainExpansionOnEffectActiveTickProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */