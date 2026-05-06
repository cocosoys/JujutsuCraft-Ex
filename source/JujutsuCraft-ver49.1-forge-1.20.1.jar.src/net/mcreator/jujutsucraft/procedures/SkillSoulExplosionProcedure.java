package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SkillSoulExplosionProcedure {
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
    //   58: dconst_0
    //   59: dstore #33
    //   61: dconst_0
    //   62: dstore #35
    //   64: dconst_0
    //   65: dstore #37
    //   67: aload_1
    //   68: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   71: ldc 'cnt1'
    //   73: aload_1
    //   74: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   77: ldc 'cnt1'
    //   79: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   82: dconst_1
    //   83: dadd
    //   84: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   87: dconst_1
    //   88: aload_1
    //   89: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   92: ldc 'cnt6'
    //   94: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   97: ldc2_w 0.1
    //   100: dmul
    //   101: dadd
    //   102: dstore #27
    //   104: aload_1
    //   105: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   108: ldc 'cnt1'
    //   110: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   113: dconst_1
    //   114: dcmpl
    //   115: ifne -> 854
    //   118: aload_1
    //   119: instanceof net/minecraft/world/entity/LivingEntity
    //   122: ifeq -> 177
    //   125: aload_1
    //   126: checkcast net/minecraft/world/entity/LivingEntity
    //   129: astore #39
    //   131: aload #39
    //   133: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   136: invokevirtual m_5776_ : ()Z
    //   139: ifne -> 177
    //   142: aload #39
    //   144: new net/minecraft/world/effect/MobEffectInstance
    //   147: dup
    //   148: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   151: invokevirtual get : ()Ljava/lang/Object;
    //   154: checkcast net/minecraft/world/effect/MobEffect
    //   157: aload_1
    //   158: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   161: ldc 'COOLDOWN_TICKS'
    //   163: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   166: d2i
    //   167: iconst_0
    //   168: iconst_0
    //   169: iconst_0
    //   170: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   173: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   176: pop
    //   177: aload_1
    //   178: invokevirtual m_146908_ : ()F
    //   181: ldc 90.0
    //   183: fadd
    //   184: f2d
    //   185: invokestatic toRadians : (D)D
    //   188: dstore #31
    //   190: aload_1
    //   191: invokevirtual m_146909_ : ()F
    //   194: f2d
    //   195: invokestatic toRadians : (D)D
    //   198: dstore #29
    //   200: aload_1
    //   201: invokevirtual m_20185_ : ()D
    //   204: dload #31
    //   206: invokestatic cos : (D)D
    //   209: dload #29
    //   211: invokestatic cos : (D)D
    //   214: dmul
    //   215: fconst_1
    //   216: aload_1
    //   217: invokevirtual m_20205_ : ()F
    //   220: fadd
    //   221: f2d
    //   222: dmul
    //   223: dadd
    //   224: dstore #7
    //   226: aload_1
    //   227: invokevirtual m_20186_ : ()D
    //   230: aload_1
    //   231: invokevirtual m_20206_ : ()F
    //   234: f2d
    //   235: ldc2_w 0.6
    //   238: dmul
    //   239: dadd
    //   240: dload #29
    //   242: invokestatic sin : (D)D
    //   245: ldc2_w -1.0
    //   248: dmul
    //   249: fconst_1
    //   250: aload_1
    //   251: invokevirtual m_20205_ : ()F
    //   254: fadd
    //   255: f2d
    //   256: dmul
    //   257: dadd
    //   258: dstore #9
    //   260: aload_1
    //   261: invokevirtual m_20189_ : ()D
    //   264: dload #31
    //   266: invokestatic sin : (D)D
    //   269: dload #29
    //   271: invokestatic cos : (D)D
    //   274: dmul
    //   275: fconst_1
    //   276: aload_1
    //   277: invokevirtual m_20205_ : ()F
    //   280: fadd
    //   281: f2d
    //   282: dmul
    //   283: dadd
    //   284: dstore #11
    //   286: dconst_1
    //   287: aload_1
    //   288: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   291: ldc 'cnt6'
    //   293: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   296: ldc2_w 0.1
    //   299: dmul
    //   300: dadd
    //   301: dstore #27
    //   303: aload_1
    //   304: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   307: ldc 'cnt6'
    //   309: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   312: ldc2_w 5.0
    //   315: dcmpl
    //   316: iflt -> 328
    //   319: aload_0
    //   320: aload_1
    //   321: dconst_1
    //   322: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   325: goto -> 334
    //   328: aload_0
    //   329: aload_1
    //   330: dconst_0
    //   331: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   334: aload_1
    //   335: instanceof net/minecraft/world/entity/Mob
    //   338: ifeq -> 355
    //   341: aload_1
    //   342: checkcast net/minecraft/world/entity/Mob
    //   345: astore #39
    //   347: aload #39
    //   349: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   352: goto -> 356
    //   355: aconst_null
    //   356: instanceof net/minecraft/world/entity/LivingEntity
    //   359: ifeq -> 604
    //   362: aload_1
    //   363: instanceof net/minecraft/world/entity/LivingEntity
    //   366: ifeq -> 408
    //   369: aload_1
    //   370: checkcast net/minecraft/world/entity/LivingEntity
    //   373: astore #40
    //   375: aload #40
    //   377: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   380: invokevirtual m_5776_ : ()Z
    //   383: ifne -> 408
    //   386: aload #40
    //   388: new net/minecraft/world/effect/MobEffectInstance
    //   391: dup
    //   392: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   395: bipush #20
    //   397: bipush #9
    //   399: iconst_0
    //   400: iconst_0
    //   401: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   404: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   407: pop
    //   408: aload_1
    //   409: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   412: ldc 'PRESS_Z'
    //   414: iconst_0
    //   415: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   418: aload_0
    //   419: aload_1
    //   420: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   423: ldc2_w 6.0
    //   426: dcmpl
    //   427: ifle -> 578
    //   430: aload_1
    //   431: instanceof net/minecraft/world/entity/Mob
    //   434: ifeq -> 451
    //   437: aload_1
    //   438: checkcast net/minecraft/world/entity/Mob
    //   441: astore #40
    //   443: aload #40
    //   445: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   448: goto -> 452
    //   451: aconst_null
    //   452: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   455: ldc 'skill'
    //   457: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   460: dconst_0
    //   461: dcmpl
    //   462: ifeq -> 568
    //   465: aload_1
    //   466: instanceof net/minecraft/world/entity/Mob
    //   469: ifeq -> 486
    //   472: aload_1
    //   473: checkcast net/minecraft/world/entity/Mob
    //   476: astore #41
    //   478: aload #41
    //   480: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   483: goto -> 487
    //   486: aconst_null
    //   487: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   490: ldc 'skill'
    //   492: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   495: dconst_0
    //   496: dcmpl
    //   497: ifeq -> 533
    //   500: aload_1
    //   501: instanceof net/minecraft/world/entity/Mob
    //   504: ifeq -> 521
    //   507: aload_1
    //   508: checkcast net/minecraft/world/entity/Mob
    //   511: astore #42
    //   513: aload #42
    //   515: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   518: goto -> 522
    //   521: aconst_null
    //   522: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   525: ldc 'attack'
    //   527: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   530: ifne -> 568
    //   533: aload_1
    //   534: instanceof net/minecraft/world/entity/Mob
    //   537: ifeq -> 554
    //   540: aload_1
    //   541: checkcast net/minecraft/world/entity/Mob
    //   544: astore #43
    //   546: aload #43
    //   548: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   551: goto -> 555
    //   554: aconst_null
    //   555: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   558: ldc 'Damage'
    //   560: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   563: dconst_0
    //   564: dcmpl
    //   565: ifne -> 578
    //   568: aload_1
    //   569: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   572: ldc 'PRESS_Z'
    //   574: iconst_1
    //   575: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   578: aload_1
    //   579: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   582: ldc 'cnt6'
    //   584: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   587: ldc2_w 5.0
    //   590: dcmpl
    //   591: iflt -> 604
    //   594: aload_1
    //   595: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   598: ldc 'PRESS_Z'
    //   600: iconst_0
    //   601: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   604: aload_1
    //   605: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   608: ldc 'PRESS_Z'
    //   610: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   613: ifeq -> 854
    //   616: aload_1
    //   617: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   620: ldc 'cnt1'
    //   622: aload_1
    //   623: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   626: ldc 'cnt1'
    //   628: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   631: dconst_0
    //   632: invokestatic min : (DD)D
    //   635: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   638: aload_1
    //   639: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   642: ldc 'cnt6'
    //   644: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   647: ldc2_w 5.0
    //   650: dcmpl
    //   651: ifle -> 707
    //   654: aload_0
    //   655: instanceof net/minecraft/world/level/Level
    //   658: ifeq -> 692
    //   661: aload_0
    //   662: checkcast net/minecraft/world/level/Level
    //   665: astore #39
    //   667: aload #39
    //   669: invokevirtual m_5776_ : ()Z
    //   672: ifne -> 692
    //   675: aload #39
    //   677: aconst_null
    //   678: dload #7
    //   680: dload #9
    //   682: dload #11
    //   684: fconst_0
    //   685: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   688: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   691: pop
    //   692: aload_1
    //   693: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   696: ldc 'cnt6'
    //   698: ldc2_w 5.0
    //   701: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   704: goto -> 854
    //   707: aload_1
    //   708: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   711: ldc 'cnt6'
    //   713: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   716: ldc2_w 5.0
    //   719: dcmpl
    //   720: ifne -> 738
    //   723: aload_1
    //   724: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   727: ldc 'cnt6'
    //   729: ldc2_w 5.0
    //   732: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   735: goto -> 854
    //   738: aload_1
    //   739: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   742: ldc 'cnt6'
    //   744: aload_1
    //   745: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   748: ldc 'cnt6'
    //   750: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   753: ldc2_w 0.1
    //   756: dadd
    //   757: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   760: aload_1
    //   761: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   764: ldc 'cnt6'
    //   766: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   769: ldc2_w 5.0
    //   772: dcmpl
    //   773: ifne -> 798
    //   776: aload_1
    //   777: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   780: ldc 'cnt6'
    //   782: aload_1
    //   783: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   786: ldc 'cnt6'
    //   788: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   791: ldc2_w 0.01
    //   794: dadd
    //   795: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   798: aload_1
    //   799: instanceof net/minecraft/world/entity/player/Player
    //   802: ifeq -> 854
    //   805: aload_1
    //   806: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   809: aconst_null
    //   810: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   813: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   816: dup
    //   817: invokespecial <init> : ()V
    //   820: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   823: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   826: getfield PlayerCursePowerChange : D
    //   829: ldc2_w 2.0
    //   832: dsub
    //   833: dstore #39
    //   835: aload_1
    //   836: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   839: aconst_null
    //   840: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   843: dload #39
    //   845: aload_1
    //   846: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   851: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   854: aload_1
    //   855: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   858: ldc 'cnt1'
    //   860: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   863: dconst_1
    //   864: dcmpl
    //   865: ifne -> 1665
    //   868: aload_1
    //   869: instanceof net/minecraft/world/entity/LivingEntity
    //   872: ifeq -> 914
    //   875: aload_1
    //   876: checkcast net/minecraft/world/entity/LivingEntity
    //   879: astore #39
    //   881: aload #39
    //   883: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   886: invokevirtual m_5776_ : ()Z
    //   889: ifne -> 914
    //   892: aload #39
    //   894: new net/minecraft/world/effect/MobEffectInstance
    //   897: dup
    //   898: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   901: bipush #20
    //   903: bipush #9
    //   905: iconst_0
    //   906: iconst_0
    //   907: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   910: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   913: pop
    //   914: aload_1
    //   915: instanceof net/minecraft/world/entity/Mob
    //   918: ifeq -> 935
    //   921: aload_1
    //   922: checkcast net/minecraft/world/entity/Mob
    //   925: astore #39
    //   927: aload #39
    //   929: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   932: goto -> 936
    //   935: aconst_null
    //   936: instanceof net/minecraft/world/entity/LivingEntity
    //   939: ifeq -> 1062
    //   942: aload_1
    //   943: getstatic net/minecraft/commands/arguments/EntityAnchorArgument$Anchor.EYES : Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;
    //   946: new net/minecraft/world/phys/Vec3
    //   949: dup
    //   950: aload_1
    //   951: instanceof net/minecraft/world/entity/Mob
    //   954: ifeq -> 971
    //   957: aload_1
    //   958: checkcast net/minecraft/world/entity/Mob
    //   961: astore #40
    //   963: aload #40
    //   965: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   968: goto -> 972
    //   971: aconst_null
    //   972: invokevirtual m_20185_ : ()D
    //   975: aload_1
    //   976: instanceof net/minecraft/world/entity/Mob
    //   979: ifeq -> 996
    //   982: aload_1
    //   983: checkcast net/minecraft/world/entity/Mob
    //   986: astore #41
    //   988: aload #41
    //   990: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   993: goto -> 997
    //   996: aconst_null
    //   997: invokevirtual m_20186_ : ()D
    //   1000: aload_1
    //   1001: instanceof net/minecraft/world/entity/Mob
    //   1004: ifeq -> 1021
    //   1007: aload_1
    //   1008: checkcast net/minecraft/world/entity/Mob
    //   1011: astore #40
    //   1013: aload #40
    //   1015: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1018: goto -> 1022
    //   1021: aconst_null
    //   1022: invokevirtual m_20206_ : ()F
    //   1025: f2d
    //   1026: ldc2_w 0.5
    //   1029: dmul
    //   1030: dadd
    //   1031: aload_1
    //   1032: instanceof net/minecraft/world/entity/Mob
    //   1035: ifeq -> 1052
    //   1038: aload_1
    //   1039: checkcast net/minecraft/world/entity/Mob
    //   1042: astore #40
    //   1044: aload #40
    //   1046: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1049: goto -> 1053
    //   1052: aconst_null
    //   1053: invokevirtual m_20189_ : ()D
    //   1056: invokespecial <init> : (DDD)V
    //   1059: invokevirtual m_7618_ : (Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;Lnet/minecraft/world/phys/Vec3;)V
    //   1062: ldc2_w 6.0
    //   1065: dstore #13
    //   1067: iconst_0
    //   1068: istore #39
    //   1070: iload #39
    //   1072: bipush #8
    //   1074: if_icmpge -> 1409
    //   1077: aload_1
    //   1078: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1081: new net/minecraft/world/level/ClipContext
    //   1084: dup
    //   1085: aload_1
    //   1086: fconst_1
    //   1087: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1090: aload_1
    //   1091: fconst_1
    //   1092: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1095: aload_1
    //   1096: fconst_1
    //   1097: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1100: dload #13
    //   1102: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1105: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1108: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   1111: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1114: aload_1
    //   1115: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1118: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1121: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1124: invokevirtual m_123341_ : ()I
    //   1127: i2d
    //   1128: dstore #7
    //   1130: aload_1
    //   1131: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1134: new net/minecraft/world/level/ClipContext
    //   1137: dup
    //   1138: aload_1
    //   1139: fconst_1
    //   1140: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1143: aload_1
    //   1144: fconst_1
    //   1145: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1148: aload_1
    //   1149: fconst_1
    //   1150: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1153: dload #13
    //   1155: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1158: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1161: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   1164: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1167: aload_1
    //   1168: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1171: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1174: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1177: invokevirtual m_123342_ : ()I
    //   1180: i2d
    //   1181: dstore #9
    //   1183: aload_1
    //   1184: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1187: new net/minecraft/world/level/ClipContext
    //   1190: dup
    //   1191: aload_1
    //   1192: fconst_1
    //   1193: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1196: aload_1
    //   1197: fconst_1
    //   1198: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1201: aload_1
    //   1202: fconst_1
    //   1203: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1206: dload #13
    //   1208: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1211: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1214: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   1217: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1220: aload_1
    //   1221: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1224: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1227: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1230: invokevirtual m_123343_ : ()I
    //   1233: i2d
    //   1234: dstore #11
    //   1236: new net/minecraft/world/phys/Vec3
    //   1239: dup
    //   1240: dload #7
    //   1242: dload #9
    //   1244: dload #11
    //   1246: invokespecial <init> : (DDD)V
    //   1249: astore #40
    //   1251: aload_0
    //   1252: ldc net/minecraft/world/entity/Entity
    //   1254: new net/minecraft/world/phys/AABB
    //   1257: dup
    //   1258: aload #40
    //   1260: aload #40
    //   1262: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   1265: ldc2_w 6.0
    //   1268: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   1271: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   1276: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   1281: astore #41
    //   1283: aload #41
    //   1285: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1290: astore #42
    //   1292: aload #42
    //   1294: invokeinterface hasNext : ()Z
    //   1299: ifeq -> 1387
    //   1302: aload #42
    //   1304: invokeinterface next : ()Ljava/lang/Object;
    //   1309: checkcast net/minecraft/world/entity/Entity
    //   1312: astore #43
    //   1314: aload_1
    //   1315: aload #43
    //   1317: if_acmpeq -> 1384
    //   1320: aload_0
    //   1321: aload_1
    //   1322: aload #43
    //   1324: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   1327: ifeq -> 1384
    //   1330: aload #43
    //   1332: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1335: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1338: new net/minecraft/resources/ResourceLocation
    //   1341: dup
    //   1342: ldc_w 'forge:ranged_ammo'
    //   1345: invokespecial <init> : (Ljava/lang/String;)V
    //   1348: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1351: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1354: ifne -> 1384
    //   1357: iconst_1
    //   1358: istore #4
    //   1360: aload #43
    //   1362: invokevirtual m_20185_ : ()D
    //   1365: dstore #7
    //   1367: aload #43
    //   1369: invokevirtual m_20186_ : ()D
    //   1372: dstore #9
    //   1374: aload #43
    //   1376: invokevirtual m_20189_ : ()D
    //   1379: dstore #11
    //   1381: goto -> 1387
    //   1384: goto -> 1292
    //   1387: iload #4
    //   1389: ifeq -> 1395
    //   1392: goto -> 1409
    //   1395: dload #13
    //   1397: ldc2_w 6.0
    //   1400: dadd
    //   1401: dstore #13
    //   1403: iinc #39, 1
    //   1406: goto -> 1070
    //   1409: iconst_0
    //   1410: istore #39
    //   1412: iload #39
    //   1414: sipush #255
    //   1417: if_icmpge -> 1490
    //   1420: aload_0
    //   1421: dload #7
    //   1423: dload #9
    //   1425: dload #11
    //   1427: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1430: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1435: invokevirtual m_60815_ : ()Z
    //   1438: ifne -> 1490
    //   1441: aload_0
    //   1442: dload #7
    //   1444: dload #9
    //   1446: dload #11
    //   1448: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1451: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1456: new net/minecraft/resources/ResourceLocation
    //   1459: dup
    //   1460: ldc_w 'jujutsucraft:barrier'
    //   1463: invokespecial <init> : (Ljava/lang/String;)V
    //   1466: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1469: invokevirtual m_204336_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1472: ifeq -> 1478
    //   1475: goto -> 1490
    //   1478: dload #9
    //   1480: dconst_1
    //   1481: dadd
    //   1482: dstore #9
    //   1484: iinc #39, 1
    //   1487: goto -> 1412
    //   1490: iconst_0
    //   1491: istore #39
    //   1493: iload #39
    //   1495: sipush #255
    //   1498: if_icmpge -> 1571
    //   1501: aload_0
    //   1502: dload #7
    //   1504: dload #9
    //   1506: dload #11
    //   1508: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1511: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1516: invokevirtual m_60815_ : ()Z
    //   1519: ifne -> 1571
    //   1522: aload_0
    //   1523: dload #7
    //   1525: dload #9
    //   1527: dload #11
    //   1529: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1532: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1537: new net/minecraft/resources/ResourceLocation
    //   1540: dup
    //   1541: ldc_w 'jujutsucraft:barrier'
    //   1544: invokespecial <init> : (Ljava/lang/String;)V
    //   1547: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1550: invokevirtual m_204336_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1553: ifeq -> 1559
    //   1556: goto -> 1571
    //   1559: dload #9
    //   1561: dconst_1
    //   1562: dsub
    //   1563: dstore #9
    //   1565: iinc #39, 1
    //   1568: goto -> 1493
    //   1571: aload_1
    //   1572: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1575: ldc_w 'x_pos'
    //   1578: dload #7
    //   1580: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1583: aload_1
    //   1584: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1587: ldc_w 'y_pos'
    //   1590: dload #9
    //   1592: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1595: aload_1
    //   1596: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1599: ldc_w 'z_pos'
    //   1602: dload #11
    //   1604: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1607: aload_1
    //   1608: instanceof net/minecraft/world/entity/LivingEntity
    //   1611: ifeq -> 1660
    //   1614: aload_1
    //   1615: checkcast net/minecraft/world/entity/LivingEntity
    //   1618: astore #39
    //   1620: aload #39
    //   1622: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1625: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1628: invokevirtual get : ()Ljava/lang/Object;
    //   1631: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1634: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1637: ifeq -> 1660
    //   1640: aload #39
    //   1642: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1645: invokevirtual get : ()Ljava/lang/Object;
    //   1648: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1651: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1654: ldc2_w 4.0
    //   1657: invokevirtual m_22100_ : (D)V
    //   1660: aload_0
    //   1661: aload_1
    //   1662: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1665: aload_1
    //   1666: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1669: ldc_w 'x_pos'
    //   1672: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1675: dstore #7
    //   1677: aload_1
    //   1678: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1681: ldc_w 'y_pos'
    //   1684: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1687: dstore #9
    //   1689: aload_1
    //   1690: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1693: ldc_w 'z_pos'
    //   1696: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1699: dstore #11
    //   1701: ldc2_w 6.0
    //   1704: dload #27
    //   1706: dmul
    //   1707: dstore #13
    //   1709: aload_1
    //   1710: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1713: ldc 'cnt1'
    //   1715: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1718: dconst_1
    //   1719: dcmpl
    //   1720: ifle -> 2019
    //   1723: aload_1
    //   1724: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1727: ldc 'cnt1'
    //   1729: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1732: ldc2_w 10.0
    //   1735: dcmpg
    //   1736: ifgt -> 2019
    //   1739: aload_0
    //   1740: instanceof net/minecraft/world/level/Level
    //   1743: ifeq -> 1842
    //   1746: aload_0
    //   1747: checkcast net/minecraft/world/level/Level
    //   1750: astore #39
    //   1752: aload #39
    //   1754: invokevirtual m_5776_ : ()Z
    //   1757: ifne -> 1804
    //   1760: aload #39
    //   1762: aconst_null
    //   1763: dload #7
    //   1765: dload #9
    //   1767: dload #11
    //   1769: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1772: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1775: new net/minecraft/resources/ResourceLocation
    //   1778: dup
    //   1779: ldc_w 'ambient.cave'
    //   1782: invokespecial <init> : (Ljava/lang/String;)V
    //   1785: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1790: checkcast net/minecraft/sounds/SoundEvent
    //   1793: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1796: fconst_2
    //   1797: fconst_1
    //   1798: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1801: goto -> 1842
    //   1804: aload #39
    //   1806: dload #7
    //   1808: dload #9
    //   1810: dload #11
    //   1812: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1815: new net/minecraft/resources/ResourceLocation
    //   1818: dup
    //   1819: ldc_w 'ambient.cave'
    //   1822: invokespecial <init> : (Ljava/lang/String;)V
    //   1825: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1830: checkcast net/minecraft/sounds/SoundEvent
    //   1833: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1836: fconst_2
    //   1837: fconst_1
    //   1838: iconst_0
    //   1839: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1842: aload_0
    //   1843: instanceof net/minecraft/world/level/Level
    //   1846: ifeq -> 1949
    //   1849: aload_0
    //   1850: checkcast net/minecraft/world/level/Level
    //   1853: astore #39
    //   1855: aload #39
    //   1857: invokevirtual m_5776_ : ()Z
    //   1860: ifne -> 1909
    //   1863: aload #39
    //   1865: aconst_null
    //   1866: dload #7
    //   1868: dload #9
    //   1870: dload #11
    //   1872: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1875: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1878: new net/minecraft/resources/ResourceLocation
    //   1881: dup
    //   1882: ldc_w 'block.end_portal.spawn'
    //   1885: invokespecial <init> : (Ljava/lang/String;)V
    //   1888: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1893: checkcast net/minecraft/sounds/SoundEvent
    //   1896: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1899: fconst_2
    //   1900: ldc_w 0.9
    //   1903: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1906: goto -> 1949
    //   1909: aload #39
    //   1911: dload #7
    //   1913: dload #9
    //   1915: dload #11
    //   1917: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1920: new net/minecraft/resources/ResourceLocation
    //   1923: dup
    //   1924: ldc_w 'block.end_portal.spawn'
    //   1927: invokespecial <init> : (Ljava/lang/String;)V
    //   1930: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1935: checkcast net/minecraft/sounds/SoundEvent
    //   1938: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1941: fconst_2
    //   1942: ldc_w 0.9
    //   1945: iconst_0
    //   1946: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1949: aload_0
    //   1950: ldc2_w 10.0
    //   1953: ldc2_w 90.0
    //   1956: dload #13
    //   1958: dload #13
    //   1960: ldc2_w 0.25
    //   1963: dload #7
    //   1965: dload #7
    //   1967: dload #9
    //   1969: dload #9
    //   1971: dconst_1
    //   1972: dadd
    //   1973: dconst_0
    //   1974: dload #11
    //   1976: dload #11
    //   1978: ldc_w 'minecraft:sculk_soul'
    //   1981: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   1984: aload_0
    //   1985: ldc2_w 10.0
    //   1988: ldc2_w 90.0
    //   1991: dload #13
    //   1993: dload #13
    //   1995: ldc2_w 0.25
    //   1998: dload #7
    //   2000: dload #7
    //   2002: dload #9
    //   2004: dload #9
    //   2006: dconst_1
    //   2007: dadd
    //   2008: dconst_0
    //   2009: dload #11
    //   2011: dload #11
    //   2013: ldc_w 'minecraft:squid_ink'
    //   2016: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   2019: aload_1
    //   2020: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2023: ldc 'cnt1'
    //   2025: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2028: ldc2_w 10.0
    //   2031: dcmpl
    //   2032: ifle -> 2349
    //   2035: aload_1
    //   2036: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2039: ldc 'cnt1'
    //   2041: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2044: ldc2_w 20.0
    //   2047: dcmpg
    //   2048: ifge -> 2349
    //   2051: aload_1
    //   2052: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2055: ldc_w 'y_knockback'
    //   2058: ldc2_w 0.26
    //   2061: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2064: aload_1
    //   2065: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2068: ldc 'Damage'
    //   2070: ldc2_w 14.0
    //   2073: dload #27
    //   2075: dmul
    //   2076: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2079: aload_1
    //   2080: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2083: ldc_w 'knockback'
    //   2086: ldc2_w 0.1
    //   2089: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2092: aload_1
    //   2093: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2096: ldc_w 'Range'
    //   2099: ldc2_w 2.0
    //   2102: dload #13
    //   2104: dmul
    //   2105: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2108: aload_0
    //   2109: dload #7
    //   2111: dload #9
    //   2113: dload #11
    //   2115: aload_1
    //   2116: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2119: aload_1
    //   2120: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2123: ldc_w 'BlockRange'
    //   2126: dconst_1
    //   2127: dload #13
    //   2129: dmul
    //   2130: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2133: aload_1
    //   2134: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2137: ldc_w 'BlockDamage'
    //   2140: ldc2_w 0.2
    //   2143: dload #27
    //   2145: dmul
    //   2146: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2149: aload_0
    //   2150: dload #7
    //   2152: dload #9
    //   2154: dload #11
    //   2156: aload_1
    //   2157: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2160: aload_1
    //   2161: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2164: ldc_w 'y_knockback'
    //   2167: dconst_0
    //   2168: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2171: aload_0
    //   2172: ldc2_w 10.0
    //   2175: ldc2_w 90.0
    //   2178: dload #13
    //   2180: dload #13
    //   2182: ldc2_w 0.5
    //   2185: dload #7
    //   2187: dload #7
    //   2189: dload #9
    //   2191: dload #9
    //   2193: dconst_1
    //   2194: dadd
    //   2195: dconst_0
    //   2196: dload #11
    //   2198: dload #11
    //   2200: ldc_w 'minecraft:sculk_soul'
    //   2203: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   2206: aload_0
    //   2207: ldc2_w 10.0
    //   2210: ldc2_w 90.0
    //   2213: dload #13
    //   2215: dload #13
    //   2217: ldc2_w 1.5
    //   2220: dload #7
    //   2222: dload #7
    //   2224: dload #9
    //   2226: dload #9
    //   2228: dconst_1
    //   2229: dadd
    //   2230: dconst_0
    //   2231: dload #11
    //   2233: dload #11
    //   2235: ldc_w 'minecraft:squid_ink'
    //   2238: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   2241: iconst_0
    //   2242: istore #39
    //   2244: iload #39
    //   2246: bipush #10
    //   2248: if_icmpge -> 2349
    //   2251: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   2254: dconst_0
    //   2255: ldc2_w 6.0
    //   2258: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   2261: dstore #13
    //   2263: aload_0
    //   2264: dconst_1
    //   2265: ldc2_w 90.0
    //   2268: dload #13
    //   2270: dload #13
    //   2272: ldc2_w 0.5
    //   2275: dload #7
    //   2277: dload #7
    //   2279: dload #9
    //   2281: dload #9
    //   2283: dconst_1
    //   2284: dadd
    //   2285: dconst_0
    //   2286: dload #11
    //   2288: dload #11
    //   2290: ldc_w 'minecraft:soul'
    //   2293: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   2296: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   2299: dconst_0
    //   2300: ldc2_w 6.0
    //   2303: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   2306: dstore #13
    //   2308: aload_0
    //   2309: ldc2_w 2.0
    //   2312: ldc2_w 90.0
    //   2315: dload #13
    //   2317: dload #13
    //   2319: ldc2_w 1.5
    //   2322: dload #7
    //   2324: dload #7
    //   2326: dload #9
    //   2328: dload #9
    //   2330: dconst_1
    //   2331: dadd
    //   2332: dconst_0
    //   2333: dload #11
    //   2335: dload #11
    //   2337: ldc_w 'minecraft:squid_ink'
    //   2340: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   2343: iinc #39, 1
    //   2346: goto -> 2244
    //   2349: aload_1
    //   2350: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2353: ldc 'cnt1'
    //   2355: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2358: ldc2_w 30.0
    //   2361: dcmpl
    //   2362: ifle -> 2375
    //   2365: aload_1
    //   2366: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2369: ldc 'skill'
    //   2371: dconst_0
    //   2372: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2375: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #34	-> 0
    //   #35	-> 4
    //   #36	-> 5
    //   #37	-> 8
    //   #38	-> 10
    //   #39	-> 13
    //   #40	-> 16
    //   #41	-> 19
    //   #42	-> 22
    //   #43	-> 25
    //   #44	-> 28
    //   #45	-> 31
    //   #46	-> 34
    //   #47	-> 37
    //   #48	-> 40
    //   #49	-> 43
    //   #50	-> 46
    //   #51	-> 49
    //   #52	-> 52
    //   #53	-> 55
    //   #54	-> 58
    //   #55	-> 61
    //   #56	-> 64
    //   #57	-> 67
    //   #58	-> 87
    //   #59	-> 104
    //   #60	-> 118
    //   #61	-> 142
    //   #62	-> 177
    //   #63	-> 190
    //   #64	-> 200
    //   #65	-> 226
    //   #66	-> 260
    //   #67	-> 286
    //   #68	-> 303
    //   #69	-> 319
    //   #71	-> 328
    //   #73	-> 334
    //   #74	-> 362
    //   #75	-> 386
    //   #76	-> 408
    //   #77	-> 418
    //   #78	-> 430
    //   #79	-> 465
    //   #80	-> 500
    //   #81	-> 533
    //   #82	-> 568
    //   #85	-> 578
    //   #86	-> 594
    //   #89	-> 604
    //   #90	-> 616
    //   #91	-> 638
    //   #92	-> 654
    //   #93	-> 675
    //   #94	-> 692
    //   #95	-> 707
    //   #96	-> 723
    //   #98	-> 738
    //   #99	-> 760
    //   #100	-> 776
    //   #102	-> 798
    //   #104	-> 805
    //   #105	-> 835
    //   #114	-> 854
    //   #115	-> 868
    //   #116	-> 892
    //   #117	-> 914
    //   #118	-> 942
    //   #119	-> 950
    //   #120	-> 975
    //   #121	-> 1031
    //   #118	-> 1059
    //   #123	-> 1062
    //   #124	-> 1067
    //   #125	-> 1077
    //   #126	-> 1130
    //   #127	-> 1183
    //   #129	-> 1236
    //   #130	-> 1251
    //   #131	-> 1283
    //   #132	-> 1314
    //   #133	-> 1320
    //   #134	-> 1357
    //   #135	-> 1360
    //   #136	-> 1367
    //   #137	-> 1374
    //   #138	-> 1381
    //   #141	-> 1384
    //   #143	-> 1387
    //   #144	-> 1392
    //   #146	-> 1395
    //   #124	-> 1403
    //   #148	-> 1409
    //   #149	-> 1420
    //   #150	-> 1475
    //   #152	-> 1478
    //   #148	-> 1484
    //   #154	-> 1490
    //   #155	-> 1501
    //   #156	-> 1556
    //   #158	-> 1559
    //   #154	-> 1565
    //   #160	-> 1571
    //   #161	-> 1583
    //   #162	-> 1595
    //   #163	-> 1607
    //   #164	-> 1640
    //   #165	-> 1660
    //   #167	-> 1665
    //   #168	-> 1677
    //   #169	-> 1689
    //   #170	-> 1701
    //   #171	-> 1709
    //   #172	-> 1739
    //   #173	-> 1752
    //   #174	-> 1760
    //   #176	-> 1804
    //   #179	-> 1842
    //   #180	-> 1855
    //   #181	-> 1863
    //   #183	-> 1909
    //   #186	-> 1949
    //   #187	-> 1984
    //   #189	-> 2019
    //   #190	-> 2051
    //   #191	-> 2064
    //   #192	-> 2079
    //   #193	-> 2092
    //   #194	-> 2108
    //   #195	-> 2119
    //   #196	-> 2133
    //   #197	-> 2149
    //   #198	-> 2160
    //   #199	-> 2171
    //   #200	-> 2206
    //   #201	-> 2241
    //   #202	-> 2251
    //   #203	-> 2263
    //   #204	-> 2296
    //   #205	-> 2308
    //   #201	-> 2343
    //   #208	-> 2349
    //   #209	-> 2365
    //   #211	-> 2375
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   131	46	39	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   347	8	39	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   375	33	40	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   443	8	40	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   478	8	41	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   513	8	42	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   546	8	43	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   667	25	39	_level	Lnet/minecraft/world/level/Level;
    //   835	19	39	_setval	D
    //   881	33	39	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   927	8	39	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   963	8	40	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   988	8	41	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1013	8	40	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1044	8	40	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1314	70	43	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   1251	136	40	_center	Lnet/minecraft/world/phys/Vec3;
    //   1283	104	41	_entfound	Ljava/util/List;
    //   1070	339	39	index0	I
    //   1412	78	39	index1	I
    //   1493	78	39	index2	I
    //   1620	40	39	_livingEntity77	Lnet/minecraft/world/entity/LivingEntity;
    //   1752	90	39	_level	Lnet/minecraft/world/level/Level;
    //   1855	94	39	_level	Lnet/minecraft/world/level/Level;
    //   2244	105	39	index3	I
    //   0	2376	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2376	1	entity	Lnet/minecraft/world/entity/Entity;
    //   8	2368	2	targetUUID	Ljava/lang/String;
    //   10	2366	3	entity_a	Lnet/minecraft/world/entity/Entity;
    //   13	2363	4	SUCCESS	Z
    //   16	2360	5	player	Z
    //   19	2357	6	GRAVESTONE	Z
    //   22	2354	7	x_pos	D
    //   25	2351	9	y_pos	D
    //   28	2348	11	z_pos	D
    //   31	2345	13	dis	D
    //   34	2342	15	old_skill	D
    //   37	2339	17	HP	D
    //   40	2336	19	range	D
    //   43	2333	21	tick	D
    //   46	2330	23	MAX_ST	D
    //   49	2327	25	damage	D
    //   52	2324	27	CNT6	D
    //   55	2321	29	picth	D
    //   58	2318	31	yaw	D
    //   61	2315	33	y_power	D
    //   64	2312	35	z_power	D
    //   67	2309	37	x_power	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   1283	104	41	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SkillSoulExplosionProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */