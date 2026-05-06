package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TechniqueFootProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: iconst_0
    //   6: istore_2
    //   7: aconst_null
    //   8: astore_3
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
    //   27: dconst_0
    //   28: dstore #16
    //   30: dconst_0
    //   31: dstore #18
    //   33: dconst_1
    //   34: aload_1
    //   35: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   38: ldc 'cnt6'
    //   40: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   43: ldc2_w 0.2
    //   46: dmul
    //   47: dadd
    //   48: dstore #18
    //   50: aload_1
    //   51: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   54: ldc 'cnt2'
    //   56: aload_1
    //   57: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   60: ldc 'cnt2'
    //   62: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   65: dconst_1
    //   66: dadd
    //   67: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   70: aload_1
    //   71: fconst_0
    //   72: putfield f_19789_ : F
    //   75: aload_1
    //   76: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   79: ldc 'cnt1'
    //   81: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   84: dconst_0
    //   85: dcmpl
    //   86: ifne -> 766
    //   89: aload_1
    //   90: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   93: ldc 'cnt2'
    //   95: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   98: dconst_1
    //   99: dcmpg
    //   100: ifgt -> 654
    //   103: aload_1
    //   104: instanceof net/minecraft/world/entity/LivingEntity
    //   107: ifeq -> 147
    //   110: aload_1
    //   111: checkcast net/minecraft/world/entity/LivingEntity
    //   114: astore #20
    //   116: aload #20
    //   118: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   121: invokevirtual m_5776_ : ()Z
    //   124: ifne -> 147
    //   127: aload #20
    //   129: new net/minecraft/world/effect/MobEffectInstance
    //   132: dup
    //   133: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   136: iconst_5
    //   137: iconst_4
    //   138: iconst_0
    //   139: iconst_0
    //   140: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   143: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   146: pop
    //   147: aload_1
    //   148: instanceof net/minecraft/world/entity/LivingEntity
    //   151: ifeq -> 206
    //   154: aload_1
    //   155: checkcast net/minecraft/world/entity/LivingEntity
    //   158: astore #20
    //   160: aload #20
    //   162: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   165: invokevirtual m_5776_ : ()Z
    //   168: ifne -> 206
    //   171: aload #20
    //   173: new net/minecraft/world/effect/MobEffectInstance
    //   176: dup
    //   177: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   180: invokevirtual get : ()Ljava/lang/Object;
    //   183: checkcast net/minecraft/world/effect/MobEffect
    //   186: aload_1
    //   187: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   190: ldc 'COOLDOWN_TICKS'
    //   192: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   195: d2i
    //   196: iconst_0
    //   197: iconst_0
    //   198: iconst_0
    //   199: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   202: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   205: pop
    //   206: aload_1
    //   207: instanceof net/minecraft/world/entity/Mob
    //   210: ifeq -> 227
    //   213: aload_1
    //   214: checkcast net/minecraft/world/entity/Mob
    //   217: astore #20
    //   219: aload #20
    //   221: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   224: goto -> 228
    //   227: aconst_null
    //   228: instanceof net/minecraft/world/entity/LivingEntity
    //   231: ifeq -> 429
    //   234: aload_1
    //   235: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   238: ldc 'PRESS_Z'
    //   240: iconst_0
    //   241: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   244: aload_1
    //   245: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   248: ldc2_w 8.0
    //   251: dcmpl
    //   252: ifle -> 403
    //   255: aload_1
    //   256: instanceof net/minecraft/world/entity/Mob
    //   259: ifeq -> 276
    //   262: aload_1
    //   263: checkcast net/minecraft/world/entity/Mob
    //   266: astore #21
    //   268: aload #21
    //   270: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   273: goto -> 277
    //   276: aconst_null
    //   277: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   280: ldc 'skill'
    //   282: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   285: dconst_0
    //   286: dcmpl
    //   287: ifeq -> 393
    //   290: aload_1
    //   291: instanceof net/minecraft/world/entity/Mob
    //   294: ifeq -> 311
    //   297: aload_1
    //   298: checkcast net/minecraft/world/entity/Mob
    //   301: astore #22
    //   303: aload #22
    //   305: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   308: goto -> 312
    //   311: aconst_null
    //   312: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   315: ldc 'skill'
    //   317: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   320: dconst_0
    //   321: dcmpl
    //   322: ifeq -> 358
    //   325: aload_1
    //   326: instanceof net/minecraft/world/entity/Mob
    //   329: ifeq -> 346
    //   332: aload_1
    //   333: checkcast net/minecraft/world/entity/Mob
    //   336: astore #23
    //   338: aload #23
    //   340: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   343: goto -> 347
    //   346: aconst_null
    //   347: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   350: ldc 'attack'
    //   352: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   355: ifne -> 393
    //   358: aload_1
    //   359: instanceof net/minecraft/world/entity/Mob
    //   362: ifeq -> 379
    //   365: aload_1
    //   366: checkcast net/minecraft/world/entity/Mob
    //   369: astore #24
    //   371: aload #24
    //   373: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   376: goto -> 380
    //   379: aconst_null
    //   380: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   383: ldc 'Damage'
    //   385: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   388: dconst_0
    //   389: dcmpl
    //   390: ifne -> 403
    //   393: aload_1
    //   394: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   397: ldc 'PRESS_Z'
    //   399: iconst_1
    //   400: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   403: aload_1
    //   404: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   407: ldc 'cnt6'
    //   409: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   412: ldc2_w 5.0
    //   415: dcmpl
    //   416: iflt -> 429
    //   419: aload_1
    //   420: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   423: ldc 'PRESS_Z'
    //   425: iconst_0
    //   426: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   429: aload_1
    //   430: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   433: ldc 'PRESS_Z'
    //   435: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   438: ifeq -> 621
    //   441: aload_1
    //   442: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   445: ldc 'cnt2'
    //   447: aload_1
    //   448: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   451: ldc 'cnt2'
    //   453: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   456: dconst_0
    //   457: invokestatic min : (DD)D
    //   460: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   463: aload_1
    //   464: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   467: ldc 'cnt6'
    //   469: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   472: ldc2_w 5.0
    //   475: dcmpg
    //   476: ifge -> 621
    //   479: aload_1
    //   480: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   483: ldc 'cnt6'
    //   485: aload_1
    //   486: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   489: ldc 'cnt6'
    //   491: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   494: ldc2_w 0.1
    //   497: dadd
    //   498: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   501: aload_1
    //   502: instanceof net/minecraft/world/entity/player/Player
    //   505: ifeq -> 555
    //   508: aload_1
    //   509: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   512: aconst_null
    //   513: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   516: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   519: dup
    //   520: invokespecial <init> : ()V
    //   523: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   526: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   529: getfield PlayerCursePowerChange : D
    //   532: dconst_1
    //   533: dsub
    //   534: dstore #20
    //   536: aload_1
    //   537: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   540: aconst_null
    //   541: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   544: dload #20
    //   546: aload_1
    //   547: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   552: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   555: aload_1
    //   556: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   559: ldc 'cnt6'
    //   561: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   564: ldc2_w 5.0
    //   567: dcmpl
    //   568: iflt -> 621
    //   571: aload_1
    //   572: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   575: ldc 'cnt6'
    //   577: ldc2_w 5.0
    //   580: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   583: aload_0
    //   584: instanceof net/minecraft/world/level/Level
    //   587: ifeq -> 621
    //   590: aload_0
    //   591: checkcast net/minecraft/world/level/Level
    //   594: astore #20
    //   596: aload #20
    //   598: invokevirtual m_5776_ : ()Z
    //   601: ifne -> 621
    //   604: aload #20
    //   606: aconst_null
    //   607: dload #4
    //   609: dload #6
    //   611: dload #8
    //   613: fconst_0
    //   614: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   617: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   620: pop
    //   621: aload_1
    //   622: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   625: ldc 'cnt6'
    //   627: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   630: ldc2_w 5.0
    //   633: dcmpl
    //   634: iflt -> 648
    //   637: aload_0
    //   638: aload_1
    //   639: ldc2_w 10.0
    //   642: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   645: goto -> 654
    //   648: aload_0
    //   649: aload_1
    //   650: dconst_0
    //   651: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   654: aload_1
    //   655: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   658: ldc 'cnt2'
    //   660: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   663: dconst_1
    //   664: dcmpl
    //   665: iflt -> 1658
    //   668: aload_1
    //   669: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   672: ldc 'cnt3'
    //   674: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   677: dconst_0
    //   678: dcmpl
    //   679: ifne -> 723
    //   682: aload_1
    //   683: new net/minecraft/world/phys/Vec3
    //   686: dup
    //   687: aload_1
    //   688: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   691: invokevirtual m_7096_ : ()D
    //   694: ldc2_w 1.75
    //   697: aload_1
    //   698: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   701: invokevirtual m_7094_ : ()D
    //   704: invokespecial <init> : (DDD)V
    //   707: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   710: aload_1
    //   711: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   714: ldc 'cnt3'
    //   716: dconst_1
    //   717: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   720: goto -> 1658
    //   723: aload_1
    //   724: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   727: invokevirtual m_7098_ : ()D
    //   730: ldc2_w 0.1
    //   733: dcmpg
    //   734: iflt -> 753
    //   737: aload_1
    //   738: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   741: ldc 'cnt2'
    //   743: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   746: ldc2_w 30.0
    //   749: dcmpl
    //   750: ifle -> 1658
    //   753: aload_1
    //   754: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   757: ldc 'cnt1'
    //   759: dconst_1
    //   760: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   763: goto -> 1658
    //   766: aload_1
    //   767: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   770: ldc 'cnt1'
    //   772: aload_1
    //   773: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   776: ldc 'cnt1'
    //   778: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   781: dconst_1
    //   782: dadd
    //   783: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   786: aload_1
    //   787: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   790: ldc 'cnt1'
    //   792: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   795: ldc2_w 20.0
    //   798: dcmpg
    //   799: ifge -> 816
    //   802: aload_1
    //   803: new net/minecraft/world/phys/Vec3
    //   806: dup
    //   807: dconst_0
    //   808: dconst_0
    //   809: dconst_0
    //   810: invokespecial <init> : (DDD)V
    //   813: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   816: aload_1
    //   817: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   820: ldc 'cnt1'
    //   822: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   825: ldc2_w 15.0
    //   828: dcmpg
    //   829: ifge -> 1615
    //   832: aload_1
    //   833: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   836: ldc 'cnt1'
    //   838: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   841: ldc2_w 2.0
    //   844: dcmpg
    //   845: ifgt -> 1658
    //   848: aload_1
    //   849: instanceof net/minecraft/world/entity/Mob
    //   852: ifeq -> 869
    //   855: aload_1
    //   856: checkcast net/minecraft/world/entity/Mob
    //   859: astore #20
    //   861: aload #20
    //   863: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   866: goto -> 870
    //   869: aconst_null
    //   870: instanceof net/minecraft/world/entity/LivingEntity
    //   873: ifeq -> 998
    //   876: aload_1
    //   877: instanceof net/minecraft/world/entity/Mob
    //   880: ifeq -> 897
    //   883: aload_1
    //   884: checkcast net/minecraft/world/entity/Mob
    //   887: astore #21
    //   889: aload #21
    //   891: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   894: goto -> 898
    //   897: aconst_null
    //   898: invokevirtual m_20185_ : ()D
    //   901: dstore #4
    //   903: aload_1
    //   904: instanceof net/minecraft/world/entity/Mob
    //   907: ifeq -> 924
    //   910: aload_1
    //   911: checkcast net/minecraft/world/entity/Mob
    //   914: astore #22
    //   916: aload #22
    //   918: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   921: goto -> 925
    //   924: aconst_null
    //   925: invokevirtual m_20186_ : ()D
    //   928: aload_1
    //   929: instanceof net/minecraft/world/entity/Mob
    //   932: ifeq -> 949
    //   935: aload_1
    //   936: checkcast net/minecraft/world/entity/Mob
    //   939: astore #21
    //   941: aload #21
    //   943: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   946: goto -> 950
    //   949: aconst_null
    //   950: invokevirtual m_20206_ : ()F
    //   953: f2d
    //   954: ldc2_w 0.5
    //   957: dmul
    //   958: dadd
    //   959: dstore #6
    //   961: aload_1
    //   962: instanceof net/minecraft/world/entity/Mob
    //   965: ifeq -> 982
    //   968: aload_1
    //   969: checkcast net/minecraft/world/entity/Mob
    //   972: astore #21
    //   974: aload #21
    //   976: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   979: goto -> 983
    //   982: aconst_null
    //   983: invokevirtual m_20189_ : ()D
    //   986: dstore #8
    //   988: dload #4
    //   990: dload #6
    //   992: dload #8
    //   994: aload_1
    //   995: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   998: bipush #40
    //   1000: aload_1
    //   1001: instanceof net/minecraft/world/entity/LivingEntity
    //   1004: ifeq -> 1038
    //   1007: aload_1
    //   1008: checkcast net/minecraft/world/entity/LivingEntity
    //   1011: astore #20
    //   1013: aload #20
    //   1015: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1018: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1021: ifeq -> 1038
    //   1024: aload #20
    //   1026: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1029: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1032: invokevirtual m_19564_ : ()I
    //   1035: goto -> 1039
    //   1038: iconst_0
    //   1039: bipush #8
    //   1041: imul
    //   1042: iadd
    //   1043: i2d
    //   1044: dstore #10
    //   1046: aload_1
    //   1047: invokevirtual m_20185_ : ()D
    //   1050: dstore #4
    //   1052: aload_1
    //   1053: invokevirtual m_20186_ : ()D
    //   1056: ldc_w 4.0
    //   1059: aload_1
    //   1060: invokevirtual m_20206_ : ()F
    //   1063: fadd
    //   1064: f2d
    //   1065: dsub
    //   1066: dstore #6
    //   1068: aload_1
    //   1069: invokevirtual m_20189_ : ()D
    //   1072: dstore #8
    //   1074: aload_0
    //   1075: instanceof net/minecraft/server/level/ServerLevel
    //   1078: ifeq -> 1503
    //   1081: aload_0
    //   1082: checkcast net/minecraft/server/level/ServerLevel
    //   1085: astore #20
    //   1087: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.FOOT : Lnet/minecraftforge/registries/RegistryObject;
    //   1090: invokevirtual get : ()Ljava/lang/Object;
    //   1093: checkcast net/minecraft/world/entity/EntityType
    //   1096: aload #20
    //   1098: aconst_null
    //   1099: aconst_null
    //   1100: dload #4
    //   1102: dload #6
    //   1104: dload #8
    //   1106: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1109: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1112: iconst_0
    //   1113: iconst_0
    //   1114: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1117: astore #21
    //   1119: aload #21
    //   1121: ifnull -> 1503
    //   1124: aload #21
    //   1126: aload_0
    //   1127: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1132: invokeinterface m_188501_ : ()F
    //   1137: ldc_w 360.0
    //   1140: fmul
    //   1141: invokevirtual m_146922_ : (F)V
    //   1144: aload_1
    //   1145: aload #21
    //   1147: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1150: aload #21
    //   1152: astore #22
    //   1154: aload #22
    //   1156: aload_1
    //   1157: invokevirtual m_146908_ : ()F
    //   1160: invokevirtual m_146922_ : (F)V
    //   1163: aload #22
    //   1165: ldc_w 90.0
    //   1168: invokevirtual m_146926_ : (F)V
    //   1171: aload #22
    //   1173: aload #22
    //   1175: invokevirtual m_146908_ : ()F
    //   1178: invokevirtual m_5618_ : (F)V
    //   1181: aload #22
    //   1183: aload #22
    //   1185: invokevirtual m_146908_ : ()F
    //   1188: invokevirtual m_5616_ : (F)V
    //   1191: aload #22
    //   1193: aload #22
    //   1195: invokevirtual m_146908_ : ()F
    //   1198: putfield f_19859_ : F
    //   1201: aload #22
    //   1203: aload #22
    //   1205: invokevirtual m_146909_ : ()F
    //   1208: putfield f_19860_ : F
    //   1211: aload #22
    //   1213: instanceof net/minecraft/world/entity/LivingEntity
    //   1216: ifeq -> 1246
    //   1219: aload #22
    //   1221: checkcast net/minecraft/world/entity/LivingEntity
    //   1224: astore #23
    //   1226: aload #23
    //   1228: aload #23
    //   1230: invokevirtual m_146908_ : ()F
    //   1233: putfield f_20884_ : F
    //   1236: aload #23
    //   1238: aload #23
    //   1240: invokevirtual m_146908_ : ()F
    //   1243: putfield f_20886_ : F
    //   1246: aload #21
    //   1248: instanceof net/minecraft/world/entity/LivingEntity
    //   1251: ifeq -> 1288
    //   1254: aload #21
    //   1256: checkcast net/minecraft/world/entity/LivingEntity
    //   1259: astore #22
    //   1261: aload #22
    //   1263: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1266: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1269: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1272: ifeq -> 1288
    //   1275: aload #22
    //   1277: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1280: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1283: dload #10
    //   1285: invokevirtual m_22100_ : (D)V
    //   1288: aload #21
    //   1290: instanceof net/minecraft/world/entity/LivingEntity
    //   1293: ifeq -> 1311
    //   1296: aload #21
    //   1298: checkcast net/minecraft/world/entity/LivingEntity
    //   1301: astore #22
    //   1303: aload #22
    //   1305: dload #10
    //   1307: d2f
    //   1308: invokevirtual m_21153_ : (F)V
    //   1311: aload #21
    //   1313: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1316: ldc 'cnt6'
    //   1318: aload_1
    //   1319: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1322: ldc 'cnt6'
    //   1324: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1327: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1330: aload #21
    //   1332: instanceof net/minecraft/world/entity/LivingEntity
    //   1335: ifeq -> 1388
    //   1338: aload #21
    //   1340: checkcast net/minecraft/world/entity/LivingEntity
    //   1343: astore #22
    //   1345: aload #22
    //   1347: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1350: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1353: invokevirtual get : ()Ljava/lang/Object;
    //   1356: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1359: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1362: ifeq -> 1388
    //   1365: aload #22
    //   1367: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1370: invokevirtual get : ()Ljava/lang/Object;
    //   1373: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1376: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1379: ldc2_w 4.0
    //   1382: dload #18
    //   1384: dmul
    //   1385: invokevirtual m_22100_ : (D)V
    //   1388: aload #21
    //   1390: astore #22
    //   1392: aload #22
    //   1394: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1397: invokevirtual m_5776_ : ()Z
    //   1400: ifne -> 1495
    //   1403: aload #22
    //   1405: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1408: ifnull -> 1495
    //   1411: aload #22
    //   1413: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1416: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1419: new net/minecraft/commands/CommandSourceStack
    //   1422: dup
    //   1423: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1426: aload #22
    //   1428: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1431: aload #22
    //   1433: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1436: aload #22
    //   1438: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1441: instanceof net/minecraft/server/level/ServerLevel
    //   1444: ifeq -> 1458
    //   1447: aload #22
    //   1449: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1452: checkcast net/minecraft/server/level/ServerLevel
    //   1455: goto -> 1459
    //   1458: aconst_null
    //   1459: iconst_4
    //   1460: aload #22
    //   1462: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1465: invokeinterface getString : ()Ljava/lang/String;
    //   1470: aload #22
    //   1472: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1475: aload #22
    //   1477: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1480: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1483: aload #22
    //   1485: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1488: ldc_w 'data merge entity @s {NoAI:1b}'
    //   1491: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1494: pop
    //   1495: aload #20
    //   1497: aload #21
    //   1499: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1502: pop
    //   1503: aload_1
    //   1504: instanceof net/minecraft/world/entity/LivingEntity
    //   1507: ifeq -> 1556
    //   1510: aload_1
    //   1511: checkcast net/minecraft/world/entity/LivingEntity
    //   1514: astore #20
    //   1516: aload #20
    //   1518: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1521: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1524: invokevirtual get : ()Ljava/lang/Object;
    //   1527: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1530: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1533: ifeq -> 1556
    //   1536: aload #20
    //   1538: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1541: invokevirtual get : ()Ljava/lang/Object;
    //   1544: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1547: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1550: ldc2_w 4.0
    //   1553: invokevirtual m_22100_ : (D)V
    //   1556: aload_1
    //   1557: instanceof net/minecraft/world/entity/LivingEntity
    //   1560: ifeq -> 1607
    //   1563: aload_1
    //   1564: checkcast net/minecraft/world/entity/LivingEntity
    //   1567: astore #20
    //   1569: aload #20
    //   1571: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1574: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1577: invokevirtual get : ()Ljava/lang/Object;
    //   1580: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1583: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1586: ifeq -> 1607
    //   1589: aload #20
    //   1591: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1594: invokevirtual get : ()Ljava/lang/Object;
    //   1597: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1600: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1603: dconst_0
    //   1604: invokevirtual m_22100_ : (D)V
    //   1607: aload_0
    //   1608: aload_1
    //   1609: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1612: goto -> 1658
    //   1615: aload_1
    //   1616: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1619: ldc 'cnt1'
    //   1621: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1624: ldc2_w 60.0
    //   1627: dcmpl
    //   1628: ifle -> 1641
    //   1631: aload_1
    //   1632: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1635: ldc 'skill'
    //   1637: dconst_0
    //   1638: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1641: aload_1
    //   1642: invokevirtual m_20096_ : ()Z
    //   1645: ifeq -> 1658
    //   1648: aload_1
    //   1649: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1652: ldc 'skill'
    //   1654: dconst_0
    //   1655: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1658: return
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
    //   #39	-> 50
    //   #40	-> 70
    //   #41	-> 75
    //   #42	-> 89
    //   #43	-> 103
    //   #44	-> 127
    //   #45	-> 147
    //   #46	-> 171
    //   #47	-> 206
    //   #48	-> 234
    //   #49	-> 244
    //   #50	-> 255
    //   #51	-> 290
    //   #52	-> 325
    //   #53	-> 358
    //   #54	-> 393
    //   #57	-> 403
    //   #58	-> 419
    //   #61	-> 429
    //   #62	-> 441
    //   #63	-> 463
    //   #64	-> 479
    //   #65	-> 501
    //   #67	-> 508
    //   #68	-> 536
    //   #74	-> 555
    //   #75	-> 571
    //   #76	-> 583
    //   #77	-> 604
    //   #81	-> 621
    //   #82	-> 637
    //   #84	-> 648
    //   #87	-> 654
    //   #88	-> 668
    //   #89	-> 682
    //   #90	-> 710
    //   #92	-> 723
    //   #93	-> 753
    //   #98	-> 766
    //   #99	-> 786
    //   #100	-> 802
    //   #102	-> 816
    //   #103	-> 832
    //   #104	-> 848
    //   #105	-> 876
    //   #106	-> 903
    //   #107	-> 961
    //   #108	-> 988
    //   #110	-> 998
    //   #111	-> 1046
    //   #112	-> 1052
    //   #113	-> 1068
    //   #114	-> 1074
    //   #115	-> 1087
    //   #116	-> 1119
    //   #117	-> 1124
    //   #118	-> 1144
    //   #120	-> 1150
    //   #121	-> 1154
    //   #122	-> 1163
    //   #123	-> 1171
    //   #124	-> 1181
    //   #125	-> 1191
    //   #126	-> 1201
    //   #127	-> 1211
    //   #128	-> 1226
    //   #129	-> 1236
    //   #132	-> 1246
    //   #133	-> 1275
    //   #134	-> 1288
    //   #135	-> 1303
    //   #136	-> 1311
    //   #137	-> 1330
    //   #138	-> 1365
    //   #140	-> 1388
    //   #141	-> 1392
    //   #142	-> 1411
    //   #143	-> 1462
    //   #142	-> 1491
    //   #146	-> 1495
    //   #149	-> 1503
    //   #150	-> 1536
    //   #151	-> 1556
    //   #152	-> 1589
    //   #153	-> 1607
    //   #156	-> 1615
    //   #157	-> 1631
    //   #159	-> 1641
    //   #160	-> 1648
    //   #164	-> 1658
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   116	31	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   160	46	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   219	8	20	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   268	8	21	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   303	8	22	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   338	8	23	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   371	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   536	19	20	_setval	D
    //   596	25	20	_level	Lnet/minecraft/world/level/Level;
    //   861	8	20	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   889	8	21	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   916	8	22	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   941	8	21	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   974	8	21	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1013	25	20	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1226	20	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1154	92	22	_ent	Lnet/minecraft/world/entity/Entity;
    //   1261	27	22	_livingEntity69	Lnet/minecraft/world/entity/LivingEntity;
    //   1303	8	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1345	43	22	_livingEntity76	Lnet/minecraft/world/entity/LivingEntity;
    //   1392	103	22	_ent	Lnet/minecraft/world/entity/Entity;
    //   1119	384	21	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1087	416	20	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1516	40	20	_livingEntity80	Lnet/minecraft/world/entity/LivingEntity;
    //   1569	38	20	_livingEntity81	Lnet/minecraft/world/entity/LivingEntity;
    //   0	1659	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1659	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	1652	2	logic_a	Z
    //   9	1650	3	entity_a	Lnet/minecraft/world/entity/Entity;
    //   12	1647	4	x_pos	D
    //   15	1644	6	y_pos	D
    //   18	1641	8	z_pos	D
    //   21	1638	10	HP	D
    //   24	1635	12	distance	D
    //   27	1632	14	pitch	D
    //   30	1629	16	yaw	D
    //   33	1626	18	CNT6	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueFootProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */