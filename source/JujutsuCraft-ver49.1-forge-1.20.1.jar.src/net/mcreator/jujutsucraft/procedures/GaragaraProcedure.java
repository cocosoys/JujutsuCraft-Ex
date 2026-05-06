package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class GaragaraProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: iconst_0
    //   6: istore_2
    //   7: iconst_0
    //   8: istore_3
    //   9: aconst_null
    //   10: astore #4
    //   12: dconst_0
    //   13: dstore #5
    //   15: dconst_0
    //   16: dstore #7
    //   18: dconst_0
    //   19: dstore #9
    //   21: dconst_0
    //   22: dstore #11
    //   24: dconst_0
    //   25: dstore #13
    //   27: dconst_0
    //   28: dstore #15
    //   30: dconst_0
    //   31: dstore #17
    //   33: dconst_0
    //   34: dstore #19
    //   36: dconst_0
    //   37: dstore #21
    //   39: dconst_0
    //   40: dstore #23
    //   42: dconst_0
    //   43: dstore #25
    //   45: dconst_0
    //   46: dstore #27
    //   48: dconst_0
    //   49: dstore #29
    //   51: dconst_0
    //   52: dstore #31
    //   54: dconst_0
    //   55: dstore #33
    //   57: dconst_0
    //   58: dstore #35
    //   60: aload_1
    //   61: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   64: ldc 'cnt2'
    //   66: aload_1
    //   67: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   70: ldc 'cnt2'
    //   72: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   75: dconst_1
    //   76: dadd
    //   77: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   80: dconst_1
    //   81: aload_1
    //   82: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   85: ldc 'cnt6'
    //   87: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   90: ldc2_w 0.1
    //   93: dmul
    //   94: dadd
    //   95: dstore #21
    //   97: aload_1
    //   98: instanceof net/minecraft/world/entity/LivingEntity
    //   101: ifeq -> 135
    //   104: aload_1
    //   105: checkcast net/minecraft/world/entity/LivingEntity
    //   108: astore #37
    //   110: aload #37
    //   112: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   115: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   118: ifeq -> 135
    //   121: aload #37
    //   123: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   126: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   129: invokevirtual m_19564_ : ()I
    //   132: goto -> 136
    //   135: iconst_0
    //   136: bipush #50
    //   138: invokestatic min : (II)I
    //   141: i2d
    //   142: dstore #5
    //   144: aload_1
    //   145: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   148: dconst_1
    //   149: dload #5
    //   151: ldc2_w 0.025
    //   154: dmul
    //   155: dadd
    //   156: dmul
    //   157: dload #21
    //   159: dmul
    //   160: dstore #11
    //   162: aload_1
    //   163: invokevirtual m_20185_ : ()D
    //   166: dstore #13
    //   168: aload_1
    //   169: invokevirtual m_20186_ : ()D
    //   172: aload_1
    //   173: invokevirtual m_20206_ : ()F
    //   176: f2d
    //   177: ldc2_w 0.5
    //   180: dmul
    //   181: dadd
    //   182: dstore #33
    //   184: aload_1
    //   185: invokevirtual m_20189_ : ()D
    //   188: dstore #15
    //   190: aload_1
    //   191: instanceof net/minecraft/world/entity/Mob
    //   194: ifeq -> 211
    //   197: aload_1
    //   198: checkcast net/minecraft/world/entity/Mob
    //   201: astore #37
    //   203: aload #37
    //   205: invokevirtual m_21573_ : ()Lnet/minecraft/world/entity/ai/navigation/PathNavigation;
    //   208: invokevirtual m_26573_ : ()V
    //   211: aload_1
    //   212: instanceof net/minecraft/world/entity/LivingEntity
    //   215: ifeq -> 270
    //   218: aload_1
    //   219: checkcast net/minecraft/world/entity/LivingEntity
    //   222: astore #37
    //   224: aload #37
    //   226: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   229: invokevirtual m_5776_ : ()Z
    //   232: ifne -> 270
    //   235: aload #37
    //   237: new net/minecraft/world/effect/MobEffectInstance
    //   240: dup
    //   241: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   244: invokevirtual get : ()Ljava/lang/Object;
    //   247: checkcast net/minecraft/world/effect/MobEffect
    //   250: aload_1
    //   251: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   254: ldc 'COOLDOWN_TICKS'
    //   256: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   259: d2i
    //   260: iconst_0
    //   261: iconst_0
    //   262: iconst_0
    //   263: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   266: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   269: pop
    //   270: aload_1
    //   271: fconst_0
    //   272: putfield f_19789_ : F
    //   275: aload_1
    //   276: instanceof net/minecraft/world/entity/Mob
    //   279: ifeq -> 296
    //   282: aload_1
    //   283: checkcast net/minecraft/world/entity/Mob
    //   286: astore #37
    //   288: aload #37
    //   290: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   293: goto -> 297
    //   296: aconst_null
    //   297: astore #4
    //   299: aload_1
    //   300: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   303: ldc 'cnt1'
    //   305: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   308: dconst_0
    //   309: dcmpl
    //   310: ifne -> 1503
    //   313: aload #4
    //   315: instanceof net/minecraft/world/entity/LivingEntity
    //   318: ifeq -> 351
    //   321: aload #4
    //   323: invokevirtual m_20185_ : ()D
    //   326: aload #4
    //   328: invokevirtual m_20186_ : ()D
    //   331: aload #4
    //   333: invokevirtual m_20206_ : ()F
    //   336: f2d
    //   337: ldc2_w 0.5
    //   340: dmul
    //   341: dadd
    //   342: aload #4
    //   344: invokevirtual m_20189_ : ()D
    //   347: aload_1
    //   348: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   351: aload_1
    //   352: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   355: ldc 'cnt3'
    //   357: aload_1
    //   358: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   361: ldc 'cnt3'
    //   363: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   366: dconst_1
    //   367: dadd
    //   368: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   371: aload_1
    //   372: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   375: ldc 'cnt3'
    //   377: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   380: dconst_1
    //   381: dcmpg
    //   382: ifgt -> 704
    //   385: aload_1
    //   386: instanceof net/minecraft/world/entity/LivingEntity
    //   389: ifeq -> 430
    //   392: aload_1
    //   393: checkcast net/minecraft/world/entity/LivingEntity
    //   396: astore #37
    //   398: aload #37
    //   400: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   403: invokevirtual m_5776_ : ()Z
    //   406: ifne -> 430
    //   409: aload #37
    //   411: new net/minecraft/world/effect/MobEffectInstance
    //   414: dup
    //   415: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   418: bipush #10
    //   420: iconst_3
    //   421: iconst_0
    //   422: iconst_0
    //   423: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   426: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   429: pop
    //   430: aload #4
    //   432: instanceof net/minecraft/world/entity/LivingEntity
    //   435: ifeq -> 526
    //   438: aload_1
    //   439: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   442: ldc 'PRESS_Z'
    //   444: iconst_0
    //   445: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   448: aload_0
    //   449: aload_1
    //   450: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   453: ldc2_w 8.0
    //   456: dcmpg
    //   457: ifge -> 500
    //   460: aload #4
    //   462: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   465: ldc 'skill'
    //   467: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   470: dconst_0
    //   471: dcmpl
    //   472: ifeq -> 490
    //   475: aload #4
    //   477: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   480: ldc 'Damage'
    //   482: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   485: dconst_0
    //   486: dcmpl
    //   487: ifne -> 500
    //   490: aload_1
    //   491: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   494: ldc 'PRESS_Z'
    //   496: iconst_1
    //   497: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   500: aload_1
    //   501: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   504: ldc 'cnt6'
    //   506: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   509: ldc2_w 5.0
    //   512: dcmpl
    //   513: iflt -> 526
    //   516: aload_1
    //   517: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   520: ldc 'PRESS_Z'
    //   522: iconst_0
    //   523: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   526: aload_1
    //   527: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   530: ldc 'PRESS_Z'
    //   532: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   535: ifeq -> 671
    //   538: aload_1
    //   539: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   542: ldc 'cnt3'
    //   544: aload_1
    //   545: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   548: ldc 'cnt3'
    //   550: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   553: dconst_0
    //   554: invokestatic min : (DD)D
    //   557: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   560: aload_1
    //   561: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   564: ldc 'cnt6'
    //   566: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   569: ldc2_w 5.0
    //   572: dcmpg
    //   573: ifge -> 671
    //   576: aload_1
    //   577: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   580: ldc 'cnt6'
    //   582: aload_1
    //   583: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   586: ldc 'cnt6'
    //   588: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   591: ldc2_w 0.1
    //   594: dadd
    //   595: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   598: aload_1
    //   599: ldc2_w -1.0
    //   602: invokestatic execute : (Lnet/minecraft/world/entity/Entity;D)V
    //   605: aload_1
    //   606: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   609: ldc 'cnt6'
    //   611: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   614: ldc2_w 5.0
    //   617: dcmpl
    //   618: iflt -> 671
    //   621: aload_1
    //   622: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   625: ldc 'cnt6'
    //   627: ldc2_w 5.0
    //   630: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   633: aload_0
    //   634: instanceof net/minecraft/world/level/Level
    //   637: ifeq -> 671
    //   640: aload_0
    //   641: checkcast net/minecraft/world/level/Level
    //   644: astore #37
    //   646: aload #37
    //   648: invokevirtual m_5776_ : ()Z
    //   651: ifne -> 671
    //   654: aload #37
    //   656: aconst_null
    //   657: dload #13
    //   659: dload #33
    //   661: dload #15
    //   663: fconst_0
    //   664: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   667: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   670: pop
    //   671: aload_1
    //   672: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   675: ldc 'cnt6'
    //   677: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   680: ldc2_w 5.0
    //   683: dcmpl
    //   684: iflt -> 698
    //   687: aload_0
    //   688: aload_1
    //   689: ldc2_w 10.0
    //   692: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   695: goto -> 704
    //   698: aload_0
    //   699: aload_1
    //   700: dconst_0
    //   701: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   704: aload_1
    //   705: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   708: ldc 'cnt3'
    //   710: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   713: dconst_1
    //   714: dcmpl
    //   715: ifne -> 873
    //   718: aload_1
    //   719: instanceof net/minecraft/world/entity/LivingEntity
    //   722: ifeq -> 764
    //   725: aload_1
    //   726: checkcast net/minecraft/world/entity/LivingEntity
    //   729: astore #37
    //   731: aload #37
    //   733: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   736: invokevirtual m_5776_ : ()Z
    //   739: ifne -> 764
    //   742: aload #37
    //   744: new net/minecraft/world/effect/MobEffectInstance
    //   747: dup
    //   748: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   751: bipush #10
    //   753: bipush #9
    //   755: iconst_0
    //   756: iconst_0
    //   757: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   760: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   763: pop
    //   764: aload_1
    //   765: instanceof net/minecraft/world/entity/LivingEntity
    //   768: ifeq -> 817
    //   771: aload_1
    //   772: checkcast net/minecraft/world/entity/LivingEntity
    //   775: astore #37
    //   777: aload #37
    //   779: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   782: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   785: invokevirtual get : ()Ljava/lang/Object;
    //   788: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   791: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   794: ifeq -> 817
    //   797: aload #37
    //   799: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   802: invokevirtual get : ()Ljava/lang/Object;
    //   805: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   808: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   811: ldc2_w -10.0
    //   814: invokevirtual m_22100_ : (D)V
    //   817: aload_1
    //   818: instanceof net/minecraft/world/entity/LivingEntity
    //   821: ifeq -> 868
    //   824: aload_1
    //   825: checkcast net/minecraft/world/entity/LivingEntity
    //   828: astore #37
    //   830: aload #37
    //   832: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   835: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   838: invokevirtual get : ()Ljava/lang/Object;
    //   841: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   844: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   847: ifeq -> 868
    //   850: aload #37
    //   852: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   855: invokevirtual get : ()Ljava/lang/Object;
    //   858: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   861: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   864: dconst_0
    //   865: invokevirtual m_22100_ : (D)V
    //   868: aload_0
    //   869: aload_1
    //   870: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   873: aload_1
    //   874: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   877: ldc 'cnt3'
    //   879: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   882: ldc2_w 10.0
    //   885: dcmpl
    //   886: iflt -> 1503
    //   889: aload #4
    //   891: instanceof net/minecraft/world/entity/LivingEntity
    //   894: ifeq -> 930
    //   897: aload #4
    //   899: invokevirtual m_20185_ : ()D
    //   902: dstore #13
    //   904: aload #4
    //   906: invokevirtual m_20186_ : ()D
    //   909: aload #4
    //   911: invokevirtual m_20206_ : ()F
    //   914: fconst_0
    //   915: fmul
    //   916: f2d
    //   917: dadd
    //   918: dstore #33
    //   920: aload #4
    //   922: invokevirtual m_20189_ : ()D
    //   925: dstore #15
    //   927: goto -> 1284
    //   930: ldc2_w 6.0
    //   933: dstore #19
    //   935: iconst_0
    //   936: istore #37
    //   938: iload #37
    //   940: bipush #6
    //   942: if_icmpge -> 1284
    //   945: aload_1
    //   946: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   949: new net/minecraft/world/level/ClipContext
    //   952: dup
    //   953: aload_1
    //   954: fconst_1
    //   955: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   958: aload_1
    //   959: fconst_1
    //   960: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   963: aload_1
    //   964: fconst_1
    //   965: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   968: dload #19
    //   970: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   973: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   976: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   979: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   982: aload_1
    //   983: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   986: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   989: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   992: invokevirtual m_123341_ : ()I
    //   995: i2d
    //   996: dstore #13
    //   998: aload_1
    //   999: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1002: new net/minecraft/world/level/ClipContext
    //   1005: dup
    //   1006: aload_1
    //   1007: fconst_1
    //   1008: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1011: aload_1
    //   1012: fconst_1
    //   1013: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1016: aload_1
    //   1017: fconst_1
    //   1018: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1021: dload #19
    //   1023: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1026: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1029: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   1032: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1035: aload_1
    //   1036: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1039: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1042: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1045: invokevirtual m_123342_ : ()I
    //   1048: i2d
    //   1049: dstore #33
    //   1051: aload_1
    //   1052: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1055: new net/minecraft/world/level/ClipContext
    //   1058: dup
    //   1059: aload_1
    //   1060: fconst_1
    //   1061: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1064: aload_1
    //   1065: fconst_1
    //   1066: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1069: aload_1
    //   1070: fconst_1
    //   1071: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1074: dload #19
    //   1076: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1079: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1082: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   1085: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1088: aload_1
    //   1089: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1092: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1095: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1098: invokevirtual m_123343_ : ()I
    //   1101: i2d
    //   1102: dstore #15
    //   1104: new net/minecraft/world/phys/Vec3
    //   1107: dup
    //   1108: dload #13
    //   1110: dload #33
    //   1112: dload #15
    //   1114: invokespecial <init> : (DDD)V
    //   1117: astore #38
    //   1119: aload_0
    //   1120: ldc net/minecraft/world/entity/Entity
    //   1122: new net/minecraft/world/phys/AABB
    //   1125: dup
    //   1126: aload #38
    //   1128: aload #38
    //   1130: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   1133: ldc2_w 6.0
    //   1136: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   1139: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   1144: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   1149: astore #39
    //   1151: aload #39
    //   1153: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1158: astore #40
    //   1160: aload #40
    //   1162: invokeinterface hasNext : ()Z
    //   1167: ifeq -> 1263
    //   1170: aload #40
    //   1172: invokeinterface next : ()Ljava/lang/Object;
    //   1177: checkcast net/minecraft/world/entity/Entity
    //   1180: astore #41
    //   1182: aload_1
    //   1183: aload #41
    //   1185: if_acmpeq -> 1260
    //   1188: aload_0
    //   1189: aload_1
    //   1190: aload #41
    //   1192: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   1195: ifeq -> 1260
    //   1198: aload #41
    //   1200: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1203: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1206: new net/minecraft/resources/ResourceLocation
    //   1209: dup
    //   1210: ldc_w 'forge:ranged_ammo'
    //   1213: invokespecial <init> : (Ljava/lang/String;)V
    //   1216: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1219: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1222: ifne -> 1260
    //   1225: iconst_1
    //   1226: istore_2
    //   1227: aload #41
    //   1229: invokevirtual m_20185_ : ()D
    //   1232: dstore #13
    //   1234: aload #41
    //   1236: invokevirtual m_20186_ : ()D
    //   1239: aload #41
    //   1241: invokevirtual m_20206_ : ()F
    //   1244: fconst_0
    //   1245: fmul
    //   1246: f2d
    //   1247: dadd
    //   1248: dstore #33
    //   1250: aload #41
    //   1252: invokevirtual m_20189_ : ()D
    //   1255: dstore #15
    //   1257: goto -> 1263
    //   1260: goto -> 1160
    //   1263: iload_2
    //   1264: ifeq -> 1270
    //   1267: goto -> 1284
    //   1270: dload #19
    //   1272: ldc2_w 6.0
    //   1275: dadd
    //   1276: dstore #19
    //   1278: iinc #37, 1
    //   1281: goto -> 938
    //   1284: dload #13
    //   1286: aload_1
    //   1287: invokevirtual m_20185_ : ()D
    //   1290: dsub
    //   1291: dstore #31
    //   1293: dload #33
    //   1295: aload_1
    //   1296: invokevirtual m_20186_ : ()D
    //   1299: aload_1
    //   1300: invokevirtual m_20206_ : ()F
    //   1303: fconst_0
    //   1304: fmul
    //   1305: f2d
    //   1306: dadd
    //   1307: dsub
    //   1308: dstore #23
    //   1310: dload #15
    //   1312: aload_1
    //   1313: invokevirtual m_20189_ : ()D
    //   1316: dsub
    //   1317: dstore #25
    //   1319: dload #31
    //   1321: dload #31
    //   1323: dmul
    //   1324: dload #23
    //   1326: dload #23
    //   1328: dmul
    //   1329: dadd
    //   1330: dload #25
    //   1332: dload #25
    //   1334: dmul
    //   1335: dadd
    //   1336: invokestatic sqrt : (D)D
    //   1339: dstore #7
    //   1341: dload #7
    //   1343: dconst_1
    //   1344: dcmpl
    //   1345: ifle -> 1369
    //   1348: dload #31
    //   1350: dload #7
    //   1352: ddiv
    //   1353: dstore #31
    //   1355: dload #23
    //   1357: dload #7
    //   1359: ddiv
    //   1360: dstore #23
    //   1362: dload #25
    //   1364: dload #7
    //   1366: ddiv
    //   1367: dstore #25
    //   1369: aload_1
    //   1370: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1373: ldc_w 'x_power'
    //   1376: dload #31
    //   1378: dconst_1
    //   1379: dmul
    //   1380: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1383: aload_1
    //   1384: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1387: ldc_w 'z_power'
    //   1390: dload #25
    //   1392: dconst_1
    //   1393: dmul
    //   1394: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1397: aload_1
    //   1398: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1401: ldc_w 'cnt7'
    //   1404: dload #7
    //   1406: ldc2_w 2.0
    //   1409: ddiv
    //   1410: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1413: aload_1
    //   1414: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1417: ldc_w 'cnt9'
    //   1420: dload #33
    //   1422: aload_1
    //   1423: invokevirtual m_20186_ : ()D
    //   1426: aload_1
    //   1427: invokevirtual m_20206_ : ()F
    //   1430: fconst_0
    //   1431: fmul
    //   1432: f2d
    //   1433: dadd
    //   1434: dsub
    //   1435: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1438: aload_1
    //   1439: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1442: ldc_w 'cnt10'
    //   1445: dload #7
    //   1447: invokestatic sqrt : (D)D
    //   1450: ldc2_w 3.0
    //   1453: dmul
    //   1454: ldc2_w 3.0
    //   1457: invokestatic max : (DD)D
    //   1460: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1463: aload_1
    //   1464: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1467: ldc_w 'yaw'
    //   1470: aload_1
    //   1471: invokevirtual m_146908_ : ()F
    //   1474: f2d
    //   1475: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1478: aload_1
    //   1479: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1482: ldc_w 'pitch'
    //   1485: aload_1
    //   1486: invokevirtual m_146909_ : ()F
    //   1489: f2d
    //   1490: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1493: aload_1
    //   1494: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1497: ldc 'cnt1'
    //   1499: dconst_1
    //   1500: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1503: aload_1
    //   1504: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1507: ldc 'cnt1'
    //   1509: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1512: dconst_0
    //   1513: dcmpl
    //   1514: ifeq -> 5660
    //   1517: aload_1
    //   1518: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1521: ldc 'cnt6'
    //   1523: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1526: ldc2_w 5.0
    //   1529: dcmpl
    //   1530: iflt -> 1544
    //   1533: aload_0
    //   1534: aload_1
    //   1535: ldc2_w 10.0
    //   1538: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   1541: goto -> 1550
    //   1544: aload_0
    //   1545: aload_1
    //   1546: dconst_0
    //   1547: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   1550: aload #4
    //   1552: instanceof net/minecraft/world/entity/LivingEntity
    //   1555: ifeq -> 1668
    //   1558: aload_1
    //   1559: astore #37
    //   1561: aload #37
    //   1563: aload_1
    //   1564: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1567: ldc_w 'yaw'
    //   1570: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1573: d2f
    //   1574: invokevirtual m_146922_ : (F)V
    //   1577: aload #37
    //   1579: aload_1
    //   1580: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1583: ldc_w 'pitch'
    //   1586: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1589: d2f
    //   1590: invokevirtual m_146926_ : (F)V
    //   1593: aload #37
    //   1595: aload #37
    //   1597: invokevirtual m_146908_ : ()F
    //   1600: invokevirtual m_5618_ : (F)V
    //   1603: aload #37
    //   1605: aload #37
    //   1607: invokevirtual m_146908_ : ()F
    //   1610: invokevirtual m_5616_ : (F)V
    //   1613: aload #37
    //   1615: aload #37
    //   1617: invokevirtual m_146908_ : ()F
    //   1620: putfield f_19859_ : F
    //   1623: aload #37
    //   1625: aload #37
    //   1627: invokevirtual m_146909_ : ()F
    //   1630: putfield f_19860_ : F
    //   1633: aload #37
    //   1635: instanceof net/minecraft/world/entity/LivingEntity
    //   1638: ifeq -> 1668
    //   1641: aload #37
    //   1643: checkcast net/minecraft/world/entity/LivingEntity
    //   1646: astore #38
    //   1648: aload #38
    //   1650: aload #38
    //   1652: invokevirtual m_146908_ : ()F
    //   1655: putfield f_20884_ : F
    //   1658: aload #38
    //   1660: aload #38
    //   1662: invokevirtual m_146908_ : ()F
    //   1665: putfield f_20886_ : F
    //   1668: aload_1
    //   1669: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1672: ldc 'cnt1'
    //   1674: aload_1
    //   1675: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1678: ldc 'cnt1'
    //   1680: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1683: dconst_1
    //   1684: dadd
    //   1685: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1688: aload_1
    //   1689: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1692: ldc_w 'cnt5'
    //   1695: aload_1
    //   1696: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1699: ldc_w 'cnt5'
    //   1702: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1705: dconst_1
    //   1706: dadd
    //   1707: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1710: aload_1
    //   1711: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1714: ldc_w 'y_power'
    //   1717: aload_1
    //   1718: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1721: ldc_w 'cnt9'
    //   1724: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1727: aload_1
    //   1728: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1731: ldc_w 'cnt7'
    //   1734: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1737: ddiv
    //   1738: aload_1
    //   1739: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1742: ldc_w 'cnt10'
    //   1745: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1748: ldc2_w 4.0
    //   1751: dmul
    //   1752: aload_1
    //   1753: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1756: ldc_w 'cnt7'
    //   1759: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1762: ddiv
    //   1763: dadd
    //   1764: aload_1
    //   1765: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1768: ldc_w 'cnt10'
    //   1771: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1774: ldc2_w 8.0
    //   1777: dmul
    //   1778: aload_1
    //   1779: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1782: ldc_w 'cnt7'
    //   1785: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1788: aload_1
    //   1789: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1792: ldc_w 'cnt7'
    //   1795: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1798: dmul
    //   1799: ddiv
    //   1800: aload_1
    //   1801: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1804: ldc_w 'cnt5'
    //   1807: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1810: dconst_0
    //   1811: dsub
    //   1812: dmul
    //   1813: dsub
    //   1814: ldc2_w 0.5
    //   1817: dmul
    //   1818: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1821: aload_1
    //   1822: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1825: ldc_w 'cnt4'
    //   1828: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1831: dconst_0
    //   1832: dcmpl
    //   1833: ifne -> 2839
    //   1836: aload_1
    //   1837: instanceof net/minecraft/world/entity/LivingEntity
    //   1840: ifeq -> 1889
    //   1843: aload_1
    //   1844: checkcast net/minecraft/world/entity/LivingEntity
    //   1847: astore #37
    //   1849: aload #37
    //   1851: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1854: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1857: invokevirtual get : ()Ljava/lang/Object;
    //   1860: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1863: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1866: ifeq -> 1889
    //   1869: aload #37
    //   1871: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1874: invokevirtual get : ()Ljava/lang/Object;
    //   1877: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1880: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1883: ldc2_w -8.0
    //   1886: invokevirtual m_22100_ : (D)V
    //   1889: aload_1
    //   1890: instanceof net/minecraft/world/entity/LivingEntity
    //   1893: ifeq -> 1942
    //   1896: aload_1
    //   1897: checkcast net/minecraft/world/entity/LivingEntity
    //   1900: astore #37
    //   1902: aload #37
    //   1904: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1907: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1910: invokevirtual get : ()Ljava/lang/Object;
    //   1913: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1916: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1919: ifeq -> 1942
    //   1922: aload #37
    //   1924: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1927: invokevirtual get : ()Ljava/lang/Object;
    //   1930: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1933: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1936: ldc2_w 2.0
    //   1939: invokevirtual m_22100_ : (D)V
    //   1942: aload_0
    //   1943: aload_1
    //   1944: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1947: aload_1
    //   1948: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1951: ldc_w 'x_power'
    //   1954: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1957: ldc2_w 2.0
    //   1960: dmul
    //   1961: dstore #31
    //   1963: aload_1
    //   1964: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1967: ldc_w 'y_power'
    //   1970: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1973: ldc2_w 2.0
    //   1976: dmul
    //   1977: dstore #23
    //   1979: aload_1
    //   1980: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1983: ldc_w 'z_power'
    //   1986: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1989: ldc2_w 2.0
    //   1992: dmul
    //   1993: dstore #25
    //   1995: aload_1
    //   1996: new net/minecraft/world/phys/Vec3
    //   1999: dup
    //   2000: dload #31
    //   2002: dload #23
    //   2004: dload #25
    //   2006: invokespecial <init> : (DDD)V
    //   2009: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2012: dload #31
    //   2014: dload #31
    //   2016: dmul
    //   2017: dload #23
    //   2019: dload #23
    //   2021: dmul
    //   2022: dadd
    //   2023: dload #25
    //   2025: dload #25
    //   2027: dmul
    //   2028: dadd
    //   2029: invokestatic sqrt : (D)D
    //   2032: dstore #19
    //   2034: dload #19
    //   2036: dconst_0
    //   2037: dcmpl
    //   2038: ifeq -> 2062
    //   2041: dload #31
    //   2043: dload #19
    //   2045: ddiv
    //   2046: dstore #31
    //   2048: dload #23
    //   2050: dload #19
    //   2052: ddiv
    //   2053: dstore #23
    //   2055: dload #25
    //   2057: dload #19
    //   2059: ddiv
    //   2060: dstore #25
    //   2062: aload_1
    //   2063: invokevirtual m_20185_ : ()D
    //   2066: dstore #13
    //   2068: aload_1
    //   2069: invokevirtual m_20186_ : ()D
    //   2072: aload_1
    //   2073: invokevirtual m_20206_ : ()F
    //   2076: f2d
    //   2077: ldc2_w 0.5
    //   2080: dmul
    //   2081: dadd
    //   2082: dstore #33
    //   2084: aload_1
    //   2085: invokevirtual m_20189_ : ()D
    //   2088: dstore #15
    //   2090: aload_1
    //   2091: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2094: ldc_w 'x_knockback'
    //   2097: aload_1
    //   2098: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2101: invokevirtual m_7096_ : ()D
    //   2104: ldc2_w 1.1
    //   2107: dmul
    //   2108: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2111: aload_1
    //   2112: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2115: ldc_w 'y_knockback'
    //   2118: aload_1
    //   2119: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2122: invokevirtual m_7098_ : ()D
    //   2125: ldc2_w 1.1
    //   2128: dmul
    //   2129: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2132: aload_1
    //   2133: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2136: ldc_w 'z_knockback'
    //   2139: aload_1
    //   2140: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2143: invokevirtual m_7094_ : ()D
    //   2146: ldc2_w 1.1
    //   2149: dmul
    //   2150: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2153: iconst_0
    //   2154: istore #37
    //   2156: iload #37
    //   2158: dload #19
    //   2160: dconst_1
    //   2161: invokestatic max : (DD)D
    //   2164: d2i
    //   2165: if_icmpge -> 2444
    //   2168: aload_1
    //   2169: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2172: ldc 'Damage'
    //   2174: ldc2_w 9.0
    //   2177: dload #21
    //   2179: dmul
    //   2180: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2183: aload_1
    //   2184: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2187: ldc_w 'Range'
    //   2190: ldc2_w 3.0
    //   2193: dload #11
    //   2195: dmul
    //   2196: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2199: aload_1
    //   2200: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2203: ldc_w 'knockback'
    //   2206: ldc2_w 0.6
    //   2209: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2212: aload_1
    //   2213: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2216: ldc_w 'attack'
    //   2219: iconst_1
    //   2220: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2223: aload_0
    //   2224: dload #13
    //   2226: dload #33
    //   2228: dload #15
    //   2230: aload_1
    //   2231: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2234: new net/minecraft/world/phys/Vec3
    //   2237: dup
    //   2238: dload #13
    //   2240: dload #33
    //   2242: dload #15
    //   2244: invokespecial <init> : (DDD)V
    //   2247: astore #38
    //   2249: aload_0
    //   2250: ldc net/minecraft/world/entity/Entity
    //   2252: new net/minecraft/world/phys/AABB
    //   2255: dup
    //   2256: aload #38
    //   2258: aload #38
    //   2260: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   2263: aload_1
    //   2264: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2267: ldc_w 'Range'
    //   2270: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2273: ldc2_w 2.0
    //   2276: ddiv
    //   2277: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   2280: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   2285: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   2290: astore #39
    //   2292: aload #39
    //   2294: invokeinterface iterator : ()Ljava/util/Iterator;
    //   2299: astore #40
    //   2301: aload #40
    //   2303: invokeinterface hasNext : ()Z
    //   2308: ifeq -> 2390
    //   2311: aload #40
    //   2313: invokeinterface next : ()Ljava/lang/Object;
    //   2318: checkcast net/minecraft/world/entity/Entity
    //   2321: astore #41
    //   2323: aload_1
    //   2324: aload #41
    //   2326: if_acmpeq -> 2387
    //   2329: aload #41
    //   2331: instanceof net/minecraft/world/entity/LivingEntity
    //   2334: ifeq -> 2387
    //   2337: aload #41
    //   2339: invokevirtual m_6084_ : ()Z
    //   2342: ifeq -> 2387
    //   2345: aload #41
    //   2347: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   2350: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   2353: new net/minecraft/resources/ResourceLocation
    //   2356: dup
    //   2357: ldc_w 'forge:ranged_ammo'
    //   2360: invokespecial <init> : (Ljava/lang/String;)V
    //   2363: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   2366: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   2369: ifne -> 2387
    //   2372: aload_0
    //   2373: aload_1
    //   2374: aload #41
    //   2376: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   2379: ifeq -> 2387
    //   2382: iconst_1
    //   2383: istore_3
    //   2384: goto -> 2390
    //   2387: goto -> 2301
    //   2390: iload_3
    //   2391: ifeq -> 2417
    //   2394: aload_1
    //   2395: new net/minecraft/world/phys/Vec3
    //   2398: dup
    //   2399: dconst_0
    //   2400: aload_1
    //   2401: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2404: invokevirtual m_7098_ : ()D
    //   2407: dconst_0
    //   2408: invokespecial <init> : (DDD)V
    //   2411: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2414: goto -> 2444
    //   2417: dload #13
    //   2419: dload #31
    //   2421: dadd
    //   2422: dstore #13
    //   2424: dload #33
    //   2426: dload #23
    //   2428: dadd
    //   2429: dstore #33
    //   2431: dload #15
    //   2433: dload #25
    //   2435: dadd
    //   2436: dstore #15
    //   2438: iinc #37, 1
    //   2441: goto -> 2156
    //   2444: aload_1
    //   2445: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2448: ldc 'Damage'
    //   2450: ldc2_w 15.0
    //   2453: dload #21
    //   2455: dmul
    //   2456: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2459: aload_1
    //   2460: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2463: ldc_w 'attack'
    //   2466: iconst_1
    //   2467: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2470: aload_1
    //   2471: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   2474: aload_1
    //   2475: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2478: ldc_w 'x_knockback'
    //   2481: dconst_0
    //   2482: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2485: aload_1
    //   2486: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2489: ldc_w 'y_knockback'
    //   2492: dconst_0
    //   2493: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2496: aload_1
    //   2497: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2500: ldc_w 'z_knockback'
    //   2503: dconst_0
    //   2504: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2507: aload_1
    //   2508: invokevirtual m_20096_ : ()Z
    //   2511: ifeq -> 2813
    //   2514: aload_1
    //   2515: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2518: ldc 'cnt1'
    //   2520: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2523: ldc2_w 5.0
    //   2526: dcmpl
    //   2527: ifle -> 2813
    //   2530: aload_1
    //   2531: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2534: ldc 'cnt1'
    //   2536: dconst_1
    //   2537: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2540: aload_1
    //   2541: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2544: ldc_w 'cnt4'
    //   2547: dconst_1
    //   2548: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2551: aload_1
    //   2552: invokevirtual m_146908_ : ()F
    //   2555: ldc_w 90.0
    //   2558: fadd
    //   2559: f2d
    //   2560: invokestatic toRadians : (D)D
    //   2563: dstore #17
    //   2565: dconst_0
    //   2566: invokestatic toRadians : (D)D
    //   2569: dstore #35
    //   2571: fconst_1
    //   2572: aload_1
    //   2573: invokevirtual m_20205_ : ()F
    //   2576: fmul
    //   2577: f2d
    //   2578: dstore #7
    //   2580: aload_1
    //   2581: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2584: ldc_w 'x_pos'
    //   2587: aload_1
    //   2588: invokevirtual m_20185_ : ()D
    //   2591: dload #17
    //   2593: invokestatic cos : (D)D
    //   2596: dload #35
    //   2598: invokestatic cos : (D)D
    //   2601: dmul
    //   2602: dload #7
    //   2604: dmul
    //   2605: dadd
    //   2606: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2609: aload_1
    //   2610: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2613: ldc_w 'y_pos'
    //   2616: aload_1
    //   2617: invokevirtual m_20186_ : ()D
    //   2620: dload #35
    //   2622: invokestatic sin : (D)D
    //   2625: ldc2_w -1.0
    //   2628: dmul
    //   2629: dload #7
    //   2631: dmul
    //   2632: dadd
    //   2633: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2636: aload_1
    //   2637: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2640: ldc_w 'z_pos'
    //   2643: aload_1
    //   2644: invokevirtual m_20189_ : ()D
    //   2647: dload #17
    //   2649: invokestatic sin : (D)D
    //   2652: dload #35
    //   2654: invokestatic cos : (D)D
    //   2657: dmul
    //   2658: dload #7
    //   2660: dmul
    //   2661: dadd
    //   2662: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2665: aload_1
    //   2666: new net/minecraft/world/phys/Vec3
    //   2669: dup
    //   2670: dconst_0
    //   2671: dconst_0
    //   2672: dconst_0
    //   2673: invokespecial <init> : (DDD)V
    //   2676: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   2679: aload_1
    //   2680: instanceof net/minecraft/world/entity/LivingEntity
    //   2683: ifeq -> 2701
    //   2686: aload_1
    //   2687: checkcast net/minecraft/world/entity/LivingEntity
    //   2690: astore #37
    //   2692: aload #37
    //   2694: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   2697: iconst_1
    //   2698: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   2701: aload_1
    //   2702: instanceof net/minecraft/world/entity/LivingEntity
    //   2705: ifeq -> 2754
    //   2708: aload_1
    //   2709: checkcast net/minecraft/world/entity/LivingEntity
    //   2712: astore #37
    //   2714: aload #37
    //   2716: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2719: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   2722: invokevirtual get : ()Ljava/lang/Object;
    //   2725: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2728: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2731: ifeq -> 2754
    //   2734: aload #37
    //   2736: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   2739: invokevirtual get : ()Ljava/lang/Object;
    //   2742: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2745: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2748: ldc2_w 4.0
    //   2751: invokevirtual m_22100_ : (D)V
    //   2754: aload_1
    //   2755: instanceof net/minecraft/world/entity/LivingEntity
    //   2758: ifeq -> 2805
    //   2761: aload_1
    //   2762: checkcast net/minecraft/world/entity/LivingEntity
    //   2765: astore #37
    //   2767: aload #37
    //   2769: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2772: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   2775: invokevirtual get : ()Ljava/lang/Object;
    //   2778: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2781: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2784: ifeq -> 2805
    //   2787: aload #37
    //   2789: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   2792: invokevirtual get : ()Ljava/lang/Object;
    //   2795: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2798: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2801: dconst_0
    //   2802: invokevirtual m_22100_ : (D)V
    //   2805: aload_0
    //   2806: aload_1
    //   2807: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   2810: goto -> 2839
    //   2813: aload_1
    //   2814: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2817: ldc 'cnt1'
    //   2819: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2822: ldc2_w 80.0
    //   2825: dcmpl
    //   2826: ifle -> 2839
    //   2829: aload_1
    //   2830: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2833: ldc 'skill'
    //   2835: dconst_0
    //   2836: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2839: aload_1
    //   2840: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2843: ldc_w 'cnt4'
    //   2846: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2849: dconst_0
    //   2850: dcmpl
    //   2851: ifle -> 5649
    //   2854: aload_1
    //   2855: instanceof net/minecraft/world/entity/player/Player
    //   2858: ifeq -> 2875
    //   2861: aload_1
    //   2862: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2865: ldc 'cnt1'
    //   2867: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2870: dconst_1
    //   2871: dcmpl
    //   2872: ifne -> 2984
    //   2875: aload_1
    //   2876: instanceof net/minecraft/world/entity/LivingEntity
    //   2879: ifeq -> 2928
    //   2882: aload_1
    //   2883: checkcast net/minecraft/world/entity/LivingEntity
    //   2886: astore #37
    //   2888: aload #37
    //   2890: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2893: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   2896: invokevirtual get : ()Ljava/lang/Object;
    //   2899: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2902: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2905: ifeq -> 2928
    //   2908: aload #37
    //   2910: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   2913: invokevirtual get : ()Ljava/lang/Object;
    //   2916: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2919: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2922: ldc2_w 4.0
    //   2925: invokevirtual m_22100_ : (D)V
    //   2928: aload_1
    //   2929: instanceof net/minecraft/world/entity/LivingEntity
    //   2932: ifeq -> 2979
    //   2935: aload_1
    //   2936: checkcast net/minecraft/world/entity/LivingEntity
    //   2939: astore #37
    //   2941: aload #37
    //   2943: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2946: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   2949: invokevirtual get : ()Ljava/lang/Object;
    //   2952: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2955: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2958: ifeq -> 2979
    //   2961: aload #37
    //   2963: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   2966: invokevirtual get : ()Ljava/lang/Object;
    //   2969: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2972: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2975: dconst_0
    //   2976: invokevirtual m_22100_ : (D)V
    //   2979: aload_0
    //   2980: aload_1
    //   2981: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   2984: aload_1
    //   2985: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2988: ldc_w 'x_pos'
    //   2991: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2994: dstore #13
    //   2996: aload_1
    //   2997: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3000: ldc_w 'y_pos'
    //   3003: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3006: dstore #33
    //   3008: aload_1
    //   3009: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3012: ldc_w 'z_pos'
    //   3015: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3018: dstore #15
    //   3020: aload_1
    //   3021: instanceof net/minecraft/world/entity/LivingEntity
    //   3024: ifeq -> 3065
    //   3027: aload_1
    //   3028: checkcast net/minecraft/world/entity/LivingEntity
    //   3031: astore #37
    //   3033: aload #37
    //   3035: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3038: invokevirtual m_5776_ : ()Z
    //   3041: ifne -> 3065
    //   3044: aload #37
    //   3046: new net/minecraft/world/effect/MobEffectInstance
    //   3049: dup
    //   3050: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   3053: iconst_2
    //   3054: bipush #9
    //   3056: iconst_0
    //   3057: iconst_0
    //   3058: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   3061: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   3064: pop
    //   3065: aload_1
    //   3066: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3069: ldc 'cnt1'
    //   3071: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3074: dconst_1
    //   3075: dcmpl
    //   3076: ifne -> 3122
    //   3079: aload_0
    //   3080: instanceof net/minecraft/server/level/ServerLevel
    //   3083: ifeq -> 3122
    //   3086: aload_0
    //   3087: checkcast net/minecraft/server/level/ServerLevel
    //   3090: astore #37
    //   3092: aload #37
    //   3094: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_NANAMI_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   3097: invokevirtual get : ()Ljava/lang/Object;
    //   3100: checkcast net/minecraft/core/particles/SimpleParticleType
    //   3103: dload #13
    //   3105: dload #33
    //   3107: ldc2_w 0.5
    //   3110: dadd
    //   3111: dload #15
    //   3113: iconst_1
    //   3114: dconst_0
    //   3115: dconst_0
    //   3116: dconst_0
    //   3117: dconst_0
    //   3118: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   3121: pop
    //   3122: aload_1
    //   3123: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3126: ldc 'cnt1'
    //   3128: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3131: ldc2_w 5.0
    //   3134: dcmpg
    //   3135: ifge -> 4010
    //   3138: aload_1
    //   3139: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3142: ldc 'cnt1'
    //   3144: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3147: ldc2_w 3.0
    //   3150: dcmpg
    //   3151: ifgt -> 3614
    //   3154: aload_0
    //   3155: instanceof net/minecraft/world/level/Level
    //   3158: ifeq -> 3265
    //   3161: aload_0
    //   3162: checkcast net/minecraft/world/level/Level
    //   3165: astore #37
    //   3167: aload #37
    //   3169: invokevirtual m_5776_ : ()Z
    //   3172: ifne -> 3223
    //   3175: aload #37
    //   3177: aconst_null
    //   3178: dload #13
    //   3180: dload #33
    //   3182: dload #15
    //   3184: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3187: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3190: new net/minecraft/resources/ResourceLocation
    //   3193: dup
    //   3194: ldc_w 'entity.lightning_bolt.impact'
    //   3197: invokespecial <init> : (Ljava/lang/String;)V
    //   3200: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3205: checkcast net/minecraft/sounds/SoundEvent
    //   3208: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3211: dload #11
    //   3213: d2f
    //   3214: ldc_w 0.75
    //   3217: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   3220: goto -> 3265
    //   3223: aload #37
    //   3225: dload #13
    //   3227: dload #33
    //   3229: dload #15
    //   3231: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3234: new net/minecraft/resources/ResourceLocation
    //   3237: dup
    //   3238: ldc_w 'entity.lightning_bolt.impact'
    //   3241: invokespecial <init> : (Ljava/lang/String;)V
    //   3244: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3249: checkcast net/minecraft/sounds/SoundEvent
    //   3252: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3255: dload #11
    //   3257: d2f
    //   3258: ldc_w 0.75
    //   3261: iconst_0
    //   3262: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   3265: aload_0
    //   3266: instanceof net/minecraft/world/level/Level
    //   3269: ifeq -> 3376
    //   3272: aload_0
    //   3273: checkcast net/minecraft/world/level/Level
    //   3276: astore #37
    //   3278: aload #37
    //   3280: invokevirtual m_5776_ : ()Z
    //   3283: ifne -> 3334
    //   3286: aload #37
    //   3288: aconst_null
    //   3289: dload #13
    //   3291: dload #33
    //   3293: dload #15
    //   3295: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3298: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3301: new net/minecraft/resources/ResourceLocation
    //   3304: dup
    //   3305: ldc_w 'entity.lightning_bolt.impact'
    //   3308: invokespecial <init> : (Ljava/lang/String;)V
    //   3311: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3316: checkcast net/minecraft/sounds/SoundEvent
    //   3319: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3322: dload #11
    //   3324: d2f
    //   3325: ldc_w 1.25
    //   3328: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   3331: goto -> 3376
    //   3334: aload #37
    //   3336: dload #13
    //   3338: dload #33
    //   3340: dload #15
    //   3342: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3345: new net/minecraft/resources/ResourceLocation
    //   3348: dup
    //   3349: ldc_w 'entity.lightning_bolt.impact'
    //   3352: invokespecial <init> : (Ljava/lang/String;)V
    //   3355: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3360: checkcast net/minecraft/sounds/SoundEvent
    //   3363: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3366: dload #11
    //   3368: d2f
    //   3369: ldc_w 1.25
    //   3372: iconst_0
    //   3373: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   3376: aload_1
    //   3377: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3380: ldc 'cnt1'
    //   3382: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3385: ldc2_w 2.0
    //   3388: dcmpg
    //   3389: ifgt -> 3614
    //   3392: aload_0
    //   3393: instanceof net/minecraft/world/level/Level
    //   3396: ifeq -> 3503
    //   3399: aload_0
    //   3400: checkcast net/minecraft/world/level/Level
    //   3403: astore #37
    //   3405: aload #37
    //   3407: invokevirtual m_5776_ : ()Z
    //   3410: ifne -> 3461
    //   3413: aload #37
    //   3415: aconst_null
    //   3416: dload #13
    //   3418: dload #33
    //   3420: dload #15
    //   3422: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3425: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3428: new net/minecraft/resources/ResourceLocation
    //   3431: dup
    //   3432: ldc_w 'entity.zombie.break_wooden_door'
    //   3435: invokespecial <init> : (Ljava/lang/String;)V
    //   3438: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3443: checkcast net/minecraft/sounds/SoundEvent
    //   3446: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3449: dload #11
    //   3451: d2f
    //   3452: ldc_w 0.5
    //   3455: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   3458: goto -> 3503
    //   3461: aload #37
    //   3463: dload #13
    //   3465: dload #33
    //   3467: dload #15
    //   3469: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3472: new net/minecraft/resources/ResourceLocation
    //   3475: dup
    //   3476: ldc_w 'entity.zombie.break_wooden_door'
    //   3479: invokespecial <init> : (Ljava/lang/String;)V
    //   3482: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3487: checkcast net/minecraft/sounds/SoundEvent
    //   3490: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3493: dload #11
    //   3495: d2f
    //   3496: ldc_w 0.5
    //   3499: iconst_0
    //   3500: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   3503: aload_0
    //   3504: instanceof net/minecraft/world/level/Level
    //   3507: ifeq -> 3614
    //   3510: aload_0
    //   3511: checkcast net/minecraft/world/level/Level
    //   3514: astore #37
    //   3516: aload #37
    //   3518: invokevirtual m_5776_ : ()Z
    //   3521: ifne -> 3572
    //   3524: aload #37
    //   3526: aconst_null
    //   3527: dload #13
    //   3529: dload #33
    //   3531: dload #15
    //   3533: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   3536: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3539: new net/minecraft/resources/ResourceLocation
    //   3542: dup
    //   3543: ldc_w 'entity.zombie.break_wooden_door'
    //   3546: invokespecial <init> : (Ljava/lang/String;)V
    //   3549: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3554: checkcast net/minecraft/sounds/SoundEvent
    //   3557: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3560: dload #11
    //   3562: d2f
    //   3563: ldc_w 0.75
    //   3566: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   3569: goto -> 3614
    //   3572: aload #37
    //   3574: dload #13
    //   3576: dload #33
    //   3578: dload #15
    //   3580: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   3583: new net/minecraft/resources/ResourceLocation
    //   3586: dup
    //   3587: ldc_w 'entity.zombie.break_wooden_door'
    //   3590: invokespecial <init> : (Ljava/lang/String;)V
    //   3593: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   3598: checkcast net/minecraft/sounds/SoundEvent
    //   3601: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   3604: dload #11
    //   3606: d2f
    //   3607: ldc_w 0.75
    //   3610: iconst_0
    //   3611: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   3614: aload_1
    //   3615: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3618: ldc 'cnt1'
    //   3620: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3623: ldc2_w 5.0
    //   3626: dcmpg
    //   3627: ifge -> 3857
    //   3630: aload_1
    //   3631: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3634: ldc_w 'y_knockback'
    //   3637: ldc2_w 0.5
    //   3640: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3643: aload_1
    //   3644: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3647: ldc 'cnt6'
    //   3649: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3652: dstore #27
    //   3654: aload_1
    //   3655: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3658: ldc 'cnt6'
    //   3660: ldc2_w -1.0
    //   3663: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3666: aload_1
    //   3667: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3670: ldc 'Damage'
    //   3672: ldc2_w 35.0
    //   3675: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3678: aload_1
    //   3679: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3682: ldc_w 'knockback'
    //   3685: dconst_1
    //   3686: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3689: aload_1
    //   3690: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3693: ldc_w 'Range'
    //   3696: ldc2_w 5.0
    //   3699: dload #11
    //   3701: dmul
    //   3702: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3705: aload_1
    //   3706: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3709: ldc_w 'attack'
    //   3712: iconst_1
    //   3713: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3716: aload_0
    //   3717: dload #13
    //   3719: dload #33
    //   3721: dload #15
    //   3723: aload_1
    //   3724: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   3727: aload_1
    //   3728: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3731: ldc 'Damage'
    //   3733: ldc2_w 24.0
    //   3736: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3739: aload_1
    //   3740: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3743: ldc_w 'knockback'
    //   3746: dconst_1
    //   3747: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3750: aload_1
    //   3751: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3754: ldc_w 'Range'
    //   3757: ldc2_w 10.0
    //   3760: dload #11
    //   3762: dmul
    //   3763: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3766: aload_1
    //   3767: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3770: ldc_w 'attack'
    //   3773: iconst_1
    //   3774: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3777: aload_0
    //   3778: dload #13
    //   3780: dload #33
    //   3782: dload #15
    //   3784: aload_1
    //   3785: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   3788: aload_1
    //   3789: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3792: ldc 'cnt6'
    //   3794: dload #27
    //   3796: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3799: aload_1
    //   3800: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3803: ldc_w 'BlockDamage'
    //   3806: ldc2_w 6.0
    //   3809: dload #5
    //   3811: ldc2_w 16.0
    //   3814: ddiv
    //   3815: dadd
    //   3816: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3819: aload_1
    //   3820: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3823: ldc_w 'BlockRange'
    //   3826: ldc2_w 10.0
    //   3829: dload #11
    //   3831: dmul
    //   3832: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3835: aload_1
    //   3836: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3839: ldc_w 'noParticle'
    //   3842: iconst_1
    //   3843: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3846: aload_0
    //   3847: dload #13
    //   3849: dload #33
    //   3851: dload #15
    //   3853: aload_1
    //   3854: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   3857: iconst_0
    //   3858: istore #37
    //   3860: iload #37
    //   3862: ldc2_w 24.0
    //   3865: dload #11
    //   3867: dmul
    //   3868: d2i
    //   3869: if_icmpge -> 3939
    //   3872: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   3875: dconst_0
    //   3876: ldc2_w 20.0
    //   3879: dload #11
    //   3881: dmul
    //   3882: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   3885: dstore #7
    //   3887: aload_0
    //   3888: dconst_1
    //   3889: ldc2_w 90.0
    //   3892: dload #7
    //   3894: dload #7
    //   3896: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   3899: dconst_0
    //   3900: ldc2_w 4.0
    //   3903: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   3906: dload #13
    //   3908: dload #13
    //   3910: dconst_0
    //   3911: dadd
    //   3912: dload #33
    //   3914: dconst_1
    //   3915: dsub
    //   3916: dload #33
    //   3918: dconst_0
    //   3919: dadd
    //   3920: dconst_0
    //   3921: dload #15
    //   3923: dload #15
    //   3925: dconst_0
    //   3926: dadd
    //   3927: ldc_w 'jujutsucraft:particle_curse_power_blue'
    //   3930: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   3933: iinc #37, 1
    //   3936: goto -> 3860
    //   3939: iconst_0
    //   3940: istore #37
    //   3942: iload #37
    //   3944: ldc2_w 8.0
    //   3947: dload #11
    //   3949: dmul
    //   3950: d2i
    //   3951: if_icmpge -> 4010
    //   3954: aload_0
    //   3955: dconst_1
    //   3956: ldc2_w 90.0
    //   3959: dconst_0
    //   3960: ldc2_w 2.0
    //   3963: ldc2_w 4.0
    //   3966: dload #13
    //   3968: dload #13
    //   3970: dconst_0
    //   3971: dadd
    //   3972: dload #33
    //   3974: dconst_1
    //   3975: dsub
    //   3976: dload #33
    //   3978: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   3981: ldc2_w -1.0
    //   3984: ldc2_w -0.5
    //   3987: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   3990: dadd
    //   3991: dconst_0
    //   3992: dload #15
    //   3994: dload #15
    //   3996: dconst_0
    //   3997: dadd
    //   3998: ldc_w 'jujutsucraft:particle_curse_power_blue'
    //   4001: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   4004: iinc #37, 1
    //   4007: goto -> 3942
    //   4010: iconst_0
    //   4011: istore #37
    //   4013: iload #37
    //   4015: ldc2_w 24.0
    //   4018: dload #11
    //   4020: dmul
    //   4021: d2i
    //   4022: if_icmpge -> 4092
    //   4025: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   4028: dconst_0
    //   4029: ldc2_w 20.0
    //   4032: dload #11
    //   4034: dmul
    //   4035: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   4038: dstore #7
    //   4040: aload_0
    //   4041: dconst_1
    //   4042: ldc2_w 90.0
    //   4045: dload #7
    //   4047: dload #7
    //   4049: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   4052: dconst_0
    //   4053: ldc2_w 10.0
    //   4056: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   4059: dload #13
    //   4061: dload #13
    //   4063: dconst_0
    //   4064: dadd
    //   4065: dload #33
    //   4067: dconst_1
    //   4068: dsub
    //   4069: dload #33
    //   4071: dconst_0
    //   4072: dadd
    //   4073: dconst_0
    //   4074: dload #15
    //   4076: dload #15
    //   4078: dconst_0
    //   4079: dadd
    //   4080: ldc_w 'minecraft:crit'
    //   4083: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   4086: iinc #37, 1
    //   4089: goto -> 4013
    //   4092: iconst_0
    //   4093: istore #37
    //   4095: iload #37
    //   4097: ldc2_w 8.0
    //   4100: dload #11
    //   4102: dmul
    //   4103: d2i
    //   4104: if_icmpge -> 4163
    //   4107: aload_0
    //   4108: dconst_1
    //   4109: ldc2_w 90.0
    //   4112: dconst_0
    //   4113: ldc2_w 2.0
    //   4116: ldc2_w 8.0
    //   4119: dload #13
    //   4121: dload #13
    //   4123: dconst_0
    //   4124: dadd
    //   4125: dload #33
    //   4127: ldc2_w -1.0
    //   4130: dadd
    //   4131: dload #33
    //   4133: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   4136: ldc2_w -1.0
    //   4139: dconst_0
    //   4140: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   4143: dadd
    //   4144: dconst_0
    //   4145: dload #15
    //   4147: dload #15
    //   4149: dconst_0
    //   4150: dadd
    //   4151: ldc_w 'minecraft:crit'
    //   4154: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   4157: iinc #37, 1
    //   4160: goto -> 4095
    //   4163: aload_1
    //   4164: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4167: ldc 'cnt1'
    //   4169: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4172: ldc2_w 20.0
    //   4175: dcmpl
    //   4176: iflt -> 5623
    //   4179: iconst_0
    //   4180: istore #37
    //   4182: iload #37
    //   4184: ldc2_w 8.0
    //   4187: dload #11
    //   4189: dmul
    //   4190: d2i
    //   4191: if_icmpge -> 4290
    //   4194: aload_0
    //   4195: dconst_1
    //   4196: ldc2_w 90.0
    //   4199: dconst_0
    //   4200: ldc2_w 2.0
    //   4203: ldc2_w 16.0
    //   4206: dload #13
    //   4208: dload #13
    //   4210: dconst_0
    //   4211: dadd
    //   4212: dload #33
    //   4214: dload #33
    //   4216: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   4219: dconst_0
    //   4220: dconst_1
    //   4221: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   4224: dadd
    //   4225: dconst_0
    //   4226: dload #15
    //   4228: dload #15
    //   4230: dconst_0
    //   4231: dadd
    //   4232: ldc_w 'minecraft:crit'
    //   4235: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   4238: aload_0
    //   4239: dconst_1
    //   4240: ldc2_w 90.0
    //   4243: dconst_0
    //   4244: ldc2_w 2.0
    //   4247: ldc2_w 8.0
    //   4250: dload #13
    //   4252: dload #13
    //   4254: dconst_0
    //   4255: dadd
    //   4256: dload #33
    //   4258: dload #33
    //   4260: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   4263: dconst_0
    //   4264: ldc2_w 0.5
    //   4267: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   4270: dadd
    //   4271: dconst_0
    //   4272: dload #15
    //   4274: dload #15
    //   4276: dconst_0
    //   4277: dadd
    //   4278: ldc_w 'jujutsucraft:particle_curse_power_blue'
    //   4281: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   4284: iinc #37, 1
    //   4287: goto -> 4182
    //   4290: aload_1
    //   4291: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4294: ldc 'cnt1'
    //   4296: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4299: ldc2_w 20.0
    //   4302: dcmpl
    //   4303: ifne -> 5623
    //   4306: aload_0
    //   4307: instanceof net/minecraft/world/level/Level
    //   4310: ifeq -> 4425
    //   4313: aload_0
    //   4314: checkcast net/minecraft/world/level/Level
    //   4317: astore #37
    //   4319: aload #37
    //   4321: invokevirtual m_5776_ : ()Z
    //   4324: ifne -> 4379
    //   4327: aload #37
    //   4329: aconst_null
    //   4330: dload #13
    //   4332: dload #33
    //   4334: dload #15
    //   4336: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   4339: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   4342: new net/minecraft/resources/ResourceLocation
    //   4345: dup
    //   4346: ldc_w 'entity.lightning_bolt.impact'
    //   4349: invokespecial <init> : (Ljava/lang/String;)V
    //   4352: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   4357: checkcast net/minecraft/sounds/SoundEvent
    //   4360: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   4363: dload #11
    //   4365: ldc2_w 2.0
    //   4368: dmul
    //   4369: d2f
    //   4370: ldc_w 0.75
    //   4373: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   4376: goto -> 4425
    //   4379: aload #37
    //   4381: dload #13
    //   4383: dload #33
    //   4385: dload #15
    //   4387: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   4390: new net/minecraft/resources/ResourceLocation
    //   4393: dup
    //   4394: ldc_w 'entity.lightning_bolt.impact'
    //   4397: invokespecial <init> : (Ljava/lang/String;)V
    //   4400: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   4405: checkcast net/minecraft/sounds/SoundEvent
    //   4408: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   4411: dload #11
    //   4413: ldc2_w 2.0
    //   4416: dmul
    //   4417: d2f
    //   4418: ldc_w 0.75
    //   4421: iconst_0
    //   4422: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   4425: aload_0
    //   4426: instanceof net/minecraft/world/level/Level
    //   4429: ifeq -> 4544
    //   4432: aload_0
    //   4433: checkcast net/minecraft/world/level/Level
    //   4436: astore #37
    //   4438: aload #37
    //   4440: invokevirtual m_5776_ : ()Z
    //   4443: ifne -> 4498
    //   4446: aload #37
    //   4448: aconst_null
    //   4449: dload #13
    //   4451: dload #33
    //   4453: dload #15
    //   4455: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   4458: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   4461: new net/minecraft/resources/ResourceLocation
    //   4464: dup
    //   4465: ldc_w 'entity.lightning_bolt.impact'
    //   4468: invokespecial <init> : (Ljava/lang/String;)V
    //   4471: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   4476: checkcast net/minecraft/sounds/SoundEvent
    //   4479: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   4482: dload #11
    //   4484: ldc2_w 2.0
    //   4487: dmul
    //   4488: d2f
    //   4489: ldc_w 1.25
    //   4492: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   4495: goto -> 4544
    //   4498: aload #37
    //   4500: dload #13
    //   4502: dload #33
    //   4504: dload #15
    //   4506: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   4509: new net/minecraft/resources/ResourceLocation
    //   4512: dup
    //   4513: ldc_w 'entity.lightning_bolt.impact'
    //   4516: invokespecial <init> : (Ljava/lang/String;)V
    //   4519: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   4524: checkcast net/minecraft/sounds/SoundEvent
    //   4527: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   4530: dload #11
    //   4532: ldc2_w 2.0
    //   4535: dmul
    //   4536: d2f
    //   4537: ldc_w 1.25
    //   4540: iconst_0
    //   4541: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   4544: aload_0
    //   4545: instanceof net/minecraft/world/level/Level
    //   4548: ifeq -> 4663
    //   4551: aload_0
    //   4552: checkcast net/minecraft/world/level/Level
    //   4555: astore #37
    //   4557: aload #37
    //   4559: invokevirtual m_5776_ : ()Z
    //   4562: ifne -> 4617
    //   4565: aload #37
    //   4567: aconst_null
    //   4568: dload #13
    //   4570: dload #33
    //   4572: dload #15
    //   4574: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   4577: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   4580: new net/minecraft/resources/ResourceLocation
    //   4583: dup
    //   4584: ldc_w 'entity.lightning_bolt.thunder'
    //   4587: invokespecial <init> : (Ljava/lang/String;)V
    //   4590: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   4595: checkcast net/minecraft/sounds/SoundEvent
    //   4598: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   4601: dload #11
    //   4603: ldc2_w 2.0
    //   4606: dmul
    //   4607: d2f
    //   4608: ldc_w 0.75
    //   4611: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   4614: goto -> 4663
    //   4617: aload #37
    //   4619: dload #13
    //   4621: dload #33
    //   4623: dload #15
    //   4625: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   4628: new net/minecraft/resources/ResourceLocation
    //   4631: dup
    //   4632: ldc_w 'entity.lightning_bolt.thunder'
    //   4635: invokespecial <init> : (Ljava/lang/String;)V
    //   4638: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   4643: checkcast net/minecraft/sounds/SoundEvent
    //   4646: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   4649: dload #11
    //   4651: ldc2_w 2.0
    //   4654: dmul
    //   4655: d2f
    //   4656: ldc_w 0.75
    //   4659: iconst_0
    //   4660: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   4663: aload_0
    //   4664: instanceof net/minecraft/world/level/Level
    //   4667: ifeq -> 4782
    //   4670: aload_0
    //   4671: checkcast net/minecraft/world/level/Level
    //   4674: astore #37
    //   4676: aload #37
    //   4678: invokevirtual m_5776_ : ()Z
    //   4681: ifne -> 4736
    //   4684: aload #37
    //   4686: aconst_null
    //   4687: dload #13
    //   4689: dload #33
    //   4691: dload #15
    //   4693: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   4696: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   4699: new net/minecraft/resources/ResourceLocation
    //   4702: dup
    //   4703: ldc_w 'entity.lightning_bolt.thunder'
    //   4706: invokespecial <init> : (Ljava/lang/String;)V
    //   4709: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   4714: checkcast net/minecraft/sounds/SoundEvent
    //   4717: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   4720: dload #11
    //   4722: ldc2_w 2.0
    //   4725: dmul
    //   4726: d2f
    //   4727: ldc_w 1.25
    //   4730: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   4733: goto -> 4782
    //   4736: aload #37
    //   4738: dload #13
    //   4740: dload #33
    //   4742: dload #15
    //   4744: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   4747: new net/minecraft/resources/ResourceLocation
    //   4750: dup
    //   4751: ldc_w 'entity.lightning_bolt.thunder'
    //   4754: invokespecial <init> : (Ljava/lang/String;)V
    //   4757: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   4762: checkcast net/minecraft/sounds/SoundEvent
    //   4765: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   4768: dload #11
    //   4770: ldc2_w 2.0
    //   4773: dmul
    //   4774: d2f
    //   4775: ldc_w 1.25
    //   4778: iconst_0
    //   4779: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   4782: aload_1
    //   4783: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4786: ldc_w 'BlockDamage'
    //   4789: ldc2_w 0.33
    //   4792: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4795: aload_1
    //   4796: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4799: ldc_w 'BlockRange'
    //   4802: dload #5
    //   4804: dconst_1
    //   4805: dmul
    //   4806: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4809: aload_1
    //   4810: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4813: ldc_w 'noParticle'
    //   4816: iconst_1
    //   4817: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   4820: aload_0
    //   4821: dload #13
    //   4823: dload #33
    //   4825: dload #15
    //   4827: aload_1
    //   4828: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   4831: iconst_0
    //   4832: istore #37
    //   4834: iload #37
    //   4836: ldc2_w 64.0
    //   4839: dload #11
    //   4841: dmul
    //   4842: d2i
    //   4843: if_icmpge -> 4931
    //   4846: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   4849: dconst_0
    //   4850: ldc2_w 20.0
    //   4853: dload #11
    //   4855: dmul
    //   4856: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   4859: dstore #7
    //   4861: aload_0
    //   4862: dconst_1
    //   4863: ldc2_w 90.0
    //   4866: dload #7
    //   4868: dload #7
    //   4870: dload #7
    //   4872: dmul
    //   4873: dconst_0
    //   4874: dload #13
    //   4876: dload #13
    //   4878: dconst_0
    //   4879: dadd
    //   4880: dload #33
    //   4882: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   4885: dconst_0
    //   4886: ldc2_w 5.0
    //   4889: dload #11
    //   4891: dmul
    //   4892: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   4895: dadd
    //   4896: dload #33
    //   4898: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   4901: dconst_0
    //   4902: ldc2_w 5.0
    //   4905: dload #11
    //   4907: dmul
    //   4908: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   4911: dadd
    //   4912: dconst_0
    //   4913: dload #15
    //   4915: dload #15
    //   4917: dconst_0
    //   4918: dadd
    //   4919: ldc_w 'explosion'
    //   4922: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   4925: iinc #37, 1
    //   4928: goto -> 4834
    //   4931: iconst_0
    //   4932: istore #37
    //   4934: iload #37
    //   4936: ldc2_w 64.0
    //   4939: dload #11
    //   4941: dmul
    //   4942: d2i
    //   4943: if_icmpge -> 5016
    //   4946: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   4949: dconst_0
    //   4950: ldc2_w 20.0
    //   4953: dload #11
    //   4955: dmul
    //   4956: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   4959: dstore #7
    //   4961: aload_0
    //   4962: dconst_1
    //   4963: ldc2_w 90.0
    //   4966: dload #7
    //   4968: dload #7
    //   4970: dload #7
    //   4972: dmul
    //   4973: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   4976: dconst_0
    //   4977: ldc2_w 16.0
    //   4980: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   4983: dload #13
    //   4985: dload #13
    //   4987: dconst_0
    //   4988: dadd
    //   4989: dload #33
    //   4991: dconst_1
    //   4992: dsub
    //   4993: dload #33
    //   4995: dconst_0
    //   4996: dadd
    //   4997: dconst_0
    //   4998: dload #15
    //   5000: dload #15
    //   5002: dconst_0
    //   5003: dadd
    //   5004: ldc_w 'jujutsucraft:particle_curse_power_blue'
    //   5007: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   5010: iinc #37, 1
    //   5013: goto -> 4934
    //   5016: bipush #20
    //   5018: aload_1
    //   5019: instanceof net/minecraft/world/entity/LivingEntity
    //   5022: ifeq -> 5056
    //   5025: aload_1
    //   5026: checkcast net/minecraft/world/entity/LivingEntity
    //   5029: astore #37
    //   5031: aload #37
    //   5033: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   5036: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   5039: ifeq -> 5056
    //   5042: aload #37
    //   5044: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   5047: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   5050: invokevirtual m_19564_ : ()I
    //   5053: goto -> 5057
    //   5056: iconst_0
    //   5057: iconst_4
    //   5058: imul
    //   5059: iadd
    //   5060: i2d
    //   5061: dstore #9
    //   5063: iconst_0
    //   5064: istore #37
    //   5066: iload #37
    //   5068: bipush #15
    //   5070: if_icmpge -> 5623
    //   5073: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   5076: fconst_2
    //   5077: aload_1
    //   5078: invokevirtual m_20205_ : ()F
    //   5081: fadd
    //   5082: f2d
    //   5083: ldc2_w 20.0
    //   5086: dload #11
    //   5088: dmul
    //   5089: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   5092: dstore #7
    //   5094: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   5097: ldc2_w -360.0
    //   5100: ldc2_w 360.0
    //   5103: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   5106: dstore #29
    //   5108: aload_1
    //   5109: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5112: ldc_w 'x_pos'
    //   5115: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   5118: dload #29
    //   5120: invokestatic cos : (D)D
    //   5123: dload #7
    //   5125: dmul
    //   5126: dadd
    //   5127: dstore #13
    //   5129: aload_1
    //   5130: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5133: ldc_w 'y_pos'
    //   5136: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   5139: dstore #33
    //   5141: aload_1
    //   5142: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5145: ldc_w 'z_pos'
    //   5148: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   5151: dload #29
    //   5153: invokestatic sin : (D)D
    //   5156: dload #7
    //   5158: dmul
    //   5159: dadd
    //   5160: dstore #15
    //   5162: iconst_0
    //   5163: istore_3
    //   5164: aload_0
    //   5165: dload #13
    //   5167: dload #33
    //   5169: dload #15
    //   5171: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   5174: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   5179: invokevirtual m_60815_ : ()Z
    //   5182: ifeq -> 5256
    //   5185: aload_1
    //   5186: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5189: ldc_w 'y_pos'
    //   5192: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   5195: dstore #33
    //   5197: iconst_0
    //   5198: istore #38
    //   5200: iload #38
    //   5202: dload #7
    //   5204: ldc2_w 2.0
    //   5207: dmul
    //   5208: invokestatic round : (D)J
    //   5211: l2i
    //   5212: if_icmpge -> 5253
    //   5215: dload #33
    //   5217: dconst_1
    //   5218: dadd
    //   5219: dstore #33
    //   5221: aload_0
    //   5222: dload #13
    //   5224: dload #33
    //   5226: dload #15
    //   5228: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   5231: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   5236: invokevirtual m_60815_ : ()Z
    //   5239: ifne -> 5247
    //   5242: iconst_1
    //   5243: istore_3
    //   5244: goto -> 5253
    //   5247: iinc #38, 1
    //   5250: goto -> 5200
    //   5253: goto -> 5354
    //   5256: aload_0
    //   5257: dload #13
    //   5259: dload #33
    //   5261: dconst_1
    //   5262: dsub
    //   5263: dload #15
    //   5265: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   5268: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   5273: invokevirtual m_60815_ : ()Z
    //   5276: ifne -> 5352
    //   5279: aload_1
    //   5280: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5283: ldc_w 'y_pos'
    //   5286: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   5289: dstore #33
    //   5291: iconst_0
    //   5292: istore #38
    //   5294: iload #38
    //   5296: dload #7
    //   5298: ldc2_w 2.0
    //   5301: dmul
    //   5302: invokestatic round : (D)J
    //   5305: l2i
    //   5306: if_icmpge -> 5349
    //   5309: dload #33
    //   5311: dconst_1
    //   5312: dsub
    //   5313: dstore #33
    //   5315: aload_0
    //   5316: dload #13
    //   5318: dload #33
    //   5320: dconst_1
    //   5321: dsub
    //   5322: dload #15
    //   5324: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   5327: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   5332: invokevirtual m_60815_ : ()Z
    //   5335: ifeq -> 5343
    //   5338: iconst_1
    //   5339: istore_3
    //   5340: goto -> 5349
    //   5343: iinc #38, 1
    //   5346: goto -> 5294
    //   5349: goto -> 5354
    //   5352: iconst_1
    //   5353: istore_3
    //   5354: iload_3
    //   5355: ifeq -> 5617
    //   5358: aload_0
    //   5359: instanceof net/minecraft/server/level/ServerLevel
    //   5362: ifeq -> 5617
    //   5365: aload_0
    //   5366: checkcast net/minecraft/server/level/ServerLevel
    //   5369: astore #38
    //   5371: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ROCK_FRAGMENT : Lnet/minecraftforge/registries/RegistryObject;
    //   5374: invokevirtual get : ()Ljava/lang/Object;
    //   5377: checkcast net/minecraft/world/entity/EntityType
    //   5380: aload #38
    //   5382: aconst_null
    //   5383: aconst_null
    //   5384: dload #13
    //   5386: dload #33
    //   5388: dload #15
    //   5390: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   5393: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   5396: iconst_0
    //   5397: iconst_0
    //   5398: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   5401: astore #39
    //   5403: aload #39
    //   5405: ifnull -> 5617
    //   5408: aload #39
    //   5410: aload_0
    //   5411: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   5416: invokeinterface m_188501_ : ()F
    //   5421: ldc_w 360.0
    //   5424: fmul
    //   5425: invokevirtual m_146922_ : (F)V
    //   5428: aload_1
    //   5429: aload #39
    //   5431: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   5434: aload #39
    //   5436: instanceof net/minecraft/world/entity/LivingEntity
    //   5439: ifeq -> 5476
    //   5442: aload #39
    //   5444: checkcast net/minecraft/world/entity/LivingEntity
    //   5447: astore #40
    //   5449: aload #40
    //   5451: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   5454: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   5457: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   5460: ifeq -> 5476
    //   5463: aload #40
    //   5465: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   5468: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   5471: dload #9
    //   5473: invokevirtual m_22100_ : (D)V
    //   5476: aload #39
    //   5478: instanceof net/minecraft/world/entity/LivingEntity
    //   5481: ifeq -> 5499
    //   5484: aload #39
    //   5486: checkcast net/minecraft/world/entity/LivingEntity
    //   5489: astore #40
    //   5491: aload #40
    //   5493: dload #9
    //   5495: d2f
    //   5496: invokevirtual m_21153_ : (F)V
    //   5499: aload #39
    //   5501: new net/minecraft/world/phys/Vec3
    //   5504: dup
    //   5505: invokestatic random : ()D
    //   5508: ldc2_w 0.5
    //   5511: dsub
    //   5512: ldc2_w 3.0
    //   5515: dmul
    //   5516: invokestatic random : ()D
    //   5519: ldc2_w 1.5
    //   5522: dmul
    //   5523: ldc2_w 0.75
    //   5526: dadd
    //   5527: dload #21
    //   5529: dmul
    //   5530: invokestatic random : ()D
    //   5533: ldc2_w 0.5
    //   5536: dsub
    //   5537: ldc2_w 3.0
    //   5540: dmul
    //   5541: invokespecial <init> : (DDD)V
    //   5544: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   5547: aload #39
    //   5549: instanceof net/minecraft/world/entity/LivingEntity
    //   5552: ifeq -> 5609
    //   5555: aload #39
    //   5557: checkcast net/minecraft/world/entity/LivingEntity
    //   5560: astore #40
    //   5562: aload #40
    //   5564: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   5567: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   5570: invokevirtual get : ()Ljava/lang/Object;
    //   5573: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   5576: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   5579: ifeq -> 5609
    //   5582: aload #40
    //   5584: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   5587: invokevirtual get : ()Ljava/lang/Object;
    //   5590: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   5593: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   5596: invokestatic random : ()D
    //   5599: ldc2_w 1.5
    //   5602: dadd
    //   5603: dload #21
    //   5605: dmul
    //   5606: invokevirtual m_22100_ : (D)V
    //   5609: aload #38
    //   5611: aload #39
    //   5613: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   5616: pop
    //   5617: iinc #37, 1
    //   5620: goto -> 5066
    //   5623: aload_1
    //   5624: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5627: ldc 'cnt1'
    //   5629: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   5632: ldc2_w 30.0
    //   5635: dcmpl
    //   5636: ifle -> 5649
    //   5639: aload_1
    //   5640: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5643: ldc 'skill'
    //   5645: dconst_0
    //   5646: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   5649: aload_1
    //   5650: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5653: ldc_w 'attack'
    //   5656: iconst_1
    //   5657: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   5660: aload_1
    //   5661: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5664: ldc_w 'old_x'
    //   5667: aload_1
    //   5668: invokevirtual m_20185_ : ()D
    //   5671: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   5674: aload_1
    //   5675: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5678: ldc_w 'old_y'
    //   5681: aload_1
    //   5682: invokevirtual m_20186_ : ()D
    //   5685: aload_1
    //   5686: invokevirtual m_20206_ : ()F
    //   5689: f2d
    //   5690: ldc2_w 0.5
    //   5693: dmul
    //   5694: dadd
    //   5695: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   5698: aload_1
    //   5699: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   5702: ldc_w 'old_z'
    //   5705: aload_1
    //   5706: invokevirtual m_20189_ : ()D
    //   5709: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   5712: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #38	-> 0
    //   #39	-> 4
    //   #40	-> 5
    //   #41	-> 7
    //   #42	-> 9
    //   #43	-> 12
    //   #44	-> 15
    //   #45	-> 18
    //   #46	-> 21
    //   #47	-> 24
    //   #48	-> 27
    //   #49	-> 30
    //   #50	-> 33
    //   #51	-> 36
    //   #52	-> 39
    //   #53	-> 42
    //   #54	-> 45
    //   #55	-> 48
    //   #56	-> 51
    //   #57	-> 54
    //   #58	-> 57
    //   #59	-> 60
    //   #60	-> 80
    //   #61	-> 97
    //   #62	-> 144
    //   #63	-> 162
    //   #64	-> 168
    //   #65	-> 184
    //   #66	-> 190
    //   #67	-> 203
    //   #68	-> 211
    //   #69	-> 235
    //   #70	-> 270
    //   #71	-> 275
    //   #72	-> 299
    //   #73	-> 313
    //   #74	-> 321
    //   #76	-> 351
    //   #77	-> 371
    //   #78	-> 385
    //   #79	-> 409
    //   #80	-> 430
    //   #81	-> 438
    //   #82	-> 448
    //   #83	-> 460
    //   #84	-> 490
    //   #87	-> 500
    //   #88	-> 516
    //   #91	-> 526
    //   #92	-> 538
    //   #93	-> 560
    //   #94	-> 576
    //   #95	-> 598
    //   #96	-> 605
    //   #97	-> 621
    //   #98	-> 633
    //   #99	-> 654
    //   #103	-> 671
    //   #104	-> 687
    //   #106	-> 698
    //   #109	-> 704
    //   #110	-> 718
    //   #111	-> 742
    //   #112	-> 764
    //   #113	-> 797
    //   #114	-> 817
    //   #115	-> 850
    //   #116	-> 868
    //   #118	-> 873
    //   #119	-> 889
    //   #120	-> 897
    //   #121	-> 904
    //   #122	-> 920
    //   #124	-> 930
    //   #125	-> 935
    //   #126	-> 945
    //   #127	-> 998
    //   #128	-> 1051
    //   #130	-> 1104
    //   #131	-> 1119
    //   #132	-> 1151
    //   #133	-> 1182
    //   #134	-> 1188
    //   #135	-> 1225
    //   #136	-> 1227
    //   #137	-> 1234
    //   #138	-> 1250
    //   #139	-> 1257
    //   #142	-> 1260
    //   #144	-> 1263
    //   #145	-> 1267
    //   #147	-> 1270
    //   #125	-> 1278
    //   #150	-> 1284
    //   #151	-> 1293
    //   #152	-> 1310
    //   #153	-> 1319
    //   #154	-> 1341
    //   #155	-> 1348
    //   #156	-> 1355
    //   #157	-> 1362
    //   #159	-> 1369
    //   #160	-> 1383
    //   #161	-> 1397
    //   #162	-> 1413
    //   #163	-> 1438
    //   #164	-> 1463
    //   #165	-> 1478
    //   #166	-> 1493
    //   #169	-> 1503
    //   #170	-> 1517
    //   #171	-> 1533
    //   #173	-> 1544
    //   #175	-> 1550
    //   #177	-> 1558
    //   #178	-> 1561
    //   #179	-> 1577
    //   #180	-> 1593
    //   #181	-> 1603
    //   #182	-> 1613
    //   #183	-> 1623
    //   #184	-> 1633
    //   #185	-> 1648
    //   #186	-> 1658
    //   #190	-> 1668
    //   #191	-> 1688
    //   #192	-> 1710
    //   #193	-> 1718
    //   #194	-> 1765
    //   #192	-> 1818
    //   #195	-> 1821
    //   #196	-> 1836
    //   #197	-> 1869
    //   #198	-> 1889
    //   #199	-> 1922
    //   #200	-> 1942
    //   #201	-> 1947
    //   #202	-> 1963
    //   #203	-> 1979
    //   #204	-> 1995
    //   #205	-> 2012
    //   #206	-> 2034
    //   #207	-> 2041
    //   #208	-> 2048
    //   #209	-> 2055
    //   #211	-> 2062
    //   #212	-> 2068
    //   #213	-> 2084
    //   #214	-> 2090
    //   #215	-> 2111
    //   #216	-> 2132
    //   #217	-> 2153
    //   #218	-> 2168
    //   #219	-> 2183
    //   #220	-> 2199
    //   #221	-> 2212
    //   #222	-> 2223
    //   #224	-> 2234
    //   #225	-> 2249
    //   #226	-> 2292
    //   #227	-> 2323
    //   #228	-> 2329
    //   #229	-> 2337
    //   #230	-> 2372
    //   #231	-> 2382
    //   #232	-> 2384
    //   #237	-> 2387
    //   #239	-> 2390
    //   #240	-> 2394
    //   #241	-> 2414
    //   #243	-> 2417
    //   #244	-> 2424
    //   #245	-> 2431
    //   #217	-> 2438
    //   #247	-> 2444
    //   #248	-> 2459
    //   #249	-> 2470
    //   #250	-> 2474
    //   #251	-> 2485
    //   #252	-> 2496
    //   #253	-> 2507
    //   #254	-> 2530
    //   #255	-> 2540
    //   #256	-> 2551
    //   #257	-> 2565
    //   #258	-> 2571
    //   #259	-> 2580
    //   #260	-> 2609
    //   #261	-> 2636
    //   #262	-> 2665
    //   #263	-> 2679
    //   #264	-> 2692
    //   #265	-> 2701
    //   #266	-> 2734
    //   #267	-> 2754
    //   #268	-> 2787
    //   #269	-> 2805
    //   #271	-> 2813
    //   #272	-> 2829
    //   #276	-> 2839
    //   #277	-> 2854
    //   #278	-> 2875
    //   #279	-> 2908
    //   #280	-> 2928
    //   #281	-> 2961
    //   #282	-> 2979
    //   #284	-> 2984
    //   #285	-> 2996
    //   #286	-> 3008
    //   #287	-> 3020
    //   #288	-> 3044
    //   #289	-> 3065
    //   #290	-> 3079
    //   #291	-> 3092
    //   #293	-> 3122
    //   #294	-> 3138
    //   #295	-> 3154
    //   #296	-> 3167
    //   #297	-> 3175
    //   #299	-> 3223
    //   #302	-> 3265
    //   #303	-> 3278
    //   #304	-> 3286
    //   #306	-> 3334
    //   #309	-> 3376
    //   #310	-> 3392
    //   #311	-> 3405
    //   #312	-> 3413
    //   #314	-> 3461
    //   #317	-> 3503
    //   #318	-> 3516
    //   #319	-> 3524
    //   #321	-> 3572
    //   #326	-> 3614
    //   #327	-> 3630
    //   #328	-> 3643
    //   #329	-> 3654
    //   #330	-> 3666
    //   #331	-> 3678
    //   #332	-> 3689
    //   #333	-> 3705
    //   #334	-> 3716
    //   #335	-> 3727
    //   #336	-> 3739
    //   #337	-> 3750
    //   #338	-> 3766
    //   #339	-> 3777
    //   #340	-> 3788
    //   #341	-> 3799
    //   #342	-> 3819
    //   #343	-> 3835
    //   #344	-> 3846
    //   #346	-> 3857
    //   #347	-> 3872
    //   #348	-> 3887
    //   #346	-> 3933
    //   #350	-> 3939
    //   #351	-> 3954
    //   #350	-> 4004
    //   #354	-> 4010
    //   #355	-> 4025
    //   #356	-> 4040
    //   #354	-> 4086
    //   #358	-> 4092
    //   #359	-> 4107
    //   #358	-> 4157
    //   #361	-> 4163
    //   #362	-> 4179
    //   #363	-> 4194
    //   #364	-> 4238
    //   #362	-> 4284
    //   #366	-> 4290
    //   #367	-> 4306
    //   #368	-> 4319
    //   #369	-> 4327
    //   #371	-> 4379
    //   #374	-> 4425
    //   #375	-> 4438
    //   #376	-> 4446
    //   #378	-> 4498
    //   #381	-> 4544
    //   #382	-> 4557
    //   #383	-> 4565
    //   #385	-> 4617
    //   #388	-> 4663
    //   #389	-> 4676
    //   #390	-> 4684
    //   #392	-> 4736
    //   #395	-> 4782
    //   #396	-> 4795
    //   #397	-> 4809
    //   #398	-> 4820
    //   #399	-> 4831
    //   #400	-> 4846
    //   #401	-> 4861
    //   #402	-> 4898
    //   #401	-> 4922
    //   #399	-> 4925
    //   #404	-> 4931
    //   #405	-> 4946
    //   #406	-> 4961
    //   #404	-> 5010
    //   #409	-> 5016
    //   #410	-> 5063
    //   #411	-> 5073
    //   #412	-> 5094
    //   #413	-> 5108
    //   #414	-> 5129
    //   #415	-> 5141
    //   #416	-> 5162
    //   #417	-> 5164
    //   #418	-> 5185
    //   #419	-> 5197
    //   #420	-> 5215
    //   #421	-> 5221
    //   #422	-> 5242
    //   #423	-> 5244
    //   #419	-> 5247
    //   #426	-> 5256
    //   #427	-> 5279
    //   #428	-> 5291
    //   #429	-> 5309
    //   #430	-> 5315
    //   #431	-> 5338
    //   #432	-> 5340
    //   #428	-> 5343
    //   #436	-> 5352
    //   #438	-> 5354
    //   #439	-> 5358
    //   #440	-> 5371
    //   #441	-> 5403
    //   #442	-> 5408
    //   #443	-> 5428
    //   #444	-> 5434
    //   #445	-> 5463
    //   #446	-> 5476
    //   #447	-> 5491
    //   #448	-> 5499
    //   #449	-> 5547
    //   #450	-> 5582
    //   #451	-> 5609
    //   #410	-> 5617
    //   #458	-> 5623
    //   #459	-> 5639
    //   #462	-> 5649
    //   #464	-> 5660
    //   #465	-> 5674
    //   #466	-> 5698
    //   #467	-> 5712
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   110	25	37	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   203	8	37	_entity	Lnet/minecraft/world/entity/Mob;
    //   224	46	37	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   288	8	37	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   398	32	37	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   646	25	37	_level	Lnet/minecraft/world/level/Level;
    //   731	33	37	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   777	40	37	_livingEntity42	Lnet/minecraft/world/entity/LivingEntity;
    //   830	38	37	_livingEntity43	Lnet/minecraft/world/entity/LivingEntity;
    //   1182	78	41	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   1119	144	38	_center	Lnet/minecraft/world/phys/Vec3;
    //   1151	112	39	_entfound	Ljava/util/List;
    //   938	346	37	index0	I
    //   1648	20	38	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1561	107	37	_ent	Lnet/minecraft/world/entity/Entity;
    //   1849	40	37	_livingEntity96	Lnet/minecraft/world/entity/LivingEntity;
    //   1902	40	37	_livingEntity97	Lnet/minecraft/world/entity/LivingEntity;
    //   2323	64	41	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   2249	141	38	_center	Lnet/minecraft/world/phys/Vec3;
    //   2292	98	39	_entfound	Ljava/util/List;
    //   2156	288	37	index1	I
    //   2692	9	37	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2714	40	37	_livingEntity143	Lnet/minecraft/world/entity/LivingEntity;
    //   2767	38	37	_livingEntity144	Lnet/minecraft/world/entity/LivingEntity;
    //   2888	40	37	_livingEntity150	Lnet/minecraft/world/entity/LivingEntity;
    //   2941	38	37	_livingEntity151	Lnet/minecraft/world/entity/LivingEntity;
    //   3033	32	37	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   3092	30	37	_level	Lnet/minecraft/server/level/ServerLevel;
    //   3167	98	37	_level	Lnet/minecraft/world/level/Level;
    //   3278	98	37	_level	Lnet/minecraft/world/level/Level;
    //   3405	98	37	_level	Lnet/minecraft/world/level/Level;
    //   3516	98	37	_level	Lnet/minecraft/world/level/Level;
    //   3860	79	37	index2	I
    //   3942	68	37	index3	I
    //   4013	79	37	index4	I
    //   4095	68	37	index5	I
    //   4182	108	37	index6	I
    //   4319	106	37	_level	Lnet/minecraft/world/level/Level;
    //   4438	106	37	_level	Lnet/minecraft/world/level/Level;
    //   4557	106	37	_level	Lnet/minecraft/world/level/Level;
    //   4676	106	37	_level	Lnet/minecraft/world/level/Level;
    //   4834	97	37	index7	I
    //   4934	82	37	index8	I
    //   5031	25	37	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   5200	53	38	index10	I
    //   5294	55	38	index11	I
    //   5449	27	40	_livingEntity218	Lnet/minecraft/world/entity/LivingEntity;
    //   5491	8	40	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   5562	47	40	_livingEntity224	Lnet/minecraft/world/entity/LivingEntity;
    //   5403	214	39	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   5371	246	38	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   5066	557	37	index9	I
    //   0	5713	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	5713	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	5706	2	SUCCESS	Z
    //   9	5704	3	logic_a	Z
    //   12	5701	4	target_entity	Lnet/minecraft/world/entity/Entity;
    //   15	5698	5	strength	D
    //   18	5695	7	distance	D
    //   21	5692	9	HP	D
    //   24	5689	11	range	D
    //   27	5686	13	x_pos	D
    //   30	5683	15	z_pos	D
    //   33	5680	17	yaw	D
    //   36	5677	19	dis	D
    //   39	5674	21	CNT6	D
    //   42	5671	23	y_power	D
    //   45	5668	25	z_power	D
    //   48	5665	27	old_cnt6	D
    //   51	5662	29	rad	D
    //   54	5659	31	x_power	D
    //   57	5656	33	y_pos	D
    //   60	5653	35	pitch	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   1151	112	39	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
    //   2292	98	39	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\GaragaraProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */