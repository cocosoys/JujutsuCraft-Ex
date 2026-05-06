package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SummonBathynomusProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: iconst_0
    //   6: istore_2
    //   7: iconst_0
    //   8: istore_3
    //   9: dconst_0
    //   10: dstore #4
    //   12: dconst_0
    //   13: dstore #6
    //   15: dconst_0
    //   16: dstore #8
    //   18: dconst_0
    //   19: dstore #10
    //   21: dconst_0
    //   22: dstore #12
    //   24: dconst_0
    //   25: dstore #14
    //   27: aload_1
    //   28: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   31: ldc 'cnt1'
    //   33: aload_1
    //   34: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   37: ldc 'cnt1'
    //   39: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   42: dconst_1
    //   43: dadd
    //   44: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   47: aload_1
    //   48: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   51: ldc 'cnt1'
    //   53: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   56: dconst_1
    //   57: dcmpg
    //   58: ifgt -> 623
    //   61: aload_1
    //   62: instanceof net/minecraft/world/entity/LivingEntity
    //   65: ifeq -> 105
    //   68: aload_1
    //   69: checkcast net/minecraft/world/entity/LivingEntity
    //   72: astore #16
    //   74: aload #16
    //   76: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   79: invokevirtual m_5776_ : ()Z
    //   82: ifne -> 105
    //   85: aload #16
    //   87: new net/minecraft/world/effect/MobEffectInstance
    //   90: dup
    //   91: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   94: iconst_5
    //   95: iconst_4
    //   96: iconst_0
    //   97: iconst_0
    //   98: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   101: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   104: pop
    //   105: aload_1
    //   106: instanceof net/minecraft/world/entity/Mob
    //   109: ifeq -> 126
    //   112: aload_1
    //   113: checkcast net/minecraft/world/entity/Mob
    //   116: astore #16
    //   118: aload #16
    //   120: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   123: goto -> 127
    //   126: aconst_null
    //   127: instanceof net/minecraft/world/entity/LivingEntity
    //   130: ifeq -> 329
    //   133: aload_1
    //   134: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   137: ldc 'PRESS_Z'
    //   139: iconst_0
    //   140: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   143: aload_0
    //   144: aload_1
    //   145: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   148: ldc2_w 8.0
    //   151: dcmpl
    //   152: ifle -> 303
    //   155: aload_1
    //   156: instanceof net/minecraft/world/entity/Mob
    //   159: ifeq -> 176
    //   162: aload_1
    //   163: checkcast net/minecraft/world/entity/Mob
    //   166: astore #17
    //   168: aload #17
    //   170: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   173: goto -> 177
    //   176: aconst_null
    //   177: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   180: ldc 'skill'
    //   182: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   185: dconst_0
    //   186: dcmpl
    //   187: ifeq -> 293
    //   190: aload_1
    //   191: instanceof net/minecraft/world/entity/Mob
    //   194: ifeq -> 211
    //   197: aload_1
    //   198: checkcast net/minecraft/world/entity/Mob
    //   201: astore #18
    //   203: aload #18
    //   205: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   208: goto -> 212
    //   211: aconst_null
    //   212: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   215: ldc 'skill'
    //   217: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   220: dconst_0
    //   221: dcmpl
    //   222: ifeq -> 258
    //   225: aload_1
    //   226: instanceof net/minecraft/world/entity/Mob
    //   229: ifeq -> 246
    //   232: aload_1
    //   233: checkcast net/minecraft/world/entity/Mob
    //   236: astore #19
    //   238: aload #19
    //   240: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   243: goto -> 247
    //   246: aconst_null
    //   247: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   250: ldc 'attack'
    //   252: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   255: ifne -> 293
    //   258: aload_1
    //   259: instanceof net/minecraft/world/entity/Mob
    //   262: ifeq -> 279
    //   265: aload_1
    //   266: checkcast net/minecraft/world/entity/Mob
    //   269: astore #20
    //   271: aload #20
    //   273: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   276: goto -> 280
    //   279: aconst_null
    //   280: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   283: ldc 'Damage'
    //   285: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   288: dconst_0
    //   289: dcmpl
    //   290: ifne -> 303
    //   293: aload_1
    //   294: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   297: ldc 'PRESS_Z'
    //   299: iconst_1
    //   300: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   303: aload_1
    //   304: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   307: ldc 'cnt6'
    //   309: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   312: ldc2_w 5.0
    //   315: dcmpl
    //   316: iflt -> 329
    //   319: aload_1
    //   320: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   323: ldc 'PRESS_Z'
    //   325: iconst_0
    //   326: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   329: aload_1
    //   330: invokevirtual m_20185_ : ()D
    //   333: dstore #6
    //   335: aload_1
    //   336: invokevirtual m_20186_ : ()D
    //   339: aload_1
    //   340: invokevirtual m_20206_ : ()F
    //   343: f2d
    //   344: ldc2_w 0.5
    //   347: dmul
    //   348: dadd
    //   349: dstore #8
    //   351: aload_1
    //   352: invokevirtual m_20189_ : ()D
    //   355: dstore #10
    //   357: aload_1
    //   358: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   361: ldc 'PRESS_Z'
    //   363: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   366: ifeq -> 1841
    //   369: aload_1
    //   370: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   373: ldc 'cnt1'
    //   375: dconst_0
    //   376: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   379: aload_1
    //   380: instanceof net/minecraft/world/entity/LivingEntity
    //   383: ifeq -> 438
    //   386: aload_1
    //   387: checkcast net/minecraft/world/entity/LivingEntity
    //   390: astore #16
    //   392: aload #16
    //   394: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   397: invokevirtual m_5776_ : ()Z
    //   400: ifne -> 438
    //   403: aload #16
    //   405: new net/minecraft/world/effect/MobEffectInstance
    //   408: dup
    //   409: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   412: invokevirtual get : ()Ljava/lang/Object;
    //   415: checkcast net/minecraft/world/effect/MobEffect
    //   418: aload_1
    //   419: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   422: ldc 'COOLDOWN_TICKS'
    //   424: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   427: d2i
    //   428: iconst_0
    //   429: iconst_0
    //   430: iconst_0
    //   431: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   434: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   437: pop
    //   438: aload_1
    //   439: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   442: ldc 'cnt6'
    //   444: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   447: ldc2_w 5.0
    //   450: dcmpl
    //   451: iflt -> 463
    //   454: aload_0
    //   455: aload_1
    //   456: dconst_1
    //   457: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   460: goto -> 469
    //   463: aload_0
    //   464: aload_1
    //   465: dconst_0
    //   466: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   469: aload_1
    //   470: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   473: ldc 'cnt6'
    //   475: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   478: ldc2_w 5.0
    //   481: dcmpg
    //   482: ifge -> 1841
    //   485: aload_1
    //   486: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   489: ldc 'cnt6'
    //   491: aload_1
    //   492: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   495: ldc 'cnt6'
    //   497: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   500: ldc2_w 0.1
    //   503: dadd
    //   504: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   507: aload_1
    //   508: ldc2_w -1.0
    //   511: invokestatic execute : (Lnet/minecraft/world/entity/Entity;D)V
    //   514: aload_1
    //   515: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   518: ldc 'cnt6'
    //   520: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   523: ldc2_w 5.0
    //   526: dcmpl
    //   527: iflt -> 1841
    //   530: aload_1
    //   531: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   534: ldc 'cnt6'
    //   536: ldc2_w 5.0
    //   539: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   542: aload_0
    //   543: instanceof net/minecraft/world/level/Level
    //   546: ifeq -> 580
    //   549: aload_0
    //   550: checkcast net/minecraft/world/level/Level
    //   553: astore #16
    //   555: aload #16
    //   557: invokevirtual m_5776_ : ()Z
    //   560: ifne -> 580
    //   563: aload #16
    //   565: aconst_null
    //   566: dload #6
    //   568: dload #8
    //   570: dload #10
    //   572: fconst_0
    //   573: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   576: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   579: pop
    //   580: aload_0
    //   581: instanceof net/minecraft/server/level/ServerLevel
    //   584: ifeq -> 620
    //   587: aload_0
    //   588: checkcast net/minecraft/server/level/ServerLevel
    //   591: astore #16
    //   593: aload #16
    //   595: getstatic net/minecraft/core/particles/ParticleTypes.f_123808_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   598: dload #6
    //   600: dload #8
    //   602: dload #10
    //   604: bipush #20
    //   606: ldc2_w 0.25
    //   609: ldc2_w 0.25
    //   612: ldc2_w 0.25
    //   615: dconst_1
    //   616: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   619: pop
    //   620: goto -> 1841
    //   623: aload_1
    //   624: instanceof net/minecraft/world/entity/LivingEntity
    //   627: ifeq -> 645
    //   630: aload_1
    //   631: checkcast net/minecraft/world/entity/LivingEntity
    //   634: astore #16
    //   636: aload #16
    //   638: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   641: iconst_1
    //   642: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   645: aload_1
    //   646: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   649: ldc 'friend_num'
    //   651: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   654: dconst_0
    //   655: dcmpl
    //   656: ifne -> 671
    //   659: aload_1
    //   660: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   663: ldc 'friend_num'
    //   665: invokestatic random : ()D
    //   668: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   671: aload_1
    //   672: invokevirtual m_146908_ : ()F
    //   675: f2d
    //   676: dstore #12
    //   678: aload_1
    //   679: invokevirtual m_146909_ : ()F
    //   682: f2d
    //   683: dstore #4
    //   685: iconst_0
    //   686: istore #16
    //   688: iload #16
    //   690: iconst_2
    //   691: if_icmpge -> 1737
    //   694: iload_3
    //   695: ifne -> 702
    //   698: iconst_1
    //   699: goto -> 703
    //   702: iconst_0
    //   703: istore_3
    //   704: aload_1
    //   705: astore #17
    //   707: aload #17
    //   709: dload #12
    //   711: iload_3
    //   712: ifeq -> 721
    //   715: sipush #135
    //   718: goto -> 724
    //   721: sipush #-135
    //   724: i2d
    //   725: dadd
    //   726: d2f
    //   727: invokevirtual m_146922_ : (F)V
    //   730: aload #17
    //   732: fconst_0
    //   733: invokevirtual m_146926_ : (F)V
    //   736: aload #17
    //   738: aload #17
    //   740: invokevirtual m_146908_ : ()F
    //   743: invokevirtual m_5618_ : (F)V
    //   746: aload #17
    //   748: aload #17
    //   750: invokevirtual m_146908_ : ()F
    //   753: invokevirtual m_5616_ : (F)V
    //   756: aload #17
    //   758: aload #17
    //   760: invokevirtual m_146908_ : ()F
    //   763: putfield f_19859_ : F
    //   766: aload #17
    //   768: aload #17
    //   770: invokevirtual m_146909_ : ()F
    //   773: putfield f_19860_ : F
    //   776: aload #17
    //   778: instanceof net/minecraft/world/entity/LivingEntity
    //   781: ifeq -> 811
    //   784: aload #17
    //   786: checkcast net/minecraft/world/entity/LivingEntity
    //   789: astore #18
    //   791: aload #18
    //   793: aload #18
    //   795: invokevirtual m_146908_ : ()F
    //   798: putfield f_20884_ : F
    //   801: aload #18
    //   803: aload #18
    //   805: invokevirtual m_146908_ : ()F
    //   808: putfield f_20886_ : F
    //   811: aload_1
    //   812: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   815: new net/minecraft/world/level/ClipContext
    //   818: dup
    //   819: aload_1
    //   820: fconst_1
    //   821: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   824: aload_1
    //   825: fconst_1
    //   826: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   829: aload_1
    //   830: fconst_1
    //   831: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   834: ldc2_w -5.0
    //   837: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   840: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   843: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   846: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   849: aload_1
    //   850: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   853: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   856: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   859: invokevirtual m_123341_ : ()I
    //   862: i2d
    //   863: dstore #6
    //   865: aload_1
    //   866: invokevirtual m_20186_ : ()D
    //   869: dstore #8
    //   871: aload_1
    //   872: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   875: new net/minecraft/world/level/ClipContext
    //   878: dup
    //   879: aload_1
    //   880: fconst_1
    //   881: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   884: aload_1
    //   885: fconst_1
    //   886: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   889: aload_1
    //   890: fconst_1
    //   891: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   894: ldc2_w -5.0
    //   897: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   900: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   903: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   906: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   909: aload_1
    //   910: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   913: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   916: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   919: invokevirtual m_123343_ : ()I
    //   922: i2d
    //   923: dstore #10
    //   925: iconst_0
    //   926: istore_2
    //   927: iconst_0
    //   928: istore #17
    //   930: iload #17
    //   932: bipush #32
    //   934: if_icmpge -> 983
    //   937: aload_0
    //   938: dload #6
    //   940: dload #8
    //   942: dload #10
    //   944: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   947: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   952: invokevirtual m_60815_ : ()Z
    //   955: ifeq -> 971
    //   958: iconst_1
    //   959: istore_2
    //   960: dload #8
    //   962: ldc2_w 6.0
    //   965: dsub
    //   966: dstore #8
    //   968: goto -> 983
    //   971: dload #8
    //   973: dconst_1
    //   974: dsub
    //   975: dstore #8
    //   977: iinc #17, 1
    //   980: goto -> 930
    //   983: iload_2
    //   984: ifne -> 997
    //   987: aload_1
    //   988: invokevirtual m_20186_ : ()D
    //   991: ldc2_w 6.0
    //   994: dsub
    //   995: dstore #8
    //   997: aload_1
    //   998: astore #17
    //   1000: aload #17
    //   1002: dload #12
    //   1004: d2f
    //   1005: invokevirtual m_146922_ : (F)V
    //   1008: aload #17
    //   1010: ldc_w -45.0
    //   1013: invokevirtual m_146926_ : (F)V
    //   1016: aload #17
    //   1018: aload #17
    //   1020: invokevirtual m_146908_ : ()F
    //   1023: invokevirtual m_5618_ : (F)V
    //   1026: aload #17
    //   1028: aload #17
    //   1030: invokevirtual m_146908_ : ()F
    //   1033: invokevirtual m_5616_ : (F)V
    //   1036: aload #17
    //   1038: aload #17
    //   1040: invokevirtual m_146908_ : ()F
    //   1043: putfield f_19859_ : F
    //   1046: aload #17
    //   1048: aload #17
    //   1050: invokevirtual m_146909_ : ()F
    //   1053: putfield f_19860_ : F
    //   1056: aload #17
    //   1058: instanceof net/minecraft/world/entity/LivingEntity
    //   1061: ifeq -> 1091
    //   1064: aload #17
    //   1066: checkcast net/minecraft/world/entity/LivingEntity
    //   1069: astore #18
    //   1071: aload #18
    //   1073: aload #18
    //   1075: invokevirtual m_146908_ : ()F
    //   1078: putfield f_20884_ : F
    //   1081: aload #18
    //   1083: aload #18
    //   1085: invokevirtual m_146908_ : ()F
    //   1088: putfield f_20886_ : F
    //   1091: aload_1
    //   1092: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1095: ldc_w 'x_power'
    //   1098: aload_1
    //   1099: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1102: getfield f_82479_ : D
    //   1105: ldc2_w 3.0
    //   1108: dmul
    //   1109: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1112: aload_1
    //   1113: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1116: ldc_w 'y_power'
    //   1119: aload_1
    //   1120: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1123: getfield f_82480_ : D
    //   1126: ldc2_w 3.0
    //   1129: dmul
    //   1130: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1133: aload_1
    //   1134: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1137: ldc_w 'z_power'
    //   1140: aload_1
    //   1141: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1144: getfield f_82481_ : D
    //   1147: ldc2_w 3.0
    //   1150: dmul
    //   1151: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1154: aload_0
    //   1155: instanceof net/minecraft/server/level/ServerLevel
    //   1158: ifeq -> 1731
    //   1161: aload_0
    //   1162: checkcast net/minecraft/server/level/ServerLevel
    //   1165: astore #17
    //   1167: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.BATHYNOMUS_GIGANTEUS : Lnet/minecraftforge/registries/RegistryObject;
    //   1170: invokevirtual get : ()Ljava/lang/Object;
    //   1173: checkcast net/minecraft/world/entity/EntityType
    //   1176: aload #17
    //   1178: aconst_null
    //   1179: aconst_null
    //   1180: dload #6
    //   1182: dload #8
    //   1184: dload #10
    //   1186: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1189: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1192: iconst_0
    //   1193: iconst_0
    //   1194: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1197: astore #18
    //   1199: aload #18
    //   1201: ifnull -> 1731
    //   1204: aload #18
    //   1206: aload_0
    //   1207: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1212: invokeinterface m_188501_ : ()F
    //   1217: ldc_w 360.0
    //   1220: fmul
    //   1221: invokevirtual m_146922_ : (F)V
    //   1224: aload_1
    //   1225: aload #18
    //   1227: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1230: aload #18
    //   1232: astore #19
    //   1234: aload #19
    //   1236: aload_1
    //   1237: invokevirtual m_146908_ : ()F
    //   1240: invokevirtual m_146922_ : (F)V
    //   1243: aload #19
    //   1245: aload_1
    //   1246: invokevirtual m_146909_ : ()F
    //   1249: invokevirtual m_146926_ : (F)V
    //   1252: aload #19
    //   1254: aload #19
    //   1256: invokevirtual m_146908_ : ()F
    //   1259: invokevirtual m_5618_ : (F)V
    //   1262: aload #19
    //   1264: aload #19
    //   1266: invokevirtual m_146908_ : ()F
    //   1269: invokevirtual m_5616_ : (F)V
    //   1272: aload #19
    //   1274: aload #19
    //   1276: invokevirtual m_146908_ : ()F
    //   1279: putfield f_19859_ : F
    //   1282: aload #19
    //   1284: aload #19
    //   1286: invokevirtual m_146909_ : ()F
    //   1289: putfield f_19860_ : F
    //   1292: aload #19
    //   1294: instanceof net/minecraft/world/entity/LivingEntity
    //   1297: ifeq -> 1327
    //   1300: aload #19
    //   1302: checkcast net/minecraft/world/entity/LivingEntity
    //   1305: astore #20
    //   1307: aload #20
    //   1309: aload #20
    //   1311: invokevirtual m_146908_ : ()F
    //   1314: putfield f_20884_ : F
    //   1317: aload #20
    //   1319: aload #20
    //   1321: invokevirtual m_146908_ : ()F
    //   1324: putfield f_20886_ : F
    //   1327: aload #18
    //   1329: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1332: ldc_w 'x_power'
    //   1335: aload_1
    //   1336: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1339: ldc_w 'x_power'
    //   1342: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1345: ldc2_w 0.25
    //   1348: dmul
    //   1349: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1352: aload #18
    //   1354: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1357: ldc_w 'y_power'
    //   1360: aload_1
    //   1361: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1364: ldc_w 'y_power'
    //   1367: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1370: ldc2_w 0.25
    //   1373: dmul
    //   1374: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1377: aload #18
    //   1379: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1382: ldc_w 'z_power'
    //   1385: aload_1
    //   1386: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1389: ldc_w 'z_power'
    //   1392: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1395: ldc2_w 0.25
    //   1398: dmul
    //   1399: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1402: aload #18
    //   1404: new net/minecraft/world/phys/Vec3
    //   1407: dup
    //   1408: aload_1
    //   1409: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1412: ldc_w 'x_power'
    //   1415: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1418: ldc2_w 0.25
    //   1421: dmul
    //   1422: aload_1
    //   1423: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1426: ldc_w 'y_power'
    //   1429: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1432: ldc2_w 0.25
    //   1435: dmul
    //   1436: aload_1
    //   1437: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1440: ldc_w 'z_power'
    //   1443: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1446: ldc2_w 0.25
    //   1449: dmul
    //   1450: invokespecial <init> : (DDD)V
    //   1453: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1456: aload #18
    //   1458: astore #19
    //   1460: aload #19
    //   1462: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1465: invokevirtual m_5776_ : ()Z
    //   1468: ifne -> 1563
    //   1471: aload #19
    //   1473: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1476: ifnull -> 1563
    //   1479: aload #19
    //   1481: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1484: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1487: new net/minecraft/commands/CommandSourceStack
    //   1490: dup
    //   1491: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1494: aload #19
    //   1496: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1499: aload #19
    //   1501: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1504: aload #19
    //   1506: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1509: instanceof net/minecraft/server/level/ServerLevel
    //   1512: ifeq -> 1526
    //   1515: aload #19
    //   1517: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1520: checkcast net/minecraft/server/level/ServerLevel
    //   1523: goto -> 1527
    //   1526: aconst_null
    //   1527: iconst_4
    //   1528: aload #19
    //   1530: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1533: invokeinterface getString : ()Ljava/lang/String;
    //   1538: aload #19
    //   1540: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1543: aload #19
    //   1545: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1548: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1551: aload #19
    //   1553: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1556: ldc_w 'data merge entity @s {NoAI:1b}'
    //   1559: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1562: pop
    //   1563: aload #18
    //   1565: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1568: ldc 'cnt6'
    //   1570: aload_1
    //   1571: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1574: ldc 'cnt6'
    //   1576: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1579: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1582: aload #18
    //   1584: instanceof net/minecraft/world/entity/LivingEntity
    //   1587: ifeq -> 1637
    //   1590: aload #18
    //   1592: checkcast net/minecraft/world/entity/LivingEntity
    //   1595: astore #19
    //   1597: aload #19
    //   1599: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1602: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1605: invokevirtual get : ()Ljava/lang/Object;
    //   1608: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1611: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1614: ifeq -> 1637
    //   1617: aload #19
    //   1619: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1622: invokevirtual get : ()Ljava/lang/Object;
    //   1625: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1628: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1631: ldc2_w 1.5
    //   1634: invokevirtual m_22100_ : (D)V
    //   1637: aload #18
    //   1639: instanceof net/minecraft/world/entity/LivingEntity
    //   1642: ifeq -> 1723
    //   1645: aload #18
    //   1647: checkcast net/minecraft/world/entity/LivingEntity
    //   1650: astore #19
    //   1652: aload #19
    //   1654: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1657: invokevirtual m_5776_ : ()Z
    //   1660: ifne -> 1723
    //   1663: aload #19
    //   1665: new net/minecraft/world/effect/MobEffectInstance
    //   1668: dup
    //   1669: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1672: ldc_w 2147483647
    //   1675: aload_1
    //   1676: instanceof net/minecraft/world/entity/LivingEntity
    //   1679: ifeq -> 1713
    //   1682: aload_1
    //   1683: checkcast net/minecraft/world/entity/LivingEntity
    //   1686: astore #20
    //   1688: aload #20
    //   1690: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1693: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1696: ifeq -> 1713
    //   1699: aload #20
    //   1701: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1704: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1707: invokevirtual m_19564_ : ()I
    //   1710: goto -> 1714
    //   1713: iconst_0
    //   1714: iconst_0
    //   1715: iconst_0
    //   1716: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1719: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1722: pop
    //   1723: aload #17
    //   1725: aload #18
    //   1727: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1730: pop
    //   1731: iinc #16, 1
    //   1734: goto -> 688
    //   1737: aload_1
    //   1738: astore #16
    //   1740: aload #16
    //   1742: dload #12
    //   1744: d2f
    //   1745: invokevirtual m_146922_ : (F)V
    //   1748: aload #16
    //   1750: dload #4
    //   1752: d2f
    //   1753: invokevirtual m_146926_ : (F)V
    //   1756: aload #16
    //   1758: aload #16
    //   1760: invokevirtual m_146908_ : ()F
    //   1763: invokevirtual m_5618_ : (F)V
    //   1766: aload #16
    //   1768: aload #16
    //   1770: invokevirtual m_146908_ : ()F
    //   1773: invokevirtual m_5616_ : (F)V
    //   1776: aload #16
    //   1778: aload #16
    //   1780: invokevirtual m_146908_ : ()F
    //   1783: putfield f_19859_ : F
    //   1786: aload #16
    //   1788: aload #16
    //   1790: invokevirtual m_146909_ : ()F
    //   1793: putfield f_19860_ : F
    //   1796: aload #16
    //   1798: instanceof net/minecraft/world/entity/LivingEntity
    //   1801: ifeq -> 1831
    //   1804: aload #16
    //   1806: checkcast net/minecraft/world/entity/LivingEntity
    //   1809: astore #17
    //   1811: aload #17
    //   1813: aload #17
    //   1815: invokevirtual m_146908_ : ()F
    //   1818: putfield f_20884_ : F
    //   1821: aload #17
    //   1823: aload #17
    //   1825: invokevirtual m_146908_ : ()F
    //   1828: putfield f_20886_ : F
    //   1831: aload_1
    //   1832: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1835: ldc 'skill'
    //   1837: dconst_0
    //   1838: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1841: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #26	-> 0
    //   #27	-> 4
    //   #28	-> 5
    //   #29	-> 7
    //   #30	-> 9
    //   #31	-> 12
    //   #32	-> 15
    //   #33	-> 18
    //   #34	-> 21
    //   #35	-> 24
    //   #36	-> 27
    //   #37	-> 47
    //   #38	-> 61
    //   #39	-> 85
    //   #40	-> 105
    //   #41	-> 133
    //   #42	-> 143
    //   #43	-> 155
    //   #44	-> 190
    //   #45	-> 225
    //   #46	-> 258
    //   #47	-> 293
    //   #50	-> 303
    //   #51	-> 319
    //   #54	-> 329
    //   #55	-> 335
    //   #56	-> 351
    //   #57	-> 357
    //   #58	-> 369
    //   #59	-> 379
    //   #60	-> 403
    //   #61	-> 438
    //   #62	-> 454
    //   #64	-> 463
    //   #66	-> 469
    //   #67	-> 485
    //   #68	-> 507
    //   #69	-> 514
    //   #70	-> 530
    //   #71	-> 542
    //   #72	-> 563
    //   #73	-> 580
    //   #74	-> 593
    //   #79	-> 623
    //   #80	-> 636
    //   #81	-> 645
    //   #82	-> 659
    //   #84	-> 671
    //   #85	-> 678
    //   #86	-> 685
    //   #87	-> 694
    //   #89	-> 704
    //   #90	-> 707
    //   #91	-> 730
    //   #92	-> 736
    //   #93	-> 746
    //   #94	-> 756
    //   #95	-> 766
    //   #96	-> 776
    //   #97	-> 791
    //   #98	-> 801
    //   #101	-> 811
    //   #102	-> 865
    //   #103	-> 871
    //   #104	-> 925
    //   #105	-> 927
    //   #106	-> 937
    //   #107	-> 958
    //   #108	-> 960
    //   #109	-> 968
    //   #111	-> 971
    //   #105	-> 977
    //   #113	-> 983
    //   #114	-> 987
    //   #117	-> 997
    //   #118	-> 1000
    //   #119	-> 1008
    //   #120	-> 1016
    //   #121	-> 1026
    //   #122	-> 1036
    //   #123	-> 1046
    //   #124	-> 1056
    //   #125	-> 1071
    //   #126	-> 1081
    //   #129	-> 1091
    //   #130	-> 1112
    //   #131	-> 1133
    //   #132	-> 1154
    //   #133	-> 1167
    //   #134	-> 1199
    //   #135	-> 1204
    //   #136	-> 1224
    //   #138	-> 1230
    //   #139	-> 1234
    //   #140	-> 1243
    //   #141	-> 1252
    //   #142	-> 1262
    //   #143	-> 1272
    //   #144	-> 1282
    //   #145	-> 1292
    //   #146	-> 1307
    //   #147	-> 1317
    //   #150	-> 1327
    //   #151	-> 1352
    //   #152	-> 1377
    //   #153	-> 1402
    //   #155	-> 1456
    //   #156	-> 1460
    //   #157	-> 1479
    //   #158	-> 1530
    //   #157	-> 1559
    //   #161	-> 1563
    //   #162	-> 1582
    //   #163	-> 1617
    //   #164	-> 1637
    //   #165	-> 1663
    //   #166	-> 1675
    //   #165	-> 1719
    //   #167	-> 1723
    //   #86	-> 1731
    //   #172	-> 1737
    //   #173	-> 1740
    //   #174	-> 1748
    //   #175	-> 1756
    //   #176	-> 1766
    //   #177	-> 1776
    //   #178	-> 1786
    //   #179	-> 1796
    //   #180	-> 1811
    //   #181	-> 1821
    //   #184	-> 1831
    //   #186	-> 1841
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   74	31	16	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   118	8	16	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   168	8	17	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   203	8	18	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   238	8	19	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   271	8	20	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   392	46	16	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   555	25	16	_level	Lnet/minecraft/world/level/Level;
    //   593	27	16	_level	Lnet/minecraft/server/level/ServerLevel;
    //   636	9	16	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   791	20	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   707	104	17	_ent	Lnet/minecraft/world/entity/Entity;
    //   930	53	17	index1	I
    //   1071	20	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1000	91	17	_ent	Lnet/minecraft/world/entity/Entity;
    //   1307	20	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1234	93	19	_ent	Lnet/minecraft/world/entity/Entity;
    //   1460	103	19	_ent	Lnet/minecraft/world/entity/Entity;
    //   1597	40	19	_livingEntity77	Lnet/minecraft/world/entity/LivingEntity;
    //   1688	25	20	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1652	71	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1199	532	18	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1167	564	17	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   688	1049	16	index0	I
    //   1811	20	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1740	91	16	_ent	Lnet/minecraft/world/entity/Entity;
    //   0	1842	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1842	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	1835	2	logic_b	Z
    //   9	1833	3	logic_a	Z
    //   12	1830	4	picth	D
    //   15	1827	6	x_pos	D
    //   18	1824	8	y_pos	D
    //   21	1821	10	z_pos	D
    //   24	1818	12	yaw	D
    //   27	1815	14	HP	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SummonBathynomusProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */