package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SkillStoneProcedure {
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
    //   13: iconst_0
    //   14: istore #5
    //   16: iconst_0
    //   17: istore #6
    //   19: dconst_0
    //   20: dstore #7
    //   22: dconst_0
    //   23: dstore #9
    //   25: dconst_0
    //   26: dstore #11
    //   28: dconst_0
    //   29: dstore #13
    //   31: dconst_0
    //   32: dstore #15
    //   34: dconst_0
    //   35: dstore #17
    //   37: dconst_0
    //   38: dstore #19
    //   40: dconst_0
    //   41: dstore #21
    //   43: dconst_0
    //   44: dstore #23
    //   46: dconst_0
    //   47: dstore #25
    //   49: dconst_0
    //   50: dstore #27
    //   52: dconst_0
    //   53: dstore #29
    //   55: dconst_0
    //   56: dstore #31
    //   58: aload_1
    //   59: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   62: ldc 'cnt1'
    //   64: aload_1
    //   65: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   68: ldc 'cnt1'
    //   70: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   73: dconst_1
    //   74: dadd
    //   75: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   78: dconst_1
    //   79: aload_1
    //   80: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   83: ldc 'cnt6'
    //   85: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   88: ldc2_w 0.1
    //   91: dmul
    //   92: dadd
    //   93: dstore #27
    //   95: aload_1
    //   96: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   99: ldc 'cnt1'
    //   101: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   104: dconst_1
    //   105: dcmpl
    //   106: ifne -> 613
    //   109: aload_1
    //   110: instanceof net/minecraft/world/entity/LivingEntity
    //   113: ifeq -> 168
    //   116: aload_1
    //   117: checkcast net/minecraft/world/entity/LivingEntity
    //   120: astore #33
    //   122: aload #33
    //   124: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   127: invokevirtual m_5776_ : ()Z
    //   130: ifne -> 168
    //   133: aload #33
    //   135: new net/minecraft/world/effect/MobEffectInstance
    //   138: dup
    //   139: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   142: invokevirtual get : ()Ljava/lang/Object;
    //   145: checkcast net/minecraft/world/effect/MobEffect
    //   148: aload_1
    //   149: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   152: ldc 'COOLDOWN_TICKS'
    //   154: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   157: d2i
    //   158: iconst_0
    //   159: iconst_0
    //   160: iconst_0
    //   161: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   164: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   167: pop
    //   168: aload_1
    //   169: invokevirtual m_146908_ : ()F
    //   172: ldc 90.0
    //   174: fadd
    //   175: f2d
    //   176: invokestatic toRadians : (D)D
    //   179: dstore #31
    //   181: aload_1
    //   182: invokevirtual m_146909_ : ()F
    //   185: f2d
    //   186: invokestatic toRadians : (D)D
    //   189: dstore #29
    //   191: aload_1
    //   192: invokevirtual m_20185_ : ()D
    //   195: dload #31
    //   197: invokestatic cos : (D)D
    //   200: dload #29
    //   202: invokestatic cos : (D)D
    //   205: dmul
    //   206: fconst_1
    //   207: aload_1
    //   208: invokevirtual m_20205_ : ()F
    //   211: fadd
    //   212: f2d
    //   213: dmul
    //   214: dadd
    //   215: dstore #7
    //   217: aload_1
    //   218: invokevirtual m_20186_ : ()D
    //   221: aload_1
    //   222: invokevirtual m_20206_ : ()F
    //   225: f2d
    //   226: ldc2_w 0.6
    //   229: dmul
    //   230: dadd
    //   231: dload #29
    //   233: invokestatic sin : (D)D
    //   236: ldc2_w -1.0
    //   239: dmul
    //   240: fconst_1
    //   241: aload_1
    //   242: invokevirtual m_20205_ : ()F
    //   245: fadd
    //   246: f2d
    //   247: dmul
    //   248: dadd
    //   249: dstore #9
    //   251: aload_1
    //   252: invokevirtual m_20189_ : ()D
    //   255: dload #31
    //   257: invokestatic sin : (D)D
    //   260: dload #29
    //   262: invokestatic cos : (D)D
    //   265: dmul
    //   266: fconst_1
    //   267: aload_1
    //   268: invokevirtual m_20205_ : ()F
    //   271: fadd
    //   272: f2d
    //   273: dmul
    //   274: dadd
    //   275: dstore #11
    //   277: dconst_1
    //   278: aload_1
    //   279: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   282: ldc 'cnt6'
    //   284: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   287: ldc2_w 0.1
    //   290: dmul
    //   291: dadd
    //   292: dstore #27
    //   294: aload_1
    //   295: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   298: ldc 'cnt6'
    //   300: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   303: ldc2_w 10.0
    //   306: dcmpl
    //   307: iflt -> 319
    //   310: aload_0
    //   311: aload_1
    //   312: dconst_1
    //   313: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   316: goto -> 325
    //   319: aload_0
    //   320: aload_1
    //   321: dconst_0
    //   322: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   325: aload_1
    //   326: instanceof net/minecraft/world/entity/Mob
    //   329: ifeq -> 346
    //   332: aload_1
    //   333: checkcast net/minecraft/world/entity/Mob
    //   336: astore #33
    //   338: aload #33
    //   340: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   343: goto -> 347
    //   346: aconst_null
    //   347: instanceof net/minecraft/world/entity/LivingEntity
    //   350: ifeq -> 363
    //   353: aload_1
    //   354: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   357: ldc 'PRESS_Z'
    //   359: iconst_0
    //   360: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   363: aload_1
    //   364: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   367: ldc 'PRESS_Z'
    //   369: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   372: ifeq -> 613
    //   375: aload_1
    //   376: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   379: ldc 'cnt1'
    //   381: aload_1
    //   382: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   385: ldc 'cnt1'
    //   387: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   390: dconst_0
    //   391: invokestatic min : (DD)D
    //   394: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   397: aload_1
    //   398: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   401: ldc 'cnt6'
    //   403: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   406: ldc2_w 10.0
    //   409: dcmpl
    //   410: ifle -> 466
    //   413: aload_0
    //   414: instanceof net/minecraft/world/level/Level
    //   417: ifeq -> 451
    //   420: aload_0
    //   421: checkcast net/minecraft/world/level/Level
    //   424: astore #33
    //   426: aload #33
    //   428: invokevirtual m_5776_ : ()Z
    //   431: ifne -> 451
    //   434: aload #33
    //   436: aconst_null
    //   437: dload #7
    //   439: dload #9
    //   441: dload #11
    //   443: fconst_0
    //   444: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   447: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   450: pop
    //   451: aload_1
    //   452: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   455: ldc 'cnt6'
    //   457: ldc2_w 10.0
    //   460: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   463: goto -> 613
    //   466: aload_1
    //   467: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   470: ldc 'cnt6'
    //   472: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   475: ldc2_w 10.0
    //   478: dcmpl
    //   479: ifne -> 497
    //   482: aload_1
    //   483: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   486: ldc 'cnt6'
    //   488: ldc2_w 10.0
    //   491: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   494: goto -> 613
    //   497: aload_1
    //   498: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   501: ldc 'cnt6'
    //   503: aload_1
    //   504: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   507: ldc 'cnt6'
    //   509: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   512: ldc2_w 0.1
    //   515: dadd
    //   516: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   519: aload_1
    //   520: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   523: ldc 'cnt6'
    //   525: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   528: ldc2_w 10.0
    //   531: dcmpl
    //   532: ifne -> 557
    //   535: aload_1
    //   536: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   539: ldc 'cnt6'
    //   541: aload_1
    //   542: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   545: ldc 'cnt6'
    //   547: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   550: ldc2_w 0.01
    //   553: dadd
    //   554: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   557: aload_1
    //   558: instanceof net/minecraft/world/entity/player/Player
    //   561: ifeq -> 613
    //   564: aload_1
    //   565: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   568: aconst_null
    //   569: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   572: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   575: dup
    //   576: invokespecial <init> : ()V
    //   579: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   582: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   585: getfield PlayerCursePowerChange : D
    //   588: ldc2_w 2.0
    //   591: dsub
    //   592: dstore #33
    //   594: aload_1
    //   595: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   598: aconst_null
    //   599: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   602: dload #33
    //   604: aload_1
    //   605: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   610: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   613: aload_1
    //   614: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   617: ldc 'cnt1'
    //   619: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   622: dconst_1
    //   623: dcmpl
    //   624: ifne -> 1301
    //   627: aload_1
    //   628: instanceof net/minecraft/world/entity/LivingEntity
    //   631: ifeq -> 673
    //   634: aload_1
    //   635: checkcast net/minecraft/world/entity/LivingEntity
    //   638: astore #33
    //   640: aload #33
    //   642: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   645: invokevirtual m_5776_ : ()Z
    //   648: ifne -> 673
    //   651: aload #33
    //   653: new net/minecraft/world/effect/MobEffectInstance
    //   656: dup
    //   657: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   660: bipush #20
    //   662: bipush #9
    //   664: iconst_0
    //   665: iconst_0
    //   666: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   669: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   672: pop
    //   673: aload_1
    //   674: instanceof net/minecraft/world/entity/Mob
    //   677: ifeq -> 694
    //   680: aload_1
    //   681: checkcast net/minecraft/world/entity/Mob
    //   684: astore #33
    //   686: aload #33
    //   688: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   691: goto -> 695
    //   694: aconst_null
    //   695: instanceof net/minecraft/world/entity/LivingEntity
    //   698: ifeq -> 821
    //   701: aload_1
    //   702: getstatic net/minecraft/commands/arguments/EntityAnchorArgument$Anchor.EYES : Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;
    //   705: new net/minecraft/world/phys/Vec3
    //   708: dup
    //   709: aload_1
    //   710: instanceof net/minecraft/world/entity/Mob
    //   713: ifeq -> 730
    //   716: aload_1
    //   717: checkcast net/minecraft/world/entity/Mob
    //   720: astore #34
    //   722: aload #34
    //   724: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   727: goto -> 731
    //   730: aconst_null
    //   731: invokevirtual m_20185_ : ()D
    //   734: aload_1
    //   735: instanceof net/minecraft/world/entity/Mob
    //   738: ifeq -> 755
    //   741: aload_1
    //   742: checkcast net/minecraft/world/entity/Mob
    //   745: astore #35
    //   747: aload #35
    //   749: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   752: goto -> 756
    //   755: aconst_null
    //   756: invokevirtual m_20186_ : ()D
    //   759: aload_1
    //   760: instanceof net/minecraft/world/entity/Mob
    //   763: ifeq -> 780
    //   766: aload_1
    //   767: checkcast net/minecraft/world/entity/Mob
    //   770: astore #34
    //   772: aload #34
    //   774: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   777: goto -> 781
    //   780: aconst_null
    //   781: invokevirtual m_20206_ : ()F
    //   784: f2d
    //   785: ldc2_w 0.5
    //   788: dmul
    //   789: dadd
    //   790: aload_1
    //   791: instanceof net/minecraft/world/entity/Mob
    //   794: ifeq -> 811
    //   797: aload_1
    //   798: checkcast net/minecraft/world/entity/Mob
    //   801: astore #34
    //   803: aload #34
    //   805: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   808: goto -> 812
    //   811: aconst_null
    //   812: invokevirtual m_20189_ : ()D
    //   815: invokespecial <init> : (DDD)V
    //   818: invokevirtual m_7618_ : (Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;Lnet/minecraft/world/phys/Vec3;)V
    //   821: ldc2_w 6.0
    //   824: dstore #13
    //   826: iconst_0
    //   827: istore #33
    //   829: iload #33
    //   831: bipush #8
    //   833: if_icmpge -> 1175
    //   836: aload_1
    //   837: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   840: new net/minecraft/world/level/ClipContext
    //   843: dup
    //   844: aload_1
    //   845: fconst_1
    //   846: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   849: aload_1
    //   850: fconst_1
    //   851: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   854: aload_1
    //   855: fconst_1
    //   856: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   859: dload #13
    //   861: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   864: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   867: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   870: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   873: aload_1
    //   874: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   877: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   880: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   883: invokevirtual m_123341_ : ()I
    //   886: i2d
    //   887: dstore #7
    //   889: aload_1
    //   890: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   893: new net/minecraft/world/level/ClipContext
    //   896: dup
    //   897: aload_1
    //   898: fconst_1
    //   899: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   902: aload_1
    //   903: fconst_1
    //   904: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   907: aload_1
    //   908: fconst_1
    //   909: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   912: dload #13
    //   914: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   917: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   920: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   923: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   926: aload_1
    //   927: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   930: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   933: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   936: invokevirtual m_123342_ : ()I
    //   939: i2d
    //   940: dstore #9
    //   942: aload_1
    //   943: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   946: new net/minecraft/world/level/ClipContext
    //   949: dup
    //   950: aload_1
    //   951: fconst_1
    //   952: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   955: aload_1
    //   956: fconst_1
    //   957: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   960: aload_1
    //   961: fconst_1
    //   962: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   965: dload #13
    //   967: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   970: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   973: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   976: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   979: aload_1
    //   980: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   983: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   986: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   989: invokevirtual m_123343_ : ()I
    //   992: i2d
    //   993: dstore #11
    //   995: new net/minecraft/world/phys/Vec3
    //   998: dup
    //   999: dload #7
    //   1001: dload #9
    //   1003: dload #11
    //   1005: invokespecial <init> : (DDD)V
    //   1008: astore #34
    //   1010: aload_0
    //   1011: ldc net/minecraft/world/entity/Entity
    //   1013: new net/minecraft/world/phys/AABB
    //   1016: dup
    //   1017: aload #34
    //   1019: aload #34
    //   1021: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   1024: ldc2_w 6.0
    //   1027: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   1030: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   1035: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   1040: astore #35
    //   1042: aload #35
    //   1044: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1049: astore #36
    //   1051: aload #36
    //   1053: invokeinterface hasNext : ()Z
    //   1058: ifeq -> 1153
    //   1061: aload #36
    //   1063: invokeinterface next : ()Ljava/lang/Object;
    //   1068: checkcast net/minecraft/world/entity/Entity
    //   1071: astore #37
    //   1073: aload_1
    //   1074: aload #37
    //   1076: if_acmpeq -> 1150
    //   1079: aload_0
    //   1080: aload_1
    //   1081: aload #37
    //   1083: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   1086: ifeq -> 1150
    //   1089: aload #37
    //   1091: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1094: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1097: new net/minecraft/resources/ResourceLocation
    //   1100: dup
    //   1101: ldc_w 'forge:ranged_ammo'
    //   1104: invokespecial <init> : (Ljava/lang/String;)V
    //   1107: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1110: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1113: ifne -> 1150
    //   1116: iconst_1
    //   1117: istore #4
    //   1119: aload #37
    //   1121: invokevirtual m_20185_ : ()D
    //   1124: dstore #7
    //   1126: aload #37
    //   1128: invokevirtual m_20186_ : ()D
    //   1131: aload #37
    //   1133: invokevirtual m_20206_ : ()F
    //   1136: f2d
    //   1137: dadd
    //   1138: dstore #9
    //   1140: aload #37
    //   1142: invokevirtual m_20189_ : ()D
    //   1145: dstore #11
    //   1147: goto -> 1153
    //   1150: goto -> 1051
    //   1153: iload #4
    //   1155: ifeq -> 1161
    //   1158: goto -> 1175
    //   1161: dload #13
    //   1163: ldc2_w 6.0
    //   1166: dadd
    //   1167: dstore #13
    //   1169: iinc #33, 1
    //   1172: goto -> 829
    //   1175: dload #9
    //   1177: ldc2_w 5.0
    //   1180: dadd
    //   1181: dstore #9
    //   1183: aload_1
    //   1184: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1187: ldc_w 'x_pos'
    //   1190: dload #7
    //   1192: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1195: aload_1
    //   1196: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1199: ldc_w 'y_pos'
    //   1202: dload #9
    //   1204: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1207: aload_1
    //   1208: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1211: ldc_w 'z_pos'
    //   1214: dload #11
    //   1216: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1219: aload_1
    //   1220: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade05Entity
    //   1223: ifeq -> 1243
    //   1226: aload_1
    //   1227: instanceof net/mcreator/jujutsucraft/entity/CursedSpiritGrade05Entity
    //   1230: ifeq -> 1301
    //   1233: aload_1
    //   1234: ldc_w 'right_arm_up'
    //   1237: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
    //   1240: goto -> 1301
    //   1243: aload_1
    //   1244: instanceof net/minecraft/world/entity/LivingEntity
    //   1247: ifeq -> 1296
    //   1250: aload_1
    //   1251: checkcast net/minecraft/world/entity/LivingEntity
    //   1254: astore #33
    //   1256: aload #33
    //   1258: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1261: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1264: invokevirtual get : ()Ljava/lang/Object;
    //   1267: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1270: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1273: ifeq -> 1296
    //   1276: aload #33
    //   1278: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1281: invokevirtual get : ()Ljava/lang/Object;
    //   1284: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1287: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1290: ldc2_w 20.0
    //   1293: invokevirtual m_22100_ : (D)V
    //   1296: aload_0
    //   1297: aload_1
    //   1298: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1301: aload_1
    //   1302: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1305: ldc 'cnt1'
    //   1307: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1310: ldc2_w 10.0
    //   1313: dcmpl
    //   1314: ifle -> 1891
    //   1317: aload_1
    //   1318: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1321: ldc_w 'x_pos'
    //   1324: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1327: dstore #7
    //   1329: aload_1
    //   1330: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1333: ldc_w 'y_pos'
    //   1336: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1339: dstore #9
    //   1341: aload_1
    //   1342: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1345: ldc_w 'z_pos'
    //   1348: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1351: dstore #11
    //   1353: bipush #50
    //   1355: aload_1
    //   1356: instanceof net/minecraft/world/entity/LivingEntity
    //   1359: ifeq -> 1393
    //   1362: aload_1
    //   1363: checkcast net/minecraft/world/entity/LivingEntity
    //   1366: astore #33
    //   1368: aload #33
    //   1370: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1373: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1376: ifeq -> 1393
    //   1379: aload #33
    //   1381: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1384: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1387: invokevirtual m_19564_ : ()I
    //   1390: goto -> 1394
    //   1393: iconst_0
    //   1394: iconst_5
    //   1395: imul
    //   1396: iadd
    //   1397: i2d
    //   1398: dload #27
    //   1400: dmul
    //   1401: dstore #17
    //   1403: aload_0
    //   1404: instanceof net/minecraft/server/level/ServerLevel
    //   1407: ifeq -> 1880
    //   1410: aload_0
    //   1411: checkcast net/minecraft/server/level/ServerLevel
    //   1414: astore #33
    //   1416: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.GRAVESTONE_3 : Lnet/minecraftforge/registries/RegistryObject;
    //   1419: invokevirtual get : ()Ljava/lang/Object;
    //   1422: checkcast net/minecraft/world/entity/EntityType
    //   1425: aload #33
    //   1427: aconst_null
    //   1428: aconst_null
    //   1429: dload #7
    //   1431: dload #9
    //   1433: dload #11
    //   1435: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1438: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1441: iconst_0
    //   1442: iconst_0
    //   1443: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1446: astore #34
    //   1448: aload #34
    //   1450: ifnull -> 1880
    //   1453: aload #34
    //   1455: aload_0
    //   1456: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1461: invokeinterface m_188501_ : ()F
    //   1466: ldc_w 360.0
    //   1469: fmul
    //   1470: invokevirtual m_146922_ : (F)V
    //   1473: aload_1
    //   1474: aload #34
    //   1476: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1479: aload #34
    //   1481: astore #35
    //   1483: aload #35
    //   1485: aload_1
    //   1486: invokevirtual m_146908_ : ()F
    //   1489: invokevirtual m_146922_ : (F)V
    //   1492: aload #35
    //   1494: aload_1
    //   1495: invokevirtual m_146909_ : ()F
    //   1498: invokevirtual m_146926_ : (F)V
    //   1501: aload #35
    //   1503: aload #35
    //   1505: invokevirtual m_146908_ : ()F
    //   1508: invokevirtual m_5618_ : (F)V
    //   1511: aload #35
    //   1513: aload #35
    //   1515: invokevirtual m_146908_ : ()F
    //   1518: invokevirtual m_5616_ : (F)V
    //   1521: aload #35
    //   1523: aload #35
    //   1525: invokevirtual m_146908_ : ()F
    //   1528: putfield f_19859_ : F
    //   1531: aload #35
    //   1533: aload #35
    //   1535: invokevirtual m_146909_ : ()F
    //   1538: putfield f_19860_ : F
    //   1541: aload #35
    //   1543: instanceof net/minecraft/world/entity/LivingEntity
    //   1546: ifeq -> 1576
    //   1549: aload #35
    //   1551: checkcast net/minecraft/world/entity/LivingEntity
    //   1554: astore #36
    //   1556: aload #36
    //   1558: aload #36
    //   1560: invokevirtual m_146908_ : ()F
    //   1563: putfield f_20884_ : F
    //   1566: aload #36
    //   1568: aload #36
    //   1570: invokevirtual m_146908_ : ()F
    //   1573: putfield f_20886_ : F
    //   1576: aload #34
    //   1578: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1581: ldc_w 'cnt2'
    //   1584: ldc2_w 20.0
    //   1587: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1590: aload #34
    //   1592: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1595: ldc 'cnt6'
    //   1597: aload_1
    //   1598: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1601: ldc 'cnt6'
    //   1603: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1606: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1609: aload #34
    //   1611: instanceof net/minecraft/world/entity/LivingEntity
    //   1614: ifeq -> 1790
    //   1617: aload #34
    //   1619: checkcast net/minecraft/world/entity/LivingEntity
    //   1622: astore #35
    //   1624: aload #35
    //   1626: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1629: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1632: invokevirtual get : ()Ljava/lang/Object;
    //   1635: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1638: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1641: ifeq -> 1790
    //   1644: aload #35
    //   1646: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1649: invokevirtual get : ()Ljava/lang/Object;
    //   1652: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1655: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1658: dconst_1
    //   1659: aload_1
    //   1660: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1663: ldc 'cnt6'
    //   1665: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1668: ldc2_w 0.2
    //   1671: dmul
    //   1672: ldc2_w 0.5
    //   1675: aload_1
    //   1676: instanceof net/minecraft/world/entity/LivingEntity
    //   1679: ifeq -> 1713
    //   1682: aload_1
    //   1683: checkcast net/minecraft/world/entity/LivingEntity
    //   1686: astore #36
    //   1688: aload #36
    //   1690: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1693: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1696: ifeq -> 1713
    //   1699: aload #36
    //   1701: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1704: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1707: invokevirtual m_19564_ : ()I
    //   1710: goto -> 1714
    //   1713: iconst_0
    //   1714: i2d
    //   1715: ldc2_w 0.05
    //   1718: dmul
    //   1719: ldc2_w 0.5
    //   1722: dmul
    //   1723: dadd
    //   1724: dconst_1
    //   1725: invokestatic min : (DD)D
    //   1728: dmul
    //   1729: dadd
    //   1730: ldc2_w 0.5
    //   1733: aload_1
    //   1734: instanceof net/minecraft/world/entity/LivingEntity
    //   1737: ifeq -> 1771
    //   1740: aload_1
    //   1741: checkcast net/minecraft/world/entity/LivingEntity
    //   1744: astore #37
    //   1746: aload #37
    //   1748: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1751: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1754: ifeq -> 1771
    //   1757: aload #37
    //   1759: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1762: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1765: invokevirtual m_19564_ : ()I
    //   1768: goto -> 1772
    //   1771: iconst_0
    //   1772: i2d
    //   1773: ldc2_w 0.1
    //   1776: dmul
    //   1777: ldc2_w 0.5
    //   1780: dmul
    //   1781: dadd
    //   1782: dconst_1
    //   1783: invokestatic min : (DD)D
    //   1786: dmul
    //   1787: invokevirtual m_22100_ : (D)V
    //   1790: aload #34
    //   1792: instanceof net/minecraft/world/entity/LivingEntity
    //   1795: ifeq -> 1832
    //   1798: aload #34
    //   1800: checkcast net/minecraft/world/entity/LivingEntity
    //   1803: astore #35
    //   1805: aload #35
    //   1807: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1810: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1813: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1816: ifeq -> 1832
    //   1819: aload #35
    //   1821: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1824: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1827: dload #17
    //   1829: invokevirtual m_22100_ : (D)V
    //   1832: aload #34
    //   1834: instanceof net/minecraft/world/entity/LivingEntity
    //   1837: ifeq -> 1855
    //   1840: aload #34
    //   1842: checkcast net/minecraft/world/entity/LivingEntity
    //   1845: astore #35
    //   1847: aload #35
    //   1849: dload #17
    //   1851: d2f
    //   1852: invokevirtual m_21153_ : (F)V
    //   1855: aload #34
    //   1857: new net/minecraft/world/phys/Vec3
    //   1860: dup
    //   1861: dconst_0
    //   1862: ldc2_w -1.0
    //   1865: dconst_0
    //   1866: invokespecial <init> : (DDD)V
    //   1869: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1872: aload #33
    //   1874: aload #34
    //   1876: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1879: pop
    //   1880: aload_1
    //   1881: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1884: ldc_w 'skill'
    //   1887: dconst_0
    //   1888: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1891: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #33	-> 0
    //   #34	-> 4
    //   #35	-> 5
    //   #36	-> 8
    //   #37	-> 10
    //   #38	-> 13
    //   #39	-> 16
    //   #40	-> 19
    //   #41	-> 22
    //   #42	-> 25
    //   #43	-> 28
    //   #44	-> 31
    //   #45	-> 34
    //   #46	-> 37
    //   #47	-> 40
    //   #48	-> 43
    //   #49	-> 46
    //   #50	-> 49
    //   #51	-> 52
    //   #52	-> 55
    //   #53	-> 58
    //   #54	-> 78
    //   #55	-> 95
    //   #56	-> 109
    //   #57	-> 133
    //   #58	-> 168
    //   #59	-> 181
    //   #60	-> 191
    //   #61	-> 217
    //   #62	-> 251
    //   #63	-> 277
    //   #64	-> 294
    //   #65	-> 310
    //   #67	-> 319
    //   #69	-> 325
    //   #70	-> 353
    //   #72	-> 363
    //   #73	-> 375
    //   #74	-> 397
    //   #75	-> 413
    //   #76	-> 434
    //   #77	-> 451
    //   #78	-> 466
    //   #79	-> 482
    //   #81	-> 497
    //   #82	-> 519
    //   #83	-> 535
    //   #85	-> 557
    //   #87	-> 564
    //   #88	-> 594
    //   #97	-> 613
    //   #98	-> 627
    //   #99	-> 651
    //   #100	-> 673
    //   #101	-> 701
    //   #102	-> 709
    //   #103	-> 734
    //   #104	-> 790
    //   #101	-> 818
    //   #106	-> 821
    //   #107	-> 826
    //   #108	-> 836
    //   #109	-> 889
    //   #110	-> 942
    //   #112	-> 995
    //   #113	-> 1010
    //   #114	-> 1042
    //   #115	-> 1073
    //   #116	-> 1079
    //   #117	-> 1116
    //   #118	-> 1119
    //   #119	-> 1126
    //   #120	-> 1140
    //   #121	-> 1147
    //   #124	-> 1150
    //   #126	-> 1153
    //   #127	-> 1158
    //   #129	-> 1161
    //   #107	-> 1169
    //   #131	-> 1175
    //   #132	-> 1183
    //   #133	-> 1195
    //   #134	-> 1207
    //   #135	-> 1219
    //   #136	-> 1226
    //   #137	-> 1233
    //   #140	-> 1243
    //   #141	-> 1276
    //   #142	-> 1296
    //   #145	-> 1301
    //   #146	-> 1317
    //   #147	-> 1329
    //   #148	-> 1341
    //   #149	-> 1353
    //   #150	-> 1403
    //   #151	-> 1416
    //   #152	-> 1448
    //   #153	-> 1453
    //   #154	-> 1473
    //   #156	-> 1479
    //   #157	-> 1483
    //   #158	-> 1492
    //   #159	-> 1501
    //   #160	-> 1511
    //   #161	-> 1521
    //   #162	-> 1531
    //   #163	-> 1541
    //   #164	-> 1556
    //   #165	-> 1566
    //   #168	-> 1576
    //   #169	-> 1590
    //   #170	-> 1609
    //   #171	-> 1644
    //   #172	-> 1660
    //   #173	-> 1675
    //   #174	-> 1733
    //   #172	-> 1787
    //   #175	-> 1790
    //   #176	-> 1819
    //   #177	-> 1832
    //   #178	-> 1847
    //   #179	-> 1855
    //   #180	-> 1872
    //   #183	-> 1880
    //   #185	-> 1891
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   122	46	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   338	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   426	25	33	_level	Lnet/minecraft/world/level/Level;
    //   594	19	33	_setval	D
    //   640	33	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   686	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   722	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   747	8	35	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   772	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   803	8	34	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1073	77	37	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   1010	143	34	_center	Lnet/minecraft/world/phys/Vec3;
    //   1042	111	35	_entfound	Ljava/util/List;
    //   829	346	33	index0	I
    //   1256	40	33	_livingEntity62	Lnet/minecraft/world/entity/LivingEntity;
    //   1368	25	33	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1556	20	36	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1483	93	35	_ent	Lnet/minecraft/world/entity/Entity;
    //   1688	25	36	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1746	25	37	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1624	166	35	_livingEntity82	Lnet/minecraft/world/entity/LivingEntity;
    //   1805	27	35	_livingEntity84	Lnet/minecraft/world/entity/LivingEntity;
    //   1847	8	35	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1448	432	34	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1416	464	33	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   0	1892	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1892	1	entity	Lnet/minecraft/world/entity/Entity;
    //   8	1884	2	targetUUID	Ljava/lang/String;
    //   10	1882	3	entity_a	Lnet/minecraft/world/entity/Entity;
    //   13	1879	4	SUCCESS	Z
    //   16	1876	5	player	Z
    //   19	1873	6	GRAVESTONE	Z
    //   22	1870	7	x_pos	D
    //   25	1867	9	y_pos	D
    //   28	1864	11	z_pos	D
    //   31	1861	13	dis	D
    //   34	1858	15	old_skill	D
    //   37	1855	17	HP	D
    //   40	1852	19	range	D
    //   43	1849	21	tick	D
    //   46	1846	23	MAX_ST	D
    //   49	1843	25	damage	D
    //   52	1840	27	CNT6	D
    //   55	1837	29	picth	D
    //   58	1834	31	yaw	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   1042	111	35	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SkillStoneProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */