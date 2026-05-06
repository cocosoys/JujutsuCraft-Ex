package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class ZonbaProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
    //   9: iconst_0
    //   10: istore #9
    //   12: iconst_0
    //   13: istore #10
    //   15: iconst_0
    //   16: istore #11
    //   18: aconst_null
    //   19: astore #12
    //   21: dconst_0
    //   22: dstore #13
    //   24: dconst_0
    //   25: dstore #15
    //   27: dconst_0
    //   28: dstore #17
    //   30: dconst_0
    //   31: dstore #19
    //   33: dconst_0
    //   34: dstore #21
    //   36: dconst_0
    //   37: dstore #23
    //   39: dconst_0
    //   40: dstore #25
    //   42: dconst_0
    //   43: dstore #27
    //   45: dconst_0
    //   46: dstore #29
    //   48: dconst_0
    //   49: dstore #31
    //   51: dconst_0
    //   52: dstore #33
    //   54: dconst_0
    //   55: dstore #35
    //   57: dconst_0
    //   58: dstore #37
    //   60: dconst_0
    //   61: dstore #39
    //   63: dconst_0
    //   64: dstore #41
    //   66: dconst_0
    //   67: dstore #43
    //   69: dconst_0
    //   70: dstore #45
    //   72: aload #7
    //   74: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   77: ldc 'cnt1'
    //   79: aload #7
    //   81: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   84: ldc 'cnt1'
    //   86: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   89: dconst_1
    //   90: dadd
    //   91: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   94: aload #7
    //   96: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   99: ldc 'cnt2'
    //   101: aload #7
    //   103: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   106: ldc 'cnt2'
    //   108: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   111: dconst_1
    //   112: dadd
    //   113: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   116: aload #7
    //   118: instanceof net/minecraft/world/entity/LivingEntity
    //   121: ifeq -> 156
    //   124: aload #7
    //   126: checkcast net/minecraft/world/entity/LivingEntity
    //   129: astore #47
    //   131: aload #47
    //   133: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   136: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   139: ifeq -> 156
    //   142: aload #47
    //   144: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   147: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   150: invokevirtual m_19564_ : ()I
    //   153: goto -> 157
    //   156: iconst_0
    //   157: bipush #50
    //   159: invokestatic min : (II)I
    //   162: i2d
    //   163: dstore #31
    //   165: aload #7
    //   167: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   170: dstore #37
    //   172: dconst_1
    //   173: aload #7
    //   175: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   178: ldc 'cnt6'
    //   180: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   183: ldc2_w 0.1
    //   186: dmul
    //   187: dadd
    //   188: dstore #39
    //   190: aload #7
    //   192: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   195: ldc 'cnt2'
    //   197: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   200: ldc2_w 3.0
    //   203: drem
    //   204: dconst_1
    //   205: dcmpl
    //   206: ifne -> 323
    //   209: aload #7
    //   211: instanceof net/minecraft/world/entity/LivingEntity
    //   214: ifeq -> 264
    //   217: aload #7
    //   219: checkcast net/minecraft/world/entity/LivingEntity
    //   222: astore #47
    //   224: aload #47
    //   226: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   229: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   232: invokevirtual get : ()Ljava/lang/Object;
    //   235: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   238: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   241: ifeq -> 264
    //   244: aload #47
    //   246: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   249: invokevirtual get : ()Ljava/lang/Object;
    //   252: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   255: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   258: ldc2_w 207.0
    //   261: invokevirtual m_22100_ : (D)V
    //   264: aload #7
    //   266: instanceof net/minecraft/world/entity/LivingEntity
    //   269: ifeq -> 317
    //   272: aload #7
    //   274: checkcast net/minecraft/world/entity/LivingEntity
    //   277: astore #47
    //   279: aload #47
    //   281: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   284: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   287: invokevirtual get : ()Ljava/lang/Object;
    //   290: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   293: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   296: ifeq -> 317
    //   299: aload #47
    //   301: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   304: invokevirtual get : ()Ljava/lang/Object;
    //   307: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   310: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   313: dconst_0
    //   314: invokevirtual m_22100_ : (D)V
    //   317: aload_0
    //   318: aload #7
    //   320: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   323: aload #7
    //   325: instanceof net/minecraft/world/entity/Mob
    //   328: ifeq -> 346
    //   331: aload #7
    //   333: checkcast net/minecraft/world/entity/Mob
    //   336: astore #47
    //   338: aload #47
    //   340: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   343: goto -> 347
    //   346: aconst_null
    //   347: astore #12
    //   349: aload #12
    //   351: instanceof net/minecraft/world/entity/LivingEntity
    //   354: ifne -> 882
    //   357: aload #7
    //   359: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   362: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   365: new net/minecraft/resources/ResourceLocation
    //   368: dup
    //   369: ldc 'forge:ranged_ammo'
    //   371: invokespecial <init> : (Ljava/lang/String;)V
    //   374: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   377: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   380: ifeq -> 882
    //   383: aload_0
    //   384: aload #7
    //   386: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   389: ldc 'OWNER_UUID'
    //   391: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   394: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   397: astore #12
    //   399: aload #12
    //   401: instanceof net/minecraft/world/entity/LivingEntity
    //   404: ifeq -> 879
    //   407: aload #12
    //   409: instanceof net/minecraft/world/entity/Mob
    //   412: ifeq -> 430
    //   415: aload #12
    //   417: checkcast net/minecraft/world/entity/Mob
    //   420: astore #47
    //   422: aload #47
    //   424: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   427: goto -> 431
    //   430: aconst_null
    //   431: instanceof net/minecraft/world/entity/LivingEntity
    //   434: ifeq -> 466
    //   437: aload #12
    //   439: instanceof net/minecraft/world/entity/Mob
    //   442: ifeq -> 460
    //   445: aload #12
    //   447: checkcast net/minecraft/world/entity/Mob
    //   450: astore #48
    //   452: aload #48
    //   454: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   457: goto -> 461
    //   460: aconst_null
    //   461: astore #12
    //   463: goto -> 831
    //   466: ldc2_w 6.0
    //   469: dstore #13
    //   471: iconst_0
    //   472: istore #48
    //   474: iload #48
    //   476: bipush #8
    //   478: if_icmpge -> 812
    //   481: aload #12
    //   483: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   486: new net/minecraft/world/level/ClipContext
    //   489: dup
    //   490: aload #12
    //   492: fconst_1
    //   493: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   496: aload #12
    //   498: fconst_1
    //   499: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   502: aload #12
    //   504: fconst_1
    //   505: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   508: dload #13
    //   510: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   513: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   516: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   519: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   522: aload #12
    //   524: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   527: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   530: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   533: invokevirtual m_123341_ : ()I
    //   536: i2d
    //   537: dstore #15
    //   539: aload #12
    //   541: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   544: new net/minecraft/world/level/ClipContext
    //   547: dup
    //   548: aload #12
    //   550: fconst_1
    //   551: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   554: aload #12
    //   556: fconst_1
    //   557: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   560: aload #12
    //   562: fconst_1
    //   563: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   566: dload #13
    //   568: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   571: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   574: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   577: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   580: aload #12
    //   582: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   585: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   588: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   591: invokevirtual m_123342_ : ()I
    //   594: i2d
    //   595: dstore #17
    //   597: aload #12
    //   599: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   602: new net/minecraft/world/level/ClipContext
    //   605: dup
    //   606: aload #12
    //   608: fconst_1
    //   609: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   612: aload #12
    //   614: fconst_1
    //   615: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   618: aload #12
    //   620: fconst_1
    //   621: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   624: dload #13
    //   626: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   629: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   632: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   635: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   638: aload #12
    //   640: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   643: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   646: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   649: invokevirtual m_123343_ : ()I
    //   652: i2d
    //   653: dstore #19
    //   655: new net/minecraft/world/phys/Vec3
    //   658: dup
    //   659: dload #15
    //   661: dload #17
    //   663: dload #19
    //   665: invokespecial <init> : (DDD)V
    //   668: astore #49
    //   670: aload_0
    //   671: ldc net/minecraft/world/entity/Entity
    //   673: new net/minecraft/world/phys/AABB
    //   676: dup
    //   677: aload #49
    //   679: aload #49
    //   681: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   684: ldc2_w 6.0
    //   687: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   690: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   695: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   700: astore #50
    //   702: aload #50
    //   704: invokeinterface iterator : ()Ljava/util/Iterator;
    //   709: astore #51
    //   711: aload #51
    //   713: invokeinterface hasNext : ()Z
    //   718: ifeq -> 790
    //   721: aload #51
    //   723: invokeinterface next : ()Ljava/lang/Object;
    //   728: checkcast net/minecraft/world/entity/Entity
    //   731: astore #52
    //   733: aload #7
    //   735: aload #52
    //   737: if_acmpeq -> 787
    //   740: aload_0
    //   741: aload #12
    //   743: aload #52
    //   745: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   748: ifeq -> 787
    //   751: aload #52
    //   753: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   756: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   759: new net/minecraft/resources/ResourceLocation
    //   762: dup
    //   763: ldc 'forge:ranged_ammo'
    //   765: invokespecial <init> : (Ljava/lang/String;)V
    //   768: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   771: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   774: ifne -> 787
    //   777: iconst_1
    //   778: istore #10
    //   780: aload #52
    //   782: astore #12
    //   784: goto -> 790
    //   787: goto -> 711
    //   790: iload #10
    //   792: ifeq -> 798
    //   795: goto -> 812
    //   798: dload #13
    //   800: ldc2_w 6.0
    //   803: dadd
    //   804: dstore #13
    //   806: iinc #48, 1
    //   809: goto -> 474
    //   812: iload #10
    //   814: ifne -> 831
    //   817: aconst_null
    //   818: astore #12
    //   820: dload #15
    //   822: dload #17
    //   824: dload #19
    //   826: aload #7
    //   828: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   831: aload #12
    //   833: instanceof net/minecraft/world/entity/LivingEntity
    //   836: ifeq -> 882
    //   839: aload #7
    //   841: instanceof net/minecraft/world/entity/Mob
    //   844: ifeq -> 876
    //   847: aload #7
    //   849: checkcast net/minecraft/world/entity/Mob
    //   852: astore #47
    //   854: aload #12
    //   856: instanceof net/minecraft/world/entity/LivingEntity
    //   859: ifeq -> 876
    //   862: aload #12
    //   864: checkcast net/minecraft/world/entity/LivingEntity
    //   867: astore #48
    //   869: aload #47
    //   871: aload #48
    //   873: invokevirtual m_6710_ : (Lnet/minecraft/world/entity/LivingEntity;)V
    //   876: goto -> 882
    //   879: aconst_null
    //   880: astore #12
    //   882: aload #12
    //   884: instanceof net/minecraft/world/entity/LivingEntity
    //   887: ifeq -> 921
    //   890: aload #12
    //   892: invokevirtual m_20185_ : ()D
    //   895: aload #12
    //   897: invokevirtual m_20186_ : ()D
    //   900: aload #12
    //   902: invokevirtual m_20206_ : ()F
    //   905: f2d
    //   906: ldc2_w 0.9
    //   909: dmul
    //   910: dadd
    //   911: aload #12
    //   913: invokevirtual m_20189_ : ()D
    //   916: aload #7
    //   918: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   921: aload #7
    //   923: instanceof net/minecraft/world/entity/LivingEntity
    //   926: ifeq -> 984
    //   929: aload #7
    //   931: checkcast net/minecraft/world/entity/LivingEntity
    //   934: astore #47
    //   936: aload #47
    //   938: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   941: invokevirtual m_5776_ : ()Z
    //   944: ifne -> 984
    //   947: aload #47
    //   949: new net/minecraft/world/effect/MobEffectInstance
    //   952: dup
    //   953: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   956: invokevirtual get : ()Ljava/lang/Object;
    //   959: checkcast net/minecraft/world/effect/MobEffect
    //   962: aload #7
    //   964: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   967: ldc_w 'COOLDOWN_TICKS'
    //   970: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   973: d2i
    //   974: iconst_0
    //   975: iconst_0
    //   976: iconst_0
    //   977: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   980: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   983: pop
    //   984: aload #7
    //   986: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   989: ldc 'cnt1'
    //   991: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   994: ldc2_w 10.0
    //   997: dcmpg
    //   998: ifge -> 1527
    //   1001: aload #7
    //   1003: instanceof net/minecraft/world/entity/LivingEntity
    //   1006: ifeq -> 1047
    //   1009: aload #7
    //   1011: checkcast net/minecraft/world/entity/LivingEntity
    //   1014: astore #47
    //   1016: aload #47
    //   1018: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1021: invokevirtual m_5776_ : ()Z
    //   1024: ifne -> 1047
    //   1027: aload #47
    //   1029: new net/minecraft/world/effect/MobEffectInstance
    //   1032: dup
    //   1033: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   1036: iconst_5
    //   1037: iconst_2
    //   1038: iconst_0
    //   1039: iconst_0
    //   1040: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1043: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1046: pop
    //   1047: aload #7
    //   1049: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1052: ldc 'cnt1'
    //   1054: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1057: ldc2_w 9.0
    //   1060: dcmpl
    //   1061: iflt -> 1256
    //   1064: aload #12
    //   1066: instanceof net/minecraft/world/entity/LivingEntity
    //   1069: ifeq -> 1087
    //   1072: aload #7
    //   1074: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1077: ldc_w 'PRESS_Z'
    //   1080: iconst_0
    //   1081: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1084: goto -> 1107
    //   1087: aload #7
    //   1089: instanceof net/minecraft/world/entity/player/Player
    //   1092: ifne -> 1107
    //   1095: aload #7
    //   1097: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1100: ldc_w 'PRESS_Z'
    //   1103: iconst_0
    //   1104: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1107: aload #7
    //   1109: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1112: ldc_w 'PRESS_Z'
    //   1115: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1118: ifeq -> 1256
    //   1121: aload #7
    //   1123: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1126: ldc 'cnt1'
    //   1128: aload #7
    //   1130: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1133: ldc 'cnt1'
    //   1135: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1138: ldc2_w 8.0
    //   1141: invokestatic min : (DD)D
    //   1144: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1147: aload #7
    //   1149: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1152: ldc 'cnt6'
    //   1154: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1157: ldc2_w 5.0
    //   1160: dcmpg
    //   1161: ifge -> 1256
    //   1164: aload #7
    //   1166: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1169: ldc 'cnt6'
    //   1171: aload #7
    //   1173: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1176: ldc 'cnt6'
    //   1178: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1181: ldc2_w 0.1
    //   1184: dadd
    //   1185: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1188: aload #7
    //   1190: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1193: ldc 'cnt6'
    //   1195: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1198: ldc2_w 5.0
    //   1201: dcmpl
    //   1202: iflt -> 1256
    //   1205: aload #7
    //   1207: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1210: ldc 'cnt6'
    //   1212: ldc2_w 5.0
    //   1215: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1218: aload_0
    //   1219: instanceof net/minecraft/world/level/Level
    //   1222: ifeq -> 1256
    //   1225: aload_0
    //   1226: checkcast net/minecraft/world/level/Level
    //   1229: astore #47
    //   1231: aload #47
    //   1233: invokevirtual m_5776_ : ()Z
    //   1236: ifne -> 1256
    //   1239: aload #47
    //   1241: aconst_null
    //   1242: dload #15
    //   1244: dload #17
    //   1246: dload #19
    //   1248: fconst_0
    //   1249: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   1252: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   1255: pop
    //   1256: aload #7
    //   1258: invokevirtual m_146908_ : ()F
    //   1261: ldc_w 90.0
    //   1264: fadd
    //   1265: f2d
    //   1266: invokestatic toRadians : (D)D
    //   1269: dstore #21
    //   1271: aload #7
    //   1273: invokevirtual m_146909_ : ()F
    //   1276: f2d
    //   1277: invokestatic toRadians : (D)D
    //   1280: dstore #13
    //   1282: dconst_1
    //   1283: ldc2_w 0.5
    //   1286: aload #7
    //   1288: invokevirtual m_20205_ : ()F
    //   1291: f2d
    //   1292: dmul
    //   1293: dadd
    //   1294: dstore #33
    //   1296: aload #7
    //   1298: invokevirtual m_20185_ : ()D
    //   1301: dload #21
    //   1303: invokestatic cos : (D)D
    //   1306: dload #13
    //   1308: invokestatic cos : (D)D
    //   1311: dmul
    //   1312: dload #33
    //   1314: dmul
    //   1315: dadd
    //   1316: dstore #15
    //   1318: aload #7
    //   1320: invokevirtual m_20186_ : ()D
    //   1323: aload #7
    //   1325: invokevirtual m_20206_ : ()F
    //   1328: f2d
    //   1329: ldc2_w 0.75
    //   1332: dmul
    //   1333: dadd
    //   1334: dload #13
    //   1336: invokestatic sin : (D)D
    //   1339: ldc2_w -1.0
    //   1342: dmul
    //   1343: dload #33
    //   1345: dmul
    //   1346: dadd
    //   1347: dstore #17
    //   1349: aload #7
    //   1351: invokevirtual m_20189_ : ()D
    //   1354: dload #21
    //   1356: invokestatic sin : (D)D
    //   1359: dload #13
    //   1361: invokestatic cos : (D)D
    //   1364: dmul
    //   1365: dload #33
    //   1367: dmul
    //   1368: dadd
    //   1369: dstore #19
    //   1371: ldc_w 3.0
    //   1374: aload #7
    //   1376: invokevirtual m_20205_ : ()F
    //   1379: fadd
    //   1380: f2d
    //   1381: dstore #33
    //   1383: iconst_0
    //   1384: istore #47
    //   1386: iload #47
    //   1388: ldc2_w 2.0
    //   1391: dload #37
    //   1393: dmul
    //   1394: d2i
    //   1395: if_icmpge -> 1524
    //   1398: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1401: dconst_0
    //   1402: ldc2_w 360.0
    //   1405: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   1408: invokestatic toRadians : (D)D
    //   1411: dstore #21
    //   1413: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1416: dconst_0
    //   1417: ldc2_w 360.0
    //   1420: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   1423: invokestatic toRadians : (D)D
    //   1426: dstore #13
    //   1428: aload_0
    //   1429: dconst_0
    //   1430: dconst_1
    //   1431: dconst_0
    //   1432: dload #33
    //   1434: dload #15
    //   1436: dload #21
    //   1438: invokestatic cos : (D)D
    //   1441: dload #13
    //   1443: invokestatic cos : (D)D
    //   1446: dmul
    //   1447: dload #33
    //   1449: dmul
    //   1450: dadd
    //   1451: dload #15
    //   1453: dload #17
    //   1455: dload #13
    //   1457: invokestatic sin : (D)D
    //   1460: ldc2_w -1.0
    //   1463: dmul
    //   1464: dload #33
    //   1466: dmul
    //   1467: dadd
    //   1468: dload #17
    //   1470: dload #19
    //   1472: dload #21
    //   1474: invokestatic sin : (D)D
    //   1477: dload #13
    //   1479: invokestatic cos : (D)D
    //   1482: dmul
    //   1483: dload #33
    //   1485: dmul
    //   1486: dadd
    //   1487: dload #19
    //   1489: aload #7
    //   1491: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1494: ldc 'cnt6'
    //   1496: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1499: ldc2_w 5.0
    //   1502: dcmpl
    //   1503: iflt -> 1512
    //   1506: ldc_w 'minecraft:enchanted_hit'
    //   1509: goto -> 1515
    //   1512: ldc_w 'minecraft:crit'
    //   1515: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDLjava/lang/String;)V
    //   1518: iinc #47, 1
    //   1521: goto -> 1386
    //   1524: goto -> 3135
    //   1527: aload #7
    //   1529: instanceof net/minecraft/world/entity/LivingEntity
    //   1532: ifeq -> 1574
    //   1535: aload #7
    //   1537: checkcast net/minecraft/world/entity/LivingEntity
    //   1540: astore #47
    //   1542: aload #47
    //   1544: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1547: invokevirtual m_5776_ : ()Z
    //   1550: ifne -> 1574
    //   1553: aload #47
    //   1555: new net/minecraft/world/effect/MobEffectInstance
    //   1558: dup
    //   1559: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   1562: iconst_2
    //   1563: bipush #9
    //   1565: iconst_0
    //   1566: iconst_0
    //   1567: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1570: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1573: pop
    //   1574: aload #7
    //   1576: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1579: ldc 'cnt6'
    //   1581: aload #7
    //   1583: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1586: ldc 'cnt6'
    //   1588: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1591: ldc2_w 0.01
    //   1594: dadd
    //   1595: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1598: aload #7
    //   1600: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1603: ldc 'cnt1'
    //   1605: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1608: ldc2_w 10.0
    //   1611: dcmpl
    //   1612: ifne -> 1708
    //   1615: aload #7
    //   1617: instanceof net/minecraft/world/entity/player/Player
    //   1620: ifeq -> 1646
    //   1623: aload #7
    //   1625: invokevirtual m_6144_ : ()Z
    //   1628: ifeq -> 1708
    //   1631: aload #7
    //   1633: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1636: ldc_w 'cnt10'
    //   1639: dconst_1
    //   1640: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1643: goto -> 1708
    //   1646: aload #7
    //   1648: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   1651: dstore #13
    //   1653: dload #13
    //   1655: ldc2_w 24.0
    //   1658: dcmpl
    //   1659: ifle -> 1677
    //   1662: aload #7
    //   1664: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1667: ldc_w 'cnt10'
    //   1670: dconst_1
    //   1671: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1674: goto -> 1708
    //   1677: dload #13
    //   1679: ldc2_w 6.0
    //   1682: dcmpl
    //   1683: ifle -> 1708
    //   1686: invokestatic random : ()D
    //   1689: ldc2_w 0.5
    //   1692: dcmpg
    //   1693: ifge -> 1708
    //   1696: aload #7
    //   1698: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1701: ldc_w 'cnt10'
    //   1704: dconst_1
    //   1705: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1708: aload #7
    //   1710: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1713: ldc_w 'cnt10'
    //   1716: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1719: dconst_0
    //   1720: dcmpl
    //   1721: ifle -> 1733
    //   1724: aload_0
    //   1725: aload #7
    //   1727: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1730: goto -> 3135
    //   1733: aload #7
    //   1735: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1738: ldc 'cnt1'
    //   1740: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1743: ldc2_w 15.0
    //   1746: dcmpg
    //   1747: ifge -> 1957
    //   1750: aload #7
    //   1752: invokevirtual m_146908_ : ()F
    //   1755: ldc_w 90.0
    //   1758: fadd
    //   1759: f2d
    //   1760: invokestatic toRadians : (D)D
    //   1763: dstore #21
    //   1765: dconst_0
    //   1766: invokestatic toRadians : (D)D
    //   1769: dstore #13
    //   1771: fconst_2
    //   1772: aload #7
    //   1774: invokevirtual m_20205_ : ()F
    //   1777: fadd
    //   1778: f2d
    //   1779: dstore #33
    //   1781: aload #7
    //   1783: invokevirtual m_20185_ : ()D
    //   1786: dload #21
    //   1788: invokestatic cos : (D)D
    //   1791: dload #13
    //   1793: invokestatic cos : (D)D
    //   1796: dmul
    //   1797: dload #33
    //   1799: dmul
    //   1800: dadd
    //   1801: dstore #15
    //   1803: aload #7
    //   1805: invokevirtual m_20186_ : ()D
    //   1808: aload #7
    //   1810: invokevirtual m_20206_ : ()F
    //   1813: f2d
    //   1814: ldc2_w 0.65
    //   1817: dmul
    //   1818: dadd
    //   1819: dload #13
    //   1821: invokestatic sin : (D)D
    //   1824: ldc2_w -1.0
    //   1827: dmul
    //   1828: dload #33
    //   1830: dmul
    //   1831: dadd
    //   1832: dstore #17
    //   1834: aload #7
    //   1836: invokevirtual m_20189_ : ()D
    //   1839: dload #21
    //   1841: invokestatic sin : (D)D
    //   1844: dload #13
    //   1846: invokestatic cos : (D)D
    //   1849: dmul
    //   1850: dload #33
    //   1852: dmul
    //   1853: dadd
    //   1854: dstore #19
    //   1856: aload_0
    //   1857: instanceof net/minecraft/server/level/ServerLevel
    //   1860: ifeq -> 1954
    //   1863: aload_0
    //   1864: checkcast net/minecraft/server/level/ServerLevel
    //   1867: astore #47
    //   1869: aload #47
    //   1871: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1874: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1877: new net/minecraft/commands/CommandSourceStack
    //   1880: dup
    //   1881: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1884: new net/minecraft/world/phys/Vec3
    //   1887: dup
    //   1888: dload #15
    //   1890: dload #17
    //   1892: dload #19
    //   1894: invokespecial <init> : (DDD)V
    //   1897: getstatic net/minecraft/world/phys/Vec2.f_82462_ : Lnet/minecraft/world/phys/Vec2;
    //   1900: aload #47
    //   1902: iconst_4
    //   1903: ldc_w ''
    //   1906: ldc_w ''
    //   1909: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1912: aload #47
    //   1914: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1917: aconst_null
    //   1918: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1921: invokevirtual m_81324_ : ()Lnet/minecraft/commands/CommandSourceStack;
    //   1924: dload #37
    //   1926: dconst_1
    //   1927: dmul
    //   1928: dload #37
    //   1930: dconst_1
    //   1931: dmul
    //   1932: dload #37
    //   1934: dconst_1
    //   1935: dmul
    //   1936: ldc2_w 10.0
    //   1939: dload #37
    //   1941: dmul
    //   1942: invokestatic round : (D)J
    //   1945: <illegal opcode> makeConcatWithConstants : (DDDJ)Ljava/lang/String;
    //   1950: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1953: pop
    //   1954: goto -> 3106
    //   1957: aload #7
    //   1959: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1962: ldc_w 'cnt3'
    //   1965: aload #7
    //   1967: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1970: ldc_w 'cnt3'
    //   1973: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1976: dconst_1
    //   1977: dadd
    //   1978: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1981: fconst_1
    //   1982: aload #7
    //   1984: invokevirtual m_20205_ : ()F
    //   1987: fadd
    //   1988: f2d
    //   1989: dstore #33
    //   1991: aload #7
    //   1993: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1996: ldc 'cnt1'
    //   1998: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2001: ldc2_w 15.0
    //   2004: dcmpg
    //   2005: ifgt -> 2403
    //   2008: aload_0
    //   2009: instanceof net/minecraft/world/level/Level
    //   2012: ifeq -> 2111
    //   2015: aload_0
    //   2016: checkcast net/minecraft/world/level/Level
    //   2019: astore #47
    //   2021: aload #47
    //   2023: invokevirtual m_5776_ : ()Z
    //   2026: ifne -> 2073
    //   2029: aload #47
    //   2031: aconst_null
    //   2032: dload_1
    //   2033: dload_3
    //   2034: dload #5
    //   2036: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2039: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2042: new net/minecraft/resources/ResourceLocation
    //   2045: dup
    //   2046: ldc_w 'entity.lightning_bolt.thunder'
    //   2049: invokespecial <init> : (Ljava/lang/String;)V
    //   2052: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2057: checkcast net/minecraft/sounds/SoundEvent
    //   2060: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2063: ldc_w 4.0
    //   2066: fconst_1
    //   2067: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2070: goto -> 2111
    //   2073: aload #47
    //   2075: dload_1
    //   2076: dload_3
    //   2077: dload #5
    //   2079: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2082: new net/minecraft/resources/ResourceLocation
    //   2085: dup
    //   2086: ldc_w 'entity.lightning_bolt.thunder'
    //   2089: invokespecial <init> : (Ljava/lang/String;)V
    //   2092: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2097: checkcast net/minecraft/sounds/SoundEvent
    //   2100: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2103: ldc_w 4.0
    //   2106: fconst_1
    //   2107: iconst_0
    //   2108: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2111: aload_0
    //   2112: instanceof net/minecraft/world/level/Level
    //   2115: ifeq -> 2218
    //   2118: aload_0
    //   2119: checkcast net/minecraft/world/level/Level
    //   2122: astore #47
    //   2124: aload #47
    //   2126: invokevirtual m_5776_ : ()Z
    //   2129: ifne -> 2178
    //   2132: aload #47
    //   2134: aconst_null
    //   2135: dload_1
    //   2136: dload_3
    //   2137: dload #5
    //   2139: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2142: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2145: new net/minecraft/resources/ResourceLocation
    //   2148: dup
    //   2149: ldc_w 'jujutsucraft:thunder_impact'
    //   2152: invokespecial <init> : (Ljava/lang/String;)V
    //   2155: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2160: checkcast net/minecraft/sounds/SoundEvent
    //   2163: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2166: ldc_w 4.0
    //   2169: ldc_w 0.5
    //   2172: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2175: goto -> 2218
    //   2178: aload #47
    //   2180: dload_1
    //   2181: dload_3
    //   2182: dload #5
    //   2184: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2187: new net/minecraft/resources/ResourceLocation
    //   2190: dup
    //   2191: ldc_w 'jujutsucraft:thunder_impact'
    //   2194: invokespecial <init> : (Ljava/lang/String;)V
    //   2197: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2202: checkcast net/minecraft/sounds/SoundEvent
    //   2205: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2208: ldc_w 4.0
    //   2211: ldc_w 0.5
    //   2214: iconst_0
    //   2215: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2218: aload #7
    //   2220: invokevirtual m_146908_ : ()F
    //   2223: ldc_w 90.0
    //   2226: fadd
    //   2227: f2d
    //   2228: invokestatic toRadians : (D)D
    //   2231: dstore #21
    //   2233: aload #7
    //   2235: invokevirtual m_146909_ : ()F
    //   2238: f2d
    //   2239: invokestatic toRadians : (D)D
    //   2242: dstore #13
    //   2244: aload #7
    //   2246: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2249: ldc_w 'x_pos'
    //   2252: aload #7
    //   2254: invokevirtual m_20185_ : ()D
    //   2257: dload #21
    //   2259: invokestatic cos : (D)D
    //   2262: dload #13
    //   2264: invokestatic cos : (D)D
    //   2267: dmul
    //   2268: dload #33
    //   2270: dmul
    //   2271: dadd
    //   2272: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2275: aload #7
    //   2277: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2280: ldc_w 'y_pos'
    //   2283: aload #7
    //   2285: invokevirtual m_20186_ : ()D
    //   2288: aload #7
    //   2290: invokevirtual m_20206_ : ()F
    //   2293: f2d
    //   2294: ldc2_w 0.75
    //   2297: dmul
    //   2298: dadd
    //   2299: dload #13
    //   2301: invokestatic sin : (D)D
    //   2304: ldc2_w -1.0
    //   2307: dmul
    //   2308: dload #33
    //   2310: dmul
    //   2311: dadd
    //   2312: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2315: aload #7
    //   2317: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2320: ldc_w 'z_pos'
    //   2323: aload #7
    //   2325: invokevirtual m_20189_ : ()D
    //   2328: dload #21
    //   2330: invokestatic sin : (D)D
    //   2333: dload #13
    //   2335: invokestatic cos : (D)D
    //   2338: dmul
    //   2339: dload #33
    //   2341: dmul
    //   2342: dadd
    //   2343: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2346: aload #7
    //   2348: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2351: ldc_w 'x_power'
    //   2354: aload #7
    //   2356: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2359: getfield f_82479_ : D
    //   2362: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2365: aload #7
    //   2367: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2370: ldc_w 'y_power'
    //   2373: aload #7
    //   2375: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2378: getfield f_82480_ : D
    //   2381: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2384: aload #7
    //   2386: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2389: ldc_w 'z_power'
    //   2392: aload #7
    //   2394: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2397: getfield f_82481_ : D
    //   2400: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2403: aload #7
    //   2405: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2408: ldc 'cnt1'
    //   2410: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2413: ldc2_w 20.0
    //   2416: dcmpg
    //   2417: ifge -> 3106
    //   2420: aload #7
    //   2422: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2425: ldc_w 'x_pos'
    //   2428: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2431: dstore #15
    //   2433: aload #7
    //   2435: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2438: ldc_w 'y_pos'
    //   2441: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2444: dstore #17
    //   2446: aload #7
    //   2448: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2451: ldc_w 'z_pos'
    //   2454: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2457: dstore #19
    //   2459: aload #7
    //   2461: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2464: ldc_w 'x_power'
    //   2467: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2470: dstore #45
    //   2472: aload #7
    //   2474: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2477: ldc_w 'y_power'
    //   2480: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2483: dstore #41
    //   2485: aload #7
    //   2487: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2490: ldc_w 'z_power'
    //   2493: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2496: dstore #43
    //   2498: aload #7
    //   2500: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   2503: dload #39
    //   2505: dmul
    //   2506: dload #39
    //   2508: dmul
    //   2509: dload #39
    //   2511: dmul
    //   2512: dstore #37
    //   2514: iconst_0
    //   2515: istore #47
    //   2517: iload #47
    //   2519: dload #37
    //   2521: ldc2_w 12.0
    //   2524: dmul
    //   2525: d2i
    //   2526: if_icmpge -> 2581
    //   2529: aload_0
    //   2530: dload #37
    //   2532: dconst_1
    //   2533: dmul
    //   2534: ldc2_w 4.0
    //   2537: dconst_1
    //   2538: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   2541: dconst_0
    //   2542: ldc2_w 6.0
    //   2545: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   2548: dload #15
    //   2550: dload #15
    //   2552: dload #45
    //   2554: dadd
    //   2555: dload #17
    //   2557: dload #17
    //   2559: dload #41
    //   2561: dadd
    //   2562: dload #19
    //   2564: dload #19
    //   2566: dload #43
    //   2568: dadd
    //   2569: ldc_w 'end_rod'
    //   2572: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDLjava/lang/String;)V
    //   2575: iinc #47, 1
    //   2578: goto -> 2517
    //   2581: dload #37
    //   2583: ldc2_w 0.5
    //   2586: dmul
    //   2587: dstore #37
    //   2589: iconst_0
    //   2590: istore #47
    //   2592: iload #47
    //   2594: aload #7
    //   2596: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2599: ldc_w 'cnt3'
    //   2602: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2605: ldc2_w 12.0
    //   2608: dmul
    //   2609: ldc2_w 48.0
    //   2612: invokestatic min : (DD)D
    //   2615: d2i
    //   2616: if_icmpge -> 3106
    //   2619: dload #33
    //   2621: dconst_0
    //   2622: dcmpl
    //   2623: ifle -> 2823
    //   2626: ldc2_w 2.0
    //   2629: dload #37
    //   2631: dmul
    //   2632: ldc2_w -0.5
    //   2635: dmul
    //   2636: dstore #33
    //   2638: aload #7
    //   2640: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2643: ldc_w 'Damage'
    //   2646: ldc2_w 15.0
    //   2649: dload #39
    //   2651: dmul
    //   2652: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2655: aload #7
    //   2657: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2660: ldc_w 'Range'
    //   2663: ldc2_w 4.0
    //   2666: dload #37
    //   2668: dmul
    //   2669: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2672: aload #7
    //   2674: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2677: ldc_w 'knockback'
    //   2680: ldc2_w 0.75
    //   2683: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2686: aload_0
    //   2687: dload #15
    //   2689: dload #17
    //   2691: dload #19
    //   2693: aload #7
    //   2695: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2698: new net/minecraft/world/phys/Vec3
    //   2701: dup
    //   2702: dload #15
    //   2704: dload #17
    //   2706: dload #19
    //   2708: invokespecial <init> : (DDD)V
    //   2711: astore #48
    //   2713: aload_0
    //   2714: ldc net/minecraft/world/entity/Entity
    //   2716: new net/minecraft/world/phys/AABB
    //   2719: dup
    //   2720: aload #48
    //   2722: aload #48
    //   2724: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   2727: aload #7
    //   2729: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2732: ldc_w 'Range'
    //   2735: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2738: ldc2_w 2.0
    //   2741: ddiv
    //   2742: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   2745: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   2750: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   2755: astore #49
    //   2757: aload #49
    //   2759: invokeinterface iterator : ()Ljava/util/Iterator;
    //   2764: astore #50
    //   2766: aload #50
    //   2768: invokeinterface hasNext : ()Z
    //   2773: ifeq -> 2823
    //   2776: aload #50
    //   2778: invokeinterface next : ()Ljava/lang/Object;
    //   2783: checkcast net/minecraft/world/entity/Entity
    //   2786: astore #51
    //   2788: aload #7
    //   2790: aload #51
    //   2792: if_acmpeq -> 2820
    //   2795: aload #51
    //   2797: invokevirtual m_6084_ : ()Z
    //   2800: ifeq -> 2820
    //   2803: aload_0
    //   2804: aload #7
    //   2806: aload #51
    //   2808: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   2811: ifeq -> 2820
    //   2814: iconst_1
    //   2815: istore #11
    //   2817: goto -> 2823
    //   2820: goto -> 2766
    //   2823: aload_0
    //   2824: dload #15
    //   2826: dload #17
    //   2828: ldc2_w 3.0
    //   2831: dload #37
    //   2833: dmul
    //   2834: dsub
    //   2835: dload #19
    //   2837: ldc2_w 6.0
    //   2840: dload #37
    //   2842: dmul
    //   2843: ldc2_w 6.0
    //   2846: dload #37
    //   2848: dmul
    //   2849: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDD)Z
    //   2852: ifeq -> 2963
    //   2855: dload #13
    //   2857: dconst_0
    //   2858: dcmpl
    //   2859: ifle -> 3067
    //   2862: ldc2_w 2.0
    //   2865: dload #37
    //   2867: dmul
    //   2868: ldc2_w -0.5
    //   2871: dmul
    //   2872: dstore #13
    //   2874: aload #7
    //   2876: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2879: ldc_w 'Damage'
    //   2882: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2885: invokestatic sqrt : (D)D
    //   2888: dstore #35
    //   2890: aload #7
    //   2892: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2895: ldc_w 'BlockDamage'
    //   2898: ldc2_w 8.0
    //   2901: dload #39
    //   2903: dmul
    //   2904: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2907: aload #7
    //   2909: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2912: ldc_w 'BlockRange'
    //   2915: ldc2_w 4.0
    //   2918: dload #37
    //   2920: dmul
    //   2921: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2924: aload #7
    //   2926: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2929: ldc_w 'noParticle'
    //   2932: iconst_1
    //   2933: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2936: aload #7
    //   2938: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2941: ldc_w 'noEffect'
    //   2944: iconst_1
    //   2945: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2948: aload_0
    //   2949: dload #15
    //   2951: dload #17
    //   2953: dload #19
    //   2955: aload #7
    //   2957: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2960: goto -> 3067
    //   2963: aload_0
    //   2964: instanceof net/minecraft/server/level/ServerLevel
    //   2967: ifeq -> 3067
    //   2970: aload_0
    //   2971: checkcast net/minecraft/server/level/ServerLevel
    //   2974: astore #48
    //   2976: aload #48
    //   2978: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2981: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2984: new net/minecraft/commands/CommandSourceStack
    //   2987: dup
    //   2988: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2991: new net/minecraft/world/phys/Vec3
    //   2994: dup
    //   2995: dload #15
    //   2997: dload #17
    //   2999: dload #19
    //   3001: invokespecial <init> : (DDD)V
    //   3004: getstatic net/minecraft/world/phys/Vec2.f_82462_ : Lnet/minecraft/world/phys/Vec2;
    //   3007: aload #48
    //   3009: iconst_4
    //   3010: ldc_w ''
    //   3013: ldc_w ''
    //   3016: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   3019: aload #48
    //   3021: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3024: aconst_null
    //   3025: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   3028: invokevirtual m_81324_ : ()Lnet/minecraft/commands/CommandSourceStack;
    //   3031: dload #37
    //   3033: ldc2_w 0.1
    //   3036: dmul
    //   3037: dload #37
    //   3039: ldc2_w 0.1
    //   3042: dmul
    //   3043: dload #37
    //   3045: ldc2_w 0.1
    //   3048: dmul
    //   3049: ldc2_w 2.0
    //   3052: dload #37
    //   3054: dmul
    //   3055: invokestatic round : (D)J
    //   3058: <illegal opcode> makeConcatWithConstants : (DDDJ)Ljava/lang/String;
    //   3063: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   3066: pop
    //   3067: dload #15
    //   3069: dload #45
    //   3071: dadd
    //   3072: dstore #15
    //   3074: dload #17
    //   3076: dload #41
    //   3078: dadd
    //   3079: dstore #17
    //   3081: dload #19
    //   3083: dload #43
    //   3085: dadd
    //   3086: dstore #19
    //   3088: dload #13
    //   3090: dconst_1
    //   3091: dadd
    //   3092: dstore #13
    //   3094: dload #33
    //   3096: dconst_1
    //   3097: dadd
    //   3098: dstore #33
    //   3100: iinc #47, 1
    //   3103: goto -> 2592
    //   3106: aload #7
    //   3108: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3111: ldc 'cnt1'
    //   3113: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3116: ldc2_w 20.0
    //   3119: dcmpl
    //   3120: ifle -> 3135
    //   3123: aload #7
    //   3125: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3128: ldc_w 'skill'
    //   3131: dconst_0
    //   3132: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3135: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #36	-> 0
    //   #37	-> 5
    //   #38	-> 6
    //   #39	-> 9
    //   #40	-> 12
    //   #41	-> 15
    //   #42	-> 18
    //   #43	-> 21
    //   #44	-> 24
    //   #45	-> 27
    //   #46	-> 30
    //   #47	-> 33
    //   #48	-> 36
    //   #49	-> 39
    //   #50	-> 42
    //   #51	-> 45
    //   #52	-> 48
    //   #53	-> 51
    //   #54	-> 54
    //   #55	-> 57
    //   #56	-> 60
    //   #57	-> 63
    //   #58	-> 66
    //   #59	-> 69
    //   #60	-> 72
    //   #61	-> 94
    //   #62	-> 116
    //   #63	-> 165
    //   #64	-> 172
    //   #65	-> 190
    //   #66	-> 209
    //   #67	-> 244
    //   #68	-> 264
    //   #69	-> 299
    //   #70	-> 317
    //   #72	-> 323
    //   #73	-> 349
    //   #74	-> 357
    //   #75	-> 383
    //   #76	-> 399
    //   #77	-> 407
    //   #78	-> 437
    //   #80	-> 466
    //   #81	-> 471
    //   #82	-> 481
    //   #83	-> 533
    //   #84	-> 539
    //   #85	-> 591
    //   #86	-> 597
    //   #87	-> 649
    //   #89	-> 655
    //   #90	-> 670
    //   #91	-> 702
    //   #92	-> 733
    //   #93	-> 740
    //   #94	-> 777
    //   #95	-> 780
    //   #96	-> 784
    //   #99	-> 787
    //   #101	-> 790
    //   #102	-> 795
    //   #104	-> 798
    //   #81	-> 806
    //   #106	-> 812
    //   #107	-> 817
    //   #108	-> 820
    //   #111	-> 831
    //   #112	-> 839
    //   #113	-> 869
    //   #116	-> 879
    //   #120	-> 882
    //   #121	-> 890
    //   #123	-> 921
    //   #124	-> 947
    //   #125	-> 984
    //   #126	-> 1001
    //   #127	-> 1027
    //   #128	-> 1047
    //   #129	-> 1064
    //   #130	-> 1072
    //   #132	-> 1087
    //   #133	-> 1095
    //   #136	-> 1107
    //   #137	-> 1121
    //   #138	-> 1147
    //   #139	-> 1164
    //   #140	-> 1188
    //   #141	-> 1205
    //   #142	-> 1218
    //   #143	-> 1239
    //   #148	-> 1256
    //   #149	-> 1271
    //   #150	-> 1282
    //   #151	-> 1296
    //   #152	-> 1318
    //   #153	-> 1349
    //   #154	-> 1371
    //   #155	-> 1383
    //   #156	-> 1398
    //   #157	-> 1413
    //   #158	-> 1428
    //   #159	-> 1489
    //   #158	-> 1515
    //   #155	-> 1518
    //   #162	-> 1527
    //   #163	-> 1553
    //   #164	-> 1574
    //   #165	-> 1598
    //   #166	-> 1615
    //   #167	-> 1623
    //   #168	-> 1631
    //   #171	-> 1646
    //   #172	-> 1653
    //   #173	-> 1662
    //   #174	-> 1677
    //   #175	-> 1686
    //   #176	-> 1696
    //   #181	-> 1708
    //   #182	-> 1724
    //   #184	-> 1733
    //   #185	-> 1750
    //   #186	-> 1765
    //   #187	-> 1771
    //   #188	-> 1781
    //   #189	-> 1803
    //   #190	-> 1834
    //   #191	-> 1856
    //   #192	-> 1869
    //   #193	-> 1909
    //   #194	-> 1942
    //   #192	-> 1950
    //   #196	-> 1957
    //   #197	-> 1981
    //   #198	-> 1991
    //   #199	-> 2008
    //   #200	-> 2021
    //   #201	-> 2029
    //   #203	-> 2073
    //   #206	-> 2111
    //   #207	-> 2124
    //   #208	-> 2132
    //   #210	-> 2178
    //   #213	-> 2218
    //   #214	-> 2233
    //   #215	-> 2244
    //   #216	-> 2275
    //   #217	-> 2315
    //   #218	-> 2346
    //   #219	-> 2365
    //   #220	-> 2384
    //   #222	-> 2403
    //   #223	-> 2420
    //   #224	-> 2433
    //   #225	-> 2446
    //   #226	-> 2459
    //   #227	-> 2472
    //   #228	-> 2485
    //   #229	-> 2498
    //   #230	-> 2514
    //   #231	-> 2529
    //   #230	-> 2575
    //   #233	-> 2581
    //   #234	-> 2589
    //   #235	-> 2619
    //   #236	-> 2626
    //   #237	-> 2638
    //   #238	-> 2655
    //   #239	-> 2672
    //   #240	-> 2686
    //   #242	-> 2698
    //   #243	-> 2713
    //   #244	-> 2757
    //   #245	-> 2788
    //   #246	-> 2795
    //   #247	-> 2803
    //   #248	-> 2814
    //   #249	-> 2817
    //   #253	-> 2820
    //   #256	-> 2823
    //   #257	-> 2855
    //   #258	-> 2862
    //   #259	-> 2874
    //   #260	-> 2890
    //   #261	-> 2907
    //   #262	-> 2924
    //   #263	-> 2936
    //   #264	-> 2948
    //   #267	-> 2963
    //   #268	-> 2976
    //   #269	-> 3016
    //   #270	-> 3055
    //   #268	-> 3063
    //   #272	-> 3067
    //   #273	-> 3074
    //   #274	-> 3081
    //   #275	-> 3088
    //   #276	-> 3094
    //   #234	-> 3100
    //   #280	-> 3106
    //   #281	-> 3123
    //   #285	-> 3135
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   131	25	47	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   224	40	47	_livingEntity7	Lnet/minecraft/world/entity/LivingEntity;
    //   279	38	47	_livingEntity8	Lnet/minecraft/world/entity/LivingEntity;
    //   338	8	47	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   422	8	47	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   452	8	48	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   733	54	52	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   670	120	49	_center	Lnet/minecraft/world/phys/Vec3;
    //   702	88	50	_entfound	Ljava/util/List;
    //   474	338	48	index0	I
    //   854	22	47	_entity	Lnet/minecraft/world/entity/Mob;
    //   869	7	48	_ent	Lnet/minecraft/world/entity/LivingEntity;
    //   936	48	47	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1016	31	47	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1231	25	47	_level	Lnet/minecraft/world/level/Level;
    //   1386	138	47	index1	I
    //   1542	32	47	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1869	85	47	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2021	90	47	_level	Lnet/minecraft/world/level/Level;
    //   2124	94	47	_level	Lnet/minecraft/world/level/Level;
    //   2517	64	47	index2	I
    //   2788	32	51	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   2713	110	48	_center	Lnet/minecraft/world/phys/Vec3;
    //   2757	66	49	_entfound	Ljava/util/List;
    //   2976	91	48	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2592	514	47	index3	I
    //   0	3136	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	3136	1	x	D
    //   0	3136	3	y	D
    //   0	3136	5	z	D
    //   0	3136	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	3127	8	logic_a	Z
    //   12	3124	9	pitch	Z
    //   15	3121	10	SUCCESS	Z
    //   18	3118	11	logic_b	Z
    //   21	3115	12	entity_a	Lnet/minecraft/world/entity/Entity;
    //   24	3112	13	dis	D
    //   27	3109	15	x_pos	D
    //   30	3106	17	y_pos	D
    //   33	3103	19	z_pos	D
    //   36	3100	21	yaw	D
    //   39	3097	23	picth	D
    //   42	3094	25	yaw2	D
    //   45	3091	27	pitch2	D
    //   48	3088	29	power	D
    //   51	3085	31	strength	D
    //   54	3082	33	distance	D
    //   57	3079	35	d	D
    //   60	3076	37	range	D
    //   63	3073	39	CNT6	D
    //   66	3070	41	y_power	D
    //   69	3067	43	z_power	D
    //   72	3064	45	x_power	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   702	88	50	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
    //   2757	66	49	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ZonbaProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */