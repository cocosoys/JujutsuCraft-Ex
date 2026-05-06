package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class FollowEntityProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: dconst_0
    //   6: dstore_2
    //   7: dconst_0
    //   8: dstore #4
    //   10: iconst_0
    //   11: istore #6
    //   13: iconst_0
    //   14: istore #7
    //   16: aconst_null
    //   17: astore #8
    //   19: aload_1
    //   20: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   23: ldc 'Ambush'
    //   25: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   28: ifeq -> 717
    //   31: aload_1
    //   32: instanceof net/mcreator/jujutsucraft/entity/RabbitEscapeEntity
    //   35: ifne -> 682
    //   38: aload_1
    //   39: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   42: ldc 'cnt_follow'
    //   44: aload_1
    //   45: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   48: ldc 'cnt_follow'
    //   50: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   53: dconst_1
    //   54: dadd
    //   55: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   58: aload_1
    //   59: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   62: ldc 'cnt_follow'
    //   64: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   67: ldc2_w 5.0
    //   70: dcmpl
    //   71: ifle -> 814
    //   74: aload_1
    //   75: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   78: ldc 'cnt_follow'
    //   80: ldc2_w -25.0
    //   83: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   86: aload_1
    //   87: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   90: ldc 'friend_num'
    //   92: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   95: dconst_0
    //   96: dcmpl
    //   97: ifeq -> 814
    //   100: iconst_0
    //   101: istore #6
    //   103: aload_0
    //   104: aload_1
    //   105: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   108: ifeq -> 637
    //   111: aload_0
    //   112: aload_1
    //   113: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   116: ldc 'OWNER_UUID'
    //   118: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   121: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   124: astore #8
    //   126: aload_1
    //   127: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   130: ldc 'friend_num'
    //   132: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   135: aload #8
    //   137: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   140: ldc 'friend_num'
    //   142: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   145: dcmpl
    //   146: ifne -> 647
    //   149: iconst_1
    //   150: istore #6
    //   152: aload_1
    //   153: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   156: ldc 'domain_entity'
    //   158: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   161: ifne -> 599
    //   164: aload #8
    //   166: invokevirtual m_20185_ : ()D
    //   169: aload_1
    //   170: invokevirtual m_20185_ : ()D
    //   173: dsub
    //   174: ldc2_w 2.0
    //   177: invokestatic pow : (DD)D
    //   180: aload #8
    //   182: invokevirtual m_20186_ : ()D
    //   185: aload_1
    //   186: invokevirtual m_20186_ : ()D
    //   189: dsub
    //   190: ldc2_w 2.0
    //   193: invokestatic pow : (DD)D
    //   196: dadd
    //   197: aload #8
    //   199: invokevirtual m_20189_ : ()D
    //   202: aload_1
    //   203: invokevirtual m_20189_ : ()D
    //   206: dsub
    //   207: ldc2_w 2.0
    //   210: invokestatic pow : (DD)D
    //   213: dadd
    //   214: invokestatic sqrt : (D)D
    //   217: dstore_2
    //   218: ldc2_w 16.0
    //   221: dstore #4
    //   223: aload_1
    //   224: instanceof net/mcreator/jujutsucraft/entity/NueEntity
    //   227: ifne -> 242
    //   230: aload_1
    //   231: invokevirtual m_20096_ : ()Z
    //   234: ifne -> 242
    //   237: ldc2_w 48.0
    //   240: dstore #4
    //   242: aload_1
    //   243: instanceof net/minecraft/world/entity/Mob
    //   246: ifeq -> 263
    //   249: aload_1
    //   250: checkcast net/minecraft/world/entity/Mob
    //   253: astore #9
    //   255: aload #9
    //   257: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   260: goto -> 264
    //   263: aconst_null
    //   264: instanceof net/minecraft/world/entity/LivingEntity
    //   267: ifeq -> 291
    //   270: aload_1
    //   271: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   274: ldc 'cnt_target'
    //   276: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   279: ldc2_w 6.0
    //   282: dcmpl
    //   283: ifle -> 291
    //   286: ldc2_w 64.0
    //   289: dstore #4
    //   291: dload_2
    //   292: dload #4
    //   294: dcmpl
    //   295: ifle -> 647
    //   298: aload_0
    //   299: instanceof net/minecraft/server/level/ServerLevel
    //   302: ifeq -> 388
    //   305: aload_0
    //   306: checkcast net/minecraft/server/level/ServerLevel
    //   309: astore #9
    //   311: aload #9
    //   313: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   316: aload_1
    //   317: invokevirtual m_20185_ : ()D
    //   320: aload_1
    //   321: invokevirtual m_20186_ : ()D
    //   324: aload_1
    //   325: invokevirtual m_20206_ : ()F
    //   328: f2d
    //   329: ldc2_w 0.5
    //   332: dmul
    //   333: dadd
    //   334: aload_1
    //   335: invokevirtual m_20189_ : ()D
    //   338: ldc 10.0
    //   340: aload_1
    //   341: invokevirtual m_20206_ : ()F
    //   344: fmul
    //   345: aload_1
    //   346: invokevirtual m_20205_ : ()F
    //   349: fmul
    //   350: aload_1
    //   351: invokevirtual m_20205_ : ()F
    //   354: fmul
    //   355: f2i
    //   356: ldc2_w 0.2
    //   359: aload_1
    //   360: invokevirtual m_20205_ : ()F
    //   363: f2d
    //   364: dmul
    //   365: ldc2_w 0.2
    //   368: aload_1
    //   369: invokevirtual m_20206_ : ()F
    //   372: f2d
    //   373: dmul
    //   374: ldc2_w 0.2
    //   377: aload_1
    //   378: invokevirtual m_20205_ : ()F
    //   381: f2d
    //   382: dmul
    //   383: dconst_0
    //   384: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   387: pop
    //   388: aload_1
    //   389: astore #9
    //   391: aload #9
    //   393: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   396: invokevirtual m_5776_ : ()Z
    //   399: ifne -> 506
    //   402: aload #9
    //   404: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   407: ifnull -> 506
    //   410: aload #9
    //   412: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   415: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   418: new net/minecraft/commands/CommandSourceStack
    //   421: dup
    //   422: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   425: aload #9
    //   427: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   430: aload #9
    //   432: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   435: aload #9
    //   437: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   440: instanceof net/minecraft/server/level/ServerLevel
    //   443: ifeq -> 457
    //   446: aload #9
    //   448: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   451: checkcast net/minecraft/server/level/ServerLevel
    //   454: goto -> 458
    //   457: aconst_null
    //   458: iconst_4
    //   459: aload #9
    //   461: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   464: invokeinterface getString : ()Ljava/lang/String;
    //   469: aload #9
    //   471: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   474: aload #9
    //   476: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   479: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   482: aload #9
    //   484: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   487: aload #8
    //   489: invokevirtual m_20185_ : ()D
    //   492: aload #8
    //   494: invokevirtual m_20189_ : ()D
    //   497: <illegal opcode> makeConcatWithConstants : (DD)Ljava/lang/String;
    //   502: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   505: pop
    //   506: aload_0
    //   507: instanceof net/minecraft/server/level/ServerLevel
    //   510: ifeq -> 596
    //   513: aload_0
    //   514: checkcast net/minecraft/server/level/ServerLevel
    //   517: astore #9
    //   519: aload #9
    //   521: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   524: aload_1
    //   525: invokevirtual m_20185_ : ()D
    //   528: aload_1
    //   529: invokevirtual m_20186_ : ()D
    //   532: aload_1
    //   533: invokevirtual m_20206_ : ()F
    //   536: f2d
    //   537: ldc2_w 0.5
    //   540: dmul
    //   541: dadd
    //   542: aload_1
    //   543: invokevirtual m_20189_ : ()D
    //   546: ldc 10.0
    //   548: aload_1
    //   549: invokevirtual m_20206_ : ()F
    //   552: fmul
    //   553: aload_1
    //   554: invokevirtual m_20205_ : ()F
    //   557: fmul
    //   558: aload_1
    //   559: invokevirtual m_20205_ : ()F
    //   562: fmul
    //   563: f2i
    //   564: ldc2_w 0.2
    //   567: aload_1
    //   568: invokevirtual m_20205_ : ()F
    //   571: f2d
    //   572: dmul
    //   573: ldc2_w 0.2
    //   576: aload_1
    //   577: invokevirtual m_20206_ : ()F
    //   580: f2d
    //   581: dmul
    //   582: ldc2_w 0.2
    //   585: aload_1
    //   586: invokevirtual m_20205_ : ()F
    //   589: f2d
    //   590: dmul
    //   591: dconst_0
    //   592: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   595: pop
    //   596: goto -> 647
    //   599: aload #8
    //   601: instanceof net/minecraft/world/entity/LivingEntity
    //   604: ifeq -> 631
    //   607: aload #8
    //   609: checkcast net/minecraft/world/entity/LivingEntity
    //   612: astore #9
    //   614: aload #9
    //   616: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   619: invokevirtual get : ()Ljava/lang/Object;
    //   622: checkcast net/minecraft/world/effect/MobEffect
    //   625: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   628: ifne -> 647
    //   631: iconst_1
    //   632: istore #7
    //   634: goto -> 647
    //   637: aload_1
    //   638: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   641: ldc 'flag_despawn'
    //   643: iconst_1
    //   644: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   647: aload_1
    //   648: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   651: ldc 'domain_entity'
    //   653: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   656: ifeq -> 814
    //   659: iload #6
    //   661: ifeq -> 669
    //   664: iload #7
    //   666: ifeq -> 814
    //   669: aload_1
    //   670: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   673: ldc 'flag_despawn'
    //   675: iconst_1
    //   676: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   679: goto -> 814
    //   682: aload_1
    //   683: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   686: ldc 'friend_num'
    //   688: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   691: dconst_0
    //   692: dcmpl
    //   693: ifeq -> 814
    //   696: aload_0
    //   697: aload_1
    //   698: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   701: ifne -> 814
    //   704: aload_1
    //   705: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   708: ldc 'flag_despawn'
    //   710: iconst_1
    //   711: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   714: goto -> 814
    //   717: aload_1
    //   718: instanceof net/minecraft/world/entity/Mob
    //   721: ifeq -> 738
    //   724: aload_1
    //   725: checkcast net/minecraft/world/entity/Mob
    //   728: astore #9
    //   730: aload #9
    //   732: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   735: goto -> 739
    //   738: aconst_null
    //   739: instanceof net/minecraft/world/entity/LivingEntity
    //   742: ifeq -> 814
    //   745: aload_1
    //   746: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   749: ldc 'cnt_target'
    //   751: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   754: ldc2_w 200.0
    //   757: dcmpl
    //   758: ifle -> 814
    //   761: aload_1
    //   762: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   765: ldc 'friend_num2'
    //   767: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   770: aload_1
    //   771: instanceof net/minecraft/world/entity/Mob
    //   774: ifeq -> 791
    //   777: aload_1
    //   778: checkcast net/minecraft/world/entity/Mob
    //   781: astore #10
    //   783: aload #10
    //   785: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   788: goto -> 792
    //   791: aconst_null
    //   792: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   795: ldc 'friend_num'
    //   797: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   800: dcmpl
    //   801: ifeq -> 814
    //   804: aload_1
    //   805: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   808: ldc 'failed_adjustment'
    //   810: iconst_1
    //   811: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   814: aload_1
    //   815: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   818: ldc 'Ambush'
    //   820: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   823: ifne -> 914
    //   826: aload_1
    //   827: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   830: ldc 'cnt_target'
    //   832: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   835: ldc2_w 6.0
    //   838: dcmpl
    //   839: ifle -> 855
    //   842: aload_1
    //   843: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   846: ldc 'cnt_noTarget'
    //   848: dconst_0
    //   849: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   852: goto -> 964
    //   855: aload_1
    //   856: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   859: ldc 'cnt_noTarget'
    //   861: aload_1
    //   862: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   865: ldc 'cnt_noTarget'
    //   867: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   870: dconst_1
    //   871: dadd
    //   872: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   875: aload_1
    //   876: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   879: ldc 'cnt_noTarget'
    //   881: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   884: ldc2_w 220.0
    //   887: dcmpl
    //   888: ifle -> 964
    //   891: aload_1
    //   892: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   895: ldc 'flag_despawn'
    //   897: iconst_1
    //   898: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   901: aload_1
    //   902: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   905: ldc 'Ambush_Number'
    //   907: dconst_0
    //   908: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   911: goto -> 964
    //   914: aload_0
    //   915: aload_1
    //   916: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   919: ifne -> 935
    //   922: aload_1
    //   923: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   926: ldc 'flag_despawn'
    //   928: iconst_1
    //   929: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   932: goto -> 964
    //   935: aload_0
    //   936: aload_1
    //   937: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   940: ldc 'OWNER_UUID'
    //   942: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   945: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   948: invokevirtual m_6084_ : ()Z
    //   951: ifne -> 964
    //   954: aload_1
    //   955: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   958: ldc 'flag_despawn'
    //   960: iconst_1
    //   961: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   964: aload_1
    //   965: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   968: ldc 'flag_despawn'
    //   970: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   973: ifeq -> 1128
    //   976: aload_1
    //   977: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   980: ldc 'Ambush'
    //   982: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   985: ifeq -> 1008
    //   988: aload_1
    //   989: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   992: ldc 'Ambush'
    //   994: iconst_0
    //   995: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   998: aload_1
    //   999: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1002: ldc 'Ambush_Number'
    //   1004: dconst_1
    //   1005: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1008: aload_1
    //   1009: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1012: ldc_w 'Despawn'
    //   1015: iconst_1
    //   1016: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1019: aload_0
    //   1020: aload_1
    //   1021: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1024: aload_0
    //   1025: instanceof net/minecraft/server/level/ServerLevel
    //   1028: ifeq -> 1114
    //   1031: aload_0
    //   1032: checkcast net/minecraft/server/level/ServerLevel
    //   1035: astore #9
    //   1037: aload #9
    //   1039: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1042: aload_1
    //   1043: invokevirtual m_20185_ : ()D
    //   1046: aload_1
    //   1047: invokevirtual m_20186_ : ()D
    //   1050: aload_1
    //   1051: invokevirtual m_20206_ : ()F
    //   1054: f2d
    //   1055: ldc2_w 0.5
    //   1058: dmul
    //   1059: dadd
    //   1060: aload_1
    //   1061: invokevirtual m_20189_ : ()D
    //   1064: ldc 10.0
    //   1066: aload_1
    //   1067: invokevirtual m_20206_ : ()F
    //   1070: fmul
    //   1071: aload_1
    //   1072: invokevirtual m_20205_ : ()F
    //   1075: fmul
    //   1076: aload_1
    //   1077: invokevirtual m_20205_ : ()F
    //   1080: fmul
    //   1081: f2i
    //   1082: ldc2_w 0.2
    //   1085: aload_1
    //   1086: invokevirtual m_20205_ : ()F
    //   1089: f2d
    //   1090: dmul
    //   1091: ldc2_w 0.2
    //   1094: aload_1
    //   1095: invokevirtual m_20206_ : ()F
    //   1098: f2d
    //   1099: dmul
    //   1100: ldc2_w 0.2
    //   1103: aload_1
    //   1104: invokevirtual m_20205_ : ()F
    //   1107: f2d
    //   1108: dmul
    //   1109: dconst_0
    //   1110: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1113: pop
    //   1114: aload_1
    //   1115: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1118: invokevirtual m_5776_ : ()Z
    //   1121: ifne -> 1128
    //   1124: aload_1
    //   1125: invokevirtual m_146870_ : ()V
    //   1128: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #18	-> 0
    //   #19	-> 4
    //   #20	-> 5
    //   #21	-> 7
    //   #22	-> 10
    //   #23	-> 13
    //   #24	-> 16
    //   #25	-> 19
    //   #26	-> 31
    //   #27	-> 38
    //   #28	-> 58
    //   #29	-> 74
    //   #30	-> 86
    //   #31	-> 100
    //   #32	-> 103
    //   #33	-> 111
    //   #34	-> 126
    //   #35	-> 149
    //   #36	-> 152
    //   #37	-> 164
    //   #38	-> 218
    //   #39	-> 223
    //   #40	-> 230
    //   #41	-> 237
    //   #44	-> 242
    //   #45	-> 286
    //   #47	-> 291
    //   #48	-> 298
    //   #49	-> 311
    //   #50	-> 360
    //   #49	-> 384
    //   #52	-> 388
    //   #53	-> 391
    //   #54	-> 410
    //   #55	-> 435
    //   #56	-> 489
    //   #54	-> 502
    //   #59	-> 506
    //   #60	-> 519
    //   #61	-> 568
    //   #60	-> 592
    //   #64	-> 599
    //   #65	-> 631
    //   #70	-> 637
    //   #72	-> 647
    //   #73	-> 659
    //   #74	-> 669
    //   #80	-> 682
    //   #81	-> 696
    //   #82	-> 704
    //   #87	-> 717
    //   #88	-> 745
    //   #89	-> 761
    //   #90	-> 804
    //   #95	-> 814
    //   #96	-> 826
    //   #97	-> 842
    //   #99	-> 855
    //   #100	-> 875
    //   #101	-> 891
    //   #102	-> 901
    //   #106	-> 914
    //   #107	-> 922
    //   #109	-> 935
    //   #110	-> 954
    //   #114	-> 964
    //   #115	-> 976
    //   #116	-> 988
    //   #117	-> 998
    //   #119	-> 1008
    //   #120	-> 1019
    //   #121	-> 1024
    //   #122	-> 1037
    //   #123	-> 1095
    //   #122	-> 1110
    //   #124	-> 1114
    //   #125	-> 1124
    //   #127	-> 1128
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   255	8	9	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   311	77	9	_level	Lnet/minecraft/server/level/ServerLevel;
    //   391	115	9	_ent	Lnet/minecraft/world/entity/Entity;
    //   519	77	9	_level	Lnet/minecraft/server/level/ServerLevel;
    //   614	17	9	_livEnt48	Lnet/minecraft/world/entity/LivingEntity;
    //   730	8	9	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   783	8	10	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1037	77	9	_level	Lnet/minecraft/server/level/ServerLevel;
    //   0	1129	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1129	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	1122	2	NUM1	D
    //   10	1119	4	distance_cap	D
    //   13	1116	6	logic_a	Z
    //   16	1113	7	despawn_flag	Z
    //   19	1110	8	entity_a	Lnet/minecraft/world/entity/Entity;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\FollowEntityProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */