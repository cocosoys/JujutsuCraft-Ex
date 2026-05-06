package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class HanamiSpear2Procedure {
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
    //   27: dconst_0
    //   28: dstore #16
    //   30: dconst_0
    //   31: dstore #18
    //   33: dconst_0
    //   34: dstore #20
    //   36: aload_1
    //   37: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   40: ldc 'cnt1'
    //   42: aload_1
    //   43: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   46: ldc 'cnt1'
    //   48: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   51: dconst_1
    //   52: dadd
    //   53: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   56: aload_1
    //   57: instanceof net/minecraft/world/entity/LivingEntity
    //   60: ifeq -> 101
    //   63: aload_1
    //   64: checkcast net/minecraft/world/entity/LivingEntity
    //   67: astore #22
    //   69: aload #22
    //   71: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   74: invokevirtual m_5776_ : ()Z
    //   77: ifne -> 101
    //   80: aload #22
    //   82: new net/minecraft/world/effect/MobEffectInstance
    //   85: dup
    //   86: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   89: bipush #10
    //   91: iconst_4
    //   92: iconst_0
    //   93: iconst_0
    //   94: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   97: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   100: pop
    //   101: aload_1
    //   102: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   105: ldc 'cnt1'
    //   107: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   110: dconst_1
    //   111: dcmpl
    //   112: ifne -> 149
    //   115: aload_1
    //   116: instanceof net/minecraft/world/entity/LivingEntity
    //   119: ifeq -> 137
    //   122: aload_1
    //   123: checkcast net/minecraft/world/entity/LivingEntity
    //   126: astore #22
    //   128: aload #22
    //   130: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   133: iconst_1
    //   134: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   137: aload_1
    //   138: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   141: ldc 'cnt2'
    //   143: ldc2_w 2.0
    //   146: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   149: aload_1
    //   150: invokevirtual m_146908_ : ()F
    //   153: f2d
    //   154: dstore #10
    //   156: aload_1
    //   157: invokevirtual m_146909_ : ()F
    //   160: f2d
    //   161: dstore #12
    //   163: aload_1
    //   164: astore #22
    //   166: aload #22
    //   168: dload #10
    //   170: aload_1
    //   171: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   174: ldc 'cnt1'
    //   176: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   179: aload_1
    //   180: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   183: ldc 'cnt1'
    //   185: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   188: ldc2_w 2.0
    //   191: drem
    //   192: dconst_1
    //   193: dcmpl
    //   194: ifne -> 202
    //   197: bipush #9
    //   199: goto -> 204
    //   202: bipush #-9
    //   204: i2d
    //   205: dmul
    //   206: dadd
    //   207: d2f
    //   208: invokevirtual m_146922_ : (F)V
    //   211: aload #22
    //   213: fconst_0
    //   214: invokevirtual m_146926_ : (F)V
    //   217: aload #22
    //   219: aload #22
    //   221: invokevirtual m_146908_ : ()F
    //   224: invokevirtual m_5618_ : (F)V
    //   227: aload #22
    //   229: aload #22
    //   231: invokevirtual m_146908_ : ()F
    //   234: invokevirtual m_5616_ : (F)V
    //   237: aload #22
    //   239: aload #22
    //   241: invokevirtual m_146908_ : ()F
    //   244: putfield f_19859_ : F
    //   247: aload #22
    //   249: aload #22
    //   251: invokevirtual m_146909_ : ()F
    //   254: putfield f_19860_ : F
    //   257: aload #22
    //   259: instanceof net/minecraft/world/entity/LivingEntity
    //   262: ifeq -> 292
    //   265: aload #22
    //   267: checkcast net/minecraft/world/entity/LivingEntity
    //   270: astore #23
    //   272: aload #23
    //   274: aload #23
    //   276: invokevirtual m_146908_ : ()F
    //   279: putfield f_20884_ : F
    //   282: aload #23
    //   284: aload #23
    //   286: invokevirtual m_146908_ : ()F
    //   289: putfield f_20886_ : F
    //   292: aload_1
    //   293: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   296: ldc 'x_pos'
    //   298: aload_1
    //   299: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   302: new net/minecraft/world/level/ClipContext
    //   305: dup
    //   306: aload_1
    //   307: fconst_1
    //   308: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   311: aload_1
    //   312: fconst_1
    //   313: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   316: aload_1
    //   317: fconst_1
    //   318: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   321: ldc2_w -6.0
    //   324: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   327: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   330: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   333: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   336: aload_1
    //   337: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   340: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   343: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   346: invokevirtual m_123341_ : ()I
    //   349: i2d
    //   350: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   353: aload_1
    //   354: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   357: ldc 'y_pos'
    //   359: aload_1
    //   360: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   363: new net/minecraft/world/level/ClipContext
    //   366: dup
    //   367: aload_1
    //   368: fconst_1
    //   369: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   372: aload_1
    //   373: fconst_1
    //   374: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   377: aload_1
    //   378: fconst_1
    //   379: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   382: ldc2_w -6.0
    //   385: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   388: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   391: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   394: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   397: aload_1
    //   398: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   401: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   404: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   407: invokevirtual m_123342_ : ()I
    //   410: i2d
    //   411: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   414: aload_1
    //   415: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   418: ldc 'z_pos'
    //   420: aload_1
    //   421: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   424: new net/minecraft/world/level/ClipContext
    //   427: dup
    //   428: aload_1
    //   429: fconst_1
    //   430: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   433: aload_1
    //   434: fconst_1
    //   435: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   438: aload_1
    //   439: fconst_1
    //   440: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   443: ldc2_w -6.0
    //   446: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   449: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   452: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
    //   455: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   458: aload_1
    //   459: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   462: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   465: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   468: invokevirtual m_123343_ : ()I
    //   471: i2d
    //   472: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   475: aload_1
    //   476: astore #22
    //   478: aload #22
    //   480: dload #10
    //   482: d2f
    //   483: invokevirtual m_146922_ : (F)V
    //   486: aload #22
    //   488: dload #12
    //   490: d2f
    //   491: invokevirtual m_146926_ : (F)V
    //   494: aload #22
    //   496: aload #22
    //   498: invokevirtual m_146908_ : ()F
    //   501: invokevirtual m_5618_ : (F)V
    //   504: aload #22
    //   506: aload #22
    //   508: invokevirtual m_146908_ : ()F
    //   511: invokevirtual m_5616_ : (F)V
    //   514: aload #22
    //   516: aload #22
    //   518: invokevirtual m_146908_ : ()F
    //   521: putfield f_19859_ : F
    //   524: aload #22
    //   526: aload #22
    //   528: invokevirtual m_146909_ : ()F
    //   531: putfield f_19860_ : F
    //   534: aload #22
    //   536: instanceof net/minecraft/world/entity/LivingEntity
    //   539: ifeq -> 569
    //   542: aload #22
    //   544: checkcast net/minecraft/world/entity/LivingEntity
    //   547: astore #23
    //   549: aload #23
    //   551: aload #23
    //   553: invokevirtual m_146908_ : ()F
    //   556: putfield f_20884_ : F
    //   559: aload #23
    //   561: aload #23
    //   563: invokevirtual m_146908_ : ()F
    //   566: putfield f_20886_ : F
    //   569: iconst_0
    //   570: istore #22
    //   572: iload #22
    //   574: sipush #255
    //   577: if_icmpge -> 741
    //   580: aload_0
    //   581: aload_1
    //   582: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   585: ldc 'x_pos'
    //   587: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   590: aload_1
    //   591: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   594: ldc 'y_pos'
    //   596: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   599: aload_1
    //   600: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   603: ldc 'z_pos'
    //   605: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   608: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   611: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   616: invokevirtual m_60815_ : ()Z
    //   619: ifne -> 690
    //   622: aload_0
    //   623: aload_1
    //   624: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   627: ldc 'x_pos'
    //   629: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   632: aload_1
    //   633: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   636: ldc 'y_pos'
    //   638: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   641: aload_1
    //   642: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   645: ldc 'z_pos'
    //   647: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   650: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   653: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   658: new net/minecraft/resources/ResourceLocation
    //   661: dup
    //   662: ldc 'jujutsucraft:barrier'
    //   664: invokespecial <init> : (Ljava/lang/String;)V
    //   667: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   670: invokevirtual m_204336_ : (Lnet/minecraft/tags/TagKey;)Z
    //   673: ifne -> 690
    //   676: aload_1
    //   677: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   680: ldc 'y_pos'
    //   682: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   685: dconst_0
    //   686: dcmpg
    //   687: ifge -> 715
    //   690: aload_1
    //   691: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   694: ldc 'y_pos'
    //   696: aload_1
    //   697: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   700: ldc 'y_pos'
    //   702: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   705: ldc2_w 3.0
    //   708: dsub
    //   709: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   712: goto -> 741
    //   715: aload_1
    //   716: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   719: ldc 'y_pos'
    //   721: aload_1
    //   722: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   725: ldc 'y_pos'
    //   727: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   730: dconst_1
    //   731: dsub
    //   732: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   735: iinc #22, 1
    //   738: goto -> 572
    //   741: aload_1
    //   742: invokevirtual m_146908_ : ()F
    //   745: f2d
    //   746: dstore #10
    //   748: aload_1
    //   749: invokevirtual m_146909_ : ()F
    //   752: f2d
    //   753: dstore #12
    //   755: aload_1
    //   756: astore #22
    //   758: aload #22
    //   760: dload #10
    //   762: d2f
    //   763: invokevirtual m_146922_ : (F)V
    //   766: aload #22
    //   768: ldc -45.0
    //   770: invokevirtual m_146926_ : (F)V
    //   773: aload #22
    //   775: aload #22
    //   777: invokevirtual m_146908_ : ()F
    //   780: invokevirtual m_5618_ : (F)V
    //   783: aload #22
    //   785: aload #22
    //   787: invokevirtual m_146908_ : ()F
    //   790: invokevirtual m_5616_ : (F)V
    //   793: aload #22
    //   795: aload #22
    //   797: invokevirtual m_146908_ : ()F
    //   800: putfield f_19859_ : F
    //   803: aload #22
    //   805: aload #22
    //   807: invokevirtual m_146909_ : ()F
    //   810: putfield f_19860_ : F
    //   813: aload #22
    //   815: instanceof net/minecraft/world/entity/LivingEntity
    //   818: ifeq -> 848
    //   821: aload #22
    //   823: checkcast net/minecraft/world/entity/LivingEntity
    //   826: astore #23
    //   828: aload #23
    //   830: aload #23
    //   832: invokevirtual m_146908_ : ()F
    //   835: putfield f_20884_ : F
    //   838: aload #23
    //   840: aload #23
    //   842: invokevirtual m_146908_ : ()F
    //   845: putfield f_20886_ : F
    //   848: aload_1
    //   849: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   852: ldc 'x_power'
    //   854: aload_1
    //   855: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   858: getfield f_82479_ : D
    //   861: dconst_1
    //   862: dmul
    //   863: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   866: aload_1
    //   867: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   870: ldc 'y_power'
    //   872: aload_1
    //   873: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   876: getfield f_82480_ : D
    //   879: dconst_1
    //   880: dmul
    //   881: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   884: aload_1
    //   885: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   888: ldc 'z_power'
    //   890: aload_1
    //   891: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
    //   894: getfield f_82481_ : D
    //   897: dconst_1
    //   898: dmul
    //   899: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   902: aload_1
    //   903: astore #22
    //   905: aload #22
    //   907: dload #10
    //   909: d2f
    //   910: invokevirtual m_146922_ : (F)V
    //   913: aload #22
    //   915: dload #12
    //   917: d2f
    //   918: invokevirtual m_146926_ : (F)V
    //   921: aload #22
    //   923: aload #22
    //   925: invokevirtual m_146908_ : ()F
    //   928: invokevirtual m_5618_ : (F)V
    //   931: aload #22
    //   933: aload #22
    //   935: invokevirtual m_146908_ : ()F
    //   938: invokevirtual m_5616_ : (F)V
    //   941: aload #22
    //   943: aload #22
    //   945: invokevirtual m_146908_ : ()F
    //   948: putfield f_19859_ : F
    //   951: aload #22
    //   953: aload #22
    //   955: invokevirtual m_146909_ : ()F
    //   958: putfield f_19860_ : F
    //   961: aload #22
    //   963: instanceof net/minecraft/world/entity/LivingEntity
    //   966: ifeq -> 996
    //   969: aload #22
    //   971: checkcast net/minecraft/world/entity/LivingEntity
    //   974: astore #23
    //   976: aload #23
    //   978: aload #23
    //   980: invokevirtual m_146908_ : ()F
    //   983: putfield f_20884_ : F
    //   986: aload #23
    //   988: aload #23
    //   990: invokevirtual m_146908_ : ()F
    //   993: putfield f_20886_ : F
    //   996: aload_1
    //   997: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1000: ldc 'x_pos'
    //   1002: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1005: dstore #4
    //   1007: aload_1
    //   1008: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1011: ldc 'y_pos'
    //   1013: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1016: dstore #6
    //   1018: aload_1
    //   1019: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1022: ldc 'z_pos'
    //   1024: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1027: dstore #8
    //   1029: dload #10
    //   1031: dstore #10
    //   1033: ldc2_w -45.0
    //   1036: dstore #12
    //   1038: aload_0
    //   1039: instanceof net/minecraft/server/level/ServerLevel
    //   1042: ifeq -> 1499
    //   1045: aload_0
    //   1046: checkcast net/minecraft/server/level/ServerLevel
    //   1049: astore #22
    //   1051: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.WOODEN_SPEAR_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   1054: invokevirtual get : ()Ljava/lang/Object;
    //   1057: checkcast net/minecraft/world/entity/EntityType
    //   1060: aload #22
    //   1062: aconst_null
    //   1063: aconst_null
    //   1064: dload #4
    //   1066: dload #6
    //   1068: dload #8
    //   1070: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1073: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1076: iconst_0
    //   1077: iconst_0
    //   1078: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1081: astore #23
    //   1083: aload #23
    //   1085: ifnull -> 1499
    //   1088: aload #23
    //   1090: aload_0
    //   1091: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1096: invokeinterface m_188501_ : ()F
    //   1101: ldc_w 360.0
    //   1104: fmul
    //   1105: invokevirtual m_146922_ : (F)V
    //   1108: aload_1
    //   1109: aload #23
    //   1111: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)V
    //   1114: aload #23
    //   1116: astore #24
    //   1118: aload #24
    //   1120: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1123: invokevirtual m_5776_ : ()Z
    //   1126: ifne -> 1221
    //   1129: aload #24
    //   1131: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1134: ifnull -> 1221
    //   1137: aload #24
    //   1139: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1142: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1145: new net/minecraft/commands/CommandSourceStack
    //   1148: dup
    //   1149: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1152: aload #24
    //   1154: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1157: aload #24
    //   1159: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1162: aload #24
    //   1164: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1167: instanceof net/minecraft/server/level/ServerLevel
    //   1170: ifeq -> 1184
    //   1173: aload #24
    //   1175: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1178: checkcast net/minecraft/server/level/ServerLevel
    //   1181: goto -> 1185
    //   1184: aconst_null
    //   1185: iconst_4
    //   1186: aload #24
    //   1188: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1191: invokeinterface getString : ()Ljava/lang/String;
    //   1196: aload #24
    //   1198: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1201: aload #24
    //   1203: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1206: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1209: aload #24
    //   1211: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1214: ldc_w 'data merge entity @s {NoAI:1b}'
    //   1217: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1220: pop
    //   1221: aload #23
    //   1223: astore #24
    //   1225: aload #24
    //   1227: dload #10
    //   1229: d2f
    //   1230: invokevirtual m_146922_ : (F)V
    //   1233: aload #24
    //   1235: dload #12
    //   1237: d2f
    //   1238: invokevirtual m_146926_ : (F)V
    //   1241: aload #24
    //   1243: aload #24
    //   1245: invokevirtual m_146908_ : ()F
    //   1248: invokevirtual m_5618_ : (F)V
    //   1251: aload #24
    //   1253: aload #24
    //   1255: invokevirtual m_146908_ : ()F
    //   1258: invokevirtual m_5616_ : (F)V
    //   1261: aload #24
    //   1263: aload #24
    //   1265: invokevirtual m_146908_ : ()F
    //   1268: putfield f_19859_ : F
    //   1271: aload #24
    //   1273: aload #24
    //   1275: invokevirtual m_146909_ : ()F
    //   1278: putfield f_19860_ : F
    //   1281: aload #24
    //   1283: instanceof net/minecraft/world/entity/LivingEntity
    //   1286: ifeq -> 1316
    //   1289: aload #24
    //   1291: checkcast net/minecraft/world/entity/LivingEntity
    //   1294: astore #25
    //   1296: aload #25
    //   1298: aload #25
    //   1300: invokevirtual m_146908_ : ()F
    //   1303: putfield f_20884_ : F
    //   1306: aload #25
    //   1308: aload #25
    //   1310: invokevirtual m_146908_ : ()F
    //   1313: putfield f_20886_ : F
    //   1316: aload #23
    //   1318: instanceof net/minecraft/world/entity/LivingEntity
    //   1321: ifeq -> 1402
    //   1324: aload #23
    //   1326: checkcast net/minecraft/world/entity/LivingEntity
    //   1329: astore #24
    //   1331: aload #24
    //   1333: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1336: invokevirtual m_5776_ : ()Z
    //   1339: ifne -> 1402
    //   1342: aload #24
    //   1344: new net/minecraft/world/effect/MobEffectInstance
    //   1347: dup
    //   1348: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1351: ldc_w 2147483647
    //   1354: aload_1
    //   1355: instanceof net/minecraft/world/entity/LivingEntity
    //   1358: ifeq -> 1392
    //   1361: aload_1
    //   1362: checkcast net/minecraft/world/entity/LivingEntity
    //   1365: astore #25
    //   1367: aload #25
    //   1369: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1372: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1375: ifeq -> 1392
    //   1378: aload #25
    //   1380: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1383: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1386: invokevirtual m_19564_ : ()I
    //   1389: goto -> 1393
    //   1392: iconst_0
    //   1393: iconst_0
    //   1394: iconst_0
    //   1395: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1398: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1401: pop
    //   1402: aload #23
    //   1404: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1407: ldc 'x_power'
    //   1409: aload_1
    //   1410: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1413: ldc 'x_power'
    //   1415: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1418: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1421: aload #23
    //   1423: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1426: ldc 'y_power'
    //   1428: aload_1
    //   1429: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1432: ldc 'y_power'
    //   1434: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1437: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1440: aload #23
    //   1442: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1445: ldc 'z_power'
    //   1447: aload_1
    //   1448: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1451: ldc 'z_power'
    //   1453: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1456: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1459: aload #23
    //   1461: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1464: ldc_w 'height'
    //   1467: aload_1
    //   1468: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1471: ldc 'cnt2'
    //   1473: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1476: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1479: aload #23
    //   1481: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1484: ldc_w 'move'
    //   1487: dconst_1
    //   1488: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1491: aload #22
    //   1493: aload #23
    //   1495: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1498: pop
    //   1499: aload_1
    //   1500: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1503: ldc 'cnt1'
    //   1505: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1508: ldc2_w 2.0
    //   1511: drem
    //   1512: dconst_0
    //   1513: dcmpl
    //   1514: ifne -> 1543
    //   1517: aload_1
    //   1518: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1521: ldc 'cnt2'
    //   1523: aload_1
    //   1524: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1527: ldc 'cnt2'
    //   1529: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1532: ldc2_w 0.25
    //   1535: dsub
    //   1536: dconst_0
    //   1537: invokestatic max : (DD)D
    //   1540: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1543: aload_1
    //   1544: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1547: ldc 'cnt1'
    //   1549: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1552: ldc2_w 10.0
    //   1555: dcmpl
    //   1556: ifle -> 1570
    //   1559: aload_1
    //   1560: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1563: ldc_w 'skill'
    //   1566: dconst_0
    //   1567: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1570: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #22	-> 0
    //   #23	-> 4
    //   #24	-> 5
    //   #25	-> 7
    //   #26	-> 9
    //   #27	-> 12
    //   #28	-> 15
    //   #29	-> 18
    //   #30	-> 21
    //   #31	-> 24
    //   #32	-> 27
    //   #33	-> 30
    //   #34	-> 33
    //   #35	-> 36
    //   #36	-> 56
    //   #37	-> 80
    //   #38	-> 101
    //   #39	-> 115
    //   #40	-> 128
    //   #41	-> 137
    //   #43	-> 149
    //   #44	-> 156
    //   #46	-> 163
    //   #47	-> 166
    //   #48	-> 211
    //   #49	-> 217
    //   #50	-> 227
    //   #51	-> 237
    //   #52	-> 247
    //   #53	-> 257
    //   #54	-> 272
    //   #55	-> 282
    //   #58	-> 292
    //   #59	-> 299
    //   #58	-> 350
    //   #60	-> 353
    //   #61	-> 360
    //   #60	-> 411
    //   #62	-> 414
    //   #63	-> 421
    //   #62	-> 472
    //   #65	-> 475
    //   #66	-> 478
    //   #67	-> 486
    //   #68	-> 494
    //   #69	-> 504
    //   #70	-> 514
    //   #71	-> 524
    //   #72	-> 534
    //   #73	-> 549
    //   #74	-> 559
    //   #77	-> 569
    //   #78	-> 580
    //   #79	-> 624
    //   #80	-> 667
    //   #81	-> 677
    //   #82	-> 690
    //   #83	-> 712
    //   #85	-> 715
    //   #77	-> 735
    //   #88	-> 741
    //   #89	-> 748
    //   #91	-> 755
    //   #92	-> 758
    //   #93	-> 766
    //   #94	-> 773
    //   #95	-> 783
    //   #96	-> 793
    //   #97	-> 803
    //   #98	-> 813
    //   #99	-> 828
    //   #100	-> 838
    //   #103	-> 848
    //   #104	-> 866
    //   #105	-> 884
    //   #107	-> 902
    //   #108	-> 905
    //   #109	-> 913
    //   #110	-> 921
    //   #111	-> 931
    //   #112	-> 941
    //   #113	-> 951
    //   #114	-> 961
    //   #115	-> 976
    //   #116	-> 986
    //   #119	-> 996
    //   #120	-> 1007
    //   #121	-> 1018
    //   #122	-> 1029
    //   #123	-> 1033
    //   #124	-> 1038
    //   #125	-> 1051
    //   #126	-> 1083
    //   #127	-> 1088
    //   #128	-> 1108
    //   #130	-> 1114
    //   #131	-> 1118
    //   #132	-> 1137
    //   #133	-> 1188
    //   #132	-> 1217
    //   #137	-> 1221
    //   #138	-> 1225
    //   #139	-> 1233
    //   #140	-> 1241
    //   #141	-> 1251
    //   #142	-> 1261
    //   #143	-> 1271
    //   #144	-> 1281
    //   #145	-> 1296
    //   #146	-> 1306
    //   #149	-> 1316
    //   #150	-> 1342
    //   #151	-> 1354
    //   #150	-> 1398
    //   #152	-> 1402
    //   #153	-> 1421
    //   #154	-> 1440
    //   #155	-> 1459
    //   #156	-> 1479
    //   #157	-> 1491
    //   #160	-> 1499
    //   #161	-> 1517
    //   #163	-> 1543
    //   #164	-> 1559
    //   #166	-> 1570
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   69	32	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   128	9	22	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   272	20	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   166	126	22	_ent	Lnet/minecraft/world/entity/Entity;
    //   549	20	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   478	91	22	_ent	Lnet/minecraft/world/entity/Entity;
    //   572	169	22	index0	I
    //   828	20	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   758	90	22	_ent	Lnet/minecraft/world/entity/Entity;
    //   976	20	23	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   905	91	22	_ent	Lnet/minecraft/world/entity/Entity;
    //   1118	103	24	_ent	Lnet/minecraft/world/entity/Entity;
    //   1296	20	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1225	91	24	_ent	Lnet/minecraft/world/entity/Entity;
    //   1367	25	25	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1331	71	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1083	416	23	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1051	448	22	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   0	1571	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1571	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	1564	2	logic_a	Z
    //   9	1562	3	logic_b	Z
    //   12	1559	4	x_pos	D
    //   15	1556	6	y_pos	D
    //   18	1553	8	z_pos	D
    //   21	1550	10	yaw	D
    //   24	1547	12	picth	D
    //   27	1544	14	num1	D
    //   30	1541	16	range	D
    //   33	1538	18	num2	D
    //   36	1535	20	HP	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\HanamiSpear2Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */