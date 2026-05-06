package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIWater2Procedure {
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
    //   48: dconst_1
    //   49: aload_1
    //   50: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   53: ldc 'cnt6'
    //   55: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   58: ldc2_w 0.2
    //   61: dmul
    //   62: dadd
    //   63: dstore #27
    //   65: aload_1
    //   66: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   69: ldc 'cnt3'
    //   71: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   74: dconst_0
    //   75: dcmpl
    //   76: ifne -> 615
    //   79: iconst_0
    //   80: istore_2
    //   81: aload_1
    //   82: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   85: ldc 'NameRanged_ranged'
    //   87: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   90: dconst_0
    //   91: dcmpl
    //   92: ifeq -> 419
    //   95: aload_0
    //   96: aload_1
    //   97: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
    //   100: ifeq -> 419
    //   103: aload_0
    //   104: aload_1
    //   105: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   108: ldc 'OWNER_UUID'
    //   110: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   113: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   116: astore #4
    //   118: aload_1
    //   119: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   122: ldc 'NameRanged_ranged'
    //   124: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   127: aload #4
    //   129: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   132: ldc 'NameRanged'
    //   134: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   137: dcmpl
    //   138: ifne -> 419
    //   141: aload #4
    //   143: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   146: ldc 'skill'
    //   148: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   151: dconst_0
    //   152: dcmpl
    //   153: ifle -> 419
    //   156: aload #4
    //   158: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   161: ldc 'cnt4'
    //   163: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   166: dconst_0
    //   167: dcmpl
    //   168: ifne -> 419
    //   171: iconst_1
    //   172: istore_2
    //   173: aload #4
    //   175: instanceof net/minecraft/world/entity/player/Player
    //   178: ifne -> 216
    //   181: aload_1
    //   182: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   185: ldc 'x_power'
    //   187: dconst_0
    //   188: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   191: aload_1
    //   192: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   195: ldc 'y_power'
    //   197: ldc2_w -0.5
    //   200: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   203: aload_1
    //   204: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   207: ldc 'z_power'
    //   209: dconst_0
    //   210: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   213: goto -> 273
    //   216: aload_1
    //   217: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   220: ldc 'x_power'
    //   222: aload #4
    //   224: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   227: ldc 'x_power'
    //   229: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   232: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   235: aload_1
    //   236: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   239: ldc 'y_power'
    //   241: aload #4
    //   243: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   246: ldc 'y_power'
    //   248: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   251: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   254: aload_1
    //   255: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   258: ldc 'z_power'
    //   260: aload #4
    //   262: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   265: ldc 'z_power'
    //   267: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   270: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   273: aload_1
    //   274: astore #29
    //   276: aload #29
    //   278: aload #4
    //   280: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   283: ldc 'x_pos'
    //   285: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   288: aload #4
    //   290: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   293: ldc 'y_pos'
    //   295: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   298: aload #4
    //   300: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   303: ldc 'z_pos'
    //   305: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   308: invokevirtual m_6021_ : (DDD)V
    //   311: aload #29
    //   313: instanceof net/minecraft/server/level/ServerPlayer
    //   316: ifeq -> 374
    //   319: aload #29
    //   321: checkcast net/minecraft/server/level/ServerPlayer
    //   324: astore #30
    //   326: aload #30
    //   328: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   331: aload #4
    //   333: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   336: ldc 'x_pos'
    //   338: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   341: aload #4
    //   343: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   346: ldc 'y_pos'
    //   348: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   351: aload #4
    //   353: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   356: ldc 'z_pos'
    //   358: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   361: aload #29
    //   363: invokevirtual m_146908_ : ()F
    //   366: aload #29
    //   368: invokevirtual m_146909_ : ()F
    //   371: invokevirtual m_9774_ : (DDDFF)V
    //   374: aload_1
    //   375: new net/minecraft/world/phys/Vec3
    //   378: dup
    //   379: dconst_0
    //   380: dconst_0
    //   381: dconst_0
    //   382: invokespecial <init> : (DDD)V
    //   385: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   388: aload_1
    //   389: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   392: ldc 'cnt6'
    //   394: aload_1
    //   395: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   398: ldc 'cnt6'
    //   400: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   403: aload #4
    //   405: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   408: ldc 'cnt6'
    //   410: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   413: invokestatic max : (DD)D
    //   416: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   419: iload_2
    //   420: ifeq -> 430
    //   423: aload_1
    //   424: invokevirtual m_6084_ : ()Z
    //   427: ifne -> 494
    //   430: aload_1
    //   431: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   434: ldc 'cnt3'
    //   436: dconst_1
    //   437: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   440: aload_1
    //   441: new net/minecraft/world/phys/Vec3
    //   444: dup
    //   445: aload_1
    //   446: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   449: ldc 'x_power'
    //   451: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   454: ldc2_w 0.75
    //   457: dmul
    //   458: aload_1
    //   459: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   462: ldc 'y_power'
    //   464: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   467: ldc2_w 0.75
    //   470: dmul
    //   471: ldc2_w 0.5
    //   474: dadd
    //   475: aload_1
    //   476: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   479: ldc 'z_power'
    //   481: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   484: ldc2_w 0.75
    //   487: dmul
    //   488: invokespecial <init> : (DDD)V
    //   491: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   494: iconst_0
    //   495: istore #29
    //   497: iload #29
    //   499: iconst_2
    //   500: if_icmpge -> 612
    //   503: aload_1
    //   504: astore #30
    //   506: aload #30
    //   508: aload_1
    //   509: invokevirtual m_146908_ : ()F
    //   512: f2d
    //   513: ldc2_w 22.5
    //   516: invokestatic random : ()D
    //   519: dmul
    //   520: dadd
    //   521: d2f
    //   522: invokevirtual m_146922_ : (F)V
    //   525: aload #30
    //   527: fconst_0
    //   528: invokevirtual m_146926_ : (F)V
    //   531: aload #30
    //   533: aload #30
    //   535: invokevirtual m_146908_ : ()F
    //   538: invokevirtual m_5618_ : (F)V
    //   541: aload #30
    //   543: aload #30
    //   545: invokevirtual m_146908_ : ()F
    //   548: invokevirtual m_5616_ : (F)V
    //   551: aload #30
    //   553: aload #30
    //   555: invokevirtual m_146908_ : ()F
    //   558: putfield f_19859_ : F
    //   561: aload #30
    //   563: aload #30
    //   565: invokevirtual m_146909_ : ()F
    //   568: putfield f_19860_ : F
    //   571: aload #30
    //   573: instanceof net/minecraft/world/entity/LivingEntity
    //   576: ifeq -> 606
    //   579: aload #30
    //   581: checkcast net/minecraft/world/entity/LivingEntity
    //   584: astore #31
    //   586: aload #31
    //   588: aload #31
    //   590: invokevirtual m_146908_ : ()F
    //   593: putfield f_20884_ : F
    //   596: aload #31
    //   598: aload #31
    //   600: invokevirtual m_146908_ : ()F
    //   603: putfield f_20886_ : F
    //   606: iinc #29, 1
    //   609: goto -> 497
    //   612: goto -> 1600
    //   615: aload_1
    //   616: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   619: ldc 'cnt1'
    //   621: aload_1
    //   622: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   625: ldc 'cnt1'
    //   627: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   630: dconst_1
    //   631: dadd
    //   632: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   635: aload_1
    //   636: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   639: ldc 'cnt2'
    //   641: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   644: dconst_0
    //   645: dcmpl
    //   646: ifne -> 708
    //   649: aload_1
    //   650: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   653: ldc 'cnt1'
    //   655: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   658: ldc2_w 5.0
    //   661: dcmpl
    //   662: ifle -> 672
    //   665: aload_1
    //   666: invokevirtual m_20096_ : ()Z
    //   669: ifne -> 695
    //   672: aload_1
    //   673: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   676: ldc 'cnt1'
    //   678: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   681: ldc2_w 100.0
    //   684: dcmpl
    //   685: ifgt -> 695
    //   688: aload_1
    //   689: invokevirtual m_6084_ : ()Z
    //   692: ifne -> 1600
    //   695: aload_1
    //   696: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   699: ldc 'cnt2'
    //   701: dconst_1
    //   702: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   705: goto -> 1600
    //   708: aload_1
    //   709: new net/minecraft/world/phys/Vec3
    //   712: dup
    //   713: dconst_0
    //   714: dconst_0
    //   715: dconst_0
    //   716: invokespecial <init> : (DDD)V
    //   719: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   722: aload_1
    //   723: instanceof net/minecraft/world/entity/LivingEntity
    //   726: ifeq -> 767
    //   729: aload_1
    //   730: checkcast net/minecraft/world/entity/LivingEntity
    //   733: astore #29
    //   735: aload #29
    //   737: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   740: invokevirtual m_5776_ : ()Z
    //   743: ifne -> 767
    //   746: aload #29
    //   748: new net/minecraft/world/effect/MobEffectInstance
    //   751: dup
    //   752: getstatic net/minecraft/world/effect/MobEffects.f_19609_ : Lnet/minecraft/world/effect/MobEffect;
    //   755: bipush #60
    //   757: iconst_0
    //   758: iconst_0
    //   759: iconst_0
    //   760: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   763: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   766: pop
    //   767: aload_1
    //   768: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   771: ldc 'cnt2'
    //   773: aload_1
    //   774: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   777: ldc 'cnt2'
    //   779: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   782: dconst_1
    //   783: dadd
    //   784: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   787: aload_1
    //   788: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   791: ldc 'cnt2'
    //   793: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   796: bipush #15
    //   798: aload_1
    //   799: instanceof net/minecraft/world/entity/LivingEntity
    //   802: ifeq -> 836
    //   805: aload_1
    //   806: checkcast net/minecraft/world/entity/LivingEntity
    //   809: astore #29
    //   811: aload #29
    //   813: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   816: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   819: ifeq -> 836
    //   822: aload #29
    //   824: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   827: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   830: invokevirtual m_19564_ : ()I
    //   833: goto -> 837
    //   836: iconst_0
    //   837: iadd
    //   838: i2d
    //   839: dload #27
    //   841: dmul
    //   842: dcmpg
    //   843: ifge -> 1586
    //   846: aload_0
    //   847: instanceof net/minecraft/server/level/ServerLevel
    //   850: ifeq -> 910
    //   853: aload_0
    //   854: checkcast net/minecraft/server/level/ServerLevel
    //   857: astore #30
    //   859: aload #30
    //   861: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_WATER_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   864: invokevirtual get : ()Ljava/lang/Object;
    //   867: checkcast net/minecraft/core/particles/SimpleParticleType
    //   870: aload_1
    //   871: invokevirtual m_20185_ : ()D
    //   874: aload_1
    //   875: invokevirtual m_20186_ : ()D
    //   878: aload_1
    //   879: invokevirtual m_20206_ : ()F
    //   882: f2d
    //   883: ldc2_w 0.5
    //   886: dmul
    //   887: dadd
    //   888: aload_1
    //   889: invokevirtual m_20189_ : ()D
    //   892: bipush #15
    //   894: ldc2_w 0.25
    //   897: ldc2_w 0.25
    //   900: ldc2_w 0.25
    //   903: ldc2_w 2.0
    //   906: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   909: pop
    //   910: aload_1
    //   911: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   914: ldc 'NameRanged'
    //   916: aload_1
    //   917: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   920: ldc 'NameRanged_ranged'
    //   922: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   925: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   928: iconst_0
    //   929: istore #30
    //   931: iload #30
    //   933: iconst_2
    //   934: if_icmpge -> 1480
    //   937: aload_1
    //   938: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   941: ldc 'x_power'
    //   943: aload_1
    //   944: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   947: getfield f_82479_ : D
    //   950: ldc2_w 3.0
    //   953: dmul
    //   954: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   957: aload_1
    //   958: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   961: ldc 'y_power'
    //   963: aload_1
    //   964: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   967: getfield f_82480_ : D
    //   970: ldc2_w 3.0
    //   973: dmul
    //   974: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   977: aload_1
    //   978: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   981: ldc 'z_power'
    //   983: aload_1
    //   984: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   987: getfield f_82481_ : D
    //   990: ldc2_w 3.0
    //   993: dmul
    //   994: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   997: aload_1
    //   998: invokevirtual m_20185_ : ()D
    //   1001: aload_1
    //   1002: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1005: getfield f_82479_ : D
    //   1008: ldc2_w 2.0
    //   1011: dmul
    //   1012: dadd
    //   1013: dstore #5
    //   1015: aload_1
    //   1016: invokevirtual m_20186_ : ()D
    //   1019: aload_1
    //   1020: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1023: getfield f_82480_ : D
    //   1026: ldc2_w 2.0
    //   1029: dmul
    //   1030: dadd
    //   1031: dstore #7
    //   1033: aload_1
    //   1034: invokevirtual m_20189_ : ()D
    //   1037: aload_1
    //   1038: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1041: getfield f_82481_ : D
    //   1044: ldc2_w 2.0
    //   1047: dmul
    //   1048: dadd
    //   1049: dstore #9
    //   1051: aload_0
    //   1052: instanceof net/minecraft/server/level/ServerLevel
    //   1055: ifeq -> 1371
    //   1058: aload_0
    //   1059: checkcast net/minecraft/server/level/ServerLevel
    //   1062: astore #31
    //   1064: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ENTITY_WATER : Lnet/minecraftforge/registries/RegistryObject;
    //   1067: invokevirtual get : ()Ljava/lang/Object;
    //   1070: checkcast net/minecraft/world/entity/EntityType
    //   1073: aload #31
    //   1075: aconst_null
    //   1076: aconst_null
    //   1077: dload #5
    //   1079: dload #7
    //   1081: dload #9
    //   1083: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1086: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1089: iconst_0
    //   1090: iconst_0
    //   1091: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1094: astore #32
    //   1096: aload #32
    //   1098: ifnull -> 1371
    //   1101: aload #32
    //   1103: aload_0
    //   1104: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1109: invokeinterface m_188501_ : ()F
    //   1114: ldc_w 360.0
    //   1117: fmul
    //   1118: invokevirtual m_146922_ : (F)V
    //   1121: aload_1
    //   1122: aload #32
    //   1124: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1127: aload #32
    //   1129: astore #33
    //   1131: aload #33
    //   1133: aload_1
    //   1134: invokevirtual m_146908_ : ()F
    //   1137: invokevirtual m_146922_ : (F)V
    //   1140: aload #33
    //   1142: aload_1
    //   1143: invokevirtual m_146909_ : ()F
    //   1146: invokevirtual m_146926_ : (F)V
    //   1149: aload #33
    //   1151: aload #33
    //   1153: invokevirtual m_146908_ : ()F
    //   1156: invokevirtual m_5618_ : (F)V
    //   1159: aload #33
    //   1161: aload #33
    //   1163: invokevirtual m_146908_ : ()F
    //   1166: invokevirtual m_5616_ : (F)V
    //   1169: aload #33
    //   1171: aload #33
    //   1173: invokevirtual m_146908_ : ()F
    //   1176: putfield f_19859_ : F
    //   1179: aload #33
    //   1181: aload #33
    //   1183: invokevirtual m_146909_ : ()F
    //   1186: putfield f_19860_ : F
    //   1189: aload #33
    //   1191: instanceof net/minecraft/world/entity/LivingEntity
    //   1194: ifeq -> 1224
    //   1197: aload #33
    //   1199: checkcast net/minecraft/world/entity/LivingEntity
    //   1202: astore #34
    //   1204: aload #34
    //   1206: aload #34
    //   1208: invokevirtual m_146908_ : ()F
    //   1211: putfield f_20884_ : F
    //   1214: aload #34
    //   1216: aload #34
    //   1218: invokevirtual m_146908_ : ()F
    //   1221: putfield f_20886_ : F
    //   1224: aload #32
    //   1226: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1229: ldc 'OWNER_UUID'
    //   1231: aload_1
    //   1232: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1235: ldc 'OWNER_UUID'
    //   1237: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   1240: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1243: aload #32
    //   1245: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1248: ldc 'x_power'
    //   1250: aload_1
    //   1251: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1254: ldc 'x_power'
    //   1256: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1259: ldc2_w 0.75
    //   1262: dmul
    //   1263: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1266: aload #32
    //   1268: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1271: ldc 'y_power'
    //   1273: aload_1
    //   1274: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1277: ldc 'y_power'
    //   1279: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1282: ldc2_w 0.75
    //   1285: dmul
    //   1286: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1289: aload #32
    //   1291: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1294: ldc 'z_power'
    //   1296: aload_1
    //   1297: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1300: ldc 'z_power'
    //   1302: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1305: ldc2_w 0.75
    //   1308: dmul
    //   1309: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1312: aload #32
    //   1314: new net/minecraft/world/phys/Vec3
    //   1317: dup
    //   1318: aload_1
    //   1319: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1322: ldc 'x_power'
    //   1324: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1327: ldc2_w 0.75
    //   1330: dmul
    //   1331: aload_1
    //   1332: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1335: ldc 'y_power'
    //   1337: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1340: ldc2_w 0.75
    //   1343: dmul
    //   1344: aload_1
    //   1345: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1348: ldc 'z_power'
    //   1350: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1353: ldc2_w 0.75
    //   1356: dmul
    //   1357: invokespecial <init> : (DDD)V
    //   1360: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1363: aload #31
    //   1365: aload #32
    //   1367: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1370: pop
    //   1371: aload_1
    //   1372: astore #31
    //   1374: aload #31
    //   1376: aload_1
    //   1377: invokevirtual m_146908_ : ()F
    //   1380: f2d
    //   1381: ldc2_w 22.5
    //   1384: invokestatic random : ()D
    //   1387: dmul
    //   1388: dadd
    //   1389: d2f
    //   1390: invokevirtual m_146922_ : (F)V
    //   1393: aload #31
    //   1395: fconst_0
    //   1396: invokevirtual m_146926_ : (F)V
    //   1399: aload #31
    //   1401: aload #31
    //   1403: invokevirtual m_146908_ : ()F
    //   1406: invokevirtual m_5618_ : (F)V
    //   1409: aload #31
    //   1411: aload #31
    //   1413: invokevirtual m_146908_ : ()F
    //   1416: invokevirtual m_5616_ : (F)V
    //   1419: aload #31
    //   1421: aload #31
    //   1423: invokevirtual m_146908_ : ()F
    //   1426: putfield f_19859_ : F
    //   1429: aload #31
    //   1431: aload #31
    //   1433: invokevirtual m_146909_ : ()F
    //   1436: putfield f_19860_ : F
    //   1439: aload #31
    //   1441: instanceof net/minecraft/world/entity/LivingEntity
    //   1444: ifeq -> 1474
    //   1447: aload #31
    //   1449: checkcast net/minecraft/world/entity/LivingEntity
    //   1452: astore #32
    //   1454: aload #32
    //   1456: aload #32
    //   1458: invokevirtual m_146908_ : ()F
    //   1461: putfield f_20884_ : F
    //   1464: aload #32
    //   1466: aload #32
    //   1468: invokevirtual m_146908_ : ()F
    //   1471: putfield f_20886_ : F
    //   1474: iinc #30, 1
    //   1477: goto -> 931
    //   1480: aload_0
    //   1481: instanceof net/minecraft/world/level/Level
    //   1484: ifeq -> 1583
    //   1487: aload_0
    //   1488: checkcast net/minecraft/world/level/Level
    //   1491: astore #30
    //   1493: aload #30
    //   1495: invokevirtual m_5776_ : ()Z
    //   1498: ifne -> 1545
    //   1501: aload #30
    //   1503: aconst_null
    //   1504: dload #5
    //   1506: dload #7
    //   1508: dload #9
    //   1510: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1513: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1516: new net/minecraft/resources/ResourceLocation
    //   1519: dup
    //   1520: ldc_w 'entity.player.splash'
    //   1523: invokespecial <init> : (Ljava/lang/String;)V
    //   1526: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1531: checkcast net/minecraft/sounds/SoundEvent
    //   1534: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1537: fconst_2
    //   1538: fconst_1
    //   1539: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1542: goto -> 1583
    //   1545: aload #30
    //   1547: dload #5
    //   1549: dload #7
    //   1551: dload #9
    //   1553: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1556: new net/minecraft/resources/ResourceLocation
    //   1559: dup
    //   1560: ldc_w 'entity.player.splash'
    //   1563: invokespecial <init> : (Ljava/lang/String;)V
    //   1566: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1571: checkcast net/minecraft/sounds/SoundEvent
    //   1574: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1577: fconst_2
    //   1578: fconst_1
    //   1579: iconst_0
    //   1580: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1583: goto -> 1600
    //   1586: aload_1
    //   1587: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1590: invokevirtual m_5776_ : ()Z
    //   1593: ifne -> 1600
    //   1596: aload_1
    //   1597: invokevirtual m_146870_ : ()V
    //   1600: return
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
    //   #37	-> 30
    //   #38	-> 33
    //   #39	-> 36
    //   #40	-> 39
    //   #41	-> 42
    //   #42	-> 45
    //   #43	-> 48
    //   #44	-> 65
    //   #45	-> 79
    //   #46	-> 81
    //   #47	-> 95
    //   #48	-> 103
    //   #49	-> 118
    //   #50	-> 171
    //   #51	-> 173
    //   #52	-> 181
    //   #53	-> 191
    //   #54	-> 203
    //   #56	-> 216
    //   #57	-> 235
    //   #58	-> 254
    //   #61	-> 273
    //   #62	-> 276
    //   #63	-> 311
    //   #64	-> 326
    //   #65	-> 368
    //   #64	-> 371
    //   #67	-> 374
    //   #68	-> 388
    //   #72	-> 419
    //   #73	-> 430
    //   #74	-> 440
    //   #76	-> 494
    //   #78	-> 503
    //   #79	-> 506
    //   #80	-> 525
    //   #81	-> 531
    //   #82	-> 541
    //   #83	-> 551
    //   #84	-> 561
    //   #85	-> 571
    //   #86	-> 586
    //   #87	-> 596
    //   #76	-> 606
    //   #92	-> 615
    //   #93	-> 635
    //   #94	-> 649
    //   #95	-> 695
    //   #98	-> 708
    //   #99	-> 722
    //   #100	-> 746
    //   #101	-> 767
    //   #102	-> 787
    //   #103	-> 846
    //   #104	-> 859
    //   #105	-> 910
    //   #106	-> 928
    //   #107	-> 937
    //   #108	-> 957
    //   #109	-> 977
    //   #110	-> 997
    //   #111	-> 1015
    //   #112	-> 1033
    //   #113	-> 1051
    //   #114	-> 1064
    //   #115	-> 1096
    //   #116	-> 1101
    //   #117	-> 1121
    //   #119	-> 1127
    //   #120	-> 1131
    //   #121	-> 1140
    //   #122	-> 1149
    //   #123	-> 1159
    //   #124	-> 1169
    //   #125	-> 1179
    //   #126	-> 1189
    //   #127	-> 1204
    //   #128	-> 1214
    //   #131	-> 1224
    //   #132	-> 1243
    //   #133	-> 1266
    //   #134	-> 1289
    //   #135	-> 1312
    //   #136	-> 1363
    //   #140	-> 1371
    //   #141	-> 1374
    //   #142	-> 1393
    //   #143	-> 1399
    //   #144	-> 1409
    //   #145	-> 1419
    //   #146	-> 1429
    //   #147	-> 1439
    //   #148	-> 1454
    //   #149	-> 1464
    //   #106	-> 1474
    //   #153	-> 1480
    //   #154	-> 1493
    //   #155	-> 1501
    //   #157	-> 1545
    //   #161	-> 1586
    //   #162	-> 1596
    //   #166	-> 1600
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   326	48	30	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   276	98	29	_ent	Lnet/minecraft/world/entity/Entity;
    //   586	20	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   506	100	30	_ent	Lnet/minecraft/world/entity/Entity;
    //   497	115	29	index0	I
    //   735	32	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   811	25	29	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   859	51	30	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1204	20	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1131	93	33	_ent	Lnet/minecraft/world/entity/Entity;
    //   1096	275	32	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1064	307	31	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1454	20	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1374	100	31	_ent	Lnet/minecraft/world/entity/Entity;
    //   931	549	30	index1	I
    //   1493	90	30	_level	Lnet/minecraft/world/level/Level;
    //   0	1601	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1601	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	1594	2	logic_attack	Z
    //   9	1592	3	type	Z
    //   12	1589	4	entity_a	Lnet/minecraft/world/entity/Entity;
    //   15	1586	5	x_pos	D
    //   18	1583	7	y_pos	D
    //   21	1580	9	z_pos	D
    //   24	1577	11	rad	D
    //   27	1574	13	tsuki7_mode	D
    //   30	1571	15	range	D
    //   33	1568	17	cnt1_local	D
    //   36	1565	19	rad_now	D
    //   39	1562	21	dis	D
    //   42	1559	23	cnt2	D
    //   45	1556	25	HP	D
    //   48	1553	27	CNT6	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIWater2Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */