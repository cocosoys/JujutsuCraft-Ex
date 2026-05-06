package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SkillDoorsProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: ldc ''
    //   7: astore_2
    //   8: aconst_null
    //   9: astore_3
    //   10: iconst_0
    //   11: istore #4
    //   13: dconst_0
    //   14: dstore #5
    //   16: dconst_0
    //   17: dstore #7
    //   19: dconst_0
    //   20: dstore #9
    //   22: dconst_0
    //   23: dstore #11
    //   25: dconst_0
    //   26: dstore #13
    //   28: dconst_0
    //   29: dstore #15
    //   31: dconst_0
    //   32: dstore #17
    //   34: dconst_0
    //   35: dstore #19
    //   37: dconst_0
    //   38: dstore #21
    //   40: dconst_0
    //   41: dstore #23
    //   43: aload_1
    //   44: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   47: ldc 'cnt1'
    //   49: aload_1
    //   50: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   53: ldc 'cnt1'
    //   55: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   58: dconst_1
    //   59: dadd
    //   60: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   63: aload_1
    //   64: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   67: ldc 'cnt1'
    //   69: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   72: dconst_1
    //   73: dcmpl
    //   74: ifne -> 1583
    //   77: aload_1
    //   78: instanceof net/minecraft/world/entity/LivingEntity
    //   81: ifeq -> 99
    //   84: aload_1
    //   85: checkcast net/minecraft/world/entity/LivingEntity
    //   88: astore #25
    //   90: aload #25
    //   92: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   95: iconst_1
    //   96: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   99: aload_1
    //   100: instanceof net/minecraft/world/entity/Mob
    //   103: ifeq -> 120
    //   106: aload_1
    //   107: checkcast net/minecraft/world/entity/Mob
    //   110: astore #25
    //   112: aload #25
    //   114: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   117: goto -> 121
    //   120: aconst_null
    //   121: instanceof net/minecraft/world/entity/LivingEntity
    //   124: ifeq -> 282
    //   127: aload_1
    //   128: instanceof net/minecraft/world/entity/LivingEntity
    //   131: ifeq -> 172
    //   134: aload_1
    //   135: checkcast net/minecraft/world/entity/LivingEntity
    //   138: astore #26
    //   140: aload #26
    //   142: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   145: invokevirtual m_5776_ : ()Z
    //   148: ifne -> 172
    //   151: aload #26
    //   153: new net/minecraft/world/effect/MobEffectInstance
    //   156: dup
    //   157: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   160: iconst_5
    //   161: bipush #9
    //   163: iconst_0
    //   164: iconst_0
    //   165: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   168: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   171: pop
    //   172: aload_1
    //   173: instanceof net/minecraft/world/entity/Mob
    //   176: ifeq -> 193
    //   179: aload_1
    //   180: checkcast net/minecraft/world/entity/Mob
    //   183: astore #26
    //   185: aload #26
    //   187: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   190: goto -> 194
    //   193: aconst_null
    //   194: invokevirtual m_20185_ : ()D
    //   197: aload_1
    //   198: instanceof net/minecraft/world/entity/Mob
    //   201: ifeq -> 218
    //   204: aload_1
    //   205: checkcast net/minecraft/world/entity/Mob
    //   208: astore #27
    //   210: aload #27
    //   212: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   215: goto -> 219
    //   218: aconst_null
    //   219: invokevirtual m_20186_ : ()D
    //   222: aload_1
    //   223: instanceof net/minecraft/world/entity/Mob
    //   226: ifeq -> 243
    //   229: aload_1
    //   230: checkcast net/minecraft/world/entity/Mob
    //   233: astore #26
    //   235: aload #26
    //   237: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   240: goto -> 244
    //   243: aconst_null
    //   244: invokevirtual m_20206_ : ()F
    //   247: f2d
    //   248: ldc2_w 0.5
    //   251: dmul
    //   252: dadd
    //   253: aload_1
    //   254: instanceof net/minecraft/world/entity/Mob
    //   257: ifeq -> 274
    //   260: aload_1
    //   261: checkcast net/minecraft/world/entity/Mob
    //   264: astore #26
    //   266: aload #26
    //   268: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   271: goto -> 275
    //   274: aconst_null
    //   275: invokevirtual m_20189_ : ()D
    //   278: aload_1
    //   279: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   282: ldc2_w 6.0
    //   285: dstore #19
    //   287: iconst_0
    //   288: istore #25
    //   290: iload #25
    //   292: iconst_4
    //   293: if_icmpge -> 638
    //   296: aload_1
    //   297: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   300: new net/minecraft/world/level/ClipContext
    //   303: dup
    //   304: aload_1
    //   305: fconst_1
    //   306: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   309: aload_1
    //   310: fconst_1
    //   311: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   314: aload_1
    //   315: fconst_1
    //   316: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   319: dload #19
    //   321: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   324: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   327: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   330: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   333: aload_1
    //   334: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   337: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   340: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   343: invokevirtual m_123341_ : ()I
    //   346: i2d
    //   347: dstore #5
    //   349: aload_1
    //   350: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   353: new net/minecraft/world/level/ClipContext
    //   356: dup
    //   357: aload_1
    //   358: fconst_1
    //   359: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   362: aload_1
    //   363: fconst_1
    //   364: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   367: aload_1
    //   368: fconst_1
    //   369: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   372: dload #19
    //   374: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   377: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   380: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   383: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   386: aload_1
    //   387: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   390: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   393: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   396: invokevirtual m_123342_ : ()I
    //   399: i2d
    //   400: dstore #7
    //   402: aload_1
    //   403: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   406: new net/minecraft/world/level/ClipContext
    //   409: dup
    //   410: aload_1
    //   411: fconst_1
    //   412: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   415: aload_1
    //   416: fconst_1
    //   417: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   420: aload_1
    //   421: fconst_1
    //   422: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   425: dload #19
    //   427: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   430: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   433: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   436: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   439: aload_1
    //   440: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   443: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   446: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   449: invokevirtual m_123343_ : ()I
    //   452: i2d
    //   453: dstore #9
    //   455: new net/minecraft/world/phys/Vec3
    //   458: dup
    //   459: dload #5
    //   461: dload #7
    //   463: dload #9
    //   465: invokespecial <init> : (DDD)V
    //   468: astore #26
    //   470: aload_0
    //   471: ldc net/minecraft/world/entity/Entity
    //   473: new net/minecraft/world/phys/AABB
    //   476: dup
    //   477: aload #26
    //   479: aload #26
    //   481: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   484: ldc2_w 6.0
    //   487: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   490: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   495: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   500: astore #27
    //   502: aload #27
    //   504: invokeinterface iterator : ()Ljava/util/Iterator;
    //   509: astore #28
    //   511: aload #28
    //   513: invokeinterface hasNext : ()Z
    //   518: ifeq -> 616
    //   521: aload #28
    //   523: invokeinterface next : ()Ljava/lang/Object;
    //   528: checkcast net/minecraft/world/entity/Entity
    //   531: astore #29
    //   533: aload_1
    //   534: aload #29
    //   536: if_acmpeq -> 613
    //   539: aload_0
    //   540: aload_1
    //   541: aload #29
    //   543: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   546: ifeq -> 613
    //   549: aload #29
    //   551: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   554: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   557: new net/minecraft/resources/ResourceLocation
    //   560: dup
    //   561: ldc 'forge:ranged_ammo'
    //   563: invokespecial <init> : (Ljava/lang/String;)V
    //   566: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   569: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   572: ifne -> 613
    //   575: iconst_1
    //   576: istore #4
    //   578: aload #29
    //   580: invokevirtual m_20185_ : ()D
    //   583: dstore #5
    //   585: aload #29
    //   587: invokevirtual m_20186_ : ()D
    //   590: aload #29
    //   592: invokevirtual m_20206_ : ()F
    //   595: f2d
    //   596: ldc2_w 0.75
    //   599: dmul
    //   600: dadd
    //   601: dstore #7
    //   603: aload #29
    //   605: invokevirtual m_20189_ : ()D
    //   608: dstore #9
    //   610: goto -> 616
    //   613: goto -> 511
    //   616: iload #4
    //   618: ifeq -> 624
    //   621: goto -> 638
    //   624: dload #19
    //   626: ldc2_w 6.0
    //   629: dadd
    //   630: dstore #19
    //   632: iinc #25, 1
    //   635: goto -> 290
    //   638: aload_1
    //   639: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   642: ldc 'x_pos'
    //   644: dload #5
    //   646: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   649: aload_1
    //   650: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   653: ldc_w 'y_pos'
    //   656: dload #7
    //   658: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   661: aload_1
    //   662: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   665: ldc_w 'z_pos'
    //   668: dload #9
    //   670: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   673: bipush #50
    //   675: aload_1
    //   676: instanceof net/minecraft/world/entity/LivingEntity
    //   679: ifeq -> 713
    //   682: aload_1
    //   683: checkcast net/minecraft/world/entity/LivingEntity
    //   686: astore #25
    //   688: aload #25
    //   690: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   693: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   696: ifeq -> 713
    //   699: aload #25
    //   701: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   704: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   707: invokevirtual m_19564_ : ()I
    //   710: goto -> 714
    //   713: iconst_0
    //   714: iconst_5
    //   715: imul
    //   716: iadd
    //   717: i2d
    //   718: dstore #11
    //   720: aload_1
    //   721: instanceof net/minecraft/world/entity/LivingEntity
    //   724: ifeq -> 1057
    //   727: aload_1
    //   728: checkcast net/minecraft/world/entity/LivingEntity
    //   731: astore #25
    //   733: aload #25
    //   735: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   738: invokevirtual get : ()Ljava/lang/Object;
    //   741: checkcast net/minecraft/world/effect/MobEffect
    //   744: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   747: ifeq -> 1057
    //   750: aload_1
    //   751: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   754: ldc_w 'Failed'
    //   757: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   760: ifne -> 1057
    //   763: dconst_0
    //   764: dstore #17
    //   766: aload_1
    //   767: instanceof net/minecraft/world/entity/LivingEntity
    //   770: ifeq -> 834
    //   773: aload_1
    //   774: checkcast net/minecraft/world/entity/LivingEntity
    //   777: astore #27
    //   779: aload #27
    //   781: getstatic net/minecraft/world/effect/MobEffects.f_19621_ : Lnet/minecraft/world/effect/MobEffect;
    //   784: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   787: ifeq -> 834
    //   790: aload_1
    //   791: instanceof net/minecraft/world/entity/LivingEntity
    //   794: ifeq -> 828
    //   797: aload_1
    //   798: checkcast net/minecraft/world/entity/LivingEntity
    //   801: astore #26
    //   803: aload #26
    //   805: getstatic net/minecraft/world/effect/MobEffects.f_19621_ : Lnet/minecraft/world/effect/MobEffect;
    //   808: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   811: ifeq -> 828
    //   814: aload #26
    //   816: getstatic net/minecraft/world/effect/MobEffects.f_19621_ : Lnet/minecraft/world/effect/MobEffect;
    //   819: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   822: invokevirtual m_19564_ : ()I
    //   825: goto -> 829
    //   828: iconst_0
    //   829: iconst_2
    //   830: iadd
    //   831: goto -> 835
    //   834: iconst_1
    //   835: i2d
    //   836: dstore #23
    //   838: dload #23
    //   840: aload_1
    //   841: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   844: ldc_w 'mode_hakari'
    //   847: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   850: dconst_1
    //   851: dcmpl
    //   852: ifeq -> 872
    //   855: aload_1
    //   856: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   859: ldc_w 'mode_hakari'
    //   862: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   865: ldc2_w 2.0
    //   868: dcmpl
    //   869: ifne -> 876
    //   872: iconst_5
    //   873: goto -> 877
    //   876: iconst_0
    //   877: i2d
    //   878: dadd
    //   879: dstore #23
    //   881: iconst_0
    //   882: istore #26
    //   884: iload #26
    //   886: dload #23
    //   888: d2i
    //   889: if_icmpge -> 993
    //   892: dload #17
    //   894: dstore #21
    //   896: invokestatic random : ()D
    //   899: dstore #17
    //   901: dload #17
    //   903: ldc2_w 0.8
    //   906: dcmpg
    //   907: ifge -> 916
    //   910: dconst_1
    //   911: dstore #17
    //   913: goto -> 975
    //   916: dload #17
    //   918: ldc2_w 0.9
    //   921: dcmpg
    //   922: ifge -> 933
    //   925: ldc2_w 2.0
    //   928: dstore #17
    //   930: goto -> 975
    //   933: dload #17
    //   935: ldc2_w 0.95
    //   938: dcmpg
    //   939: ifge -> 950
    //   942: ldc2_w 3.0
    //   945: dstore #17
    //   947: goto -> 975
    //   950: dload #17
    //   952: ldc2_w 0.99
    //   955: dcmpg
    //   956: ifge -> 967
    //   959: ldc2_w 4.0
    //   962: dstore #17
    //   964: goto -> 975
    //   967: ldc2_w 5.0
    //   970: dstore #17
    //   972: goto -> 993
    //   975: dload #21
    //   977: dload #17
    //   979: dcmpl
    //   980: ifle -> 987
    //   983: dload #21
    //   985: dstore #17
    //   987: iinc #26, 1
    //   990: goto -> 884
    //   993: aload_1
    //   994: instanceof net/minecraft/world/entity/LivingEntity
    //   997: ifeq -> 1054
    //   1000: aload_1
    //   1001: checkcast net/minecraft/world/entity/LivingEntity
    //   1004: astore #26
    //   1006: aload #26
    //   1008: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   1011: invokevirtual get : ()Ljava/lang/Object;
    //   1014: checkcast net/minecraft/world/effect/MobEffect
    //   1017: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1020: ifeq -> 1054
    //   1023: aload_1
    //   1024: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1027: ldc_w 'Reserve'
    //   1030: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1033: dconst_0
    //   1034: dcmpl
    //   1035: ifne -> 1054
    //   1038: aload_1
    //   1039: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1042: ldc_w 'Reserve'
    //   1045: dload #17
    //   1047: invokestatic round : (D)J
    //   1050: l2d
    //   1051: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1054: goto -> 1060
    //   1057: dconst_1
    //   1058: dstore #17
    //   1060: aload_0
    //   1061: instanceof net/minecraft/server/level/ServerLevel
    //   1064: ifeq -> 1583
    //   1067: aload_0
    //   1068: checkcast net/minecraft/server/level/ServerLevel
    //   1071: astore #25
    //   1073: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ENTITY_DOORS : Lnet/minecraftforge/registries/RegistryObject;
    //   1076: invokevirtual get : ()Ljava/lang/Object;
    //   1079: checkcast net/minecraft/world/entity/EntityType
    //   1082: aload #25
    //   1084: aconst_null
    //   1085: aconst_null
    //   1086: dload #5
    //   1088: dload #7
    //   1090: dload #9
    //   1092: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1095: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1098: iconst_0
    //   1099: iconst_0
    //   1100: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1103: astore #26
    //   1105: aload #26
    //   1107: ifnull -> 1583
    //   1110: aload #26
    //   1112: aload_0
    //   1113: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1118: invokeinterface m_188501_ : ()F
    //   1123: ldc_w 360.0
    //   1126: fmul
    //   1127: invokevirtual m_146922_ : (F)V
    //   1130: aload_1
    //   1131: aload #26
    //   1133: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1136: aload #26
    //   1138: astore #27
    //   1140: aload #27
    //   1142: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1145: invokevirtual m_5776_ : ()Z
    //   1148: ifne -> 1243
    //   1151: aload #27
    //   1153: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1156: ifnull -> 1243
    //   1159: aload #27
    //   1161: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1164: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1167: new net/minecraft/commands/CommandSourceStack
    //   1170: dup
    //   1171: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1174: aload #27
    //   1176: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1179: aload #27
    //   1181: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1184: aload #27
    //   1186: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1189: instanceof net/minecraft/server/level/ServerLevel
    //   1192: ifeq -> 1206
    //   1195: aload #27
    //   1197: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1200: checkcast net/minecraft/server/level/ServerLevel
    //   1203: goto -> 1207
    //   1206: aconst_null
    //   1207: iconst_4
    //   1208: aload #27
    //   1210: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1213: invokeinterface getString : ()Ljava/lang/String;
    //   1218: aload #27
    //   1220: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1223: aload #27
    //   1225: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1228: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1231: aload #27
    //   1233: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1236: ldc_w 'data merge entity @s {NoAI:1b,Invulnerable:1b}'
    //   1239: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1242: pop
    //   1243: aload #26
    //   1245: astore #27
    //   1247: aload #27
    //   1249: aload_1
    //   1250: invokevirtual m_146908_ : ()F
    //   1253: invokevirtual m_146922_ : (F)V
    //   1256: aload #27
    //   1258: aload_1
    //   1259: invokevirtual m_146909_ : ()F
    //   1262: invokevirtual m_146926_ : (F)V
    //   1265: aload #27
    //   1267: aload #27
    //   1269: invokevirtual m_146908_ : ()F
    //   1272: invokevirtual m_5618_ : (F)V
    //   1275: aload #27
    //   1277: aload #27
    //   1279: invokevirtual m_146908_ : ()F
    //   1282: invokevirtual m_5616_ : (F)V
    //   1285: aload #27
    //   1287: aload #27
    //   1289: invokevirtual m_146908_ : ()F
    //   1292: putfield f_19859_ : F
    //   1295: aload #27
    //   1297: aload #27
    //   1299: invokevirtual m_146909_ : ()F
    //   1302: putfield f_19860_ : F
    //   1305: aload #27
    //   1307: instanceof net/minecraft/world/entity/LivingEntity
    //   1310: ifeq -> 1340
    //   1313: aload #27
    //   1315: checkcast net/minecraft/world/entity/LivingEntity
    //   1318: astore #28
    //   1320: aload #28
    //   1322: aload #28
    //   1324: invokevirtual m_146908_ : ()F
    //   1327: putfield f_20884_ : F
    //   1330: aload #28
    //   1332: aload #28
    //   1334: invokevirtual m_146908_ : ()F
    //   1337: putfield f_20886_ : F
    //   1340: aload #26
    //   1342: instanceof net/minecraft/world/entity/LivingEntity
    //   1345: ifeq -> 1382
    //   1348: aload #26
    //   1350: checkcast net/minecraft/world/entity/LivingEntity
    //   1353: astore #27
    //   1355: aload #27
    //   1357: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1360: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1363: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1366: ifeq -> 1382
    //   1369: aload #27
    //   1371: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1374: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1377: dload #11
    //   1379: invokevirtual m_22100_ : (D)V
    //   1382: aload #26
    //   1384: instanceof net/minecraft/world/entity/LivingEntity
    //   1387: ifeq -> 1405
    //   1390: aload #26
    //   1392: checkcast net/minecraft/world/entity/LivingEntity
    //   1395: astore #27
    //   1397: aload #27
    //   1399: dload #11
    //   1401: d2f
    //   1402: invokevirtual m_21153_ : (F)V
    //   1405: dload #17
    //   1407: dconst_1
    //   1408: dcmpl
    //   1409: ifne -> 1438
    //   1412: aload #26
    //   1414: instanceof net/mcreator/jujutsucraft/entity/EntityDoorsEntity
    //   1417: ifeq -> 1435
    //   1420: aload #26
    //   1422: checkcast net/mcreator/jujutsucraft/entity/EntityDoorsEntity
    //   1425: astore #27
    //   1427: aload #27
    //   1429: ldc_w 'door_white'
    //   1432: invokevirtual setTexture : (Ljava/lang/String;)V
    //   1435: goto -> 1575
    //   1438: dload #17
    //   1440: ldc2_w 2.0
    //   1443: dcmpl
    //   1444: ifne -> 1473
    //   1447: aload #26
    //   1449: instanceof net/mcreator/jujutsucraft/entity/EntityDoorsEntity
    //   1452: ifeq -> 1470
    //   1455: aload #26
    //   1457: checkcast net/mcreator/jujutsucraft/entity/EntityDoorsEntity
    //   1460: astore #27
    //   1462: aload #27
    //   1464: ldc_w 'door_green'
    //   1467: invokevirtual setTexture : (Ljava/lang/String;)V
    //   1470: goto -> 1575
    //   1473: dload #17
    //   1475: ldc2_w 3.0
    //   1478: dcmpl
    //   1479: ifne -> 1508
    //   1482: aload #26
    //   1484: instanceof net/mcreator/jujutsucraft/entity/EntityDoorsEntity
    //   1487: ifeq -> 1505
    //   1490: aload #26
    //   1492: checkcast net/mcreator/jujutsucraft/entity/EntityDoorsEntity
    //   1495: astore #27
    //   1497: aload #27
    //   1499: ldc_w 'door_red'
    //   1502: invokevirtual setTexture : (Ljava/lang/String;)V
    //   1505: goto -> 1575
    //   1508: dload #17
    //   1510: ldc2_w 4.0
    //   1513: dcmpl
    //   1514: ifne -> 1543
    //   1517: aload #26
    //   1519: instanceof net/mcreator/jujutsucraft/entity/EntityDoorsEntity
    //   1522: ifeq -> 1540
    //   1525: aload #26
    //   1527: checkcast net/mcreator/jujutsucraft/entity/EntityDoorsEntity
    //   1530: astore #27
    //   1532: aload #27
    //   1534: ldc_w 'door_gold'
    //   1537: invokevirtual setTexture : (Ljava/lang/String;)V
    //   1540: goto -> 1575
    //   1543: dload #17
    //   1545: ldc2_w 5.0
    //   1548: dcmpl
    //   1549: ifne -> 1575
    //   1552: aload #26
    //   1554: instanceof net/mcreator/jujutsucraft/entity/EntityDoorsEntity
    //   1557: ifeq -> 1575
    //   1560: aload #26
    //   1562: checkcast net/mcreator/jujutsucraft/entity/EntityDoorsEntity
    //   1565: astore #27
    //   1567: aload #27
    //   1569: ldc_w 'door_rainbow'
    //   1572: invokevirtual setTexture : (Ljava/lang/String;)V
    //   1575: aload #25
    //   1577: aload #26
    //   1579: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1582: pop
    //   1583: aload_1
    //   1584: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1587: ldc 'cnt1'
    //   1589: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1592: dconst_1
    //   1593: dcmpl
    //   1594: ifne -> 1655
    //   1597: aload_1
    //   1598: instanceof net/minecraft/world/entity/LivingEntity
    //   1601: ifeq -> 1650
    //   1604: aload_1
    //   1605: checkcast net/minecraft/world/entity/LivingEntity
    //   1608: astore #25
    //   1610: aload #25
    //   1612: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1615: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1618: invokevirtual get : ()Ljava/lang/Object;
    //   1621: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1624: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1627: ifeq -> 1650
    //   1630: aload #25
    //   1632: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1635: invokevirtual get : ()Ljava/lang/Object;
    //   1638: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1641: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1644: ldc2_w -4.0
    //   1647: invokevirtual m_22100_ : (D)V
    //   1650: aload_0
    //   1651: aload_1
    //   1652: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1655: aload_1
    //   1656: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1659: ldc 'cnt1'
    //   1661: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1664: ldc2_w 5.0
    //   1667: dcmpl
    //   1668: ifle -> 1682
    //   1671: aload_1
    //   1672: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1675: ldc_w 'skill'
    //   1678: dconst_0
    //   1679: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1682: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #32	-> 0
    //   #33	-> 4
    //   #34	-> 5
    //   #35	-> 8
    //   #36	-> 10
    //   #37	-> 13
    //   #38	-> 16
    //   #39	-> 19
    //   #40	-> 22
    //   #41	-> 25
    //   #42	-> 28
    //   #43	-> 31
    //   #44	-> 34
    //   #45	-> 37
    //   #46	-> 40
    //   #47	-> 43
    //   #48	-> 63
    //   #49	-> 77
    //   #50	-> 90
    //   #51	-> 99
    //   #52	-> 127
    //   #53	-> 151
    //   #54	-> 172
    //   #55	-> 197
    //   #56	-> 253
    //   #54	-> 279
    //   #58	-> 282
    //   #59	-> 287
    //   #60	-> 296
    //   #61	-> 349
    //   #62	-> 402
    //   #64	-> 455
    //   #65	-> 470
    //   #66	-> 502
    //   #67	-> 533
    //   #68	-> 539
    //   #69	-> 575
    //   #70	-> 578
    //   #71	-> 585
    //   #72	-> 603
    //   #73	-> 610
    //   #76	-> 613
    //   #78	-> 616
    //   #79	-> 621
    //   #81	-> 624
    //   #59	-> 632
    //   #83	-> 638
    //   #84	-> 649
    //   #85	-> 661
    //   #86	-> 673
    //   #87	-> 720
    //   #88	-> 763
    //   #89	-> 766
    //   #90	-> 838
    //   #91	-> 881
    //   #92	-> 892
    //   #93	-> 896
    //   #94	-> 901
    //   #95	-> 910
    //   #96	-> 916
    //   #97	-> 925
    //   #98	-> 933
    //   #99	-> 942
    //   #100	-> 950
    //   #101	-> 959
    //   #103	-> 967
    //   #104	-> 972
    //   #106	-> 975
    //   #107	-> 983
    //   #91	-> 987
    //   #110	-> 993
    //   #111	-> 1023
    //   #112	-> 1038
    //   #116	-> 1057
    //   #118	-> 1060
    //   #119	-> 1073
    //   #120	-> 1105
    //   #121	-> 1110
    //   #122	-> 1130
    //   #124	-> 1136
    //   #125	-> 1140
    //   #126	-> 1159
    //   #127	-> 1210
    //   #126	-> 1239
    //   #131	-> 1243
    //   #132	-> 1247
    //   #133	-> 1256
    //   #134	-> 1265
    //   #135	-> 1275
    //   #136	-> 1285
    //   #137	-> 1295
    //   #138	-> 1305
    //   #139	-> 1320
    //   #140	-> 1330
    //   #143	-> 1340
    //   #144	-> 1369
    //   #145	-> 1382
    //   #146	-> 1397
    //   #147	-> 1405
    //   #148	-> 1412
    //   #149	-> 1427
    //   #150	-> 1438
    //   #151	-> 1447
    //   #152	-> 1462
    //   #153	-> 1473
    //   #154	-> 1482
    //   #155	-> 1497
    //   #156	-> 1508
    //   #157	-> 1517
    //   #158	-> 1532
    //   #159	-> 1543
    //   #160	-> 1552
    //   #161	-> 1567
    //   #163	-> 1575
    //   #167	-> 1583
    //   #168	-> 1597
    //   #169	-> 1630
    //   #170	-> 1650
    //   #172	-> 1655
    //   #173	-> 1671
    //   #175	-> 1682
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   90	9	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   112	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   140	32	26	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   185	8	26	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   210	8	27	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   235	8	26	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   266	8	26	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   533	80	29	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   470	146	26	_center	Lnet/minecraft/world/phys/Vec3;
    //   502	114	27	_entfound	Ljava/util/List;
    //   290	348	25	index0	I
    //   688	25	25	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   803	25	26	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   779	55	27	_livEnt31	Lnet/minecraft/world/entity/LivingEntity;
    //   884	109	26	index1	I
    //   1006	48	26	_livEnt35	Lnet/minecraft/world/entity/LivingEntity;
    //   733	324	25	_livEnt29	Lnet/minecraft/world/entity/LivingEntity;
    //   1140	103	27	_ent	Lnet/minecraft/world/entity/Entity;
    //   1320	20	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1247	93	27	_ent	Lnet/minecraft/world/entity/Entity;
    //   1355	27	27	_livingEntity46	Lnet/minecraft/world/entity/LivingEntity;
    //   1397	8	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1427	8	27	animatable	Lnet/mcreator/jujutsucraft/entity/EntityDoorsEntity;
    //   1462	8	27	animatable	Lnet/mcreator/jujutsucraft/entity/EntityDoorsEntity;
    //   1497	8	27	animatable	Lnet/mcreator/jujutsucraft/entity/EntityDoorsEntity;
    //   1532	8	27	animatable	Lnet/mcreator/jujutsucraft/entity/EntityDoorsEntity;
    //   1567	8	27	animatable	Lnet/mcreator/jujutsucraft/entity/EntityDoorsEntity;
    //   1105	478	26	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1073	510	25	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1610	40	25	_livingEntity61	Lnet/minecraft/world/entity/LivingEntity;
    //   0	1683	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1683	1	entity	Lnet/minecraft/world/entity/Entity;
    //   8	1675	2	targetUUID	Ljava/lang/String;
    //   10	1673	3	entity_a	Lnet/minecraft/world/entity/Entity;
    //   13	1670	4	SUCCESS	Z
    //   16	1667	5	x_pos	D
    //   19	1664	7	y_pos	D
    //   22	1661	9	z_pos	D
    //   25	1658	11	HP	D
    //   28	1655	13	pitch	D
    //   31	1652	15	yaw	D
    //   34	1649	17	rnd	D
    //   37	1646	19	dis	D
    //   40	1643	21	old_rnd	D
    //   43	1640	23	NUM1	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   502	114	27	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SkillDoorsProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */