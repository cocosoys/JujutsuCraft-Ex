package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class DollTackleProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: dconst_0
    //   6: dstore_2
    //   7: dconst_0
    //   8: dstore #4
    //   10: dconst_0
    //   11: dstore #6
    //   13: dconst_0
    //   14: dstore #8
    //   16: dconst_0
    //   17: dstore #10
    //   19: dconst_0
    //   20: dstore #12
    //   22: dconst_0
    //   23: dstore #14
    //   25: dconst_0
    //   26: dstore #16
    //   28: dconst_0
    //   29: dstore #18
    //   31: aload_1
    //   32: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   35: ldc 'cnt1'
    //   37: aload_1
    //   38: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   41: ldc 'cnt1'
    //   43: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   46: dconst_1
    //   47: dadd
    //   48: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   51: aload_1
    //   52: instanceof net/minecraft/world/entity/Mob
    //   55: ifeq -> 72
    //   58: aload_1
    //   59: checkcast net/minecraft/world/entity/Mob
    //   62: astore #20
    //   64: aload #20
    //   66: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   69: goto -> 73
    //   72: aconst_null
    //   73: instanceof net/minecraft/world/entity/LivingEntity
    //   76: ifeq -> 395
    //   79: aload_1
    //   80: getstatic net/minecraft/commands/arguments/EntityAnchorArgument$Anchor.EYES : Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;
    //   83: new net/minecraft/world/phys/Vec3
    //   86: dup
    //   87: aload_1
    //   88: instanceof net/minecraft/world/entity/Mob
    //   91: ifeq -> 108
    //   94: aload_1
    //   95: checkcast net/minecraft/world/entity/Mob
    //   98: astore #21
    //   100: aload #21
    //   102: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   105: goto -> 109
    //   108: aconst_null
    //   109: invokevirtual m_20185_ : ()D
    //   112: aload_1
    //   113: instanceof net/minecraft/world/entity/Mob
    //   116: ifeq -> 133
    //   119: aload_1
    //   120: checkcast net/minecraft/world/entity/Mob
    //   123: astore #22
    //   125: aload #22
    //   127: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   130: goto -> 134
    //   133: aconst_null
    //   134: invokevirtual m_20186_ : ()D
    //   137: aload_1
    //   138: instanceof net/minecraft/world/entity/Mob
    //   141: ifeq -> 158
    //   144: aload_1
    //   145: checkcast net/minecraft/world/entity/Mob
    //   148: astore #21
    //   150: aload #21
    //   152: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   155: goto -> 159
    //   158: aconst_null
    //   159: invokevirtual m_20206_ : ()F
    //   162: f2d
    //   163: ldc2_w 0.5
    //   166: dmul
    //   167: dadd
    //   168: aload_1
    //   169: instanceof net/minecraft/world/entity/Mob
    //   172: ifeq -> 189
    //   175: aload_1
    //   176: checkcast net/minecraft/world/entity/Mob
    //   179: astore #21
    //   181: aload #21
    //   183: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   186: goto -> 190
    //   189: aconst_null
    //   190: invokevirtual m_20189_ : ()D
    //   193: invokespecial <init> : (DDD)V
    //   196: invokevirtual m_7618_ : (Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;Lnet/minecraft/world/phys/Vec3;)V
    //   199: aload_1
    //   200: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   203: ldc 'PRESS_Z'
    //   205: iconst_0
    //   206: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   209: aload_0
    //   210: aload_1
    //   211: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   214: ldc2_w 6.0
    //   217: dcmpl
    //   218: ifle -> 369
    //   221: aload_1
    //   222: instanceof net/minecraft/world/entity/Mob
    //   225: ifeq -> 242
    //   228: aload_1
    //   229: checkcast net/minecraft/world/entity/Mob
    //   232: astore #21
    //   234: aload #21
    //   236: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   239: goto -> 243
    //   242: aconst_null
    //   243: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   246: ldc 'skill'
    //   248: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   251: dconst_0
    //   252: dcmpl
    //   253: ifeq -> 359
    //   256: aload_1
    //   257: instanceof net/minecraft/world/entity/Mob
    //   260: ifeq -> 277
    //   263: aload_1
    //   264: checkcast net/minecraft/world/entity/Mob
    //   267: astore #22
    //   269: aload #22
    //   271: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   274: goto -> 278
    //   277: aconst_null
    //   278: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   281: ldc 'skill'
    //   283: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   286: dconst_0
    //   287: dcmpl
    //   288: ifeq -> 324
    //   291: aload_1
    //   292: instanceof net/minecraft/world/entity/Mob
    //   295: ifeq -> 312
    //   298: aload_1
    //   299: checkcast net/minecraft/world/entity/Mob
    //   302: astore #23
    //   304: aload #23
    //   306: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   309: goto -> 313
    //   312: aconst_null
    //   313: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   316: ldc 'attack'
    //   318: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   321: ifne -> 359
    //   324: aload_1
    //   325: instanceof net/minecraft/world/entity/Mob
    //   328: ifeq -> 345
    //   331: aload_1
    //   332: checkcast net/minecraft/world/entity/Mob
    //   335: astore #24
    //   337: aload #24
    //   339: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   342: goto -> 346
    //   345: aconst_null
    //   346: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   349: ldc 'Damage'
    //   351: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   354: dconst_0
    //   355: dcmpl
    //   356: ifne -> 369
    //   359: aload_1
    //   360: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   363: ldc 'PRESS_Z'
    //   365: iconst_1
    //   366: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   369: aload_1
    //   370: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   373: ldc 'cnt6'
    //   375: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   378: ldc2_w 5.0
    //   381: dcmpl
    //   382: iflt -> 395
    //   385: aload_1
    //   386: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   389: ldc 'PRESS_Z'
    //   391: iconst_0
    //   392: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   395: aload_1
    //   396: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   399: ldc 'cnt7'
    //   401: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   404: dconst_0
    //   405: dcmpl
    //   406: ifne -> 461
    //   409: aload_1
    //   410: instanceof net/minecraft/world/entity/player/Player
    //   413: ifeq -> 426
    //   416: aload_1
    //   417: invokevirtual m_6144_ : ()Z
    //   420: ifeq -> 449
    //   423: goto -> 436
    //   426: invokestatic random : ()D
    //   429: ldc2_w 0.5
    //   432: dcmpg
    //   433: ifge -> 449
    //   436: aload_1
    //   437: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   440: ldc 'cnt7'
    //   442: dconst_1
    //   443: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   446: goto -> 461
    //   449: aload_1
    //   450: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   453: ldc 'cnt7'
    //   455: ldc2_w 2.0
    //   458: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   461: aload_1
    //   462: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   465: ldc 'cnt7'
    //   467: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   470: dconst_1
    //   471: dcmpl
    //   472: ifne -> 594
    //   475: aload_1
    //   476: instanceof net/minecraft/world/entity/LivingEntity
    //   479: ifeq -> 520
    //   482: aload_1
    //   483: checkcast net/minecraft/world/entity/LivingEntity
    //   486: astore #20
    //   488: aload #20
    //   490: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   493: invokevirtual m_5776_ : ()Z
    //   496: ifne -> 520
    //   499: aload #20
    //   501: new net/minecraft/world/effect/MobEffectInstance
    //   504: dup
    //   505: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   508: iconst_5
    //   509: bipush #6
    //   511: iconst_0
    //   512: iconst_0
    //   513: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   516: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   519: pop
    //   520: aload_1
    //   521: instanceof net/minecraft/world/entity/LivingEntity
    //   524: ifeq -> 579
    //   527: aload_1
    //   528: checkcast net/minecraft/world/entity/LivingEntity
    //   531: astore #20
    //   533: aload #20
    //   535: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   538: invokevirtual m_5776_ : ()Z
    //   541: ifne -> 579
    //   544: aload #20
    //   546: new net/minecraft/world/effect/MobEffectInstance
    //   549: dup
    //   550: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   553: invokevirtual get : ()Ljava/lang/Object;
    //   556: checkcast net/minecraft/world/effect/MobEffect
    //   559: aload_1
    //   560: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   563: ldc 'COOLDOWN_TICKS'
    //   565: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   568: d2i
    //   569: iconst_0
    //   570: iconst_0
    //   571: iconst_0
    //   572: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   575: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   578: pop
    //   579: aload_1
    //   580: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   583: ldc 'cnt6'
    //   585: ldc2_w -2.5
    //   588: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   591: goto -> 1073
    //   594: aload_1
    //   595: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   598: ldc 'cnt1'
    //   600: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   603: dconst_1
    //   604: dcmpg
    //   605: ifgt -> 1073
    //   608: aload_1
    //   609: invokevirtual m_146908_ : ()F
    //   612: ldc 90.0
    //   614: fadd
    //   615: f2d
    //   616: invokestatic toRadians : (D)D
    //   619: dstore #18
    //   621: aload_1
    //   622: invokevirtual m_146909_ : ()F
    //   625: f2d
    //   626: invokestatic toRadians : (D)D
    //   629: dstore #8
    //   631: aload_1
    //   632: invokevirtual m_20185_ : ()D
    //   635: dload #18
    //   637: invokestatic cos : (D)D
    //   640: dload #8
    //   642: invokestatic cos : (D)D
    //   645: dmul
    //   646: fconst_1
    //   647: aload_1
    //   648: invokevirtual m_20205_ : ()F
    //   651: fadd
    //   652: f2d
    //   653: dmul
    //   654: dadd
    //   655: dstore #10
    //   657: aload_1
    //   658: invokevirtual m_20186_ : ()D
    //   661: aload_1
    //   662: invokevirtual m_20206_ : ()F
    //   665: f2d
    //   666: ldc2_w 0.75
    //   669: dmul
    //   670: dadd
    //   671: dload #8
    //   673: invokestatic sin : (D)D
    //   676: ldc2_w -1.0
    //   679: dmul
    //   680: fconst_1
    //   681: aload_1
    //   682: invokevirtual m_20205_ : ()F
    //   685: fadd
    //   686: f2d
    //   687: dmul
    //   688: dadd
    //   689: dstore #12
    //   691: aload_1
    //   692: invokevirtual m_20189_ : ()D
    //   695: dload #18
    //   697: invokestatic sin : (D)D
    //   700: dload #8
    //   702: invokestatic cos : (D)D
    //   705: dmul
    //   706: fconst_1
    //   707: aload_1
    //   708: invokevirtual m_20205_ : ()F
    //   711: fadd
    //   712: f2d
    //   713: dmul
    //   714: dadd
    //   715: dstore #14
    //   717: aload_1
    //   718: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   721: ldc 'PRESS_Z'
    //   723: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   726: ifeq -> 1073
    //   729: aload_1
    //   730: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   733: ldc 'cnt1'
    //   735: dconst_0
    //   736: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   739: aload_1
    //   740: instanceof net/minecraft/world/entity/LivingEntity
    //   743: ifeq -> 783
    //   746: aload_1
    //   747: checkcast net/minecraft/world/entity/LivingEntity
    //   750: astore #20
    //   752: aload #20
    //   754: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   757: invokevirtual m_5776_ : ()Z
    //   760: ifne -> 783
    //   763: aload #20
    //   765: new net/minecraft/world/effect/MobEffectInstance
    //   768: dup
    //   769: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   772: iconst_5
    //   773: iconst_4
    //   774: iconst_0
    //   775: iconst_0
    //   776: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   779: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   782: pop
    //   783: aload_1
    //   784: instanceof net/minecraft/world/entity/LivingEntity
    //   787: ifeq -> 842
    //   790: aload_1
    //   791: checkcast net/minecraft/world/entity/LivingEntity
    //   794: astore #20
    //   796: aload #20
    //   798: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   801: invokevirtual m_5776_ : ()Z
    //   804: ifne -> 842
    //   807: aload #20
    //   809: new net/minecraft/world/effect/MobEffectInstance
    //   812: dup
    //   813: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   816: invokevirtual get : ()Ljava/lang/Object;
    //   819: checkcast net/minecraft/world/effect/MobEffect
    //   822: aload_1
    //   823: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   826: ldc 'COOLDOWN_TICKS'
    //   828: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   831: d2i
    //   832: iconst_0
    //   833: iconst_0
    //   834: iconst_0
    //   835: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   838: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   841: pop
    //   842: aload_1
    //   843: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   846: ldc 'cnt6'
    //   848: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   851: ldc2_w 5.0
    //   854: dcmpg
    //   855: ifge -> 1042
    //   858: aload_1
    //   859: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   862: ldc 'cnt6'
    //   864: aload_1
    //   865: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   868: ldc 'cnt6'
    //   870: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   873: ldc2_w 0.1
    //   876: dadd
    //   877: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   880: aload_1
    //   881: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   884: ldc 'cnt6'
    //   886: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   889: ldc2_w 5.0
    //   892: dcmpl
    //   893: ifle -> 986
    //   896: aload_1
    //   897: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   900: ldc 'cnt6'
    //   902: ldc2_w 5.0
    //   905: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   908: aload_0
    //   909: instanceof net/minecraft/world/level/Level
    //   912: ifeq -> 946
    //   915: aload_0
    //   916: checkcast net/minecraft/world/level/Level
    //   919: astore #20
    //   921: aload #20
    //   923: invokevirtual m_5776_ : ()Z
    //   926: ifne -> 946
    //   929: aload #20
    //   931: aconst_null
    //   932: dload #10
    //   934: dload #12
    //   936: dload #14
    //   938: fconst_0
    //   939: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   942: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   945: pop
    //   946: aload_0
    //   947: instanceof net/minecraft/server/level/ServerLevel
    //   950: ifeq -> 986
    //   953: aload_0
    //   954: checkcast net/minecraft/server/level/ServerLevel
    //   957: astore #20
    //   959: aload #20
    //   961: getstatic net/minecraft/core/particles/ParticleTypes.f_123808_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   964: dload #10
    //   966: dload #12
    //   968: dload #14
    //   970: bipush #20
    //   972: ldc2_w 0.25
    //   975: ldc2_w 0.25
    //   978: ldc2_w 0.25
    //   981: dconst_1
    //   982: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   985: pop
    //   986: aload_1
    //   987: instanceof net/minecraft/world/entity/player/Player
    //   990: ifeq -> 1042
    //   993: aload_1
    //   994: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   997: aconst_null
    //   998: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1001: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1004: dup
    //   1005: invokespecial <init> : ()V
    //   1008: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1011: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1014: getfield PlayerCursePowerChange : D
    //   1017: ldc2_w 2.0
    //   1020: dsub
    //   1021: dstore #20
    //   1023: aload_1
    //   1024: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1027: aconst_null
    //   1028: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1031: dload #20
    //   1033: aload_1
    //   1034: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1039: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1042: aload_1
    //   1043: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1046: ldc 'cnt6'
    //   1048: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1051: ldc2_w 5.0
    //   1054: dcmpl
    //   1055: iflt -> 1067
    //   1058: aload_0
    //   1059: aload_1
    //   1060: dconst_1
    //   1061: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   1064: goto -> 1073
    //   1067: aload_0
    //   1068: aload_1
    //   1069: dconst_0
    //   1070: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   1073: dconst_1
    //   1074: aload_1
    //   1075: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1078: ldc 'cnt6'
    //   1080: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1083: ldc2_w 0.2
    //   1086: dmul
    //   1087: dadd
    //   1088: dstore_2
    //   1089: aload_1
    //   1090: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1093: ldc 'cnt1'
    //   1095: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1098: dconst_1
    //   1099: dcmpl
    //   1100: ifne -> 1144
    //   1103: aload_1
    //   1104: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1107: ldc 'cnt7'
    //   1109: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1112: dconst_1
    //   1113: dcmpl
    //   1114: ifne -> 2559
    //   1117: aload_1
    //   1118: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1121: ldc 'cnt1'
    //   1123: aload_1
    //   1124: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1127: ldc 'cnt1'
    //   1129: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1132: ldc2_w 4.0
    //   1135: invokestatic max : (DD)D
    //   1138: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1141: goto -> 2559
    //   1144: aload_1
    //   1145: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1148: ldc 'cnt1'
    //   1150: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1153: ldc2_w 5.0
    //   1156: dcmpl
    //   1157: ifne -> 2559
    //   1160: aload_1
    //   1161: instanceof net/minecraft/world/entity/LivingEntity
    //   1164: ifeq -> 1182
    //   1167: aload_1
    //   1168: checkcast net/minecraft/world/entity/LivingEntity
    //   1171: astore #20
    //   1173: aload #20
    //   1175: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1178: iconst_1
    //   1179: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   1182: aload_1
    //   1183: instanceof net/minecraft/world/entity/LivingEntity
    //   1186: ifeq -> 1235
    //   1189: aload_1
    //   1190: checkcast net/minecraft/world/entity/LivingEntity
    //   1193: astore #20
    //   1195: aload #20
    //   1197: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1200: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1203: invokevirtual get : ()Ljava/lang/Object;
    //   1206: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1209: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1212: ifeq -> 1235
    //   1215: aload #20
    //   1217: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1220: invokevirtual get : ()Ljava/lang/Object;
    //   1223: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1226: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1229: ldc2_w -7.0
    //   1232: invokevirtual m_22100_ : (D)V
    //   1235: aload_0
    //   1236: aload_1
    //   1237: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1240: aload_1
    //   1241: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1244: ldc_w 'friend_num'
    //   1247: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1250: dconst_0
    //   1251: dcmpl
    //   1252: ifne -> 1268
    //   1255: aload_1
    //   1256: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1259: ldc_w 'friend_num'
    //   1262: invokestatic random : ()D
    //   1265: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1268: aload_1
    //   1269: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1272: ldc 'cnt6'
    //   1274: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1277: dconst_0
    //   1278: dcmpg
    //   1279: ifge -> 1322
    //   1282: aload_1
    //   1283: invokevirtual m_146908_ : ()F
    //   1286: ldc 90.0
    //   1288: fadd
    //   1289: f2d
    //   1290: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   1293: ldc2_w -90.0
    //   1296: ldc2_w 90.0
    //   1299: invokestatic m_216263_ : (Lnet/minecraft/util/RandomSource;DD)D
    //   1302: dadd
    //   1303: invokestatic toRadians : (D)D
    //   1306: dstore #18
    //   1308: ldc_w 3.0
    //   1311: aload_1
    //   1312: invokevirtual m_20205_ : ()F
    //   1315: fadd
    //   1316: f2d
    //   1317: dstore #4
    //   1319: goto -> 1344
    //   1322: aload_1
    //   1323: invokevirtual m_146908_ : ()F
    //   1326: ldc 90.0
    //   1328: fadd
    //   1329: f2d
    //   1330: invokestatic toRadians : (D)D
    //   1333: dstore #18
    //   1335: fconst_1
    //   1336: aload_1
    //   1337: invokevirtual m_20205_ : ()F
    //   1340: fadd
    //   1341: f2d
    //   1342: dstore #4
    //   1344: aload_1
    //   1345: invokevirtual m_146909_ : ()F
    //   1348: f2d
    //   1349: invokestatic toRadians : (D)D
    //   1352: dstore #16
    //   1354: aload_1
    //   1355: invokevirtual m_20185_ : ()D
    //   1358: dload #18
    //   1360: invokestatic cos : (D)D
    //   1363: dload #16
    //   1365: invokestatic cos : (D)D
    //   1368: dmul
    //   1369: dload #4
    //   1371: dmul
    //   1372: dadd
    //   1373: dstore #10
    //   1375: aload_1
    //   1376: invokevirtual m_20186_ : ()D
    //   1379: aload_1
    //   1380: invokevirtual m_20206_ : ()F
    //   1383: f2d
    //   1384: ldc2_w 0.75
    //   1387: dmul
    //   1388: dadd
    //   1389: dload #16
    //   1391: invokestatic sin : (D)D
    //   1394: ldc2_w -1.0
    //   1397: dmul
    //   1398: dload #4
    //   1400: dmul
    //   1401: dadd
    //   1402: dstore #12
    //   1404: aload_1
    //   1405: invokevirtual m_20189_ : ()D
    //   1408: dload #18
    //   1410: invokestatic sin : (D)D
    //   1413: dload #16
    //   1415: invokestatic cos : (D)D
    //   1418: dmul
    //   1419: dload #4
    //   1421: dmul
    //   1422: dadd
    //   1423: dstore #14
    //   1425: ldc2_w 1.5
    //   1428: aload_1
    //   1429: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1432: ldc 'cnt6'
    //   1434: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1437: ldc2_w 0.5
    //   1440: dmul
    //   1441: dconst_0
    //   1442: invokestatic max : (DD)D
    //   1445: dadd
    //   1446: dstore #6
    //   1448: aload_1
    //   1449: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1452: ldc_w 'NameRanged'
    //   1455: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1458: dconst_0
    //   1459: dcmpl
    //   1460: ifne -> 1476
    //   1463: aload_1
    //   1464: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1467: ldc_w 'NameRanged'
    //   1470: invokestatic random : ()D
    //   1473: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1476: aload_0
    //   1477: instanceof net/minecraft/server/level/ServerLevel
    //   1480: ifeq -> 2334
    //   1483: aload_0
    //   1484: checkcast net/minecraft/server/level/ServerLevel
    //   1487: astore #20
    //   1489: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.DOLL_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1492: invokevirtual get : ()Ljava/lang/Object;
    //   1495: checkcast net/minecraft/world/entity/EntityType
    //   1498: aload #20
    //   1500: aconst_null
    //   1501: aconst_null
    //   1502: dload #10
    //   1504: dload #12
    //   1506: dload #14
    //   1508: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1511: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1514: iconst_0
    //   1515: iconst_0
    //   1516: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1519: astore #21
    //   1521: aload #21
    //   1523: ifnull -> 2334
    //   1526: aload #21
    //   1528: aload_0
    //   1529: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1534: invokeinterface m_188501_ : ()F
    //   1539: ldc_w 360.0
    //   1542: fmul
    //   1543: invokevirtual m_146922_ : (F)V
    //   1546: aload #21
    //   1548: instanceof net/minecraft/world/entity/LivingEntity
    //   1551: ifeq -> 1600
    //   1554: aload #21
    //   1556: checkcast net/minecraft/world/entity/LivingEntity
    //   1559: astore #22
    //   1561: aload #22
    //   1563: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1566: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1569: invokevirtual get : ()Ljava/lang/Object;
    //   1572: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1575: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1578: ifeq -> 1600
    //   1581: aload #22
    //   1583: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   1586: invokevirtual get : ()Ljava/lang/Object;
    //   1589: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1592: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1595: dload #6
    //   1597: invokevirtual m_22100_ : (D)V
    //   1600: aload #21
    //   1602: instanceof net/minecraft/world/entity/LivingEntity
    //   1605: ifeq -> 1759
    //   1608: aload #21
    //   1610: checkcast net/minecraft/world/entity/LivingEntity
    //   1613: astore #22
    //   1615: aload #22
    //   1617: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1620: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1623: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1626: ifeq -> 1759
    //   1629: aload #22
    //   1631: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1634: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1637: aload #21
    //   1639: instanceof net/minecraft/world/entity/LivingEntity
    //   1642: ifeq -> 1680
    //   1645: aload #21
    //   1647: checkcast net/minecraft/world/entity/LivingEntity
    //   1650: astore #23
    //   1652: aload #23
    //   1654: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1657: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1660: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1663: ifeq -> 1680
    //   1666: aload #23
    //   1668: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1671: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1674: invokevirtual m_22115_ : ()D
    //   1677: goto -> 1681
    //   1680: dconst_0
    //   1681: iconst_1
    //   1682: aload_1
    //   1683: instanceof net/minecraft/world/entity/LivingEntity
    //   1686: ifeq -> 1750
    //   1689: aload_1
    //   1690: checkcast net/minecraft/world/entity/LivingEntity
    //   1693: astore #24
    //   1695: aload #24
    //   1697: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1700: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1703: ifeq -> 1750
    //   1706: aload_1
    //   1707: instanceof net/minecraft/world/entity/LivingEntity
    //   1710: ifeq -> 1744
    //   1713: aload_1
    //   1714: checkcast net/minecraft/world/entity/LivingEntity
    //   1717: astore #25
    //   1719: aload #25
    //   1721: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1724: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1727: ifeq -> 1744
    //   1730: aload #25
    //   1732: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1735: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1738: invokevirtual m_19564_ : ()I
    //   1741: goto -> 1745
    //   1744: iconst_0
    //   1745: iconst_1
    //   1746: iadd
    //   1747: goto -> 1751
    //   1750: iconst_0
    //   1751: imul
    //   1752: iconst_3
    //   1753: imul
    //   1754: i2d
    //   1755: dadd
    //   1756: invokevirtual m_22100_ : (D)V
    //   1759: aload #21
    //   1761: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1764: ldc_w 'LevelResistance'
    //   1767: aload_1
    //   1768: instanceof net/minecraft/world/entity/LivingEntity
    //   1771: ifeq -> 1806
    //   1774: aload_1
    //   1775: checkcast net/minecraft/world/entity/LivingEntity
    //   1778: astore #22
    //   1780: aload #22
    //   1782: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1785: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1788: ifeq -> 1806
    //   1791: aload #22
    //   1793: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1796: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1799: invokevirtual m_19564_ : ()I
    //   1802: i2d
    //   1803: goto -> 1807
    //   1806: dconst_0
    //   1807: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1810: aload #21
    //   1812: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1815: ldc_w 'OWNER_UUID'
    //   1818: aload_1
    //   1819: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   1822: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1825: aload #21
    //   1827: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1830: ldc_w 'friend_num'
    //   1833: aload_1
    //   1834: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1837: ldc_w 'friend_num'
    //   1840: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1843: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1846: aload #21
    //   1848: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1851: ldc_w 'friend_num_worker'
    //   1854: aload_1
    //   1855: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1858: ldc_w 'friend_num'
    //   1861: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1864: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1867: aload #21
    //   1869: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1872: ldc_w 'NameRanged_ranged'
    //   1875: aload_1
    //   1876: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1879: ldc_w 'NameRanged'
    //   1882: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1885: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1888: aload #21
    //   1890: astore #22
    //   1892: aload #22
    //   1894: aload_1
    //   1895: invokevirtual m_146908_ : ()F
    //   1898: invokevirtual m_146922_ : (F)V
    //   1901: aload #22
    //   1903: aload_1
    //   1904: invokevirtual m_146909_ : ()F
    //   1907: invokevirtual m_146926_ : (F)V
    //   1910: aload #22
    //   1912: aload #22
    //   1914: invokevirtual m_146908_ : ()F
    //   1917: invokevirtual m_5618_ : (F)V
    //   1920: aload #22
    //   1922: aload #22
    //   1924: invokevirtual m_146908_ : ()F
    //   1927: invokevirtual m_5616_ : (F)V
    //   1930: aload #22
    //   1932: aload #22
    //   1934: invokevirtual m_146908_ : ()F
    //   1937: putfield f_19859_ : F
    //   1940: aload #22
    //   1942: aload #22
    //   1944: invokevirtual m_146909_ : ()F
    //   1947: putfield f_19860_ : F
    //   1950: aload #22
    //   1952: instanceof net/minecraft/world/entity/LivingEntity
    //   1955: ifeq -> 1985
    //   1958: aload #22
    //   1960: checkcast net/minecraft/world/entity/LivingEntity
    //   1963: astore #23
    //   1965: aload #23
    //   1967: aload #23
    //   1969: invokevirtual m_146908_ : ()F
    //   1972: putfield f_20884_ : F
    //   1975: aload #23
    //   1977: aload #23
    //   1979: invokevirtual m_146908_ : ()F
    //   1982: putfield f_20886_ : F
    //   1985: aload #21
    //   1987: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1990: ldc_w 'Player'
    //   1993: aload_1
    //   1994: instanceof net/minecraft/world/entity/player/Player
    //   1997: ifne -> 2013
    //   2000: aload_1
    //   2001: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2004: ldc_w 'Player'
    //   2007: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2010: ifeq -> 2017
    //   2013: iconst_1
    //   2014: goto -> 2018
    //   2017: iconst_0
    //   2018: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2021: aload #21
    //   2023: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2026: ldc_w 'JujutsuSorcerer'
    //   2029: aload_1
    //   2030: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2033: ldc_w 'JujutsuSorcerer'
    //   2036: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2039: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2042: aload #21
    //   2044: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2047: ldc_w 'CurseUser'
    //   2050: aload_1
    //   2051: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2054: ldc_w 'CurseUser'
    //   2057: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2060: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2063: aload #21
    //   2065: instanceof net/mcreator/jujutsucraft/entity/Doll1Entity
    //   2068: ifeq -> 2093
    //   2071: aload #21
    //   2073: checkcast net/mcreator/jujutsucraft/entity/Doll1Entity
    //   2076: astore #22
    //   2078: aload #22
    //   2080: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   2083: getstatic net/mcreator/jujutsucraft/entity/Doll1Entity.DATA_move : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   2086: iconst_1
    //   2087: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   2090: invokevirtual m_135381_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;)V
    //   2093: aload #21
    //   2095: instanceof net/minecraft/world/entity/LivingEntity
    //   2098: ifeq -> 2146
    //   2101: aload #21
    //   2103: checkcast net/minecraft/world/entity/LivingEntity
    //   2106: astore #22
    //   2108: aload #22
    //   2110: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2113: invokevirtual m_5776_ : ()Z
    //   2116: ifne -> 2146
    //   2119: aload #22
    //   2121: new net/minecraft/world/effect/MobEffectInstance
    //   2124: dup
    //   2125: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   2128: invokevirtual get : ()Ljava/lang/Object;
    //   2131: checkcast net/minecraft/world/effect/MobEffect
    //   2134: bipush #50
    //   2136: iconst_0
    //   2137: iconst_0
    //   2138: iconst_0
    //   2139: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2142: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2145: pop
    //   2146: aload #21
    //   2148: instanceof net/minecraft/world/entity/LivingEntity
    //   2151: ifeq -> 2200
    //   2154: aload #21
    //   2156: checkcast net/minecraft/world/entity/LivingEntity
    //   2159: astore #22
    //   2161: aload #22
    //   2163: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2166: invokevirtual m_5776_ : ()Z
    //   2169: ifne -> 2200
    //   2172: aload #22
    //   2174: new net/minecraft/world/effect/MobEffectInstance
    //   2177: dup
    //   2178: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   2181: invokevirtual get : ()Ljava/lang/Object;
    //   2184: checkcast net/minecraft/world/effect/MobEffect
    //   2187: ldc_w 2147483647
    //   2190: iconst_0
    //   2191: iconst_0
    //   2192: iconst_0
    //   2193: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2196: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2199: pop
    //   2200: aload #21
    //   2202: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2205: ldc_w 'canFly'
    //   2208: iconst_1
    //   2209: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2212: aload #21
    //   2214: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2217: ldc 'skill'
    //   2219: ldc2_w 1706.0
    //   2222: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2225: aload #21
    //   2227: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2230: ldc 'cnt1'
    //   2232: ldc2_w 5.0
    //   2235: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2238: aload #21
    //   2240: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2243: ldc 'cnt6'
    //   2245: dconst_0
    //   2246: aload_1
    //   2247: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2250: ldc 'cnt6'
    //   2252: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2255: dadd
    //   2256: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2259: aload_1
    //   2260: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2263: ldc 'cnt6'
    //   2265: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2268: dconst_0
    //   2269: dcmpg
    //   2270: ifge -> 2326
    //   2273: aload #21
    //   2275: instanceof net/minecraft/world/entity/LivingEntity
    //   2278: ifeq -> 2326
    //   2281: aload #21
    //   2283: checkcast net/minecraft/world/entity/LivingEntity
    //   2286: astore #22
    //   2288: aload #22
    //   2290: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2293: invokevirtual m_5776_ : ()Z
    //   2296: ifne -> 2326
    //   2299: aload #22
    //   2301: new net/minecraft/world/effect/MobEffectInstance
    //   2304: dup
    //   2305: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.HIGH_SPEED : Lnet/minecraftforge/registries/RegistryObject;
    //   2308: invokevirtual get : ()Ljava/lang/Object;
    //   2311: checkcast net/minecraft/world/effect/MobEffect
    //   2314: bipush #100
    //   2316: iconst_0
    //   2317: iconst_0
    //   2318: iconst_0
    //   2319: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2322: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2325: pop
    //   2326: aload #20
    //   2328: aload #21
    //   2330: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   2333: pop
    //   2334: aload_1
    //   2335: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2338: ldc 'cnt7'
    //   2340: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2343: dconst_1
    //   2344: dcmpl
    //   2345: ifne -> 2559
    //   2348: aload_1
    //   2349: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2352: ldc 'PRESS_Z'
    //   2354: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2357: ifeq -> 2377
    //   2360: aload_1
    //   2361: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2364: ldc_w 'cnt8'
    //   2367: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2370: ldc2_w 20.0
    //   2373: dcmpg
    //   2374: iflt -> 2394
    //   2377: aload_1
    //   2378: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2381: ldc_w 'cnt8'
    //   2384: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2387: ldc2_w 5.0
    //   2390: dcmpg
    //   2391: ifge -> 2549
    //   2394: aload_1
    //   2395: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2398: ldc 'cnt1'
    //   2400: dconst_0
    //   2401: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2404: aload_1
    //   2405: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2408: ldc_w 'cnt8'
    //   2411: aload_1
    //   2412: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2415: ldc_w 'cnt8'
    //   2418: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2421: dconst_1
    //   2422: dadd
    //   2423: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2426: aload_1
    //   2427: instanceof net/minecraft/world/entity/player/Player
    //   2430: ifeq -> 2559
    //   2433: aload_1
    //   2434: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   2437: aconst_null
    //   2438: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   2441: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   2444: dup
    //   2445: invokespecial <init> : ()V
    //   2448: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2451: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   2454: getfield PlayerCursePowerChange : D
    //   2457: ldc2_w 5.0
    //   2460: dsub
    //   2461: dstore #20
    //   2463: aload_1
    //   2464: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   2467: aconst_null
    //   2468: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   2471: dload #20
    //   2473: aload_1
    //   2474: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   2479: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   2482: aload_1
    //   2483: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   2486: aconst_null
    //   2487: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   2490: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   2493: dup
    //   2494: invokespecial <init> : ()V
    //   2497: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2500: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   2503: getfield PlayerCursePower : D
    //   2506: aload_1
    //   2507: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   2510: aconst_null
    //   2511: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   2514: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   2517: dup
    //   2518: invokespecial <init> : ()V
    //   2521: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2524: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   2527: getfield PlayerCursePowerChange : D
    //   2530: dadd
    //   2531: dconst_0
    //   2532: dcmpg
    //   2533: ifgt -> 2559
    //   2536: aload_1
    //   2537: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2540: ldc 'skill'
    //   2542: dconst_0
    //   2543: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2546: goto -> 2559
    //   2549: aload_1
    //   2550: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2553: ldc 'skill'
    //   2555: dconst_0
    //   2556: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2559: aload_1
    //   2560: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2563: ldc 'cnt1'
    //   2565: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2568: ldc2_w 10.0
    //   2571: dcmpl
    //   2572: ifle -> 2585
    //   2575: aload_1
    //   2576: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2579: ldc 'skill'
    //   2581: dconst_0
    //   2582: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2585: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #30	-> 0
    //   #31	-> 4
    //   #32	-> 5
    //   #33	-> 7
    //   #34	-> 10
    //   #35	-> 13
    //   #36	-> 16
    //   #37	-> 19
    //   #38	-> 22
    //   #39	-> 25
    //   #40	-> 28
    //   #41	-> 31
    //   #42	-> 51
    //   #43	-> 79
    //   #44	-> 87
    //   #45	-> 112
    //   #46	-> 168
    //   #43	-> 196
    //   #47	-> 199
    //   #48	-> 209
    //   #49	-> 221
    //   #50	-> 256
    //   #51	-> 291
    //   #52	-> 324
    //   #53	-> 359
    //   #56	-> 369
    //   #57	-> 385
    //   #60	-> 395
    //   #61	-> 409
    //   #62	-> 436
    //   #64	-> 449
    //   #67	-> 461
    //   #68	-> 475
    //   #69	-> 499
    //   #70	-> 520
    //   #71	-> 544
    //   #72	-> 579
    //   #74	-> 594
    //   #75	-> 608
    //   #76	-> 621
    //   #77	-> 631
    //   #78	-> 657
    //   #79	-> 691
    //   #80	-> 717
    //   #81	-> 729
    //   #82	-> 739
    //   #83	-> 763
    //   #84	-> 783
    //   #85	-> 807
    //   #86	-> 842
    //   #87	-> 858
    //   #88	-> 880
    //   #89	-> 896
    //   #90	-> 908
    //   #91	-> 929
    //   #92	-> 946
    //   #93	-> 959
    //   #95	-> 986
    //   #97	-> 993
    //   #98	-> 1023
    //   #105	-> 1042
    //   #106	-> 1058
    //   #108	-> 1067
    //   #113	-> 1073
    //   #114	-> 1089
    //   #115	-> 1103
    //   #116	-> 1117
    //   #118	-> 1144
    //   #119	-> 1160
    //   #120	-> 1173
    //   #121	-> 1182
    //   #122	-> 1215
    //   #123	-> 1235
    //   #124	-> 1240
    //   #125	-> 1255
    //   #127	-> 1268
    //   #128	-> 1282
    //   #129	-> 1308
    //   #131	-> 1322
    //   #132	-> 1335
    //   #134	-> 1344
    //   #135	-> 1354
    //   #136	-> 1375
    //   #137	-> 1404
    //   #138	-> 1425
    //   #139	-> 1448
    //   #140	-> 1463
    //   #142	-> 1476
    //   #143	-> 1489
    //   #144	-> 1521
    //   #145	-> 1526
    //   #146	-> 1546
    //   #147	-> 1581
    //   #148	-> 1600
    //   #149	-> 1629
    //   #150	-> 1637
    //   #151	-> 1682
    //   #152	-> 1706
    //   #153	-> 1750
    //   #149	-> 1756
    //   #154	-> 1759
    //   #155	-> 1810
    //   #156	-> 1825
    //   #157	-> 1846
    //   #158	-> 1867
    //   #160	-> 1888
    //   #161	-> 1892
    //   #162	-> 1901
    //   #163	-> 1910
    //   #164	-> 1920
    //   #165	-> 1930
    //   #166	-> 1940
    //   #167	-> 1950
    //   #168	-> 1965
    //   #169	-> 1975
    //   #172	-> 1985
    //   #173	-> 2021
    //   #174	-> 2042
    //   #175	-> 2063
    //   #176	-> 2078
    //   #177	-> 2093
    //   #178	-> 2119
    //   #179	-> 2146
    //   #180	-> 2172
    //   #181	-> 2200
    //   #182	-> 2212
    //   #183	-> 2225
    //   #184	-> 2238
    //   #185	-> 2259
    //   #186	-> 2273
    //   #187	-> 2299
    //   #189	-> 2326
    //   #192	-> 2334
    //   #193	-> 2348
    //   #194	-> 2394
    //   #195	-> 2404
    //   #196	-> 2426
    //   #198	-> 2433
    //   #199	-> 2463
    //   #204	-> 2482
    //   #205	-> 2511
    //   #206	-> 2536
    //   #210	-> 2549
    //   #214	-> 2559
    //   #215	-> 2575
    //   #217	-> 2585
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   64	8	20	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   100	8	21	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   125	8	22	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   150	8	21	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   181	8	21	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   234	8	21	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   269	8	22	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   304	8	23	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   337	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   488	32	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   533	46	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   752	31	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   796	46	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   921	25	20	_level	Lnet/minecraft/world/level/Level;
    //   959	27	20	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1023	19	20	_setval	D
    //   1173	9	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1195	40	20	_livingEntity66	Lnet/minecraft/world/entity/LivingEntity;
    //   1561	39	22	_livingEntity84	Lnet/minecraft/world/entity/LivingEntity;
    //   1652	28	23	_livingEntity86	Lnet/minecraft/world/entity/LivingEntity;
    //   1719	25	25	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1695	55	24	_livEnt87	Lnet/minecraft/world/entity/LivingEntity;
    //   1615	144	22	_livingEntity90	Lnet/minecraft/world/entity/LivingEntity;
    //   1780	26	22	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1965	20	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1892	93	22	_ent	Lnet/minecraft/world/entity/Entity;
    //   2078	15	22	_datEntSetI	Lnet/mcreator/jujutsucraft/entity/Doll1Entity;
    //   2108	38	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2161	39	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2288	38	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1521	813	21	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1489	845	20	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   2463	19	20	_setval	D
    //   0	2586	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2586	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	2579	2	CNT6	D
    //   10	2576	4	distance	D
    //   13	2573	6	size	D
    //   16	2570	8	picth	D
    //   19	2567	10	x_pos	D
    //   22	2564	12	y_pos	D
    //   25	2561	14	z_pos	D
    //   28	2558	16	pitch	D
    //   31	2555	18	yaw	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\DollTackleProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */