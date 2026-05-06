package net.mcreator.jujutsucraft.procedures;

import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SummonGreatSerpentProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
    //   9: iconst_0
    //   10: istore #9
    //   12: iconst_0
    //   13: istore #10
    //   15: dconst_0
    //   16: dstore #11
    //   18: dconst_0
    //   19: dstore #13
    //   21: dconst_0
    //   22: dstore #15
    //   24: dconst_0
    //   25: dstore #17
    //   27: dconst_0
    //   28: dstore #19
    //   30: dconst_0
    //   31: dstore #21
    //   33: dconst_0
    //   34: dstore #23
    //   36: dconst_0
    //   37: dstore #25
    //   39: aload #7
    //   41: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   44: ldc 'cnt1'
    //   46: aload #7
    //   48: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   51: ldc 'cnt1'
    //   53: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   56: dconst_1
    //   57: dadd
    //   58: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   61: aload #7
    //   63: instanceof net/minecraft/world/entity/player/Player
    //   66: ifne -> 117
    //   69: aload #7
    //   71: instanceof net/minecraft/world/entity/LivingEntity
    //   74: ifeq -> 117
    //   77: aload #7
    //   79: checkcast net/minecraft/world/entity/LivingEntity
    //   82: astore #27
    //   84: aload #27
    //   86: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   89: invokevirtual m_5776_ : ()Z
    //   92: ifne -> 117
    //   95: aload #27
    //   97: new net/minecraft/world/effect/MobEffectInstance
    //   100: dup
    //   101: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   104: bipush #10
    //   106: bipush #9
    //   108: iconst_0
    //   109: iconst_0
    //   110: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   113: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   116: pop
    //   117: aload #7
    //   119: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   122: ldc 'cnt1'
    //   124: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   127: dconst_1
    //   128: dcmpl
    //   129: ifne -> 839
    //   132: aload_0
    //   133: dload_1
    //   134: dload_3
    //   135: dload #5
    //   137: aload #7
    //   139: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   142: aload #7
    //   144: instanceof net/minecraft/world/entity/Mob
    //   147: ifeq -> 165
    //   150: aload #7
    //   152: checkcast net/minecraft/world/entity/Mob
    //   155: astore #27
    //   157: aload #27
    //   159: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   162: goto -> 166
    //   165: aconst_null
    //   166: instanceof net/minecraft/world/entity/LivingEntity
    //   169: ifeq -> 303
    //   172: aload #7
    //   174: instanceof net/minecraft/world/entity/Mob
    //   177: ifeq -> 195
    //   180: aload #7
    //   182: checkcast net/minecraft/world/entity/Mob
    //   185: astore #28
    //   187: aload #28
    //   189: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   192: goto -> 196
    //   195: aconst_null
    //   196: invokevirtual m_20185_ : ()D
    //   199: dstore #11
    //   201: aload #7
    //   203: instanceof net/minecraft/world/entity/Mob
    //   206: ifeq -> 224
    //   209: aload #7
    //   211: checkcast net/minecraft/world/entity/Mob
    //   214: astore #29
    //   216: aload #29
    //   218: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   221: goto -> 225
    //   224: aconst_null
    //   225: invokevirtual m_20186_ : ()D
    //   228: aload #7
    //   230: instanceof net/minecraft/world/entity/Mob
    //   233: ifeq -> 251
    //   236: aload #7
    //   238: checkcast net/minecraft/world/entity/Mob
    //   241: astore #28
    //   243: aload #28
    //   245: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   248: goto -> 252
    //   251: aconst_null
    //   252: invokevirtual m_20206_ : ()F
    //   255: f2d
    //   256: ldc2_w 0.5
    //   259: dmul
    //   260: dadd
    //   261: dstore #13
    //   263: aload #7
    //   265: instanceof net/minecraft/world/entity/Mob
    //   268: ifeq -> 286
    //   271: aload #7
    //   273: checkcast net/minecraft/world/entity/Mob
    //   276: astore #28
    //   278: aload #28
    //   280: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   283: goto -> 287
    //   286: aconst_null
    //   287: invokevirtual m_20189_ : ()D
    //   290: dstore #15
    //   292: dload #11
    //   294: dload #13
    //   296: dload #15
    //   298: aload #7
    //   300: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
    //   303: ldc2_w 6.0
    //   306: dstore #23
    //   308: iconst_0
    //   309: istore #27
    //   311: iload #27
    //   313: bipush #8
    //   315: if_icmpge -> 677
    //   318: aload #7
    //   320: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   323: new net/minecraft/world/level/ClipContext
    //   326: dup
    //   327: aload #7
    //   329: fconst_1
    //   330: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   333: aload #7
    //   335: fconst_1
    //   336: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   339: aload #7
    //   341: fconst_1
    //   342: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   345: dload #23
    //   347: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   350: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   353: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   356: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   359: aload #7
    //   361: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   364: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   367: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   370: invokevirtual m_123341_ : ()I
    //   373: i2d
    //   374: dstore #11
    //   376: aload #7
    //   378: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   381: new net/minecraft/world/level/ClipContext
    //   384: dup
    //   385: aload #7
    //   387: fconst_1
    //   388: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   391: aload #7
    //   393: fconst_1
    //   394: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   397: aload #7
    //   399: fconst_1
    //   400: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   403: dload #23
    //   405: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   408: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   411: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   414: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   417: aload #7
    //   419: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   422: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   425: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   428: invokevirtual m_123342_ : ()I
    //   431: i2d
    //   432: dstore #13
    //   434: aload #7
    //   436: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   439: new net/minecraft/world/level/ClipContext
    //   442: dup
    //   443: aload #7
    //   445: fconst_1
    //   446: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   449: aload #7
    //   451: fconst_1
    //   452: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   455: aload #7
    //   457: fconst_1
    //   458: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   461: dload #23
    //   463: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   466: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   469: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
    //   472: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   475: aload #7
    //   477: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   480: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   483: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   486: invokevirtual m_123343_ : ()I
    //   489: i2d
    //   490: dstore #15
    //   492: new net/minecraft/world/phys/Vec3
    //   495: dup
    //   496: dload #11
    //   498: dload #13
    //   500: dload #15
    //   502: invokespecial <init> : (DDD)V
    //   505: astore #28
    //   507: aload_0
    //   508: ldc net/minecraft/world/entity/Entity
    //   510: new net/minecraft/world/phys/AABB
    //   513: dup
    //   514: aload #28
    //   516: aload #28
    //   518: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   521: ldc2_w 6.0
    //   524: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   527: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   532: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   537: astore #29
    //   539: aload #29
    //   541: invokeinterface iterator : ()Ljava/util/Iterator;
    //   546: astore #30
    //   548: aload #30
    //   550: invokeinterface hasNext : ()Z
    //   555: ifeq -> 655
    //   558: aload #30
    //   560: invokeinterface next : ()Ljava/lang/Object;
    //   565: checkcast net/minecraft/world/entity/Entity
    //   568: astore #31
    //   570: aload #7
    //   572: aload #31
    //   574: if_acmpeq -> 652
    //   577: aload_0
    //   578: aload #7
    //   580: aload #31
    //   582: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   585: ifeq -> 652
    //   588: aload #31
    //   590: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   593: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   596: new net/minecraft/resources/ResourceLocation
    //   599: dup
    //   600: ldc 'forge:ranged_ammo'
    //   602: invokespecial <init> : (Ljava/lang/String;)V
    //   605: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   608: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   611: ifne -> 652
    //   614: iconst_1
    //   615: istore #10
    //   617: aload #31
    //   619: invokevirtual m_20185_ : ()D
    //   622: dstore #11
    //   624: aload #31
    //   626: invokevirtual m_20186_ : ()D
    //   629: aload #31
    //   631: invokevirtual m_20206_ : ()F
    //   634: f2d
    //   635: ldc2_w 0.5
    //   638: dmul
    //   639: dadd
    //   640: dstore #13
    //   642: aload #31
    //   644: invokevirtual m_20189_ : ()D
    //   647: dstore #15
    //   649: goto -> 655
    //   652: goto -> 548
    //   655: iload #10
    //   657: ifeq -> 663
    //   660: goto -> 677
    //   663: dload #23
    //   665: ldc2_w 6.0
    //   668: dadd
    //   669: dstore #23
    //   671: iinc #27, 1
    //   674: goto -> 311
    //   677: aload #7
    //   679: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   682: ldc 'x_pos'
    //   684: dload #11
    //   686: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   689: aload #7
    //   691: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   694: ldc 'y_pos'
    //   696: dload #13
    //   698: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   701: aload #7
    //   703: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   706: ldc 'z_pos'
    //   708: dload #15
    //   710: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   713: iconst_0
    //   714: istore #27
    //   716: iload #27
    //   718: sipush #255
    //   721: if_icmpge -> 839
    //   724: aload_0
    //   725: aload #7
    //   727: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   730: ldc 'x_pos'
    //   732: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   735: aload #7
    //   737: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   740: ldc 'y_pos'
    //   742: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   745: aload #7
    //   747: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   750: ldc 'z_pos'
    //   752: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   755: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   758: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   763: invokevirtual m_60815_ : ()Z
    //   766: ifne -> 784
    //   769: aload #7
    //   771: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   774: ldc 'y_pos'
    //   776: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   779: dconst_0
    //   780: dcmpg
    //   781: ifge -> 811
    //   784: aload #7
    //   786: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   789: ldc 'y_pos'
    //   791: aload #7
    //   793: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   796: ldc 'y_pos'
    //   798: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   801: ldc2_w 12.0
    //   804: dsub
    //   805: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   808: goto -> 839
    //   811: aload #7
    //   813: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   816: ldc 'y_pos'
    //   818: aload #7
    //   820: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   823: ldc 'y_pos'
    //   825: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   828: dconst_1
    //   829: dsub
    //   830: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   833: iinc #27, 1
    //   836: goto -> 716
    //   839: aload #7
    //   841: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   844: ldc 'x_pos'
    //   846: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   849: dstore #11
    //   851: aload #7
    //   853: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   856: ldc 'y_pos'
    //   858: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   861: dstore #13
    //   863: aload #7
    //   865: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   868: ldc 'z_pos'
    //   870: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   873: dstore #15
    //   875: aload #7
    //   877: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   880: ldc 'cnt1'
    //   882: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   885: ldc2_w 10.0
    //   888: dcmpg
    //   889: ifge -> 994
    //   892: aload_0
    //   893: instanceof net/minecraft/server/level/ServerLevel
    //   896: ifeq -> 930
    //   899: aload_0
    //   900: checkcast net/minecraft/server/level/ServerLevel
    //   903: astore #27
    //   905: aload #27
    //   907: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   910: dload #11
    //   912: dload #13
    //   914: dload #15
    //   916: bipush #60
    //   918: ldc2_w 0.75
    //   921: dconst_0
    //   922: ldc2_w 0.75
    //   925: dconst_0
    //   926: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   929: pop
    //   930: aload #7
    //   932: instanceof net/minecraft/world/entity/LivingEntity
    //   935: ifeq -> 985
    //   938: aload #7
    //   940: checkcast net/minecraft/world/entity/LivingEntity
    //   943: astore #27
    //   945: aload #27
    //   947: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   950: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   953: invokevirtual get : ()Ljava/lang/Object;
    //   956: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   959: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   962: ifeq -> 985
    //   965: aload #27
    //   967: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
    //   970: invokevirtual get : ()Ljava/lang/Object;
    //   973: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   976: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   979: ldc2_w 20.0
    //   982: invokevirtual m_22100_ : (D)V
    //   985: aload_0
    //   986: aload #7
    //   988: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   991: goto -> 1924
    //   994: aload #7
    //   996: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   999: ldc 'cnt1'
    //   1001: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1004: ldc2_w 15.0
    //   1007: dcmpg
    //   1008: ifge -> 1058
    //   1011: aload_0
    //   1012: instanceof net/minecraft/server/level/ServerLevel
    //   1015: ifeq -> 1055
    //   1018: aload_0
    //   1019: checkcast net/minecraft/server/level/ServerLevel
    //   1022: astore #27
    //   1024: aload #27
    //   1026: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1029: invokevirtual get : ()Ljava/lang/Object;
    //   1032: checkcast net/minecraft/core/particles/SimpleParticleType
    //   1035: dload #11
    //   1037: dload #13
    //   1039: dload #15
    //   1041: bipush #60
    //   1043: ldc2_w 0.5
    //   1046: dconst_1
    //   1047: ldc2_w 0.5
    //   1050: dconst_0
    //   1051: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1054: pop
    //   1055: goto -> 1924
    //   1058: aload #7
    //   1060: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1063: ldc 'cnt1'
    //   1065: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1068: ldc2_w 15.0
    //   1071: dcmpl
    //   1072: ifne -> 1895
    //   1075: aload_0
    //   1076: instanceof net/minecraft/server/level/ServerLevel
    //   1079: ifeq -> 1115
    //   1082: aload_0
    //   1083: checkcast net/minecraft/server/level/ServerLevel
    //   1086: astore #27
    //   1088: aload #27
    //   1090: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   1093: dload #11
    //   1095: dload #13
    //   1097: dload #15
    //   1099: bipush #60
    //   1101: ldc2_w 0.5
    //   1104: dconst_1
    //   1105: ldc2_w 0.5
    //   1108: ldc2_w 0.25
    //   1111: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   1114: pop
    //   1115: aload #7
    //   1117: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1120: ldc_w 'friend_num'
    //   1123: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1126: dconst_0
    //   1127: dcmpl
    //   1128: ifne -> 1145
    //   1131: aload #7
    //   1133: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1136: ldc_w 'friend_num'
    //   1139: invokestatic random : ()D
    //   1142: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1145: aload_0
    //   1146: instanceof net/minecraft/server/level/ServerLevel
    //   1149: ifeq -> 1844
    //   1152: aload_0
    //   1153: checkcast net/minecraft/server/level/ServerLevel
    //   1156: astore #27
    //   1158: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.GREAT_SERPENT : Lnet/minecraftforge/registries/RegistryObject;
    //   1161: invokevirtual get : ()Ljava/lang/Object;
    //   1164: checkcast net/minecraft/world/entity/EntityType
    //   1167: aload #27
    //   1169: aconst_null
    //   1170: aconst_null
    //   1171: dload #11
    //   1173: dload #13
    //   1175: dload #15
    //   1177: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1180: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1183: iconst_0
    //   1184: iconst_0
    //   1185: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1188: astore #28
    //   1190: aload #28
    //   1192: ifnull -> 1844
    //   1195: aload #28
    //   1197: aload_0
    //   1198: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1203: invokeinterface m_188501_ : ()F
    //   1208: ldc_w 360.0
    //   1211: fmul
    //   1212: invokevirtual m_146922_ : (F)V
    //   1215: aload #28
    //   1217: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1220: ldc_w 'OWNER_UUID'
    //   1223: aload #7
    //   1225: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   1228: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1231: aload #28
    //   1233: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1236: ldc_w 'skill'
    //   1239: dconst_1
    //   1240: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1243: aload #28
    //   1245: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1248: ldc_w 'mode'
    //   1251: dconst_1
    //   1252: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1255: aload #28
    //   1257: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1260: ldc 'cnt1'
    //   1262: ldc2_w 3.0
    //   1265: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1268: aload #28
    //   1270: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1273: ldc_w 'cnt2'
    //   1276: dconst_1
    //   1277: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1280: aload #28
    //   1282: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1285: ldc_w 'friend_num2'
    //   1288: aload #7
    //   1290: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1293: ldc_w 'friend_num'
    //   1296: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1299: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1302: aload #28
    //   1304: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1307: ldc_w 'friend_num_worker'
    //   1310: aload #7
    //   1312: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1315: ldc_w 'friend_num'
    //   1318: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1321: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1324: aload #7
    //   1326: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1329: ldc_w 'TenShadowsTechnique5'
    //   1332: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1335: dconst_1
    //   1336: dcmpl
    //   1337: ifeq -> 1401
    //   1340: aload #7
    //   1342: instanceof net/minecraft/server/level/ServerPlayer
    //   1345: ifeq -> 1790
    //   1348: aload #7
    //   1350: checkcast net/minecraft/server/level/ServerPlayer
    //   1353: astore #29
    //   1355: aload #29
    //   1357: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1360: instanceof net/minecraft/server/level/ServerLevel
    //   1363: ifeq -> 1790
    //   1366: aload #29
    //   1368: invokevirtual m_8960_ : ()Lnet/minecraft/server/PlayerAdvancements;
    //   1371: aload #29
    //   1373: getfield f_8924_ : Lnet/minecraft/server/MinecraftServer;
    //   1376: invokevirtual m_129889_ : ()Lnet/minecraft/server/ServerAdvancementManager;
    //   1379: new net/minecraft/resources/ResourceLocation
    //   1382: dup
    //   1383: ldc_w 'jujutsucraft:skill_great_serpent'
    //   1386: invokespecial <init> : (Ljava/lang/String;)V
    //   1389: invokevirtual m_136041_ : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/advancements/Advancement;
    //   1392: invokevirtual m_135996_ : (Lnet/minecraft/advancements/Advancement;)Lnet/minecraft/advancements/AdvancementProgress;
    //   1395: invokevirtual m_8193_ : ()Z
    //   1398: ifeq -> 1790
    //   1401: aload #28
    //   1403: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1406: ldc_w 'friend_num'
    //   1409: aload #7
    //   1411: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1414: ldc_w 'friend_num'
    //   1417: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1420: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1423: aload #28
    //   1425: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1428: ldc_w 'Ambush'
    //   1431: iconst_1
    //   1432: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1435: aload #28
    //   1437: instanceof net/minecraft/world/entity/LivingEntity
    //   1440: ifeq -> 1613
    //   1443: aload #28
    //   1445: checkcast net/minecraft/world/entity/LivingEntity
    //   1448: astore #30
    //   1450: aload #30
    //   1452: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1455: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1458: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1461: ifeq -> 1613
    //   1464: aload #30
    //   1466: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1469: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1472: aload #28
    //   1474: instanceof net/minecraft/world/entity/LivingEntity
    //   1477: ifeq -> 1515
    //   1480: aload #28
    //   1482: checkcast net/minecraft/world/entity/LivingEntity
    //   1485: astore #31
    //   1487: aload #31
    //   1489: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1492: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1495: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1498: ifeq -> 1515
    //   1501: aload #31
    //   1503: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1506: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1509: invokevirtual m_22115_ : ()D
    //   1512: goto -> 1516
    //   1515: dconst_0
    //   1516: aload #7
    //   1518: instanceof net/minecraft/world/entity/LivingEntity
    //   1521: ifeq -> 1559
    //   1524: aload #7
    //   1526: checkcast net/minecraft/world/entity/LivingEntity
    //   1529: astore #32
    //   1531: aload #32
    //   1533: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   1536: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1539: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   1542: ifeq -> 1559
    //   1545: aload #32
    //   1547: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   1550: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   1553: invokevirtual m_22115_ : ()D
    //   1556: goto -> 1560
    //   1559: dconst_0
    //   1560: aload #7
    //   1562: instanceof net/minecraft/world/entity/LivingEntity
    //   1565: ifeq -> 1600
    //   1568: aload #7
    //   1570: checkcast net/minecraft/world/entity/LivingEntity
    //   1573: astore #33
    //   1575: aload #33
    //   1577: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1580: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1583: ifeq -> 1600
    //   1586: aload #33
    //   1588: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1591: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1594: invokevirtual m_19564_ : ()I
    //   1597: goto -> 1601
    //   1600: iconst_0
    //   1601: iconst_3
    //   1602: imul
    //   1603: i2d
    //   1604: dadd
    //   1605: ldc2_w 0.5
    //   1608: dmul
    //   1609: dadd
    //   1610: invokevirtual m_22100_ : (D)V
    //   1613: aload #28
    //   1615: instanceof net/minecraft/world/entity/LivingEntity
    //   1618: ifeq -> 1705
    //   1621: aload #28
    //   1623: checkcast net/minecraft/world/entity/LivingEntity
    //   1626: astore #30
    //   1628: aload #30
    //   1630: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1633: invokevirtual m_5776_ : ()Z
    //   1636: ifne -> 1705
    //   1639: aload #30
    //   1641: new net/minecraft/world/effect/MobEffectInstance
    //   1644: dup
    //   1645: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1648: ldc_w 2147483647
    //   1651: aload #7
    //   1653: instanceof net/minecraft/world/entity/LivingEntity
    //   1656: ifeq -> 1691
    //   1659: aload #7
    //   1661: checkcast net/minecraft/world/entity/LivingEntity
    //   1664: astore #31
    //   1666: aload #31
    //   1668: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1671: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1674: ifeq -> 1691
    //   1677: aload #31
    //   1679: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   1682: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1685: invokevirtual m_19564_ : ()I
    //   1688: goto -> 1692
    //   1691: iconst_0
    //   1692: iconst_1
    //   1693: invokestatic max : (II)I
    //   1696: iconst_0
    //   1697: iconst_0
    //   1698: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1701: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1704: pop
    //   1705: aload #28
    //   1707: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1710: ldc_w 'Player'
    //   1713: aload #7
    //   1715: instanceof net/minecraft/world/entity/player/Player
    //   1718: ifne -> 1735
    //   1721: aload #7
    //   1723: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1726: ldc_w 'Player'
    //   1729: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1732: ifeq -> 1739
    //   1735: iconst_1
    //   1736: goto -> 1740
    //   1739: iconst_0
    //   1740: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1743: aload #28
    //   1745: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1748: ldc_w 'JujutsuSorcerer'
    //   1751: aload #7
    //   1753: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1756: ldc_w 'JujutsuSorcerer'
    //   1759: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1762: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1765: aload #28
    //   1767: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1770: ldc_w 'CurseUser'
    //   1773: aload #7
    //   1775: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1778: ldc_w 'CurseUser'
    //   1781: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1784: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1787: goto -> 1806
    //   1790: aload #28
    //   1792: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1795: ldc_w 'TARGET_UUID'
    //   1798: aload #7
    //   1800: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   1803: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1806: aload #7
    //   1808: instanceof net/minecraft/world/entity/player/Player
    //   1811: ifeq -> 1836
    //   1814: aload #28
    //   1816: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1819: ldc_w 'BaseCursePower'
    //   1822: aload #7
    //   1824: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1827: ldc_w 'cnt10'
    //   1830: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1833: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1836: aload #27
    //   1838: aload #28
    //   1840: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1843: pop
    //   1844: aload #7
    //   1846: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1849: ldc_w 'TenShadowsTechnique5'
    //   1852: ldc2_w -1.0
    //   1855: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1858: iconst_1
    //   1859: istore #27
    //   1861: aload #7
    //   1863: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
    //   1866: aconst_null
    //   1867: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
    //   1870: iload #27
    //   1872: aload #7
    //   1874: <illegal opcode> accept : (ZLnet/minecraft/world/entity/Entity;)Lnet/minecraftforge/common/util/NonNullConsumer;
    //   1879: invokevirtual ifPresent : (Lnet/minecraftforge/common/util/NonNullConsumer;)V
    //   1882: aload_0
    //   1883: dload_1
    //   1884: dload_3
    //   1885: dload #5
    //   1887: aload #7
    //   1889: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1892: goto -> 1924
    //   1895: aload #7
    //   1897: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1900: ldc 'cnt1'
    //   1902: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1905: ldc2_w 25.0
    //   1908: dcmpl
    //   1909: ifle -> 1924
    //   1912: aload #7
    //   1914: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1917: ldc_w 'skill'
    //   1920: dconst_0
    //   1921: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1924: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #33	-> 0
    //   #34	-> 5
    //   #35	-> 6
    //   #36	-> 9
    //   #37	-> 12
    //   #38	-> 15
    //   #39	-> 18
    //   #40	-> 21
    //   #41	-> 24
    //   #42	-> 27
    //   #43	-> 30
    //   #44	-> 33
    //   #45	-> 36
    //   #46	-> 39
    //   #47	-> 61
    //   #48	-> 69
    //   #49	-> 95
    //   #51	-> 117
    //   #52	-> 132
    //   #53	-> 142
    //   #54	-> 172
    //   #55	-> 201
    //   #56	-> 263
    //   #57	-> 292
    //   #59	-> 303
    //   #60	-> 308
    //   #61	-> 318
    //   #62	-> 376
    //   #63	-> 434
    //   #65	-> 492
    //   #66	-> 507
    //   #67	-> 539
    //   #68	-> 570
    //   #69	-> 577
    //   #70	-> 614
    //   #71	-> 617
    //   #72	-> 624
    //   #73	-> 642
    //   #74	-> 649
    //   #77	-> 652
    //   #79	-> 655
    //   #80	-> 660
    //   #82	-> 663
    //   #60	-> 671
    //   #84	-> 677
    //   #85	-> 689
    //   #86	-> 701
    //   #87	-> 713
    //   #88	-> 724
    //   #89	-> 771
    //   #90	-> 784
    //   #91	-> 808
    //   #93	-> 811
    //   #87	-> 833
    //   #96	-> 839
    //   #97	-> 851
    //   #98	-> 863
    //   #99	-> 875
    //   #100	-> 892
    //   #101	-> 905
    //   #102	-> 930
    //   #103	-> 965
    //   #104	-> 985
    //   #105	-> 994
    //   #106	-> 1011
    //   #107	-> 1024
    //   #108	-> 1058
    //   #109	-> 1075
    //   #110	-> 1088
    //   #111	-> 1115
    //   #112	-> 1131
    //   #114	-> 1145
    //   #115	-> 1158
    //   #116	-> 1190
    //   #117	-> 1195
    //   #118	-> 1215
    //   #119	-> 1231
    //   #120	-> 1243
    //   #121	-> 1255
    //   #122	-> 1268
    //   #123	-> 1280
    //   #124	-> 1302
    //   #125	-> 1324
    //   #126	-> 1368
    //   #127	-> 1401
    //   #128	-> 1423
    //   #129	-> 1435
    //   #130	-> 1464
    //   #131	-> 1472
    //   #132	-> 1516
    //   #133	-> 1560
    //   #130	-> 1610
    //   #134	-> 1613
    //   #135	-> 1639
    //   #136	-> 1651
    //   #135	-> 1701
    //   #137	-> 1705
    //   #138	-> 1743
    //   #139	-> 1765
    //   #141	-> 1790
    //   #143	-> 1806
    //   #144	-> 1814
    //   #146	-> 1836
    //   #149	-> 1844
    //   #151	-> 1858
    //   #152	-> 1861
    //   #157	-> 1882
    //   #159	-> 1895
    //   #160	-> 1912
    //   #163	-> 1924
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   84	33	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   157	8	27	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   187	8	28	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   216	8	29	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   243	8	28	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   278	8	28	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   570	82	31	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   507	148	28	_center	Lnet/minecraft/world/phys/Vec3;
    //   539	116	29	_entfound	Ljava/util/List;
    //   311	366	27	index0	I
    //   716	123	27	index1	I
    //   905	25	27	_level	Lnet/minecraft/server/level/ServerLevel;
    //   945	40	27	_livingEntity42	Lnet/minecraft/world/entity/LivingEntity;
    //   1024	31	27	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1088	27	27	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1355	46	29	_plr67	Lnet/minecraft/server/level/ServerPlayer;
    //   1487	28	31	_livingEntity74	Lnet/minecraft/world/entity/LivingEntity;
    //   1531	28	32	_livingEntity75	Lnet/minecraft/world/entity/LivingEntity;
    //   1575	25	33	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1450	163	30	_livingEntity78	Lnet/minecraft/world/entity/LivingEntity;
    //   1666	25	31	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1628	77	30	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1190	654	28	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1158	686	27	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   1861	21	27	_setval	Z
    //   0	1925	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1925	1	x	D
    //   0	1925	3	y	D
    //   0	1925	5	z	D
    //   0	1925	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1916	8	logic_a	Z
    //   12	1913	9	logic_b	Z
    //   15	1910	10	SUCCESS	Z
    //   18	1907	11	x_pos	D
    //   21	1904	13	y_pos	D
    //   24	1901	15	z_pos	D
    //   27	1898	17	yaw	D
    //   30	1895	19	picth	D
    //   33	1892	21	NUM_SUM	D
    //   36	1889	23	dis	D
    //   39	1886	25	HP	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   539	116	29	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SummonGreatSerpentProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */