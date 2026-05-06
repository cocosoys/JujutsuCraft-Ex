package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class TechniqueFistProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: iconst_0
    //   6: istore_2
    //   7: dconst_0
    //   8: dstore_3
    //   9: dconst_0
    //   10: dstore #5
    //   12: dconst_0
    //   13: dstore #7
    //   15: dconst_0
    //   16: dstore #9
    //   18: dconst_0
    //   19: dstore #11
    //   21: dconst_0
    //   22: dstore #13
    //   24: dconst_0
    //   25: dstore #15
    //   27: dconst_0
    //   28: dstore #17
    //   30: aload_1
    //   31: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   34: ldc 'cnt2'
    //   36: aload_1
    //   37: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   40: ldc 'cnt2'
    //   42: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   45: dconst_1
    //   46: dadd
    //   47: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   50: aload_1
    //   51: fconst_0
    //   52: putfield f_19789_ : F
    //   55: dconst_1
    //   56: aload_1
    //   57: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   60: ldc 'cnt6'
    //   62: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   65: ldc2_w 0.2
    //   68: dmul
    //   69: dadd
    //   70: dstore #17
    //   72: aload_1
    //   73: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   76: ldc 'cnt1'
    //   78: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   81: dconst_0
    //   82: dcmpl
    //   83: ifne -> 938
    //   86: aload_1
    //   87: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   90: ldc 'cnt2'
    //   92: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   95: dconst_1
    //   96: dcmpg
    //   97: ifgt -> 650
    //   100: aload_1
    //   101: instanceof net/minecraft/world/entity/LivingEntity
    //   104: ifeq -> 144
    //   107: aload_1
    //   108: checkcast net/minecraft/world/entity/LivingEntity
    //   111: astore #19
    //   113: aload #19
    //   115: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   118: invokevirtual m_5776_ : ()Z
    //   121: ifne -> 144
    //   124: aload #19
    //   126: new net/minecraft/world/effect/MobEffectInstance
    //   129: dup
    //   130: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   133: iconst_5
    //   134: iconst_4
    //   135: iconst_0
    //   136: iconst_0
    //   137: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   140: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   143: pop
    //   144: aload_1
    //   145: instanceof net/minecraft/world/entity/LivingEntity
    //   148: ifeq -> 203
    //   151: aload_1
    //   152: checkcast net/minecraft/world/entity/LivingEntity
    //   155: astore #19
    //   157: aload #19
    //   159: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   162: invokevirtual m_5776_ : ()Z
    //   165: ifne -> 203
    //   168: aload #19
    //   170: new net/minecraft/world/effect/MobEffectInstance
    //   173: dup
    //   174: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   177: invokevirtual get : ()Ljava/lang/Object;
    //   180: checkcast net/minecraft/world/effect/MobEffect
    //   183: aload_1
    //   184: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   187: ldc 'COOLDOWN_TICKS'
    //   189: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   192: d2i
    //   193: iconst_0
    //   194: iconst_0
    //   195: iconst_0
    //   196: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   199: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   202: pop
    //   203: aload_1
    //   204: instanceof net/minecraft/world/entity/Mob
    //   207: ifeq -> 224
    //   210: aload_1
    //   211: checkcast net/minecraft/world/entity/Mob
    //   214: astore #19
    //   216: aload #19
    //   218: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   221: goto -> 225
    //   224: aconst_null
    //   225: instanceof net/minecraft/world/entity/LivingEntity
    //   228: ifeq -> 426
    //   231: aload_1
    //   232: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   235: ldc 'PRESS_Z'
    //   237: iconst_0
    //   238: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   241: aload_1
    //   242: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   245: ldc2_w 8.0
    //   248: dcmpl
    //   249: ifle -> 400
    //   252: aload_1
    //   253: instanceof net/minecraft/world/entity/Mob
    //   256: ifeq -> 273
    //   259: aload_1
    //   260: checkcast net/minecraft/world/entity/Mob
    //   263: astore #20
    //   265: aload #20
    //   267: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   270: goto -> 274
    //   273: aconst_null
    //   274: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   277: ldc 'skill'
    //   279: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   282: dconst_0
    //   283: dcmpl
    //   284: ifeq -> 390
    //   287: aload_1
    //   288: instanceof net/minecraft/world/entity/Mob
    //   291: ifeq -> 308
    //   294: aload_1
    //   295: checkcast net/minecraft/world/entity/Mob
    //   298: astore #21
    //   300: aload #21
    //   302: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   305: goto -> 309
    //   308: aconst_null
    //   309: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   312: ldc 'skill'
    //   314: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   317: dconst_0
    //   318: dcmpl
    //   319: ifeq -> 355
    //   322: aload_1
    //   323: instanceof net/minecraft/world/entity/Mob
    //   326: ifeq -> 343
    //   329: aload_1
    //   330: checkcast net/minecraft/world/entity/Mob
    //   333: astore #22
    //   335: aload #22
    //   337: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   340: goto -> 344
    //   343: aconst_null
    //   344: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   347: ldc 'attack'
    //   349: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   352: ifne -> 390
    //   355: aload_1
    //   356: instanceof net/minecraft/world/entity/Mob
    //   359: ifeq -> 376
    //   362: aload_1
    //   363: checkcast net/minecraft/world/entity/Mob
    //   366: astore #23
    //   368: aload #23
    //   370: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   373: goto -> 377
    //   376: aconst_null
    //   377: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   380: ldc 'Damage'
    //   382: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   385: dconst_0
    //   386: dcmpl
    //   387: ifne -> 400
    //   390: aload_1
    //   391: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   394: ldc 'PRESS_Z'
    //   396: iconst_1
    //   397: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   400: aload_1
    //   401: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   404: ldc 'cnt6'
    //   406: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   409: ldc2_w 5.0
    //   412: dcmpl
    //   413: iflt -> 426
    //   416: aload_1
    //   417: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   420: ldc 'PRESS_Z'
    //   422: iconst_0
    //   423: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   426: aload_1
    //   427: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   430: ldc 'PRESS_Z'
    //   432: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   435: ifeq -> 617
    //   438: aload_1
    //   439: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   442: ldc 'cnt2'
    //   444: aload_1
    //   445: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   448: ldc 'cnt2'
    //   450: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   453: dconst_0
    //   454: invokestatic min : (DD)D
    //   457: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   460: aload_1
    //   461: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   464: ldc 'cnt6'
    //   466: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   469: ldc2_w 5.0
    //   472: dcmpg
    //   473: ifge -> 617
    //   476: aload_1
    //   477: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   480: ldc 'cnt6'
    //   482: aload_1
    //   483: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   486: ldc 'cnt6'
    //   488: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   491: ldc2_w 0.1
    //   494: dadd
    //   495: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   498: aload_1
    //   499: instanceof net/minecraft/world/entity/player/Player
    //   502: ifeq -> 552
    //   505: aload_1
    //   506: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   509: aconst_null
    //   510: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   513: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   516: dup
    //   517: invokespecial <init> : ()V
    //   520: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   523: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   526: getfield PlayerCursePowerChange : D
    //   529: dconst_1
    //   530: dsub
    //   531: dstore #19
    //   533: aload_1
    //   534: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   537: aconst_null
    //   538: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   541: dload #19
    //   543: aload_1
    //   544: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   549: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   552: aload_1
    //   553: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   556: ldc 'cnt6'
    //   558: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   561: ldc2_w 5.0
    //   564: dcmpl
    //   565: iflt -> 617
    //   568: aload_1
    //   569: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   572: ldc 'cnt6'
    //   574: ldc2_w 5.0
    //   577: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   580: aload_0
    //   581: instanceof net/minecraft/world/level/Level
    //   584: ifeq -> 617
    //   587: aload_0
    //   588: checkcast net/minecraft/world/level/Level
    //   591: astore #19
    //   593: aload #19
    //   595: invokevirtual m_5776_ : ()Z
    //   598: ifne -> 617
    //   601: aload #19
    //   603: aconst_null
    //   604: dload_3
    //   605: dload #5
    //   607: dload #7
    //   609: fconst_0
    //   610: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
    //   613: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
    //   616: pop
    //   617: aload_1
    //   618: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   621: ldc 'cnt6'
    //   623: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   626: ldc2_w 5.0
    //   629: dcmpl
    //   630: iflt -> 644
    //   633: aload_0
    //   634: aload_1
    //   635: ldc2_w 10.0
    //   638: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   641: goto -> 650
    //   644: aload_0
    //   645: aload_1
    //   646: dconst_0
    //   647: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   650: aload_1
    //   651: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   654: ldc 'cnt2'
    //   656: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   659: dconst_1
    //   660: dcmpl
    //   661: iflt -> 2256
    //   664: aload_1
    //   665: instanceof net/minecraft/world/entity/Mob
    //   668: ifeq -> 685
    //   671: aload_1
    //   672: checkcast net/minecraft/world/entity/Mob
    //   675: astore #19
    //   677: aload #19
    //   679: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   682: goto -> 686
    //   685: aconst_null
    //   686: instanceof net/minecraft/world/entity/LivingEntity
    //   689: ifeq -> 840
    //   692: aload_1
    //   693: instanceof net/minecraft/world/entity/Mob
    //   696: ifeq -> 713
    //   699: aload_1
    //   700: checkcast net/minecraft/world/entity/Mob
    //   703: astore #20
    //   705: aload #20
    //   707: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   710: goto -> 714
    //   713: aconst_null
    //   714: invokevirtual m_20185_ : ()D
    //   717: dstore_3
    //   718: aload_1
    //   719: instanceof net/minecraft/world/entity/Mob
    //   722: ifeq -> 739
    //   725: aload_1
    //   726: checkcast net/minecraft/world/entity/Mob
    //   729: astore #21
    //   731: aload #21
    //   733: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   736: goto -> 740
    //   739: aconst_null
    //   740: invokevirtual m_20186_ : ()D
    //   743: aload_1
    //   744: instanceof net/minecraft/world/entity/Mob
    //   747: ifeq -> 764
    //   750: aload_1
    //   751: checkcast net/minecraft/world/entity/Mob
    //   754: astore #20
    //   756: aload #20
    //   758: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   761: goto -> 765
    //   764: aconst_null
    //   765: invokevirtual m_20206_ : ()F
    //   768: f2d
    //   769: ldc2_w 0.5
    //   772: dmul
    //   773: dadd
    //   774: dstore #5
    //   776: aload_1
    //   777: instanceof net/minecraft/world/entity/Mob
    //   780: ifeq -> 797
    //   783: aload_1
    //   784: checkcast net/minecraft/world/entity/Mob
    //   787: astore #20
    //   789: aload #20
    //   791: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   794: goto -> 798
    //   797: aconst_null
    //   798: invokevirtual m_20189_ : ()D
    //   801: dstore #7
    //   803: dload_3
    //   804: dload #5
    //   806: dload #7
    //   808: aload_1
    //   809: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   812: aload_1
    //   813: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   816: ldc 'yaw'
    //   818: aload_1
    //   819: invokevirtual m_146908_ : ()F
    //   822: f2d
    //   823: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   826: aload_1
    //   827: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   830: ldc 'pitch'
    //   832: aload_1
    //   833: invokevirtual m_146909_ : ()F
    //   836: f2d
    //   837: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   840: aload_1
    //   841: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   844: ldc 'cnt3'
    //   846: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   849: dconst_0
    //   850: dcmpl
    //   851: ifne -> 895
    //   854: aload_1
    //   855: new net/minecraft/world/phys/Vec3
    //   858: dup
    //   859: aload_1
    //   860: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   863: invokevirtual m_7096_ : ()D
    //   866: ldc2_w 1.75
    //   869: aload_1
    //   870: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   873: invokevirtual m_7094_ : ()D
    //   876: invokespecial <init> : (DDD)V
    //   879: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   882: aload_1
    //   883: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   886: ldc 'cnt3'
    //   888: dconst_1
    //   889: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   892: goto -> 2256
    //   895: aload_1
    //   896: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   899: invokevirtual m_7098_ : ()D
    //   902: ldc2_w 0.1
    //   905: dcmpg
    //   906: iflt -> 925
    //   909: aload_1
    //   910: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   913: ldc 'cnt2'
    //   915: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   918: ldc2_w 30.0
    //   921: dcmpl
    //   922: ifle -> 2256
    //   925: aload_1
    //   926: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   929: ldc 'cnt1'
    //   931: dconst_1
    //   932: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   935: goto -> 2256
    //   938: aload_1
    //   939: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   942: ldc 'cnt1'
    //   944: aload_1
    //   945: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   948: ldc 'cnt1'
    //   950: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   953: dconst_1
    //   954: dadd
    //   955: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   958: aload_1
    //   959: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   962: ldc 'cnt1'
    //   964: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   967: ldc2_w 30.0
    //   970: dload #17
    //   972: dmul
    //   973: dcmpg
    //   974: ifge -> 2206
    //   977: aload_1
    //   978: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   981: ldc 'cnt1'
    //   983: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   986: ldc2_w 5.0
    //   989: dcmpl
    //   990: ifne -> 1124
    //   993: aload_1
    //   994: instanceof net/minecraft/world/entity/LivingEntity
    //   997: ifeq -> 1015
    //   1000: aload_1
    //   1001: checkcast net/minecraft/world/entity/LivingEntity
    //   1004: astore #19
    //   1006: aload #19
    //   1008: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1011: iconst_1
    //   1012: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   1015: aload_1
    //   1016: instanceof net/minecraft/world/entity/LivingEntity
    //   1019: ifeq -> 1068
    //   1022: aload_1
    //   1023: checkcast net/minecraft/world/entity/LivingEntity
    //   1026: astore #19
    //   1028: aload #19
    //   1030: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1033: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1036: invokevirtual get : ()Ljava/lang/Object;
    //   1039: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1042: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1045: ifeq -> 1068
    //   1048: aload #19
    //   1050: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1053: invokevirtual get : ()Ljava/lang/Object;
    //   1056: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1059: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1062: ldc2_w 4.0
    //   1065: invokevirtual m_22100_ : (D)V
    //   1068: aload_1
    //   1069: instanceof net/minecraft/world/entity/LivingEntity
    //   1072: ifeq -> 1119
    //   1075: aload_1
    //   1076: checkcast net/minecraft/world/entity/LivingEntity
    //   1079: astore #19
    //   1081: aload #19
    //   1083: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1086: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1089: invokevirtual get : ()Ljava/lang/Object;
    //   1092: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1095: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1098: ifeq -> 1119
    //   1101: aload #19
    //   1103: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_2 : Lnet/minecraftforge/registries/RegistryObject;
    //   1106: invokevirtual get : ()Ljava/lang/Object;
    //   1109: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1112: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1115: dconst_0
    //   1116: invokevirtual m_22100_ : (D)V
    //   1119: aload_0
    //   1120: aload_1
    //   1121: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1124: aload_1
    //   1125: instanceof net/minecraft/world/entity/Mob
    //   1128: ifeq -> 1145
    //   1131: aload_1
    //   1132: checkcast net/minecraft/world/entity/Mob
    //   1135: astore #19
    //   1137: aload #19
    //   1139: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   1142: goto -> 1146
    //   1145: aconst_null
    //   1146: instanceof net/minecraft/world/entity/LivingEntity
    //   1149: ifeq -> 1260
    //   1152: aload_1
    //   1153: astore #20
    //   1155: aload #20
    //   1157: aload_1
    //   1158: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1161: ldc 'yaw'
    //   1163: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1166: d2f
    //   1167: invokevirtual m_146922_ : (F)V
    //   1170: aload #20
    //   1172: aload_1
    //   1173: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1176: ldc 'pitch'
    //   1178: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1181: d2f
    //   1182: invokevirtual m_146926_ : (F)V
    //   1185: aload #20
    //   1187: aload #20
    //   1189: invokevirtual m_146908_ : ()F
    //   1192: invokevirtual m_5618_ : (F)V
    //   1195: aload #20
    //   1197: aload #20
    //   1199: invokevirtual m_146908_ : ()F
    //   1202: invokevirtual m_5616_ : (F)V
    //   1205: aload #20
    //   1207: aload #20
    //   1209: invokevirtual m_146908_ : ()F
    //   1212: putfield f_19859_ : F
    //   1215: aload #20
    //   1217: aload #20
    //   1219: invokevirtual m_146909_ : ()F
    //   1222: putfield f_19860_ : F
    //   1225: aload #20
    //   1227: instanceof net/minecraft/world/entity/LivingEntity
    //   1230: ifeq -> 1260
    //   1233: aload #20
    //   1235: checkcast net/minecraft/world/entity/LivingEntity
    //   1238: astore #21
    //   1240: aload #21
    //   1242: aload #21
    //   1244: invokevirtual m_146908_ : ()F
    //   1247: putfield f_20884_ : F
    //   1250: aload #21
    //   1252: aload #21
    //   1254: invokevirtual m_146908_ : ()F
    //   1257: putfield f_20886_ : F
    //   1260: aload_1
    //   1261: invokevirtual m_146908_ : ()F
    //   1264: f2d
    //   1265: dstore #15
    //   1267: aload_1
    //   1268: invokevirtual m_146909_ : ()F
    //   1271: f2d
    //   1272: dstore #13
    //   1274: aload_1
    //   1275: astore #19
    //   1277: aload #19
    //   1279: dload #15
    //   1281: d2f
    //   1282: invokevirtual m_146922_ : (F)V
    //   1285: aload #19
    //   1287: dload #13
    //   1289: ldc2_w 67.5
    //   1292: invokestatic max : (DD)D
    //   1295: d2f
    //   1296: invokevirtual m_146926_ : (F)V
    //   1299: aload #19
    //   1301: aload #19
    //   1303: invokevirtual m_146908_ : ()F
    //   1306: invokevirtual m_5618_ : (F)V
    //   1309: aload #19
    //   1311: aload #19
    //   1313: invokevirtual m_146908_ : ()F
    //   1316: invokevirtual m_5616_ : (F)V
    //   1319: aload #19
    //   1321: aload #19
    //   1323: invokevirtual m_146908_ : ()F
    //   1326: putfield f_19859_ : F
    //   1329: aload #19
    //   1331: aload #19
    //   1333: invokevirtual m_146909_ : ()F
    //   1336: putfield f_19860_ : F
    //   1339: aload #19
    //   1341: instanceof net/minecraft/world/entity/LivingEntity
    //   1344: ifeq -> 1374
    //   1347: aload #19
    //   1349: checkcast net/minecraft/world/entity/LivingEntity
    //   1352: astore #20
    //   1354: aload #20
    //   1356: aload #20
    //   1358: invokevirtual m_146908_ : ()F
    //   1361: putfield f_20884_ : F
    //   1364: aload #20
    //   1366: aload #20
    //   1368: invokevirtual m_146908_ : ()F
    //   1371: putfield f_20886_ : F
    //   1374: aload_1
    //   1375: new net/minecraft/world/phys/Vec3
    //   1378: dup
    //   1379: aload_1
    //   1380: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1383: invokevirtual m_7096_ : ()D
    //   1386: dconst_0
    //   1387: aload_1
    //   1388: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1391: invokevirtual m_7094_ : ()D
    //   1394: invokespecial <init> : (DDD)V
    //   1397: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   1400: bipush #40
    //   1402: aload_1
    //   1403: instanceof net/minecraft/world/entity/LivingEntity
    //   1406: ifeq -> 1440
    //   1409: aload_1
    //   1410: checkcast net/minecraft/world/entity/LivingEntity
    //   1413: astore #19
    //   1415: aload #19
    //   1417: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1420: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1423: ifeq -> 1440
    //   1426: aload #19
    //   1428: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1431: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1434: invokevirtual m_19564_ : ()I
    //   1437: goto -> 1441
    //   1440: iconst_0
    //   1441: bipush #8
    //   1443: imul
    //   1444: iadd
    //   1445: i2d
    //   1446: dstore #9
    //   1448: aload_1
    //   1449: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1452: ldc_w 'x_pos'
    //   1455: invokestatic random : ()D
    //   1458: ldc2_w 0.5
    //   1461: dsub
    //   1462: ldc2_w 16.0
    //   1465: dmul
    //   1466: dload #17
    //   1468: dmul
    //   1469: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1472: aload_1
    //   1473: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1476: ldc_w 'y_pos'
    //   1479: invokestatic random : ()D
    //   1482: ldc2_w 2.0
    //   1485: dmul
    //   1486: dload #17
    //   1488: dmul
    //   1489: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1492: aload_1
    //   1493: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1496: ldc_w 'z_pos'
    //   1499: invokestatic random : ()D
    //   1502: ldc2_w 0.5
    //   1505: dsub
    //   1506: ldc2_w 16.0
    //   1509: dmul
    //   1510: dload #17
    //   1512: dmul
    //   1513: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1516: aload_1
    //   1517: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1520: new net/minecraft/world/level/ClipContext
    //   1523: dup
    //   1524: aload_1
    //   1525: fconst_1
    //   1526: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1529: aload_1
    //   1530: fconst_1
    //   1531: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1534: aload_1
    //   1535: fconst_1
    //   1536: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1539: ldc2_w -6.0
    //   1542: dload #17
    //   1544: dmul
    //   1545: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1548: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1551: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1554: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1557: aload_1
    //   1558: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1561: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1564: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1567: invokevirtual m_123341_ : ()I
    //   1570: i2d
    //   1571: aload_1
    //   1572: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1575: ldc_w 'x_pos'
    //   1578: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1581: dadd
    //   1582: dstore_3
    //   1583: aload_1
    //   1584: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1587: new net/minecraft/world/level/ClipContext
    //   1590: dup
    //   1591: aload_1
    //   1592: fconst_1
    //   1593: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1596: aload_1
    //   1597: fconst_1
    //   1598: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1601: aload_1
    //   1602: fconst_1
    //   1603: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1606: ldc2_w -6.0
    //   1609: dload #17
    //   1611: dmul
    //   1612: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1615: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1618: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1621: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1624: aload_1
    //   1625: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1628: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1631: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1634: invokevirtual m_123342_ : ()I
    //   1637: i2d
    //   1638: aload_1
    //   1639: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1642: ldc_w 'y_pos'
    //   1645: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1648: dadd
    //   1649: dstore #5
    //   1651: aload_1
    //   1652: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1655: new net/minecraft/world/level/ClipContext
    //   1658: dup
    //   1659: aload_1
    //   1660: fconst_1
    //   1661: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1664: aload_1
    //   1665: fconst_1
    //   1666: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1669: aload_1
    //   1670: fconst_1
    //   1671: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1674: ldc2_w -6.0
    //   1677: dload #17
    //   1679: dmul
    //   1680: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1683: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1686: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1689: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1692: aload_1
    //   1693: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1696: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1699: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1702: invokevirtual m_123343_ : ()I
    //   1705: i2d
    //   1706: aload_1
    //   1707: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1710: ldc_w 'z_pos'
    //   1713: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1716: dadd
    //   1717: dstore #7
    //   1719: aload_0
    //   1720: instanceof net/minecraft/server/level/ServerLevel
    //   1723: ifeq -> 2109
    //   1726: aload_0
    //   1727: checkcast net/minecraft/server/level/ServerLevel
    //   1730: astore #19
    //   1732: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.FIST : Lnet/minecraftforge/registries/RegistryObject;
    //   1735: invokevirtual get : ()Ljava/lang/Object;
    //   1738: checkcast net/minecraft/world/entity/EntityType
    //   1741: aload #19
    //   1743: aconst_null
    //   1744: aconst_null
    //   1745: dload_3
    //   1746: dload #5
    //   1748: dload #7
    //   1750: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1753: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1756: iconst_0
    //   1757: iconst_0
    //   1758: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1761: astore #20
    //   1763: aload #20
    //   1765: ifnull -> 2109
    //   1768: aload #20
    //   1770: aload_0
    //   1771: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1776: invokeinterface m_188501_ : ()F
    //   1781: ldc_w 360.0
    //   1784: fmul
    //   1785: invokevirtual m_146922_ : (F)V
    //   1788: aload_1
    //   1789: aload #20
    //   1791: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1794: aload #20
    //   1796: astore #21
    //   1798: aload #21
    //   1800: aload_1
    //   1801: invokevirtual m_146908_ : ()F
    //   1804: invokevirtual m_146922_ : (F)V
    //   1807: aload #21
    //   1809: aload_1
    //   1810: invokevirtual m_146909_ : ()F
    //   1813: invokevirtual m_146926_ : (F)V
    //   1816: aload #21
    //   1818: aload #21
    //   1820: invokevirtual m_146908_ : ()F
    //   1823: invokevirtual m_5618_ : (F)V
    //   1826: aload #21
    //   1828: aload #21
    //   1830: invokevirtual m_146908_ : ()F
    //   1833: invokevirtual m_5616_ : (F)V
    //   1836: aload #21
    //   1838: aload #21
    //   1840: invokevirtual m_146908_ : ()F
    //   1843: putfield f_19859_ : F
    //   1846: aload #21
    //   1848: aload #21
    //   1850: invokevirtual m_146909_ : ()F
    //   1853: putfield f_19860_ : F
    //   1856: aload #21
    //   1858: instanceof net/minecraft/world/entity/LivingEntity
    //   1861: ifeq -> 1891
    //   1864: aload #21
    //   1866: checkcast net/minecraft/world/entity/LivingEntity
    //   1869: astore #22
    //   1871: aload #22
    //   1873: aload #22
    //   1875: invokevirtual m_146908_ : ()F
    //   1878: putfield f_20884_ : F
    //   1881: aload #22
    //   1883: aload #22
    //   1885: invokevirtual m_146908_ : ()F
    //   1888: putfield f_20886_ : F
    //   1891: aload #20
    //   1893: instanceof net/minecraft/world/entity/LivingEntity
    //   1896: ifeq -> 1933
    //   1899: aload #20
    //   1901: checkcast net/minecraft/world/entity/LivingEntity
    //   1904: astore #21
    //   1906: aload #21
    //   1908: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1911: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1914: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1917: ifeq -> 1933
    //   1920: aload #21
    //   1922: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1925: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1928: dload #9
    //   1930: invokevirtual m_22100_ : (D)V
    //   1933: aload #20
    //   1935: instanceof net/minecraft/world/entity/LivingEntity
    //   1938: ifeq -> 1956
    //   1941: aload #20
    //   1943: checkcast net/minecraft/world/entity/LivingEntity
    //   1946: astore #21
    //   1948: aload #21
    //   1950: dload #9
    //   1952: d2f
    //   1953: invokevirtual m_21153_ : (F)V
    //   1956: aload #20
    //   1958: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1961: ldc 'cnt6'
    //   1963: ldc2_w 2.5
    //   1966: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1969: aload #20
    //   1971: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1974: ldc_w 'x_pos'
    //   1977: aload_1
    //   1978: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1981: ldc_w 'x_pos'
    //   1984: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1987: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1990: aload #20
    //   1992: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1995: ldc_w 'y_pos'
    //   1998: aload_1
    //   1999: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2002: ldc_w 'y_pos'
    //   2005: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2008: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2011: aload #20
    //   2013: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2016: ldc_w 'z_pos'
    //   2019: aload_1
    //   2020: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2023: ldc_w 'z_pos'
    //   2026: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2029: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2032: aload #20
    //   2034: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2037: ldc_w 'speed'
    //   2040: ldc2_w 0.5
    //   2043: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2046: aload #20
    //   2048: instanceof net/minecraft/world/entity/LivingEntity
    //   2051: ifeq -> 2101
    //   2054: aload #20
    //   2056: checkcast net/minecraft/world/entity/LivingEntity
    //   2059: astore #21
    //   2061: aload #21
    //   2063: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   2066: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   2069: invokevirtual get : ()Ljava/lang/Object;
    //   2072: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2075: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   2078: ifeq -> 2101
    //   2081: aload #21
    //   2083: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   2086: invokevirtual get : ()Ljava/lang/Object;
    //   2089: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2092: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2095: ldc2_w 2.5
    //   2098: invokevirtual m_22100_ : (D)V
    //   2101: aload #19
    //   2103: aload #20
    //   2105: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   2108: pop
    //   2109: aload_1
    //   2110: astore #19
    //   2112: aload #19
    //   2114: dload #15
    //   2116: d2f
    //   2117: invokevirtual m_146922_ : (F)V
    //   2120: aload #19
    //   2122: dload #13
    //   2124: d2f
    //   2125: invokevirtual m_146926_ : (F)V
    //   2128: aload #19
    //   2130: aload #19
    //   2132: invokevirtual m_146908_ : ()F
    //   2135: invokevirtual m_5618_ : (F)V
    //   2138: aload #19
    //   2140: aload #19
    //   2142: invokevirtual m_146908_ : ()F
    //   2145: invokevirtual m_5616_ : (F)V
    //   2148: aload #19
    //   2150: aload #19
    //   2152: invokevirtual m_146908_ : ()F
    //   2155: putfield f_19859_ : F
    //   2158: aload #19
    //   2160: aload #19
    //   2162: invokevirtual m_146909_ : ()F
    //   2165: putfield f_19860_ : F
    //   2168: aload #19
    //   2170: instanceof net/minecraft/world/entity/LivingEntity
    //   2173: ifeq -> 2203
    //   2176: aload #19
    //   2178: checkcast net/minecraft/world/entity/LivingEntity
    //   2181: astore #20
    //   2183: aload #20
    //   2185: aload #20
    //   2187: invokevirtual m_146908_ : ()F
    //   2190: putfield f_20884_ : F
    //   2193: aload #20
    //   2195: aload #20
    //   2197: invokevirtual m_146908_ : ()F
    //   2200: putfield f_20886_ : F
    //   2203: goto -> 2256
    //   2206: aload_1
    //   2207: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2210: ldc 'cnt1'
    //   2212: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2215: ldc2_w 30.0
    //   2218: dload #17
    //   2220: dmul
    //   2221: ldc2_w 30.0
    //   2224: dadd
    //   2225: dcmpl
    //   2226: ifle -> 2239
    //   2229: aload_1
    //   2230: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2233: ldc 'skill'
    //   2235: dconst_0
    //   2236: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2239: aload_1
    //   2240: invokevirtual m_20096_ : ()Z
    //   2243: ifeq -> 2256
    //   2246: aload_1
    //   2247: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2250: ldc 'skill'
    //   2252: dconst_0
    //   2253: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2256: return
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
    //   #38	-> 50
    //   #39	-> 55
    //   #40	-> 72
    //   #41	-> 86
    //   #42	-> 100
    //   #43	-> 124
    //   #44	-> 144
    //   #45	-> 168
    //   #46	-> 203
    //   #47	-> 231
    //   #48	-> 241
    //   #49	-> 252
    //   #50	-> 287
    //   #51	-> 322
    //   #52	-> 355
    //   #53	-> 390
    //   #56	-> 400
    //   #57	-> 416
    //   #60	-> 426
    //   #61	-> 438
    //   #62	-> 460
    //   #63	-> 476
    //   #64	-> 498
    //   #66	-> 505
    //   #67	-> 533
    //   #73	-> 552
    //   #74	-> 568
    //   #75	-> 580
    //   #76	-> 601
    //   #80	-> 617
    //   #81	-> 633
    //   #83	-> 644
    //   #86	-> 650
    //   #87	-> 664
    //   #88	-> 692
    //   #89	-> 718
    //   #90	-> 776
    //   #91	-> 803
    //   #92	-> 812
    //   #93	-> 826
    //   #95	-> 840
    //   #96	-> 854
    //   #97	-> 882
    //   #99	-> 895
    //   #100	-> 925
    //   #105	-> 938
    //   #106	-> 958
    //   #107	-> 977
    //   #108	-> 993
    //   #109	-> 1006
    //   #110	-> 1015
    //   #111	-> 1048
    //   #112	-> 1068
    //   #113	-> 1101
    //   #114	-> 1119
    //   #116	-> 1124
    //   #118	-> 1152
    //   #119	-> 1155
    //   #120	-> 1170
    //   #121	-> 1185
    //   #122	-> 1195
    //   #123	-> 1205
    //   #124	-> 1215
    //   #125	-> 1225
    //   #126	-> 1240
    //   #127	-> 1250
    //   #131	-> 1260
    //   #132	-> 1267
    //   #134	-> 1274
    //   #135	-> 1277
    //   #136	-> 1285
    //   #137	-> 1299
    //   #138	-> 1309
    //   #139	-> 1319
    //   #140	-> 1329
    //   #141	-> 1339
    //   #142	-> 1354
    //   #143	-> 1364
    //   #147	-> 1374
    //   #148	-> 1400
    //   #149	-> 1448
    //   #150	-> 1472
    //   #151	-> 1492
    //   #152	-> 1516
    //   #153	-> 1572
    //   #154	-> 1583
    //   #155	-> 1639
    //   #156	-> 1651
    //   #157	-> 1707
    //   #158	-> 1719
    //   #159	-> 1732
    //   #160	-> 1763
    //   #161	-> 1768
    //   #162	-> 1788
    //   #164	-> 1794
    //   #165	-> 1798
    //   #166	-> 1807
    //   #167	-> 1816
    //   #168	-> 1826
    //   #169	-> 1836
    //   #170	-> 1846
    //   #171	-> 1856
    //   #172	-> 1871
    //   #173	-> 1881
    //   #176	-> 1891
    //   #177	-> 1920
    //   #178	-> 1933
    //   #179	-> 1948
    //   #180	-> 1956
    //   #181	-> 1969
    //   #182	-> 1990
    //   #183	-> 2011
    //   #184	-> 2032
    //   #185	-> 2046
    //   #186	-> 2081
    //   #187	-> 2101
    //   #192	-> 2109
    //   #193	-> 2112
    //   #194	-> 2120
    //   #195	-> 2128
    //   #196	-> 2138
    //   #197	-> 2148
    //   #198	-> 2158
    //   #199	-> 2168
    //   #200	-> 2183
    //   #201	-> 2193
    //   #203	-> 2203
    //   #205	-> 2206
    //   #206	-> 2229
    //   #208	-> 2239
    //   #209	-> 2246
    //   #213	-> 2256
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   113	31	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   157	46	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   216	8	19	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   265	8	20	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   300	8	21	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   335	8	22	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   368	8	23	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   533	19	19	_setval	D
    //   593	24	19	_level	Lnet/minecraft/world/level/Level;
    //   677	8	19	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   705	8	20	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   731	8	21	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   756	8	20	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   789	8	20	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1006	9	19	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1028	40	19	_livingEntity62	Lnet/minecraft/world/entity/LivingEntity;
    //   1081	38	19	_livingEntity63	Lnet/minecraft/world/entity/LivingEntity;
    //   1137	8	19	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1240	20	21	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1155	105	20	_ent	Lnet/minecraft/world/entity/Entity;
    //   1354	20	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1277	97	19	_ent	Lnet/minecraft/world/entity/Entity;
    //   1415	25	19	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1871	20	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1798	93	21	_ent	Lnet/minecraft/world/entity/Entity;
    //   1906	27	21	_livingEntity91	Lnet/minecraft/world/entity/LivingEntity;
    //   1948	8	21	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2061	40	21	_livingEntity108	Lnet/minecraft/world/entity/LivingEntity;
    //   1763	346	20	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1732	377	19	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   2183	20	20	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2112	91	19	_ent	Lnet/minecraft/world/entity/Entity;
    //   0	2257	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2257	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	2250	2	logic_a	Z
    //   9	2248	3	x_pos	D
    //   12	2245	5	y_pos	D
    //   15	2242	7	z_pos	D
    //   18	2239	9	HP	D
    //   21	2236	11	distance	D
    //   24	2233	13	pitch	D
    //   27	2230	15	yaw	D
    //   30	2227	17	CNT6	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\TechniqueFistProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */