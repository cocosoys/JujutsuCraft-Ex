package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class CleaveProcedure {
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
    //   48: dconst_0
    //   49: dstore #29
    //   51: dconst_0
    //   52: dstore #31
    //   54: aload_1
    //   55: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   58: ldc 'cnt1'
    //   60: aload_1
    //   61: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   64: ldc 'cnt1'
    //   66: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   69: dconst_1
    //   70: dadd
    //   71: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   74: aload_1
    //   75: instanceof net/minecraft/world/entity/LivingEntity
    //   78: ifeq -> 118
    //   81: aload_1
    //   82: checkcast net/minecraft/world/entity/LivingEntity
    //   85: astore #33
    //   87: aload #33
    //   89: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   92: invokevirtual m_5776_ : ()Z
    //   95: ifne -> 118
    //   98: aload #33
    //   100: new net/minecraft/world/effect/MobEffectInstance
    //   103: dup
    //   104: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   107: iconst_5
    //   108: iconst_5
    //   109: iconst_0
    //   110: iconst_0
    //   111: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   114: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   117: pop
    //   118: aload_1
    //   119: invokevirtual m_146908_ : ()F
    //   122: ldc 90.0
    //   124: fadd
    //   125: f2d
    //   126: invokestatic toRadians : (D)D
    //   129: dstore #15
    //   131: aload_1
    //   132: invokevirtual m_146909_ : ()F
    //   135: f2d
    //   136: invokestatic toRadians : (D)D
    //   139: dstore #23
    //   141: fconst_2
    //   142: aload_1
    //   143: invokevirtual m_20205_ : ()F
    //   146: fadd
    //   147: f2d
    //   148: dstore #5
    //   150: aload_1
    //   151: invokevirtual m_20185_ : ()D
    //   154: dload #15
    //   156: invokestatic cos : (D)D
    //   159: dload #23
    //   161: invokestatic cos : (D)D
    //   164: dmul
    //   165: dload #5
    //   167: dmul
    //   168: dadd
    //   169: dstore #11
    //   171: aload_1
    //   172: invokevirtual m_20186_ : ()D
    //   175: aload_1
    //   176: invokevirtual m_20206_ : ()F
    //   179: f2d
    //   180: ldc2_w 0.75
    //   183: dmul
    //   184: dadd
    //   185: dload #23
    //   187: invokestatic sin : (D)D
    //   190: ldc2_w -1.0
    //   193: dmul
    //   194: dload #5
    //   196: dmul
    //   197: dadd
    //   198: dstore #25
    //   200: aload_1
    //   201: invokevirtual m_20189_ : ()D
    //   204: dload #15
    //   206: invokestatic sin : (D)D
    //   209: dload #23
    //   211: invokestatic cos : (D)D
    //   214: dmul
    //   215: dload #5
    //   217: dmul
    //   218: dadd
    //   219: dstore #13
    //   221: aload_1
    //   222: instanceof net/minecraft/world/entity/Mob
    //   225: ifeq -> 242
    //   228: aload_1
    //   229: checkcast net/minecraft/world/entity/Mob
    //   232: astore #33
    //   234: aload #33
    //   236: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   239: goto -> 243
    //   242: aconst_null
    //   243: astore #4
    //   245: aload_1
    //   246: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   249: ldc 'cnt1'
    //   251: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   254: dconst_1
    //   255: dcmpl
    //   256: ifne -> 347
    //   259: aload_1
    //   260: instanceof net/minecraft/world/entity/player/Player
    //   263: ifeq -> 276
    //   266: aload_1
    //   267: invokevirtual m_6144_ : ()Z
    //   270: ifeq -> 325
    //   273: goto -> 300
    //   276: aload_1
    //   277: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   280: dload #5
    //   282: ldc2_w 2.0
    //   285: dmul
    //   286: dcmpl
    //   287: ifgt -> 300
    //   290: invokestatic random : ()D
    //   293: ldc2_w 0.25
    //   296: dcmpg
    //   297: ifge -> 325
    //   300: aload_1
    //   301: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   304: ldc 'cnt1'
    //   306: ldc2_w 6.0
    //   309: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   312: aload_1
    //   313: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   316: ldc 'cnt2'
    //   318: dconst_1
    //   319: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   322: goto -> 347
    //   325: aload_1
    //   326: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   329: ldc 'cnt1'
    //   331: ldc2_w 6.0
    //   334: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   337: aload_1
    //   338: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   341: ldc 'cnt2'
    //   343: dconst_0
    //   344: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   347: aload_1
    //   348: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   351: ldc 'cnt1'
    //   353: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   356: ldc2_w 5.0
    //   359: dcmpg
    //   360: ifgt -> 560
    //   363: aload_1
    //   364: instanceof net/minecraft/world/entity/LivingEntity
    //   367: ifeq -> 422
    //   370: aload_1
    //   371: checkcast net/minecraft/world/entity/LivingEntity
    //   374: astore #33
    //   376: aload #33
    //   378: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   381: invokevirtual m_5776_ : ()Z
    //   384: ifne -> 422
    //   387: aload #33
    //   389: new net/minecraft/world/effect/MobEffectInstance
    //   392: dup
    //   393: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   396: invokevirtual get : ()Ljava/lang/Object;
    //   399: checkcast net/minecraft/world/effect/MobEffect
    //   402: aload_1
    //   403: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   406: ldc 'COOLDOWN_TICKS'
    //   408: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   411: d2i
    //   412: iconst_0
    //   413: iconst_0
    //   414: iconst_0
    //   415: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   418: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   421: pop
    //   422: aload #4
    //   424: instanceof net/minecraft/world/entity/LivingEntity
    //   427: ifeq -> 480
    //   430: aload_1
    //   431: getstatic net/minecraft/commands/arguments/EntityAnchorArgument$Anchor.EYES : Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;
    //   434: new net/minecraft/world/phys/Vec3
    //   437: dup
    //   438: aload #4
    //   440: invokevirtual m_20185_ : ()D
    //   443: aload #4
    //   445: invokevirtual m_20186_ : ()D
    //   448: aload #4
    //   450: invokevirtual m_20206_ : ()F
    //   453: f2d
    //   454: ldc2_w 0.75
    //   457: dmul
    //   458: dadd
    //   459: aload #4
    //   461: invokevirtual m_20189_ : ()D
    //   464: invokespecial <init> : (DDD)V
    //   467: invokevirtual m_7618_ : (Lnet/minecraft/commands/arguments/EntityAnchorArgument$Anchor;Lnet/minecraft/world/phys/Vec3;)V
    //   470: aload_1
    //   471: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   474: ldc 'PRESS_Z'
    //   476: iconst_0
    //   477: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   480: aload_1
    //   481: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   484: ldc 'cnt1'
    //   486: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   489: ldc2_w 4.0
    //   492: dcmpl
    //   493: iflt -> 518
    //   496: aload_1
    //   497: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   500: ldc 'cnt6'
    //   502: aload_1
    //   503: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   506: ldc 'cnt6'
    //   508: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   511: ldc2_w 0.1
    //   514: dadd
    //   515: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   518: aload_1
    //   519: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   522: ldc 'PRESS_Z'
    //   524: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   527: ifeq -> 554
    //   530: aload_1
    //   531: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   534: ldc 'cnt1'
    //   536: aload_1
    //   537: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   540: ldc 'cnt1'
    //   542: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   545: ldc2_w 4.0
    //   548: invokestatic min : (DD)D
    //   551: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   554: aload_0
    //   555: aload_1
    //   556: dconst_0
    //   557: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;D)V
    //   560: dconst_1
    //   561: dstore #19
    //   563: aload_1
    //   564: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   567: ldc 'cnt1'
    //   569: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   572: ldc2_w 5.0
    //   575: dcmpl
    //   576: ifle -> 3528
    //   579: aload_1
    //   580: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   583: ldc 'cnt1'
    //   585: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   588: ldc2_w 6.0
    //   591: dcmpl
    //   592: ifne -> 650
    //   595: aload_1
    //   596: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   599: ldc 'cnt2'
    //   601: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   604: dconst_0
    //   605: dcmpl
    //   606: ifne -> 650
    //   609: aload_1
    //   610: instanceof net/minecraft/world/entity/player/Player
    //   613: ifeq -> 626
    //   616: aload_1
    //   617: invokevirtual m_6144_ : ()Z
    //   620: ifeq -> 650
    //   623: goto -> 640
    //   626: aload_1
    //   627: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   630: dload #5
    //   632: ldc2_w 2.0
    //   635: dmul
    //   636: dcmpl
    //   637: ifle -> 650
    //   640: aload_1
    //   641: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   644: ldc 'cnt2'
    //   646: dconst_1
    //   647: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   650: aload_1
    //   651: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   654: ldc 'cnt2'
    //   656: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   659: dconst_0
    //   660: dcmpl
    //   661: ifne -> 1158
    //   664: aload_1
    //   665: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   668: ldc 'cnt1'
    //   670: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   673: ldc2_w 16.0
    //   676: dcmpg
    //   677: ifgt -> 701
    //   680: aload_1
    //   681: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   684: ldc 'cnt1'
    //   686: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   689: ldc2_w 2.0
    //   692: drem
    //   693: dconst_0
    //   694: dcmpl
    //   695: ifne -> 1128
    //   698: goto -> 717
    //   701: aload_1
    //   702: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   705: ldc 'cnt1'
    //   707: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   710: ldc2_w 22.0
    //   713: dcmpl
    //   714: ifne -> 1128
    //   717: aload_1
    //   718: instanceof net/minecraft/world/entity/LivingEntity
    //   721: ifeq -> 739
    //   724: aload_1
    //   725: checkcast net/minecraft/world/entity/LivingEntity
    //   728: astore #33
    //   730: aload #33
    //   732: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   735: iconst_1
    //   736: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   739: aload_1
    //   740: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   743: ldc 'cnt1'
    //   745: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   748: ldc2_w 22.0
    //   751: dcmpl
    //   752: ifne -> 847
    //   755: aload_1
    //   756: instanceof net/minecraft/world/entity/LivingEntity
    //   759: ifeq -> 808
    //   762: aload_1
    //   763: checkcast net/minecraft/world/entity/LivingEntity
    //   766: astore #33
    //   768: aload #33
    //   770: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   773: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   776: invokevirtual get : ()Ljava/lang/Object;
    //   779: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   782: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   785: ifeq -> 808
    //   788: aload #33
    //   790: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   793: invokevirtual get : ()Ljava/lang/Object;
    //   796: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   799: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   802: ldc2_w -5.0
    //   805: invokevirtual m_22100_ : (D)V
    //   808: aload_1
    //   809: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   812: ldc 'Damage'
    //   814: ldc2_w 19.0
    //   817: aload_1
    //   818: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   821: ldc 'cnt1'
    //   823: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   826: ldc2_w 0.1
    //   829: dmul
    //   830: dadd
    //   831: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   834: aload_1
    //   835: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   838: ldc 'knockback'
    //   840: dconst_1
    //   841: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   844: goto -> 938
    //   847: aload_1
    //   848: instanceof net/minecraft/world/entity/LivingEntity
    //   851: ifeq -> 900
    //   854: aload_1
    //   855: checkcast net/minecraft/world/entity/LivingEntity
    //   858: astore #33
    //   860: aload #33
    //   862: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   865: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   868: invokevirtual get : ()Ljava/lang/Object;
    //   871: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   874: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   877: ifeq -> 900
    //   880: aload #33
    //   882: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   885: invokevirtual get : ()Ljava/lang/Object;
    //   888: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   891: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   894: ldc2_w 207.0
    //   897: invokevirtual m_22100_ : (D)V
    //   900: aload_1
    //   901: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   904: ldc 'Damage'
    //   906: ldc2_w 17.0
    //   909: aload_1
    //   910: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   913: ldc 'cnt1'
    //   915: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   918: ldc2_w 0.1
    //   921: dmul
    //   922: dadd
    //   923: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   926: aload_1
    //   927: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   930: ldc 'knockback'
    //   932: ldc2_w 0.01
    //   935: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   938: aload_0
    //   939: aload_1
    //   940: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   943: aload_1
    //   944: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   947: ldc_w 'Range'
    //   950: dload #5
    //   952: ldc2_w 2.4
    //   955: dmul
    //   956: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   959: aload_1
    //   960: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   963: ldc_w 'effect'
    //   966: ldc2_w 4.0
    //   969: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   972: aload_0
    //   973: dload #11
    //   975: dload #25
    //   977: dload #13
    //   979: aload_1
    //   980: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   983: aload_0
    //   984: instanceof net/minecraft/world/level/Level
    //   987: ifeq -> 1086
    //   990: aload_0
    //   991: checkcast net/minecraft/world/level/Level
    //   994: astore #33
    //   996: aload #33
    //   998: invokevirtual m_5776_ : ()Z
    //   1001: ifne -> 1048
    //   1004: aload #33
    //   1006: aconst_null
    //   1007: dload #11
    //   1009: dload #25
    //   1011: dload #13
    //   1013: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1016: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1019: new net/minecraft/resources/ResourceLocation
    //   1022: dup
    //   1023: ldc_w 'entity.generic.explode'
    //   1026: invokespecial <init> : (Ljava/lang/String;)V
    //   1029: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1034: checkcast net/minecraft/sounds/SoundEvent
    //   1037: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1040: fconst_1
    //   1041: fconst_1
    //   1042: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1045: goto -> 1086
    //   1048: aload #33
    //   1050: dload #11
    //   1052: dload #25
    //   1054: dload #13
    //   1056: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1059: new net/minecraft/resources/ResourceLocation
    //   1062: dup
    //   1063: ldc_w 'entity.generic.explode'
    //   1066: invokespecial <init> : (Ljava/lang/String;)V
    //   1069: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1074: checkcast net/minecraft/sounds/SoundEvent
    //   1077: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1080: fconst_1
    //   1081: fconst_1
    //   1082: iconst_0
    //   1083: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1086: aload_0
    //   1087: instanceof net/minecraft/server/level/ServerLevel
    //   1090: ifeq -> 1128
    //   1093: aload_0
    //   1094: checkcast net/minecraft/server/level/ServerLevel
    //   1097: astore #33
    //   1099: aload #33
    //   1101: getstatic net/minecraft/core/particles/ParticleTypes.f_123797_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1104: dload #11
    //   1106: dload #25
    //   1108: dload #13
    //   1110: bipush #15
    //   1112: ldc2_w 0.1
    //   1115: ldc2_w 0.1
    //   1118: ldc2_w 0.1
    //   1121: ldc2_w 4.0
    //   1124: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1127: pop
    //   1128: aload_1
    //   1129: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1132: ldc 'cnt1'
    //   1134: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1137: ldc2_w 30.0
    //   1140: dcmpl
    //   1141: ifle -> 3528
    //   1144: aload_1
    //   1145: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1148: ldc_w 'skill'
    //   1151: dconst_0
    //   1152: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1155: goto -> 3528
    //   1158: aload_1
    //   1159: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1162: ldc 'cnt2'
    //   1164: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1167: dconst_1
    //   1168: dcmpl
    //   1169: ifne -> 1647
    //   1172: aload_1
    //   1173: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1176: new net/minecraft/world/level/ClipContext
    //   1179: dup
    //   1180: aload_1
    //   1181: fconst_1
    //   1182: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1185: aload_1
    //   1186: fconst_1
    //   1187: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1190: aload_1
    //   1191: fconst_1
    //   1192: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1195: dload #5
    //   1197: ldc2_w 2.0
    //   1200: dmul
    //   1201: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1204: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1207: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1210: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1213: aload_1
    //   1214: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1217: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1220: invokevirtual m_6662_ : ()Lnet/minecraft/world/phys/HitResult$Type;
    //   1223: getstatic net/minecraft/world/phys/HitResult$Type.BLOCK : Lnet/minecraft/world/phys/HitResult$Type;
    //   1226: if_acmpne -> 1439
    //   1229: aload_1
    //   1230: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1233: ldc 'cnt2'
    //   1235: ldc2_w 2.0
    //   1238: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1241: aload_1
    //   1242: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1245: ldc_w 'x_pos'
    //   1248: aload_1
    //   1249: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1252: new net/minecraft/world/level/ClipContext
    //   1255: dup
    //   1256: aload_1
    //   1257: fconst_1
    //   1258: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1261: aload_1
    //   1262: fconst_1
    //   1263: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1266: aload_1
    //   1267: fconst_1
    //   1268: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1271: dload #5
    //   1273: ldc2_w 2.0
    //   1276: dmul
    //   1277: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1280: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1283: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1286: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1289: aload_1
    //   1290: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1293: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1296: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1299: invokevirtual m_123341_ : ()I
    //   1302: i2d
    //   1303: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1306: aload_1
    //   1307: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1310: ldc_w 'y_pos'
    //   1313: aload_1
    //   1314: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1317: new net/minecraft/world/level/ClipContext
    //   1320: dup
    //   1321: aload_1
    //   1322: fconst_1
    //   1323: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1326: aload_1
    //   1327: fconst_1
    //   1328: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1331: aload_1
    //   1332: fconst_1
    //   1333: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1336: dload #5
    //   1338: ldc2_w 2.0
    //   1341: dmul
    //   1342: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1345: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1348: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1351: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1354: aload_1
    //   1355: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1358: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1361: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1364: invokevirtual m_123342_ : ()I
    //   1367: i2d
    //   1368: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1371: aload_1
    //   1372: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1375: ldc_w 'z_pos'
    //   1378: aload_1
    //   1379: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1382: new net/minecraft/world/level/ClipContext
    //   1385: dup
    //   1386: aload_1
    //   1387: fconst_1
    //   1388: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1391: aload_1
    //   1392: fconst_1
    //   1393: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1396: aload_1
    //   1397: fconst_1
    //   1398: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1401: dload #5
    //   1403: ldc2_w 2.0
    //   1406: dmul
    //   1407: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1410: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1413: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   1416: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1419: aload_1
    //   1420: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1423: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1426: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1429: invokevirtual m_123343_ : ()I
    //   1432: i2d
    //   1433: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1436: goto -> 1647
    //   1439: aload_1
    //   1440: invokevirtual m_20096_ : ()Z
    //   1443: ifeq -> 1597
    //   1446: aload_1
    //   1447: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1450: ldc 'cnt2'
    //   1452: ldc2_w 2.0
    //   1455: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1458: aload_1
    //   1459: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1462: ldc_w 'x_pos'
    //   1465: aload_1
    //   1466: invokevirtual m_20185_ : ()D
    //   1469: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1472: aload_1
    //   1473: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1476: ldc_w 'y_pos'
    //   1479: aload_1
    //   1480: invokevirtual m_20186_ : ()D
    //   1483: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1486: aload_1
    //   1487: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1490: ldc_w 'z_pos'
    //   1493: aload_1
    //   1494: invokevirtual m_20189_ : ()D
    //   1497: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1500: aload_1
    //   1501: astore #33
    //   1503: aload #33
    //   1505: aload_1
    //   1506: invokevirtual m_146908_ : ()F
    //   1509: invokevirtual m_146922_ : (F)V
    //   1512: aload #33
    //   1514: ldc 90.0
    //   1516: invokevirtual m_146926_ : (F)V
    //   1519: aload #33
    //   1521: aload #33
    //   1523: invokevirtual m_146908_ : ()F
    //   1526: invokevirtual m_5618_ : (F)V
    //   1529: aload #33
    //   1531: aload #33
    //   1533: invokevirtual m_146908_ : ()F
    //   1536: invokevirtual m_5616_ : (F)V
    //   1539: aload #33
    //   1541: aload #33
    //   1543: invokevirtual m_146908_ : ()F
    //   1546: putfield f_19859_ : F
    //   1549: aload #33
    //   1551: aload #33
    //   1553: invokevirtual m_146909_ : ()F
    //   1556: putfield f_19860_ : F
    //   1559: aload #33
    //   1561: instanceof net/minecraft/world/entity/LivingEntity
    //   1564: ifeq -> 1594
    //   1567: aload #33
    //   1569: checkcast net/minecraft/world/entity/LivingEntity
    //   1572: astore #34
    //   1574: aload #34
    //   1576: aload #34
    //   1578: invokevirtual m_146908_ : ()F
    //   1581: putfield f_20884_ : F
    //   1584: aload #34
    //   1586: aload #34
    //   1588: invokevirtual m_146908_ : ()F
    //   1591: putfield f_20886_ : F
    //   1594: goto -> 1647
    //   1597: aload_1
    //   1598: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1601: ldc_w 'cnt3'
    //   1604: aload_1
    //   1605: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1608: ldc_w 'cnt3'
    //   1611: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1614: dconst_1
    //   1615: dadd
    //   1616: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1619: aload_1
    //   1620: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1623: ldc_w 'cnt3'
    //   1626: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1629: ldc2_w 120.0
    //   1632: dcmpl
    //   1633: ifle -> 1647
    //   1636: aload_1
    //   1637: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1640: ldc_w 'skill'
    //   1643: dconst_0
    //   1644: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1647: aload_1
    //   1648: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1651: ldc 'cnt2'
    //   1653: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1656: ldc2_w 2.0
    //   1659: dcmpl
    //   1660: iflt -> 3528
    //   1663: aload_1
    //   1664: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1667: ldc 'cnt2'
    //   1669: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1672: ldc2_w 2.0
    //   1675: dcmpl
    //   1676: ifne -> 2015
    //   1679: aload_0
    //   1680: instanceof net/minecraft/world/level/Level
    //   1683: ifeq -> 1782
    //   1686: aload_0
    //   1687: checkcast net/minecraft/world/level/Level
    //   1690: astore #33
    //   1692: aload #33
    //   1694: invokevirtual m_5776_ : ()Z
    //   1697: ifne -> 1744
    //   1700: aload #33
    //   1702: aconst_null
    //   1703: dload #11
    //   1705: dload #25
    //   1707: dload #13
    //   1709: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1712: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1715: new net/minecraft/resources/ResourceLocation
    //   1718: dup
    //   1719: ldc_w 'jujutsucraft:sword_sweep'
    //   1722: invokespecial <init> : (Ljava/lang/String;)V
    //   1725: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1730: checkcast net/minecraft/sounds/SoundEvent
    //   1733: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1736: fconst_2
    //   1737: fconst_1
    //   1738: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1741: goto -> 1782
    //   1744: aload #33
    //   1746: dload #11
    //   1748: dload #25
    //   1750: dload #13
    //   1752: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1755: new net/minecraft/resources/ResourceLocation
    //   1758: dup
    //   1759: ldc_w 'jujutsucraft:sword_sweep'
    //   1762: invokespecial <init> : (Ljava/lang/String;)V
    //   1765: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1770: checkcast net/minecraft/sounds/SoundEvent
    //   1773: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1776: fconst_2
    //   1777: fconst_1
    //   1778: iconst_0
    //   1779: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1782: aload_0
    //   1783: instanceof net/minecraft/world/level/Level
    //   1786: ifeq -> 1889
    //   1789: aload_0
    //   1790: checkcast net/minecraft/world/level/Level
    //   1793: astore #33
    //   1795: aload #33
    //   1797: invokevirtual m_5776_ : ()Z
    //   1800: ifne -> 1849
    //   1803: aload #33
    //   1805: aconst_null
    //   1806: dload #11
    //   1808: dload #25
    //   1810: dload #13
    //   1812: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1815: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1818: new net/minecraft/resources/ResourceLocation
    //   1821: dup
    //   1822: ldc_w 'jujutsucraft:sword_sweep'
    //   1825: invokespecial <init> : (Ljava/lang/String;)V
    //   1828: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1833: checkcast net/minecraft/sounds/SoundEvent
    //   1836: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1839: fconst_2
    //   1840: ldc_w 1.25
    //   1843: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   1846: goto -> 1889
    //   1849: aload #33
    //   1851: dload #11
    //   1853: dload #25
    //   1855: dload #13
    //   1857: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   1860: new net/minecraft/resources/ResourceLocation
    //   1863: dup
    //   1864: ldc_w 'jujutsucraft:sword_sweep'
    //   1867: invokespecial <init> : (Ljava/lang/String;)V
    //   1870: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   1875: checkcast net/minecraft/sounds/SoundEvent
    //   1878: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   1881: fconst_2
    //   1882: ldc_w 1.25
    //   1885: iconst_0
    //   1886: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   1889: aload_1
    //   1890: instanceof net/minecraft/world/entity/LivingEntity
    //   1893: ifeq -> 1935
    //   1896: aload_1
    //   1897: checkcast net/minecraft/world/entity/LivingEntity
    //   1900: astore #33
    //   1902: aload #33
    //   1904: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1907: invokevirtual m_5776_ : ()Z
    //   1910: ifne -> 1935
    //   1913: aload #33
    //   1915: new net/minecraft/world/effect/MobEffectInstance
    //   1918: dup
    //   1919: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   1922: bipush #20
    //   1924: bipush #9
    //   1926: iconst_0
    //   1927: iconst_0
    //   1928: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1931: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1934: pop
    //   1935: aload_1
    //   1936: instanceof net/minecraft/world/entity/LivingEntity
    //   1939: ifeq -> 1957
    //   1942: aload_1
    //   1943: checkcast net/minecraft/world/entity/LivingEntity
    //   1946: astore #33
    //   1948: aload #33
    //   1950: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1953: iconst_1
    //   1954: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   1957: aload_1
    //   1958: instanceof net/minecraft/world/entity/LivingEntity
    //   1961: ifeq -> 2010
    //   1964: aload_1
    //   1965: checkcast net/minecraft/world/entity/LivingEntity
    //   1968: astore #33
    //   1970: aload #33
    //   1972: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1975: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1978: invokevirtual get : ()Ljava/lang/Object;
    //   1981: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   1984: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1987: ifeq -> 2010
    //   1990: aload #33
    //   1992: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1995: invokevirtual get : ()Ljava/lang/Object;
    //   1998: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   2001: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   2004: ldc2_w 4.0
    //   2007: invokevirtual m_22100_ : (D)V
    //   2010: aload_0
    //   2011: aload_1
    //   2012: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   2015: aload_1
    //   2016: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2019: ldc 'cnt2'
    //   2021: aload_1
    //   2022: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2025: ldc 'cnt2'
    //   2027: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2030: dconst_1
    //   2031: dadd
    //   2032: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2035: aload_1
    //   2036: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2039: ldc 'Damage'
    //   2041: ldc2_w 15.0
    //   2044: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2047: aload_1
    //   2048: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   2051: aload_1
    //   2052: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2055: ldc_w 'x_pos'
    //   2058: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2061: dstore #11
    //   2063: aload_1
    //   2064: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2067: ldc_w 'y_pos'
    //   2070: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2073: dstore #25
    //   2075: aload_1
    //   2076: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2079: ldc_w 'z_pos'
    //   2082: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2085: dstore #13
    //   2087: aload_1
    //   2088: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2091: ldc 'Damage'
    //   2093: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2096: dconst_1
    //   2097: dmul
    //   2098: invokestatic sqrt : (D)D
    //   2101: dstore #7
    //   2103: aload_1
    //   2104: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2107: ldc 'cnt2'
    //   2109: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2112: ldc2_w 8.0
    //   2115: dcmpl
    //   2116: ifne -> 2123
    //   2119: iconst_1
    //   2120: goto -> 2124
    //   2123: iconst_0
    //   2124: istore_3
    //   2125: aload_1
    //   2126: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2129: ldc_w 'y_knockback'
    //   2132: ldc2_w 0.5
    //   2135: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2138: iload_3
    //   2139: ifeq -> 2408
    //   2142: aload_0
    //   2143: instanceof net/minecraft/world/level/Level
    //   2146: ifeq -> 2245
    //   2149: aload_0
    //   2150: checkcast net/minecraft/world/level/Level
    //   2153: astore #33
    //   2155: aload #33
    //   2157: invokevirtual m_5776_ : ()Z
    //   2160: ifne -> 2207
    //   2163: aload #33
    //   2165: aconst_null
    //   2166: dload #11
    //   2168: dload #25
    //   2170: dload #13
    //   2172: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2175: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2178: new net/minecraft/resources/ResourceLocation
    //   2181: dup
    //   2182: ldc_w 'entity.generic.explode'
    //   2185: invokespecial <init> : (Ljava/lang/String;)V
    //   2188: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2193: checkcast net/minecraft/sounds/SoundEvent
    //   2196: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2199: fconst_2
    //   2200: fconst_1
    //   2201: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2204: goto -> 2245
    //   2207: aload #33
    //   2209: dload #11
    //   2211: dload #25
    //   2213: dload #13
    //   2215: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2218: new net/minecraft/resources/ResourceLocation
    //   2221: dup
    //   2222: ldc_w 'entity.generic.explode'
    //   2225: invokespecial <init> : (Ljava/lang/String;)V
    //   2228: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2233: checkcast net/minecraft/sounds/SoundEvent
    //   2236: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2239: fconst_2
    //   2240: fconst_1
    //   2241: iconst_0
    //   2242: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2245: aload_0
    //   2246: instanceof net/minecraft/world/level/Level
    //   2249: ifeq -> 2352
    //   2252: aload_0
    //   2253: checkcast net/minecraft/world/level/Level
    //   2256: astore #33
    //   2258: aload #33
    //   2260: invokevirtual m_5776_ : ()Z
    //   2263: ifne -> 2312
    //   2266: aload #33
    //   2268: aconst_null
    //   2269: dload #11
    //   2271: dload #25
    //   2273: dload #13
    //   2275: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2278: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2281: new net/minecraft/resources/ResourceLocation
    //   2284: dup
    //   2285: ldc_w 'entity.generic.explode'
    //   2288: invokespecial <init> : (Ljava/lang/String;)V
    //   2291: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2296: checkcast net/minecraft/sounds/SoundEvent
    //   2299: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2302: fconst_2
    //   2303: ldc_w 0.75
    //   2306: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   2309: goto -> 2352
    //   2312: aload #33
    //   2314: dload #11
    //   2316: dload #25
    //   2318: dload #13
    //   2320: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   2323: new net/minecraft/resources/ResourceLocation
    //   2326: dup
    //   2327: ldc_w 'entity.generic.explode'
    //   2330: invokespecial <init> : (Ljava/lang/String;)V
    //   2333: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   2338: checkcast net/minecraft/sounds/SoundEvent
    //   2341: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   2344: fconst_2
    //   2345: ldc_w 0.75
    //   2348: iconst_0
    //   2349: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   2352: aload_1
    //   2353: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2356: ldc_w 'BlockDamage'
    //   2359: dload #7
    //   2361: dconst_1
    //   2362: dmul
    //   2363: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2366: aload_1
    //   2367: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2370: ldc_w 'BlockRange'
    //   2373: ldc2_w 8.0
    //   2376: dload #7
    //   2378: dmul
    //   2379: ldc2_w 0.1
    //   2382: dmul
    //   2383: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2386: aload_1
    //   2387: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2390: ldc_w 'noParticle'
    //   2393: iconst_1
    //   2394: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2397: aload_0
    //   2398: dload #11
    //   2400: dload #25
    //   2402: dload #13
    //   2404: aload_1
    //   2405: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2408: aload_1
    //   2409: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2412: ldc 'cnt2'
    //   2414: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2417: ldc2_w 7.0
    //   2420: dcmpg
    //   2421: ifle -> 2428
    //   2424: iload_3
    //   2425: ifeq -> 3490
    //   2428: bipush #20
    //   2430: aload_1
    //   2431: instanceof net/minecraft/world/entity/LivingEntity
    //   2434: ifeq -> 2468
    //   2437: aload_1
    //   2438: checkcast net/minecraft/world/entity/LivingEntity
    //   2441: astore #33
    //   2443: aload #33
    //   2445: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   2448: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2451: ifeq -> 2468
    //   2454: aload #33
    //   2456: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   2459: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   2462: invokevirtual m_19564_ : ()I
    //   2465: goto -> 2469
    //   2468: iconst_0
    //   2469: iconst_4
    //   2470: imul
    //   2471: iadd
    //   2472: i2d
    //   2473: dstore #9
    //   2475: iconst_0
    //   2476: istore #33
    //   2478: iload #33
    //   2480: bipush #20
    //   2482: if_icmpge -> 3490
    //   2485: iload_3
    //   2486: ifeq -> 2493
    //   2489: dconst_0
    //   2490: goto -> 2510
    //   2493: aload_1
    //   2494: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2497: ldc 'cnt2'
    //   2499: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2502: ldc2_w 3.0
    //   2505: dsub
    //   2506: ldc2_w 3.0
    //   2509: dmul
    //   2510: dstore #17
    //   2512: iconst_0
    //   2513: istore #34
    //   2515: iload #34
    //   2517: iload_3
    //   2518: ifeq -> 2526
    //   2521: bipush #15
    //   2523: goto -> 2527
    //   2526: iconst_3
    //   2527: if_icmpge -> 3473
    //   2530: iconst_0
    //   2531: istore_2
    //   2532: aload_1
    //   2533: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2536: ldc_w 'x_pos'
    //   2539: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2542: dload #21
    //   2544: invokestatic cos : (D)D
    //   2547: dload #17
    //   2549: dmul
    //   2550: dadd
    //   2551: dstore #11
    //   2553: aload_1
    //   2554: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2557: ldc_w 'y_pos'
    //   2560: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2563: dstore #25
    //   2565: aload_1
    //   2566: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2569: ldc_w 'z_pos'
    //   2572: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2575: dload #21
    //   2577: invokestatic sin : (D)D
    //   2580: dload #17
    //   2582: dmul
    //   2583: dadd
    //   2584: dstore #13
    //   2586: aload_0
    //   2587: dload #11
    //   2589: dload #25
    //   2591: dload #13
    //   2593: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2596: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   2601: invokevirtual m_60815_ : ()Z
    //   2604: ifeq -> 2678
    //   2607: aload_1
    //   2608: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2611: ldc_w 'y_pos'
    //   2614: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2617: dstore #25
    //   2619: iconst_0
    //   2620: istore #35
    //   2622: iload #35
    //   2624: dload #17
    //   2626: ldc2_w 2.0
    //   2629: dmul
    //   2630: invokestatic round : (D)J
    //   2633: l2i
    //   2634: if_icmpge -> 2675
    //   2637: dload #25
    //   2639: dconst_1
    //   2640: dadd
    //   2641: dstore #25
    //   2643: aload_0
    //   2644: dload #11
    //   2646: dload #25
    //   2648: dload #13
    //   2650: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2653: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   2658: invokevirtual m_60815_ : ()Z
    //   2661: ifne -> 2669
    //   2664: iconst_1
    //   2665: istore_2
    //   2666: goto -> 2675
    //   2669: iinc #35, 1
    //   2672: goto -> 2622
    //   2675: goto -> 2776
    //   2678: aload_0
    //   2679: dload #11
    //   2681: dload #25
    //   2683: dconst_1
    //   2684: dsub
    //   2685: dload #13
    //   2687: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2690: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   2695: invokevirtual m_60815_ : ()Z
    //   2698: ifne -> 2774
    //   2701: aload_1
    //   2702: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2705: ldc_w 'y_pos'
    //   2708: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2711: dstore #25
    //   2713: iconst_0
    //   2714: istore #35
    //   2716: iload #35
    //   2718: dload #17
    //   2720: ldc2_w 2.0
    //   2723: dmul
    //   2724: invokestatic round : (D)J
    //   2727: l2i
    //   2728: if_icmpge -> 2771
    //   2731: dload #25
    //   2733: dconst_1
    //   2734: dsub
    //   2735: dstore #25
    //   2737: aload_0
    //   2738: dload #11
    //   2740: dload #25
    //   2742: dconst_1
    //   2743: dsub
    //   2744: dload #13
    //   2746: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2749: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   2754: invokevirtual m_60815_ : ()Z
    //   2757: ifeq -> 2765
    //   2760: iconst_1
    //   2761: istore_2
    //   2762: goto -> 2771
    //   2765: iinc #35, 1
    //   2768: goto -> 2716
    //   2771: goto -> 2776
    //   2774: iconst_1
    //   2775: istore_2
    //   2776: iload_2
    //   2777: ifeq -> 3461
    //   2780: iload_3
    //   2781: ifeq -> 3168
    //   2784: aload_1
    //   2785: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2788: ldc 'Damage'
    //   2790: ldc2_w 15.0
    //   2793: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2796: aload_1
    //   2797: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2800: ldc_w 'Range'
    //   2803: ldc2_w 6.0
    //   2806: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2809: aload_1
    //   2810: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2813: ldc 'knockback'
    //   2815: dconst_1
    //   2816: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2819: aload_0
    //   2820: instanceof net/minecraft/server/level/ServerLevel
    //   2823: ifeq -> 2854
    //   2826: aload_0
    //   2827: checkcast net/minecraft/server/level/ServerLevel
    //   2830: astore #35
    //   2832: aload #35
    //   2834: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   2837: dload #11
    //   2839: dload #25
    //   2841: dload #13
    //   2843: iconst_2
    //   2844: dconst_1
    //   2845: dconst_1
    //   2846: dconst_1
    //   2847: ldc2_w 0.5
    //   2850: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2853: pop
    //   2854: aload_0
    //   2855: instanceof net/minecraft/server/level/ServerLevel
    //   2858: ifeq -> 2887
    //   2861: aload_0
    //   2862: checkcast net/minecraft/server/level/ServerLevel
    //   2865: astore #35
    //   2867: aload #35
    //   2869: getstatic net/minecraft/core/particles/ParticleTypes.f_123813_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   2872: dload #11
    //   2874: dload #25
    //   2876: dload #13
    //   2878: iconst_2
    //   2879: dconst_1
    //   2880: dconst_1
    //   2881: dconst_1
    //   2882: dconst_0
    //   2883: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   2886: pop
    //   2887: aload_0
    //   2888: dload #11
    //   2890: dload #25
    //   2892: dload #13
    //   2894: aload_1
    //   2895: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2898: invokestatic random : ()D
    //   2901: ldc2_w 0.025
    //   2904: dcmpg
    //   2905: ifge -> 3461
    //   2908: aload_0
    //   2909: instanceof net/minecraft/server/level/ServerLevel
    //   2912: ifeq -> 3165
    //   2915: aload_0
    //   2916: checkcast net/minecraft/server/level/ServerLevel
    //   2919: astore #35
    //   2921: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ROCK_FRAGMENT : Lnet/minecraftforge/registries/RegistryObject;
    //   2924: invokevirtual get : ()Ljava/lang/Object;
    //   2927: checkcast net/minecraft/world/entity/EntityType
    //   2930: aload #35
    //   2932: aconst_null
    //   2933: aconst_null
    //   2934: dload #11
    //   2936: dload #25
    //   2938: dload #13
    //   2940: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   2943: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   2946: iconst_0
    //   2947: iconst_0
    //   2948: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   2951: astore #36
    //   2953: aload #36
    //   2955: ifnull -> 3165
    //   2958: aload #36
    //   2960: aload_0
    //   2961: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   2966: invokeinterface m_188501_ : ()F
    //   2971: ldc_w 360.0
    //   2974: fmul
    //   2975: invokevirtual m_146922_ : (F)V
    //   2978: aload_1
    //   2979: aload #36
    //   2981: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   2984: aload #36
    //   2986: instanceof net/minecraft/world/entity/LivingEntity
    //   2989: ifeq -> 3026
    //   2992: aload #36
    //   2994: checkcast net/minecraft/world/entity/LivingEntity
    //   2997: astore #37
    //   2999: aload #37
    //   3001: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   3004: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   3007: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   3010: ifeq -> 3026
    //   3013: aload #37
    //   3015: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22276_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   3018: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   3021: dload #9
    //   3023: invokevirtual m_22100_ : (D)V
    //   3026: aload #36
    //   3028: instanceof net/minecraft/world/entity/LivingEntity
    //   3031: ifeq -> 3049
    //   3034: aload #36
    //   3036: checkcast net/minecraft/world/entity/LivingEntity
    //   3039: astore #37
    //   3041: aload #37
    //   3043: dload #9
    //   3045: d2f
    //   3046: invokevirtual m_21153_ : (F)V
    //   3049: aload #36
    //   3051: new net/minecraft/world/phys/Vec3
    //   3054: dup
    //   3055: invokestatic random : ()D
    //   3058: ldc2_w 0.5
    //   3061: dsub
    //   3062: ldc2_w 3.0
    //   3065: dmul
    //   3066: invokestatic random : ()D
    //   3069: ldc2_w 1.5
    //   3072: dmul
    //   3073: ldc2_w 0.75
    //   3076: dadd
    //   3077: dload #19
    //   3079: dmul
    //   3080: invokestatic random : ()D
    //   3083: ldc2_w 0.5
    //   3086: dsub
    //   3087: ldc2_w 3.0
    //   3090: dmul
    //   3091: invokespecial <init> : (DDD)V
    //   3094: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   3097: aload #36
    //   3099: instanceof net/minecraft/world/entity/LivingEntity
    //   3102: ifeq -> 3157
    //   3105: aload #36
    //   3107: checkcast net/minecraft/world/entity/LivingEntity
    //   3110: astore #37
    //   3112: aload #37
    //   3114: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   3117: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   3120: invokevirtual get : ()Ljava/lang/Object;
    //   3123: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   3126: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   3129: ifeq -> 3157
    //   3132: aload #37
    //   3134: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   3137: invokevirtual get : ()Ljava/lang/Object;
    //   3140: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   3143: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   3146: invokestatic random : ()D
    //   3149: dconst_1
    //   3150: dadd
    //   3151: dload #19
    //   3153: dmul
    //   3154: invokevirtual m_22100_ : (D)V
    //   3157: aload #35
    //   3159: aload #36
    //   3161: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   3164: pop
    //   3165: goto -> 3461
    //   3168: aload_1
    //   3169: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3172: ldc_w 'skill'
    //   3175: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3178: ldc2_w 106.0
    //   3181: dcmpl
    //   3182: ifne -> 3399
    //   3185: new java/util/ArrayList
    //   3188: dup
    //   3189: aload_0
    //   3190: invokeinterface m_6907_ : ()Ljava/util/List;
    //   3195: invokespecial <init> : (Ljava/util/Collection;)V
    //   3198: invokevirtual iterator : ()Ljava/util/Iterator;
    //   3201: astore #35
    //   3203: aload #35
    //   3205: invokeinterface hasNext : ()Z
    //   3210: ifeq -> 3357
    //   3213: aload #35
    //   3215: invokeinterface next : ()Ljava/lang/Object;
    //   3220: checkcast net/minecraft/world/entity/Entity
    //   3223: astore #36
    //   3225: aload_0
    //   3226: aload_1
    //   3227: aload #36
    //   3229: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   3232: ifeq -> 3354
    //   3235: aload #36
    //   3237: astore #37
    //   3239: aload #37
    //   3241: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3244: invokevirtual m_5776_ : ()Z
    //   3247: ifne -> 3354
    //   3250: aload #37
    //   3252: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3255: ifnull -> 3354
    //   3258: aload #37
    //   3260: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3263: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   3266: new net/minecraft/commands/CommandSourceStack
    //   3269: dup
    //   3270: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   3273: aload #37
    //   3275: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   3278: aload #37
    //   3280: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   3283: aload #37
    //   3285: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3288: instanceof net/minecraft/server/level/ServerLevel
    //   3291: ifeq -> 3305
    //   3294: aload #37
    //   3296: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3299: checkcast net/minecraft/server/level/ServerLevel
    //   3302: goto -> 3306
    //   3305: aconst_null
    //   3306: iconst_4
    //   3307: aload #37
    //   3309: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   3312: invokeinterface getString : ()Ljava/lang/String;
    //   3317: aload #37
    //   3319: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   3322: aload #37
    //   3324: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3327: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   3330: aload #37
    //   3332: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   3335: dload #11
    //   3337: dload #25
    //   3339: dload #13
    //   3341: fconst_1
    //   3342: invokestatic round : (F)I
    //   3345: <illegal opcode> makeConcatWithConstants : (DDDI)Ljava/lang/String;
    //   3350: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   3353: pop
    //   3354: goto -> 3203
    //   3357: aload_0
    //   3358: instanceof net/minecraft/server/level/ServerLevel
    //   3361: ifeq -> 3396
    //   3364: aload_0
    //   3365: checkcast net/minecraft/server/level/ServerLevel
    //   3368: astore #35
    //   3370: aload #35
    //   3372: getstatic net/minecraft/core/particles/ParticleTypes.f_123797_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   3375: dload #11
    //   3377: dload #25
    //   3379: dload #13
    //   3381: iconst_1
    //   3382: ldc2_w 0.1
    //   3385: ldc2_w 0.1
    //   3388: ldc2_w 0.1
    //   3391: dconst_0
    //   3392: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   3395: pop
    //   3396: goto -> 3461
    //   3399: aload_1
    //   3400: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3403: ldc_w 'skill'
    //   3406: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3409: ldc2_w 2108.0
    //   3412: dcmpl
    //   3413: ifne -> 3461
    //   3416: aload_0
    //   3417: instanceof net/minecraft/server/level/ServerLevel
    //   3420: ifeq -> 3461
    //   3423: aload_0
    //   3424: checkcast net/minecraft/server/level/ServerLevel
    //   3427: astore #35
    //   3429: aload #35
    //   3431: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_DISMANTLE_ITADORI : Lnet/minecraftforge/registries/RegistryObject;
    //   3434: invokevirtual get : ()Ljava/lang/Object;
    //   3437: checkcast net/minecraft/core/particles/SimpleParticleType
    //   3440: dload #11
    //   3442: dload #25
    //   3444: dload #13
    //   3446: iconst_1
    //   3447: ldc2_w 0.1
    //   3450: ldc2_w 0.1
    //   3453: ldc2_w 0.1
    //   3456: dconst_0
    //   3457: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   3460: pop
    //   3461: dload #17
    //   3463: dconst_1
    //   3464: dadd
    //   3465: dstore #17
    //   3467: iinc #34, 1
    //   3470: goto -> 2515
    //   3473: dload #21
    //   3475: ldc2_w 18.0
    //   3478: invokestatic toRadians : (D)D
    //   3481: dadd
    //   3482: dstore #21
    //   3484: iinc #33, 1
    //   3487: goto -> 2478
    //   3490: aload_1
    //   3491: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3494: ldc_w 'y_knockback'
    //   3497: dconst_0
    //   3498: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3501: aload_1
    //   3502: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3505: ldc 'cnt2'
    //   3507: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3510: ldc2_w 15.0
    //   3513: dcmpl
    //   3514: iflt -> 3528
    //   3517: aload_1
    //   3518: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3521: ldc_w 'skill'
    //   3524: dconst_0
    //   3525: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3528: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #38	-> 0
    //   #39	-> 4
    //   #40	-> 5
    //   #41	-> 7
    //   #42	-> 9
    //   #43	-> 12
    //   #44	-> 15
    //   #45	-> 18
    //   #46	-> 21
    //   #47	-> 24
    //   #48	-> 27
    //   #49	-> 30
    //   #50	-> 33
    //   #51	-> 36
    //   #52	-> 39
    //   #53	-> 42
    //   #54	-> 45
    //   #55	-> 48
    //   #56	-> 51
    //   #57	-> 54
    //   #58	-> 74
    //   #59	-> 98
    //   #60	-> 118
    //   #61	-> 131
    //   #62	-> 141
    //   #63	-> 150
    //   #64	-> 171
    //   #65	-> 200
    //   #66	-> 221
    //   #67	-> 245
    //   #68	-> 259
    //   #69	-> 300
    //   #70	-> 312
    //   #72	-> 325
    //   #73	-> 337
    //   #76	-> 347
    //   #77	-> 363
    //   #78	-> 387
    //   #79	-> 422
    //   #80	-> 430
    //   #81	-> 470
    //   #83	-> 480
    //   #84	-> 496
    //   #86	-> 518
    //   #87	-> 530
    //   #89	-> 554
    //   #91	-> 560
    //   #92	-> 563
    //   #93	-> 579
    //   #94	-> 595
    //   #95	-> 609
    //   #96	-> 640
    //   #100	-> 650
    //   #101	-> 664
    //   #102	-> 717
    //   #103	-> 730
    //   #104	-> 739
    //   #105	-> 755
    //   #106	-> 788
    //   #107	-> 808
    //   #108	-> 834
    //   #110	-> 847
    //   #111	-> 880
    //   #112	-> 900
    //   #113	-> 926
    //   #115	-> 938
    //   #116	-> 943
    //   #117	-> 959
    //   #118	-> 972
    //   #119	-> 983
    //   #120	-> 996
    //   #121	-> 1004
    //   #123	-> 1048
    //   #126	-> 1086
    //   #127	-> 1099
    //   #129	-> 1128
    //   #130	-> 1144
    //   #133	-> 1158
    //   #134	-> 1172
    //   #135	-> 1220
    //   #136	-> 1229
    //   #137	-> 1241
    //   #138	-> 1258
    //   #137	-> 1303
    //   #139	-> 1306
    //   #140	-> 1323
    //   #139	-> 1368
    //   #141	-> 1371
    //   #142	-> 1388
    //   #141	-> 1433
    //   #143	-> 1439
    //   #144	-> 1446
    //   #145	-> 1458
    //   #146	-> 1472
    //   #147	-> 1486
    //   #149	-> 1500
    //   #150	-> 1503
    //   #151	-> 1512
    //   #152	-> 1519
    //   #153	-> 1529
    //   #154	-> 1539
    //   #155	-> 1549
    //   #156	-> 1559
    //   #157	-> 1574
    //   #158	-> 1584
    //   #160	-> 1594
    //   #162	-> 1597
    //   #163	-> 1619
    //   #164	-> 1636
    //   #168	-> 1647
    //   #169	-> 1663
    //   #170	-> 1679
    //   #171	-> 1692
    //   #172	-> 1700
    //   #174	-> 1744
    //   #177	-> 1782
    //   #178	-> 1795
    //   #179	-> 1803
    //   #181	-> 1849
    //   #184	-> 1889
    //   #185	-> 1913
    //   #186	-> 1935
    //   #187	-> 1948
    //   #188	-> 1957
    //   #189	-> 1990
    //   #190	-> 2010
    //   #192	-> 2015
    //   #193	-> 2035
    //   #194	-> 2047
    //   #195	-> 2051
    //   #196	-> 2063
    //   #197	-> 2075
    //   #198	-> 2087
    //   #199	-> 2103
    //   #200	-> 2125
    //   #201	-> 2138
    //   #202	-> 2142
    //   #203	-> 2155
    //   #204	-> 2163
    //   #206	-> 2207
    //   #209	-> 2245
    //   #210	-> 2258
    //   #211	-> 2266
    //   #213	-> 2312
    //   #216	-> 2352
    //   #217	-> 2366
    //   #218	-> 2386
    //   #219	-> 2397
    //   #221	-> 2408
    //   #222	-> 2428
    //   #223	-> 2475
    //   #224	-> 2485
    //   #225	-> 2512
    //   #226	-> 2530
    //   #227	-> 2532
    //   #228	-> 2553
    //   #229	-> 2565
    //   #230	-> 2586
    //   #231	-> 2607
    //   #232	-> 2619
    //   #233	-> 2637
    //   #234	-> 2643
    //   #235	-> 2664
    //   #236	-> 2666
    //   #232	-> 2669
    //   #239	-> 2678
    //   #240	-> 2701
    //   #241	-> 2713
    //   #242	-> 2731
    //   #243	-> 2737
    //   #244	-> 2760
    //   #245	-> 2762
    //   #241	-> 2765
    //   #249	-> 2774
    //   #251	-> 2776
    //   #252	-> 2780
    //   #253	-> 2784
    //   #254	-> 2796
    //   #255	-> 2809
    //   #256	-> 2819
    //   #257	-> 2832
    //   #258	-> 2854
    //   #259	-> 2867
    //   #260	-> 2887
    //   #261	-> 2898
    //   #262	-> 2908
    //   #263	-> 2921
    //   #264	-> 2953
    //   #265	-> 2958
    //   #266	-> 2978
    //   #267	-> 2984
    //   #268	-> 3013
    //   #269	-> 3026
    //   #270	-> 3041
    //   #271	-> 3049
    //   #272	-> 3097
    //   #273	-> 3132
    //   #274	-> 3157
    //   #276	-> 3165
    //   #279	-> 3168
    //   #280	-> 3185
    //   #281	-> 3225
    //   #283	-> 3235
    //   #284	-> 3239
    //   #285	-> 3258
    //   #286	-> 3275
    //   #287	-> 3309
    //   #288	-> 3342
    //   #285	-> 3350
    //   #293	-> 3354
    //   #294	-> 3357
    //   #295	-> 3370
    //   #296	-> 3399
    //   #297	-> 3416
    //   #298	-> 3429
    //   #302	-> 3461
    //   #225	-> 3467
    //   #304	-> 3473
    //   #223	-> 3484
    //   #307	-> 3490
    //   #308	-> 3501
    //   #309	-> 3517
    //   #314	-> 3528
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   87	31	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   234	8	33	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   376	46	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   730	9	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   768	40	33	_livingEntity46	Lnet/minecraft/world/entity/LivingEntity;
    //   860	40	33	_livingEntity50	Lnet/minecraft/world/entity/LivingEntity;
    //   996	90	33	_level	Lnet/minecraft/world/level/Level;
    //   1099	29	33	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1574	20	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1503	91	33	_ent	Lnet/minecraft/world/entity/Entity;
    //   1692	90	33	_level	Lnet/minecraft/world/level/Level;
    //   1795	94	33	_level	Lnet/minecraft/world/level/Level;
    //   1902	33	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1948	9	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1970	40	33	_livingEntity89	Lnet/minecraft/world/entity/LivingEntity;
    //   2155	90	33	_level	Lnet/minecraft/world/level/Level;
    //   2258	94	33	_level	Lnet/minecraft/world/level/Level;
    //   2443	25	33	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2622	53	35	index2	I
    //   2716	55	35	index3	I
    //   2832	22	35	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2867	20	35	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2999	27	37	_livingEntity123	Lnet/minecraft/world/entity/LivingEntity;
    //   3041	8	37	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   3112	45	37	_livingEntity129	Lnet/minecraft/world/entity/LivingEntity;
    //   2953	212	36	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   2921	244	35	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   3239	115	37	_ent	Lnet/minecraft/world/entity/Entity;
    //   3225	129	36	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   3370	26	35	_level	Lnet/minecraft/server/level/ServerLevel;
    //   3429	32	35	_level	Lnet/minecraft/server/level/ServerLevel;
    //   2515	958	34	index1	I
    //   2478	1012	33	index0	I
    //   0	3529	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	3529	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	3522	2	logic_a	Z
    //   9	3520	3	logic_explode	Z
    //   12	3517	4	target_entity	Lnet/minecraft/world/entity/Entity;
    //   15	3514	5	distance	D
    //   18	3511	7	d	D
    //   21	3508	9	HP	D
    //   24	3505	11	x_pos	D
    //   27	3502	13	z_pos	D
    //   30	3499	15	yaw	D
    //   33	3496	17	dis	D
    //   36	3493	19	CNT6	D
    //   39	3490	21	rad	D
    //   42	3487	23	pitch	D
    //   45	3484	25	y_pos	D
    //   48	3481	27	size_height	D
    //   51	3478	29	size_width	D
    //   54	3475	31	speed	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CleaveProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */