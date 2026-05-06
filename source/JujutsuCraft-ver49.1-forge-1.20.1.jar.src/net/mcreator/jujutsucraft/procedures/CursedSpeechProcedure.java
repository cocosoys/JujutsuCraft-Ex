package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class CursedSpeechProcedure {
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
    //   31: dconst_0
    //   32: dstore #20
    //   34: dconst_0
    //   35: dstore #22
    //   37: aload_1
    //   38: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   41: ldc 'cnt1'
    //   43: aload_1
    //   44: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   47: ldc 'cnt1'
    //   49: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   52: dconst_1
    //   53: dadd
    //   54: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   57: aload_1
    //   58: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   61: ldc 'skill'
    //   63: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   66: dstore #6
    //   68: aload_1
    //   69: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   72: ldc 'cnt1'
    //   74: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   77: ldc2_w 5.0
    //   80: dcmpg
    //   81: ifgt -> 1269
    //   84: aload_1
    //   85: instanceof net/minecraft/world/entity/player/Player
    //   88: ifeq -> 139
    //   91: aload_1
    //   92: instanceof net/minecraft/world/entity/LivingEntity
    //   95: ifeq -> 136
    //   98: aload_1
    //   99: checkcast net/minecraft/world/entity/LivingEntity
    //   102: astore #24
    //   104: aload #24
    //   106: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   109: invokevirtual m_5776_ : ()Z
    //   112: ifne -> 136
    //   115: aload #24
    //   117: new net/minecraft/world/effect/MobEffectInstance
    //   120: dup
    //   121: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   124: bipush #10
    //   126: iconst_4
    //   127: iconst_0
    //   128: iconst_0
    //   129: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   132: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   135: pop
    //   136: goto -> 185
    //   139: aload_1
    //   140: instanceof net/minecraft/world/entity/LivingEntity
    //   143: ifeq -> 185
    //   146: aload_1
    //   147: checkcast net/minecraft/world/entity/LivingEntity
    //   150: astore #24
    //   152: aload #24
    //   154: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   157: invokevirtual m_5776_ : ()Z
    //   160: ifne -> 185
    //   163: aload #24
    //   165: new net/minecraft/world/effect/MobEffectInstance
    //   168: dup
    //   169: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   172: bipush #20
    //   174: bipush #9
    //   176: iconst_0
    //   177: iconst_0
    //   178: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   181: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   184: pop
    //   185: dload #6
    //   187: ldc2_w 305.0
    //   190: dcmpl
    //   191: ifne -> 202
    //   194: ldc2_w 42.0
    //   197: dstore #14
    //   199: goto -> 270
    //   202: dload #6
    //   204: ldc2_w 306.0
    //   207: dcmpl
    //   208: ifne -> 219
    //   211: ldc2_w 33.0
    //   214: dstore #14
    //   216: goto -> 270
    //   219: dload #6
    //   221: ldc2_w 307.0
    //   224: dcmpl
    //   225: ifne -> 236
    //   228: ldc2_w 50.0
    //   231: dstore #14
    //   233: goto -> 270
    //   236: dload #6
    //   238: ldc2_w 308.0
    //   241: dcmpl
    //   242: ifne -> 251
    //   245: dconst_1
    //   246: dstore #14
    //   248: goto -> 270
    //   251: dload #6
    //   253: ldc2_w 309.0
    //   256: dcmpl
    //   257: ifne -> 270
    //   260: ldc2_w 27.0
    //   263: dstore #14
    //   265: ldc2_w 4.0
    //   268: dstore #4
    //   270: dload #14
    //   272: ldc2_w 10.0
    //   275: dcmpl
    //   276: iflt -> 329
    //   279: aload_1
    //   280: instanceof net/minecraft/world/entity/LivingEntity
    //   283: ifeq -> 329
    //   286: aload_1
    //   287: checkcast net/minecraft/world/entity/LivingEntity
    //   290: astore #24
    //   292: aload #24
    //   294: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   297: invokevirtual m_5776_ : ()Z
    //   300: ifne -> 329
    //   303: aload #24
    //   305: new net/minecraft/world/effect/MobEffectInstance
    //   308: dup
    //   309: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.ATTACKING : Lnet/minecraftforge/registries/RegistryObject;
    //   312: invokevirtual get : ()Ljava/lang/Object;
    //   315: checkcast net/minecraft/world/effect/MobEffect
    //   318: iconst_1
    //   319: iconst_1
    //   320: iconst_0
    //   321: iconst_0
    //   322: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   325: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   328: pop
    //   329: new java/util/concurrent/atomic/AtomicReference
    //   332: dup
    //   333: invokespecial <init> : ()V
    //   336: astore #24
    //   338: aload_1
    //   339: getstatic net/minecraftforge/common/capabilities/ForgeCapabilities.ITEM_HANDLER : Lnet/minecraftforge/common/capabilities/Capability;
    //   342: aconst_null
    //   343: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   346: aload #24
    //   348: dup
    //   349: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
    //   352: pop
    //   353: <illegal opcode> accept : (Ljava/util/concurrent/atomic/AtomicReference;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   358: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   361: aload #24
    //   363: invokevirtual get : ()Ljava/lang/Object;
    //   366: ifnull -> 466
    //   369: iconst_0
    //   370: istore #25
    //   372: iload #25
    //   374: aload #24
    //   376: invokevirtual get : ()Ljava/lang/Object;
    //   379: checkcast net/minecraftforge/items/IItemHandler
    //   382: invokeinterface getSlots : ()I
    //   387: if_icmpge -> 466
    //   390: aload #24
    //   392: invokevirtual get : ()Ljava/lang/Object;
    //   395: checkcast net/minecraftforge/items/IItemHandler
    //   398: iload #25
    //   400: invokeinterface getStackInSlot : (I)Lnet/minecraft/world/item/ItemStack;
    //   405: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   408: astore #26
    //   410: aload #26
    //   412: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   415: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.LOUDSPEAKER : Lnet/minecraftforge/registries/RegistryObject;
    //   418: invokevirtual get : ()Ljava/lang/Object;
    //   421: if_acmpne -> 460
    //   424: aload #26
    //   426: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   429: ldc 'Used'
    //   431: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   434: ifeq -> 460
    //   437: aload_1
    //   438: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   441: ldc 'cnt6'
    //   443: ldc2_w 5.0
    //   446: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   449: dload #14
    //   451: ldc2_w 0.75
    //   454: dmul
    //   455: dstore #14
    //   457: goto -> 466
    //   460: iinc #25, 1
    //   463: goto -> 372
    //   466: aload_1
    //   467: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   470: ldc 'cnt1'
    //   472: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   475: dconst_1
    //   476: dcmpl
    //   477: ifne -> 772
    //   480: aload_1
    //   481: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   484: ldc 'yaw'
    //   486: aload_1
    //   487: invokevirtual m_146908_ : ()F
    //   490: ldc 90.0
    //   492: fadd
    //   493: f2d
    //   494: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   497: aload_1
    //   498: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   501: ldc 'pitch'
    //   503: aload_1
    //   504: invokevirtual m_146909_ : ()F
    //   507: f2d
    //   508: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   511: aload_1
    //   512: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   515: ldc 'x_pos'
    //   517: aload_1
    //   518: invokevirtual m_20185_ : ()D
    //   521: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   524: aload_1
    //   525: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   528: ldc 'y_pos'
    //   530: aload_1
    //   531: invokevirtual m_20186_ : ()D
    //   534: aload_1
    //   535: invokevirtual m_20206_ : ()F
    //   538: f2d
    //   539: ldc2_w 0.7
    //   542: dmul
    //   543: dadd
    //   544: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   547: aload_1
    //   548: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   551: ldc 'z_pos'
    //   553: aload_1
    //   554: invokevirtual m_20189_ : ()D
    //   557: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   560: aload_1
    //   561: instanceof net/minecraft/world/entity/Mob
    //   564: ifeq -> 581
    //   567: aload_1
    //   568: checkcast net/minecraft/world/entity/Mob
    //   571: astore #24
    //   573: aload #24
    //   575: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   578: goto -> 582
    //   581: aconst_null
    //   582: instanceof net/minecraft/world/entity/LivingEntity
    //   585: ifeq -> 710
    //   588: aload_1
    //   589: instanceof net/minecraft/world/entity/Mob
    //   592: ifeq -> 609
    //   595: aload_1
    //   596: checkcast net/minecraft/world/entity/Mob
    //   599: astore #25
    //   601: aload #25
    //   603: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   606: goto -> 610
    //   609: aconst_null
    //   610: invokevirtual m_20185_ : ()D
    //   613: dstore #8
    //   615: aload_1
    //   616: instanceof net/minecraft/world/entity/Mob
    //   619: ifeq -> 636
    //   622: aload_1
    //   623: checkcast net/minecraft/world/entity/Mob
    //   626: astore #26
    //   628: aload #26
    //   630: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   633: goto -> 637
    //   636: aconst_null
    //   637: invokevirtual m_20186_ : ()D
    //   640: aload_1
    //   641: instanceof net/minecraft/world/entity/Mob
    //   644: ifeq -> 661
    //   647: aload_1
    //   648: checkcast net/minecraft/world/entity/Mob
    //   651: astore #25
    //   653: aload #25
    //   655: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   658: goto -> 662
    //   661: aconst_null
    //   662: invokevirtual m_20206_ : ()F
    //   665: f2d
    //   666: ldc2_w 0.7
    //   669: dmul
    //   670: dadd
    //   671: dstore #10
    //   673: aload_1
    //   674: instanceof net/minecraft/world/entity/Mob
    //   677: ifeq -> 694
    //   680: aload_1
    //   681: checkcast net/minecraft/world/entity/Mob
    //   684: astore #25
    //   686: aload #25
    //   688: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   691: goto -> 695
    //   694: aconst_null
    //   695: invokevirtual m_20189_ : ()D
    //   698: dstore #12
    //   700: dload #8
    //   702: dload #10
    //   704: dload #12
    //   706: aload_1
    //   707: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   710: aload_1
    //   711: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   714: ldc 'x_power'
    //   716: aload_1
    //   717: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   720: getfield f_82479_ : D
    //   723: ldc2_w 2.0
    //   726: dmul
    //   727: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   730: aload_1
    //   731: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   734: ldc_w 'y_power'
    //   737: aload_1
    //   738: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   741: getfield f_82480_ : D
    //   744: ldc2_w 2.0
    //   747: dmul
    //   748: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   751: aload_1
    //   752: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   755: ldc_w 'z_power'
    //   758: aload_1
    //   759: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   762: getfield f_82481_ : D
    //   765: ldc2_w 2.0
    //   768: dmul
    //   769: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   772: aload_1
    //   773: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   776: ldc 'yaw'
    //   778: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   781: ldc2_w 90.0
    //   784: dadd
    //   785: invokestatic toRadians : (D)D
    //   788: dstore_2
    //   789: iconst_0
    //   790: istore #24
    //   792: iload #24
    //   794: iconst_2
    //   795: if_icmpge -> 1135
    //   798: aload_1
    //   799: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   802: ldc_w 'cnt3'
    //   805: aload_1
    //   806: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   809: ldc_w 'cnt3'
    //   812: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   815: dconst_1
    //   816: dadd
    //   817: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   820: aload_1
    //   821: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   824: ldc_w 'cnt3'
    //   827: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   830: dconst_0
    //   831: dsub
    //   832: ldc2_w 0.8
    //   835: dmul
    //   836: dconst_1
    //   837: aload_1
    //   838: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   841: ldc 'cnt6'
    //   843: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   846: ldc2_w 0.2
    //   849: dmul
    //   850: dadd
    //   851: dmul
    //   852: dstore #16
    //   854: aload_1
    //   855: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   858: ldc_w 'Damage'
    //   861: dload #14
    //   863: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   866: aload_1
    //   867: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   870: ldc_w 'Range'
    //   873: dload #16
    //   875: ldc2_w 2.0
    //   878: dmul
    //   879: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   882: aload_1
    //   883: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   886: ldc_w 'effect'
    //   889: dload #6
    //   891: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   894: aload_1
    //   895: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   898: ldc_w 'effectConfirm'
    //   901: ldc2_w 2.0
    //   904: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   907: aload_1
    //   908: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   911: ldc_w 'knockback'
    //   914: dload #4
    //   916: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   919: aload_1
    //   920: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   923: ldc_w 'onlyLiving'
    //   926: iconst_1
    //   927: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   930: aload_0
    //   931: aload_1
    //   932: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   935: ldc 'x_pos'
    //   937: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   940: aload_1
    //   941: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   944: ldc 'y_pos'
    //   946: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   949: aload_1
    //   950: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   953: ldc 'z_pos'
    //   955: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   958: aload_1
    //   959: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   962: dload #6
    //   964: ldc2_w 309.0
    //   967: dcmpl
    //   968: ifne -> 1026
    //   971: aload_1
    //   972: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   975: ldc_w 'effect'
    //   978: dconst_0
    //   979: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   982: aload_1
    //   983: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   986: ldc_w 'knockback'
    //   989: dload #4
    //   991: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   994: aload_0
    //   995: aload_1
    //   996: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   999: ldc 'x_pos'
    //   1001: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1004: aload_1
    //   1005: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1008: ldc 'y_pos'
    //   1010: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1013: aload_1
    //   1014: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1017: ldc 'z_pos'
    //   1019: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1022: aload_1
    //   1023: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1026: aload_1
    //   1027: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1030: ldc_w 'onlyLiving'
    //   1033: iconst_0
    //   1034: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1037: aload_1
    //   1038: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1041: ldc 'x_pos'
    //   1043: aload_1
    //   1044: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1047: ldc 'x_pos'
    //   1049: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1052: aload_1
    //   1053: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1056: ldc 'x_power'
    //   1058: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1061: dconst_1
    //   1062: dmul
    //   1063: dadd
    //   1064: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1067: aload_1
    //   1068: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1071: ldc 'y_pos'
    //   1073: aload_1
    //   1074: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1077: ldc 'y_pos'
    //   1079: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1082: aload_1
    //   1083: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1086: ldc_w 'y_power'
    //   1089: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1092: dconst_1
    //   1093: dmul
    //   1094: dadd
    //   1095: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1098: aload_1
    //   1099: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1102: ldc 'z_pos'
    //   1104: aload_1
    //   1105: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1108: ldc 'z_pos'
    //   1110: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1113: aload_1
    //   1114: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1117: ldc_w 'z_power'
    //   1120: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1123: dconst_1
    //   1124: dmul
    //   1125: dadd
    //   1126: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1129: iinc #24, 1
    //   1132: goto -> 792
    //   1135: aload_1
    //   1136: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1139: ldc_w 'Damage'
    //   1142: dconst_0
    //   1143: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1146: aload_1
    //   1147: invokevirtual m_20185_ : ()D
    //   1150: dstore #8
    //   1152: aload_1
    //   1153: invokevirtual m_20186_ : ()D
    //   1156: aload_1
    //   1157: invokevirtual m_20206_ : ()F
    //   1160: f2d
    //   1161: ldc2_w 0.8
    //   1164: dmul
    //   1165: dadd
    //   1166: dstore #10
    //   1168: aload_1
    //   1169: invokevirtual m_20189_ : ()D
    //   1172: dstore #12
    //   1174: aload_0
    //   1175: ldc2_w 36.0
    //   1178: aload_1
    //   1179: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1182: ldc 'pitch'
    //   1184: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1187: dconst_0
    //   1188: dconst_1
    //   1189: aload_1
    //   1190: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1193: ldc 'cnt6'
    //   1195: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1198: ldc2_w 0.2
    //   1201: dmul
    //   1202: dadd
    //   1203: ldc2_w 8.0
    //   1206: dload #8
    //   1208: dload #8
    //   1210: aload_1
    //   1211: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1214: ldc 'x_power'
    //   1216: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1219: dadd
    //   1220: dload #10
    //   1222: dload #10
    //   1224: aload_1
    //   1225: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1228: ldc_w 'y_power'
    //   1231: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1234: dadd
    //   1235: aload_1
    //   1236: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1239: ldc 'yaw'
    //   1241: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1244: ldc2_w 90.0
    //   1247: dsub
    //   1248: dload #12
    //   1250: dload #12
    //   1252: aload_1
    //   1253: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1256: ldc_w 'z_power'
    //   1259: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1262: dadd
    //   1263: ldc_w 'minecraft:enchanted_hit'
    //   1266: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDDDDDDDDDDLjava/lang/String;)V
    //   1269: aload_1
    //   1270: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1273: ldc 'cnt1'
    //   1275: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1278: ldc2_w 10.0
    //   1281: dcmpl
    //   1282: ifne -> 2178
    //   1285: aload_1
    //   1286: instanceof net/minecraft/world/entity/LivingEntity
    //   1289: ifeq -> 1328
    //   1292: aload_1
    //   1293: checkcast net/minecraft/world/entity/LivingEntity
    //   1296: astore #24
    //   1298: aload #24
    //   1300: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   1303: invokevirtual get : ()Ljava/lang/Object;
    //   1306: checkcast net/minecraft/world/effect/MobEffect
    //   1309: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1312: ifeq -> 1328
    //   1315: aload_1
    //   1316: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1319: ldc_w 'Failed'
    //   1322: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1325: ifeq -> 2178
    //   1328: aload_1
    //   1329: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1332: ldc 'cnt6'
    //   1334: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1337: dconst_0
    //   1338: dcmpl
    //   1339: ifne -> 2178
    //   1342: aload_1
    //   1343: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1346: ldc_w 'cnt10'
    //   1349: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1352: dconst_1
    //   1353: dcmpl
    //   1354: iflt -> 1966
    //   1357: aload_1
    //   1358: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1361: ldc_w 'cnt10'
    //   1364: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1367: aload_1
    //   1368: instanceof net/minecraft/world/entity/LivingEntity
    //   1371: ifeq -> 1405
    //   1374: aload_1
    //   1375: checkcast net/minecraft/world/entity/LivingEntity
    //   1378: astore #25
    //   1380: aload #25
    //   1382: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1385: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1388: ifeq -> 1405
    //   1391: aload #25
    //   1393: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1396: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1399: invokevirtual m_19564_ : ()I
    //   1402: goto -> 1406
    //   1405: iconst_0
    //   1406: i2d
    //   1407: dsub
    //   1408: dstore #18
    //   1410: dload #18
    //   1412: dconst_0
    //   1413: dcmpl
    //   1414: iflt -> 2060
    //   1417: aload_1
    //   1418: instanceof net/minecraft/world/entity/LivingEntity
    //   1421: ifeq -> 1456
    //   1424: aload_1
    //   1425: checkcast net/minecraft/world/entity/LivingEntity
    //   1428: astore #25
    //   1430: aload #25
    //   1432: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1435: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1438: ifeq -> 1456
    //   1441: aload #25
    //   1443: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1446: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1449: invokevirtual m_19564_ : ()I
    //   1452: i2d
    //   1453: goto -> 1457
    //   1456: dconst_0
    //   1457: dstore #22
    //   1459: aload_1
    //   1460: instanceof net/minecraft/world/entity/LivingEntity
    //   1463: ifeq -> 1498
    //   1466: aload_1
    //   1467: checkcast net/minecraft/world/entity/LivingEntity
    //   1470: astore #25
    //   1472: aload #25
    //   1474: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1477: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1480: ifeq -> 1498
    //   1483: aload #25
    //   1485: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1488: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1491: invokevirtual m_19557_ : ()I
    //   1494: i2d
    //   1495: goto -> 1499
    //   1498: dconst_0
    //   1499: dstore #20
    //   1501: aload_1
    //   1502: instanceof net/minecraft/world/entity/LivingEntity
    //   1505: ifeq -> 1523
    //   1508: aload_1
    //   1509: checkcast net/minecraft/world/entity/LivingEntity
    //   1512: astore #25
    //   1514: aload #25
    //   1516: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1519: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1522: pop
    //   1523: aload_1
    //   1524: new net/minecraft/world/damagesource/DamageSource
    //   1527: dup
    //   1528: aload_0
    //   1529: invokeinterface m_9598_ : ()Lnet/minecraft/core/RegistryAccess;
    //   1534: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
    //   1537: invokeinterface m_175515_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/core/Registry;
    //   1542: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
    //   1545: new net/minecraft/resources/ResourceLocation
    //   1548: dup
    //   1549: ldc_w 'jujutsucraft:damage_curse'
    //   1552: invokespecial <init> : (Ljava/lang/String;)V
    //   1555: invokestatic m_135785_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/resources/ResourceKey;
    //   1558: invokeinterface m_246971_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/core/Holder$Reference;
    //   1563: invokespecial <init> : (Lnet/minecraft/core/Holder;)V
    //   1566: ldc2_w 2.5
    //   1569: dload #18
    //   1571: ldc2_w 1.25
    //   1574: dmul
    //   1575: dadd
    //   1576: aload_1
    //   1577: instanceof net/minecraft/world/entity/player/Player
    //   1580: ifeq -> 1587
    //   1583: iconst_1
    //   1584: goto -> 1588
    //   1587: iconst_5
    //   1588: i2d
    //   1589: dmul
    //   1590: d2f
    //   1591: invokevirtual m_6469_ : (Lnet/minecraft/world/damagesource/DamageSource;F)Z
    //   1594: pop
    //   1595: aload_1
    //   1596: instanceof net/minecraft/world/entity/LivingEntity
    //   1599: ifeq -> 1643
    //   1602: aload_1
    //   1603: checkcast net/minecraft/world/entity/LivingEntity
    //   1606: astore #25
    //   1608: aload #25
    //   1610: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1613: invokevirtual m_5776_ : ()Z
    //   1616: ifne -> 1643
    //   1619: aload #25
    //   1621: new net/minecraft/world/effect/MobEffectInstance
    //   1624: dup
    //   1625: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1628: dload #20
    //   1630: d2i
    //   1631: dload #22
    //   1633: d2i
    //   1634: iconst_0
    //   1635: iconst_0
    //   1636: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1639: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1642: pop
    //   1643: iconst_0
    //   1644: istore #25
    //   1646: iload #25
    //   1648: dload #18
    //   1650: dconst_1
    //   1651: dadd
    //   1652: ldc2_w 10.0
    //   1655: invokestatic min : (DD)D
    //   1658: d2i
    //   1659: if_icmpge -> 1684
    //   1662: aload_0
    //   1663: aload_1
    //   1664: aload_1
    //   1665: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1668: aload_1
    //   1669: invokevirtual m_6084_ : ()Z
    //   1672: ifne -> 1678
    //   1675: goto -> 1684
    //   1678: iinc #25, 1
    //   1681: goto -> 1646
    //   1684: aload_1
    //   1685: astore #25
    //   1687: aload #25
    //   1689: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1692: invokevirtual m_5776_ : ()Z
    //   1695: ifne -> 1790
    //   1698: aload #25
    //   1700: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1703: ifnull -> 1790
    //   1706: aload #25
    //   1708: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1711: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1714: new net/minecraft/commands/CommandSourceStack
    //   1717: dup
    //   1718: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1721: aload #25
    //   1723: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1726: aload #25
    //   1728: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1731: aload #25
    //   1733: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1736: instanceof net/minecraft/server/level/ServerLevel
    //   1739: ifeq -> 1753
    //   1742: aload #25
    //   1744: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1747: checkcast net/minecraft/server/level/ServerLevel
    //   1750: goto -> 1754
    //   1753: aconst_null
    //   1754: iconst_4
    //   1755: aload #25
    //   1757: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1760: invokeinterface getString : ()Ljava/lang/String;
    //   1765: aload #25
    //   1767: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1770: aload #25
    //   1772: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1775: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1778: aload #25
    //   1780: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1783: ldc_w 'playsound jujutsucraft:tinnitus master @s'
    //   1786: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1789: pop
    //   1790: aload_1
    //   1791: instanceof net/minecraft/world/entity/LivingEntity
    //   1794: ifeq -> 1835
    //   1797: aload_1
    //   1798: checkcast net/minecraft/world/entity/LivingEntity
    //   1801: astore #25
    //   1803: aload #25
    //   1805: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1808: invokevirtual m_5776_ : ()Z
    //   1811: ifne -> 1835
    //   1814: aload #25
    //   1816: new net/minecraft/world/effect/MobEffectInstance
    //   1819: dup
    //   1820: getstatic net/minecraft/world/effect/MobEffects.f_19610_ : Lnet/minecraft/world/effect/MobEffect;
    //   1823: bipush #20
    //   1825: iconst_0
    //   1826: iconst_0
    //   1827: iconst_0
    //   1828: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1831: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1834: pop
    //   1835: aload_1
    //   1836: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1839: ldc_w 'COOLDOWN_TICKS'
    //   1842: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1845: dconst_1
    //   1846: dload #18
    //   1848: dconst_0
    //   1849: invokestatic max : (DD)D
    //   1852: ldc2_w 0.1
    //   1855: dmul
    //   1856: dadd
    //   1857: dmul
    //   1858: dconst_1
    //   1859: invokestatic max : (DD)D
    //   1862: ldc2_w 1200.0
    //   1865: invokestatic min : (DD)D
    //   1868: dstore #18
    //   1870: aload_1
    //   1871: instanceof net/minecraft/world/entity/LivingEntity
    //   1874: ifeq -> 1922
    //   1877: aload_1
    //   1878: checkcast net/minecraft/world/entity/LivingEntity
    //   1881: astore #25
    //   1883: aload #25
    //   1885: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1888: invokevirtual m_5776_ : ()Z
    //   1891: ifne -> 1922
    //   1894: aload #25
    //   1896: new net/minecraft/world/effect/MobEffectInstance
    //   1899: dup
    //   1900: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   1903: invokevirtual get : ()Ljava/lang/Object;
    //   1906: checkcast net/minecraft/world/effect/MobEffect
    //   1909: dload #18
    //   1911: d2i
    //   1912: iconst_0
    //   1913: iconst_0
    //   1914: iconst_0
    //   1915: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1918: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1921: pop
    //   1922: aload_1
    //   1923: instanceof net/minecraft/world/entity/LivingEntity
    //   1926: ifeq -> 1963
    //   1929: aload_1
    //   1930: checkcast net/minecraft/world/entity/LivingEntity
    //   1933: astore #25
    //   1935: aload #25
    //   1937: new net/minecraft/world/effect/MobEffectInstance
    //   1940: dup
    //   1941: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   1944: invokevirtual get : ()Ljava/lang/Object;
    //   1947: checkcast net/minecraft/world/effect/MobEffect
    //   1950: dload #18
    //   1952: d2i
    //   1953: iconst_0
    //   1954: iconst_0
    //   1955: iconst_0
    //   1956: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1959: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1962: pop
    //   1963: goto -> 2060
    //   1966: aload_1
    //   1967: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1970: aconst_null
    //   1971: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1974: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1977: dup
    //   1978: invokespecial <init> : ()V
    //   1981: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1984: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
    //   1987: getfield PlayerCursePowerChange : D
    //   1990: aload_1
    //   1991: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1994: ldc_w 'used_technique_cost'
    //   1997: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2000: dadd
    //   2001: dstore #25
    //   2003: aload_1
    //   2004: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   2007: aconst_null
    //   2008: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   2011: dload #25
    //   2013: aload_1
    //   2014: <illegal opcode> accept : (DLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   2019: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   2022: aload_1
    //   2023: instanceof net/minecraft/world/entity/LivingEntity
    //   2026: ifeq -> 2050
    //   2029: aload_1
    //   2030: checkcast net/minecraft/world/entity/LivingEntity
    //   2033: astore #25
    //   2035: aload #25
    //   2037: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   2040: invokevirtual get : ()Ljava/lang/Object;
    //   2043: checkcast net/minecraft/world/effect/MobEffect
    //   2046: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2049: pop
    //   2050: aload_1
    //   2051: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2054: ldc 'skill'
    //   2056: dconst_0
    //   2057: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2060: dload #6
    //   2062: ldc2_w 308.0
    //   2065: dcmpl
    //   2066: ifne -> 2178
    //   2069: aload_1
    //   2070: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2073: ldc_w 'COOLDOWN_TICKS'
    //   2076: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2079: ldc2_w 2.0
    //   2082: dmul
    //   2083: dstore #18
    //   2085: aload_1
    //   2086: instanceof net/minecraft/world/entity/LivingEntity
    //   2089: ifeq -> 2137
    //   2092: aload_1
    //   2093: checkcast net/minecraft/world/entity/LivingEntity
    //   2096: astore #25
    //   2098: aload #25
    //   2100: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2103: invokevirtual m_5776_ : ()Z
    //   2106: ifne -> 2137
    //   2109: aload #25
    //   2111: new net/minecraft/world/effect/MobEffectInstance
    //   2114: dup
    //   2115: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   2118: invokevirtual get : ()Ljava/lang/Object;
    //   2121: checkcast net/minecraft/world/effect/MobEffect
    //   2124: dload #18
    //   2126: d2i
    //   2127: iconst_0
    //   2128: iconst_0
    //   2129: iconst_0
    //   2130: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2133: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2136: pop
    //   2137: aload_1
    //   2138: instanceof net/minecraft/world/entity/LivingEntity
    //   2141: ifeq -> 2178
    //   2144: aload_1
    //   2145: checkcast net/minecraft/world/entity/LivingEntity
    //   2148: astore #25
    //   2150: aload #25
    //   2152: new net/minecraft/world/effect/MobEffectInstance
    //   2155: dup
    //   2156: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   2159: invokevirtual get : ()Ljava/lang/Object;
    //   2162: checkcast net/minecraft/world/effect/MobEffect
    //   2165: dload #18
    //   2167: d2i
    //   2168: iconst_0
    //   2169: iconst_0
    //   2170: iconst_0
    //   2171: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2174: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2177: pop
    //   2178: aload_1
    //   2179: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2182: ldc 'cnt1'
    //   2184: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2187: ldc2_w 15.0
    //   2190: dcmpl
    //   2191: ifle -> 2204
    //   2194: aload_1
    //   2195: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2198: ldc 'skill'
    //   2200: dconst_0
    //   2201: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2204: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #32	-> 0
    //   #33	-> 4
    //   #34	-> 5
    //   #35	-> 7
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
    //   #46	-> 57
    //   #47	-> 68
    //   #48	-> 84
    //   #49	-> 91
    //   #50	-> 115
    //   #52	-> 139
    //   #53	-> 163
    //   #55	-> 185
    //   #56	-> 194
    //   #57	-> 202
    //   #58	-> 211
    //   #59	-> 219
    //   #60	-> 228
    //   #61	-> 236
    //   #62	-> 245
    //   #63	-> 251
    //   #64	-> 260
    //   #65	-> 265
    //   #67	-> 270
    //   #68	-> 279
    //   #69	-> 303
    //   #72	-> 329
    //   #73	-> 338
    //   #74	-> 361
    //   #75	-> 369
    //   #76	-> 390
    //   #77	-> 410
    //   #78	-> 437
    //   #79	-> 449
    //   #80	-> 457
    //   #75	-> 460
    //   #85	-> 466
    //   #86	-> 480
    //   #87	-> 497
    //   #88	-> 511
    //   #89	-> 524
    //   #90	-> 547
    //   #91	-> 560
    //   #92	-> 588
    //   #93	-> 615
    //   #94	-> 673
    //   #95	-> 700
    //   #97	-> 710
    //   #98	-> 730
    //   #99	-> 751
    //   #101	-> 772
    //   #102	-> 789
    //   #103	-> 798
    //   #104	-> 820
    //   #105	-> 854
    //   #106	-> 866
    //   #107	-> 882
    //   #108	-> 894
    //   #109	-> 907
    //   #110	-> 919
    //   #111	-> 930
    //   #112	-> 962
    //   #113	-> 971
    //   #114	-> 982
    //   #115	-> 994
    //   #117	-> 1026
    //   #118	-> 1037
    //   #119	-> 1067
    //   #120	-> 1098
    //   #102	-> 1129
    //   #122	-> 1135
    //   #123	-> 1146
    //   #124	-> 1152
    //   #125	-> 1168
    //   #126	-> 1174
    //   #127	-> 1225
    //   #126	-> 1266
    //   #129	-> 1269
    //   #130	-> 1285
    //   #131	-> 1328
    //   #132	-> 1342
    //   #133	-> 1357
    //   #134	-> 1410
    //   #135	-> 1417
    //   #136	-> 1459
    //   #137	-> 1501
    //   #138	-> 1514
    //   #139	-> 1523
    //   #140	-> 1576
    //   #139	-> 1591
    //   #141	-> 1595
    //   #142	-> 1619
    //   #143	-> 1643
    //   #144	-> 1662
    //   #145	-> 1668
    //   #146	-> 1675
    //   #143	-> 1678
    //   #150	-> 1684
    //   #151	-> 1687
    //   #152	-> 1706
    //   #153	-> 1757
    //   #152	-> 1786
    //   #156	-> 1790
    //   #157	-> 1814
    //   #158	-> 1835
    //   #159	-> 1870
    //   #160	-> 1894
    //   #161	-> 1922
    //   #162	-> 1935
    //   #166	-> 1966
    //   #167	-> 1991
    //   #168	-> 2003
    //   #173	-> 2022
    //   #174	-> 2035
    //   #175	-> 2050
    //   #177	-> 2060
    //   #178	-> 2069
    //   #179	-> 2085
    //   #180	-> 2109
    //   #181	-> 2137
    //   #182	-> 2150
    //   #187	-> 2178
    //   #188	-> 2194
    //   #190	-> 2204
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   104	32	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   152	33	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   292	37	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   410	50	26	itemstackiterator	Lnet/minecraft/world/item/ItemStack;
    //   372	94	25	_idx	I
    //   338	128	24	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference;
    //   573	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   601	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   628	8	26	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   653	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   686	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   792	343	24	index0	I
    //   1298	30	24	_livEnt83	Lnet/minecraft/world/entity/LivingEntity;
    //   1380	25	25	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1430	26	25	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1472	26	25	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1514	9	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1608	35	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1646	38	25	index1	I
    //   1687	103	25	_ent	Lnet/minecraft/world/entity/Entity;
    //   1803	32	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1883	39	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1935	28	25	_livingEntity	Lnet/minecraft/world/entity/LivingEntity;
    //   2003	19	25	_setval	D
    //   2035	15	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2098	39	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2150	28	25	_livingEntity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	2205	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2205	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	2198	2	rad_now	D
    //   10	2195	4	Knockback	D
    //   13	2192	6	Effect	D
    //   16	2189	8	x_pos	D
    //   19	2186	10	y_pos	D
    //   22	2183	12	z_pos	D
    //   25	2180	14	Damage	D
    //   28	2177	16	dis	D
    //   31	2174	18	power	D
    //   34	2171	20	old2	D
    //   37	2168	22	old1	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   338	128	24	_iitemhandlerref	Ljava/util/concurrent/atomic/AtomicReference<Lnet/minecraftforge/items/IItemHandler;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\CursedSpeechProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */