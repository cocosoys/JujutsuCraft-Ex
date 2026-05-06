package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class DivergentFistProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: dconst_0
    //   7: dstore #8
    //   9: dconst_0
    //   10: dstore #10
    //   12: dconst_0
    //   13: dstore #12
    //   15: dconst_0
    //   16: dstore #14
    //   18: dconst_0
    //   19: dstore #16
    //   21: dconst_0
    //   22: dstore #18
    //   24: dconst_0
    //   25: dstore #20
    //   27: dconst_0
    //   28: dstore #22
    //   30: dconst_0
    //   31: dstore #24
    //   33: dconst_0
    //   34: dstore #26
    //   36: dconst_0
    //   37: dstore #28
    //   39: dconst_0
    //   40: dstore #30
    //   42: dconst_0
    //   43: dstore #32
    //   45: dconst_0
    //   46: dstore #34
    //   48: dconst_0
    //   49: dstore #36
    //   51: dconst_1
    //   52: aload #7
    //   54: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   57: ldc 'cnt6'
    //   59: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   62: ldc2_w 0.1
    //   65: dmul
    //   66: dadd
    //   67: dstore #8
    //   69: aload #7
    //   71: instanceof net/minecraft/world/entity/LivingEntity
    //   74: ifeq -> 109
    //   77: aload #7
    //   79: checkcast net/minecraft/world/entity/LivingEntity
    //   82: astore #38
    //   84: aload #38
    //   86: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   89: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   92: ifeq -> 109
    //   95: aload #38
    //   97: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   100: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   103: invokevirtual m_19564_ : ()I
    //   106: goto -> 110
    //   109: iconst_0
    //   110: bipush #50
    //   112: invokestatic min : (II)I
    //   115: i2d
    //   116: dload #8
    //   118: dmul
    //   119: dstore #10
    //   121: aload #7
    //   123: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   126: dstore #18
    //   128: aload #7
    //   130: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   133: ldc 'cnt7'
    //   135: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   138: dconst_0
    //   139: dcmpl
    //   140: ifne -> 659
    //   143: aload #7
    //   145: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   148: ldc 'skill'
    //   150: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   153: dstore #12
    //   155: aload #7
    //   157: instanceof net/minecraft/world/entity/LivingEntity
    //   160: ifeq -> 210
    //   163: aload #7
    //   165: checkcast net/minecraft/world/entity/LivingEntity
    //   168: astore #38
    //   170: aload #38
    //   172: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   175: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   178: invokevirtual get : ()Ljava/lang/Object;
    //   181: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   184: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   187: ifeq -> 210
    //   190: aload #38
    //   192: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   195: invokevirtual get : ()Ljava/lang/Object;
    //   198: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   201: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   204: ldc2_w -7.0
    //   207: invokevirtual m_22100_ : (D)V
    //   210: aload #7
    //   212: instanceof net/minecraft/world/entity/LivingEntity
    //   215: ifeq -> 263
    //   218: aload #7
    //   220: checkcast net/minecraft/world/entity/LivingEntity
    //   223: astore #38
    //   225: aload #38
    //   227: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   230: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   233: invokevirtual get : ()Ljava/lang/Object;
    //   236: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   239: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   242: ifeq -> 263
    //   245: aload #38
    //   247: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   250: invokevirtual get : ()Ljava/lang/Object;
    //   253: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   256: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   259: dconst_0
    //   260: invokevirtual m_22100_ : (D)V
    //   263: aload_0
    //   264: dload_1
    //   265: dload_3
    //   266: dload #5
    //   268: aload #7
    //   270: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   273: aload #7
    //   275: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   278: ldc 'cnt2'
    //   280: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   283: dconst_1
    //   284: dcmpl
    //   285: ifne -> 294
    //   288: aload_0
    //   289: aload #7
    //   291: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   294: aload #7
    //   296: instanceof net/minecraft/world/entity/LivingEntity
    //   299: ifeq -> 347
    //   302: aload #7
    //   304: checkcast net/minecraft/world/entity/LivingEntity
    //   307: astore #38
    //   309: aload #38
    //   311: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   314: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   317: invokevirtual get : ()Ljava/lang/Object;
    //   320: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   323: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   326: ifeq -> 347
    //   329: aload #38
    //   331: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   334: invokevirtual get : ()Ljava/lang/Object;
    //   337: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   340: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   343: dconst_0
    //   344: invokevirtual m_22100_ : (D)V
    //   347: aload #7
    //   349: instanceof net/minecraft/world/entity/LivingEntity
    //   352: ifeq -> 400
    //   355: aload #7
    //   357: checkcast net/minecraft/world/entity/LivingEntity
    //   360: astore #38
    //   362: aload #38
    //   364: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   367: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   370: invokevirtual get : ()Ljava/lang/Object;
    //   373: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   376: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   379: ifeq -> 400
    //   382: aload #38
    //   384: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   387: invokevirtual get : ()Ljava/lang/Object;
    //   390: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   393: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   396: dconst_0
    //   397: invokevirtual m_22100_ : (D)V
    //   400: aload #7
    //   402: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   405: ldc 'skill'
    //   407: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   410: dconst_0
    //   411: dcmpl
    //   412: ifne -> 1058
    //   415: aload #7
    //   417: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   420: ldc 'skill'
    //   422: dload #12
    //   424: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   427: aload #7
    //   429: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   432: ldc 'cnt7'
    //   434: dconst_1
    //   435: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   438: aload #7
    //   440: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   443: ldc 'cnt1'
    //   445: dconst_0
    //   446: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   449: aload #7
    //   451: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   454: ldc 'attack'
    //   456: iconst_0
    //   457: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   460: aload #7
    //   462: invokevirtual m_146908_ : ()F
    //   465: ldc 90.0
    //   467: fadd
    //   468: f2d
    //   469: invokestatic toRadians : (D)D
    //   472: dstore #30
    //   474: aload #7
    //   476: invokevirtual m_146909_ : ()F
    //   479: f2d
    //   480: invokestatic toRadians : (D)D
    //   483: dstore #22
    //   485: aload #7
    //   487: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   490: ldc 'x_pos'
    //   492: aload #7
    //   494: invokevirtual m_20185_ : ()D
    //   497: dload #30
    //   499: invokestatic cos : (D)D
    //   502: dload #22
    //   504: invokestatic cos : (D)D
    //   507: dmul
    //   508: dconst_0
    //   509: dmul
    //   510: dadd
    //   511: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   514: aload #7
    //   516: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   519: ldc 'y_pos'
    //   521: aload #7
    //   523: invokevirtual m_20186_ : ()D
    //   526: aload #7
    //   528: invokevirtual m_20206_ : ()F
    //   531: f2d
    //   532: ldc2_w 0.75
    //   535: dmul
    //   536: dadd
    //   537: dload #22
    //   539: invokestatic sin : (D)D
    //   542: ldc2_w -1.0
    //   545: dmul
    //   546: dconst_0
    //   547: dmul
    //   548: dadd
    //   549: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   552: aload #7
    //   554: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   557: ldc 'z_pos'
    //   559: aload #7
    //   561: invokevirtual m_20189_ : ()D
    //   564: dload #30
    //   566: invokestatic sin : (D)D
    //   569: dload #22
    //   571: invokestatic cos : (D)D
    //   574: dmul
    //   575: dconst_0
    //   576: dmul
    //   577: dadd
    //   578: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   581: aload #7
    //   583: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   586: ldc 'x_power'
    //   588: aload #7
    //   590: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   593: getfield f_82479_ : D
    //   596: ldc2_w 0.5
    //   599: dmul
    //   600: dload #18
    //   602: dmul
    //   603: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   606: aload #7
    //   608: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   611: ldc 'y_power'
    //   613: aload #7
    //   615: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   618: getfield f_82480_ : D
    //   621: ldc2_w 0.5
    //   624: dmul
    //   625: dload #18
    //   627: dmul
    //   628: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   631: aload #7
    //   633: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   636: ldc 'z_power'
    //   638: aload #7
    //   640: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   643: getfield f_82481_ : D
    //   646: ldc2_w 0.5
    //   649: dmul
    //   650: dload #18
    //   652: dmul
    //   653: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   656: goto -> 1058
    //   659: aload #7
    //   661: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   664: ldc 'cnt1'
    //   666: aload #7
    //   668: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   671: ldc 'cnt1'
    //   673: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   676: dconst_1
    //   677: dadd
    //   678: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   681: aload #7
    //   683: instanceof net/minecraft/world/entity/LivingEntity
    //   686: ifeq -> 727
    //   689: aload #7
    //   691: checkcast net/minecraft/world/entity/LivingEntity
    //   694: astore #38
    //   696: aload #38
    //   698: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PHYSICAL_GIFTED_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   701: invokevirtual get : ()Ljava/lang/Object;
    //   704: checkcast net/minecraft/world/effect/MobEffect
    //   707: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   710: ifeq -> 727
    //   713: aload #7
    //   715: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   718: ldc 'skill'
    //   720: dconst_0
    //   721: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   724: goto -> 1058
    //   727: aload #7
    //   729: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   732: ldc 'cnt1'
    //   734: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   737: dconst_0
    //   738: dcmpl
    //   739: ifle -> 1058
    //   742: dconst_1
    //   743: aload #7
    //   745: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   748: ldc 'cnt6'
    //   750: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   753: ldc2_w 0.2
    //   756: dmul
    //   757: dadd
    //   758: dstore #8
    //   760: aload #7
    //   762: instanceof net/minecraft/world/entity/LivingEntity
    //   765: ifeq -> 800
    //   768: aload #7
    //   770: checkcast net/minecraft/world/entity/LivingEntity
    //   773: astore #39
    //   775: aload #39
    //   777: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   780: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   783: ifeq -> 800
    //   786: aload #39
    //   788: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   791: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   794: invokevirtual m_19564_ : ()I
    //   797: goto -> 801
    //   800: iconst_0
    //   801: bipush #50
    //   803: invokestatic min : (II)I
    //   806: i2d
    //   807: dload #8
    //   809: dmul
    //   810: dstore #10
    //   812: aload #7
    //   814: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   817: ldc2_w 2.0
    //   820: invokestatic pow : (DD)D
    //   823: dstore #18
    //   825: ldc2_w 11.0
    //   828: dstore #34
    //   830: iconst_0
    //   831: istore #39
    //   833: iload #39
    //   835: dload #34
    //   837: d2i
    //   838: if_icmpge -> 1047
    //   841: aload #7
    //   843: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   846: ldc 'x_pos'
    //   848: aload #7
    //   850: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   853: ldc 'x_pos'
    //   855: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   858: aload #7
    //   860: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   863: ldc 'x_power'
    //   865: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   868: dadd
    //   869: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   872: aload #7
    //   874: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   877: ldc 'y_pos'
    //   879: aload #7
    //   881: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   884: ldc 'y_pos'
    //   886: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   889: aload #7
    //   891: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   894: ldc 'y_power'
    //   896: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   899: dadd
    //   900: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   903: aload #7
    //   905: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   908: ldc 'z_pos'
    //   910: aload #7
    //   912: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   915: ldc 'z_pos'
    //   917: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   920: aload #7
    //   922: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   925: ldc 'z_power'
    //   927: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   930: dadd
    //   931: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   934: aload #7
    //   936: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   939: ldc 'x_pos'
    //   941: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   944: dstore #20
    //   946: aload #7
    //   948: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   951: ldc 'y_pos'
    //   953: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   956: dstore #24
    //   958: aload #7
    //   960: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   963: ldc 'z_pos'
    //   965: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   968: dstore #26
    //   970: aload #7
    //   972: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   975: ldc 'Damage'
    //   977: ldc2_w 12.0
    //   980: dload #8
    //   982: dmul
    //   983: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   986: aload #7
    //   988: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   991: ldc 'knockback'
    //   993: ldc2_w 0.25
    //   996: dload #8
    //   998: dmul
    //   999: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1002: aload #7
    //   1004: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1007: ldc 'Range'
    //   1009: ldc2_w 4.0
    //   1012: dload #18
    //   1014: dmul
    //   1015: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1018: aload #7
    //   1020: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1023: ldc 'projectile_type'
    //   1025: dconst_1
    //   1026: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1029: aload_0
    //   1030: dload #20
    //   1032: dload #24
    //   1034: dload #26
    //   1036: aload #7
    //   1038: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1041: iinc #39, 1
    //   1044: goto -> 833
    //   1047: aload #7
    //   1049: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1052: ldc 'skill'
    //   1054: dconst_0
    //   1055: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1058: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #13	-> 0
    //   #14	-> 5
    //   #15	-> 6
    //   #16	-> 9
    //   #17	-> 12
    //   #18	-> 15
    //   #19	-> 18
    //   #20	-> 21
    //   #21	-> 24
    //   #22	-> 27
    //   #23	-> 30
    //   #24	-> 33
    //   #25	-> 36
    //   #26	-> 39
    //   #27	-> 42
    //   #28	-> 45
    //   #29	-> 48
    //   #30	-> 51
    //   #31	-> 69
    //   #32	-> 121
    //   #33	-> 128
    //   #34	-> 143
    //   #35	-> 155
    //   #36	-> 190
    //   #37	-> 210
    //   #38	-> 245
    //   #39	-> 263
    //   #40	-> 273
    //   #41	-> 288
    //   #43	-> 294
    //   #44	-> 329
    //   #45	-> 347
    //   #46	-> 382
    //   #47	-> 400
    //   #48	-> 415
    //   #49	-> 427
    //   #50	-> 438
    //   #51	-> 449
    //   #52	-> 460
    //   #53	-> 474
    //   #54	-> 485
    //   #55	-> 514
    //   #56	-> 552
    //   #57	-> 581
    //   #58	-> 606
    //   #59	-> 631
    //   #62	-> 659
    //   #63	-> 681
    //   #64	-> 713
    //   #66	-> 727
    //   #67	-> 742
    //   #68	-> 760
    //   #69	-> 812
    //   #70	-> 825
    //   #71	-> 830
    //   #72	-> 841
    //   #73	-> 872
    //   #74	-> 903
    //   #75	-> 934
    //   #76	-> 946
    //   #77	-> 958
    //   #78	-> 970
    //   #79	-> 986
    //   #80	-> 1002
    //   #81	-> 1018
    //   #82	-> 1029
    //   #71	-> 1041
    //   #84	-> 1047
    //   #88	-> 1058
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   84	25	38	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   170	40	38	_livingEntity4	Lnet/minecraft/world/entity/LivingEntity;
    //   225	38	38	_livingEntity5	Lnet/minecraft/world/entity/LivingEntity;
    //   309	38	38	_livingEntity7	Lnet/minecraft/world/entity/LivingEntity;
    //   362	38	38	_livingEntity8	Lnet/minecraft/world/entity/LivingEntity;
    //   696	31	38	_livEnt31	Lnet/minecraft/world/entity/LivingEntity;
    //   775	25	39	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   833	214	39	index0	I
    //   0	1059	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1059	1	x	D
    //   0	1059	3	y	D
    //   0	1059	5	z	D
    //   0	1059	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1050	8	CNT6	D
    //   12	1047	10	strength	D
    //   15	1044	12	old_skill	D
    //   18	1041	14	old_cooldownticks	D
    //   21	1038	16	old_level	D
    //   24	1035	18	range	D
    //   27	1032	20	x_pos	D
    //   30	1029	22	pitch	D
    //   33	1026	24	y_pos	D
    //   36	1023	26	z_pos	D
    //   39	1020	28	old_tick	D
    //   42	1017	30	yaw	D
    //   45	1014	32	weapon_size	D
    //   48	1011	34	loop_num	D
    //   51	1008	36	attack_reach	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\DivergentFistProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */