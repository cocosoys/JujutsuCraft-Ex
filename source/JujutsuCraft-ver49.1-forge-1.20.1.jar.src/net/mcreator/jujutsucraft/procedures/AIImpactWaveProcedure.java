package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIImpactWaveProcedure {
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
    //   27: aload_1
    //   28: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   31: dstore #5
    //   33: aload_1
    //   34: invokevirtual m_20185_ : ()D
    //   37: dstore #9
    //   39: aload_1
    //   40: invokevirtual m_20186_ : ()D
    //   43: aload_1
    //   44: invokevirtual m_20206_ : ()F
    //   47: f2d
    //   48: ldc2_w 0.5
    //   51: dmul
    //   52: dadd
    //   53: dstore #11
    //   55: aload_1
    //   56: invokevirtual m_20189_ : ()D
    //   59: dstore #13
    //   61: aload_1
    //   62: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   65: ldc 'cnt1'
    //   67: aload_1
    //   68: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   71: ldc 'cnt1'
    //   73: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   76: dconst_1
    //   77: dadd
    //   78: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   81: dconst_1
    //   82: aload_1
    //   83: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   86: ldc 'cnt6'
    //   88: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   91: ldc2_w 0.1
    //   94: dmul
    //   95: dadd
    //   96: dstore_3
    //   97: aload_1
    //   98: new net/minecraft/world/phys/Vec3
    //   101: dup
    //   102: dconst_0
    //   103: dconst_0
    //   104: dconst_0
    //   105: invokespecial <init> : (DDD)V
    //   108: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
    //   111: aload_1
    //   112: invokevirtual m_20206_ : ()F
    //   115: aload_1
    //   116: invokevirtual m_20205_ : ()F
    //   119: fadd
    //   120: f2d
    //   121: ldc2_w 0.75
    //   124: dmul
    //   125: ldc2_w 4.0
    //   128: dadd
    //   129: dstore #7
    //   131: aload_1
    //   132: instanceof net/mcreator/jujutsucraft/entity/EntityImpactWaveEntity
    //   135: ifeq -> 164
    //   138: aload_1
    //   139: checkcast net/mcreator/jujutsucraft/entity/EntityImpactWaveEntity
    //   142: astore #17
    //   144: aload #17
    //   146: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   149: getstatic net/mcreator/jujutsucraft/entity/EntityImpactWaveEntity.DATA_mode : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   152: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   155: checkcast java/lang/Integer
    //   158: invokevirtual intValue : ()I
    //   161: goto -> 165
    //   164: iconst_0
    //   165: iconst_2
    //   166: if_icmpne -> 182
    //   169: ldc2_w 12.0
    //   172: dstore #15
    //   174: ldc2_w 6.0
    //   177: dstore #5
    //   179: goto -> 253
    //   182: aload_1
    //   183: instanceof net/mcreator/jujutsucraft/entity/EntityImpactWaveEntity
    //   186: ifeq -> 215
    //   189: aload_1
    //   190: checkcast net/mcreator/jujutsucraft/entity/EntityImpactWaveEntity
    //   193: astore #18
    //   195: aload #18
    //   197: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   200: getstatic net/mcreator/jujutsucraft/entity/EntityImpactWaveEntity.DATA_mode : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   203: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   206: checkcast java/lang/Integer
    //   209: invokevirtual intValue : ()I
    //   212: goto -> 216
    //   215: iconst_0
    //   216: iconst_1
    //   217: if_icmpne -> 243
    //   220: ldc2_w 10.0
    //   223: dstore #15
    //   225: ldc2_w 6.0
    //   228: aload_1
    //   229: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   232: ldc 'cnt6'
    //   234: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   237: dadd
    //   238: dstore #5
    //   240: goto -> 253
    //   243: ldc2_w 15.0
    //   246: dstore #15
    //   248: ldc2_w 12.0
    //   251: dstore #5
    //   253: aload_1
    //   254: instanceof net/minecraft/world/entity/LivingEntity
    //   257: ifeq -> 306
    //   260: aload_1
    //   261: checkcast net/minecraft/world/entity/LivingEntity
    //   264: astore #17
    //   266: aload #17
    //   268: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   271: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   274: invokevirtual get : ()Ljava/lang/Object;
    //   277: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   280: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   283: ifeq -> 306
    //   286: aload #17
    //   288: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   291: invokevirtual get : ()Ljava/lang/Object;
    //   294: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   297: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   300: invokevirtual m_22115_ : ()D
    //   303: goto -> 307
    //   306: dconst_0
    //   307: dload #5
    //   309: dcmpg
    //   310: ifge -> 526
    //   313: aload_1
    //   314: instanceof net/minecraft/world/entity/LivingEntity
    //   317: ifeq -> 429
    //   320: aload_1
    //   321: checkcast net/minecraft/world/entity/LivingEntity
    //   324: astore #18
    //   326: aload #18
    //   328: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   331: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   334: invokevirtual get : ()Ljava/lang/Object;
    //   337: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   340: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   343: ifeq -> 429
    //   346: aload #18
    //   348: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   351: invokevirtual get : ()Ljava/lang/Object;
    //   354: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   357: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   360: aload_1
    //   361: instanceof net/minecraft/world/entity/LivingEntity
    //   364: ifeq -> 413
    //   367: aload_1
    //   368: checkcast net/minecraft/world/entity/LivingEntity
    //   371: astore #19
    //   373: aload #19
    //   375: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   378: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   381: invokevirtual get : ()Ljava/lang/Object;
    //   384: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   387: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   390: ifeq -> 413
    //   393: aload #19
    //   395: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   398: invokevirtual get : ()Ljava/lang/Object;
    //   401: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   404: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   407: invokevirtual m_22115_ : ()D
    //   410: goto -> 414
    //   413: dconst_0
    //   414: dload #15
    //   416: dload #5
    //   418: ddiv
    //   419: ldc2_w 1.5
    //   422: invokestatic max : (DD)D
    //   425: dadd
    //   426: invokevirtual m_22100_ : (D)V
    //   429: aload_1
    //   430: astore #18
    //   432: aload #18
    //   434: aload_1
    //   435: invokevirtual m_20185_ : ()D
    //   438: aload_1
    //   439: invokevirtual m_20186_ : ()D
    //   442: dload #15
    //   444: dload #5
    //   446: ddiv
    //   447: ldc2_w 1.5
    //   450: invokestatic max : (DD)D
    //   453: ldc2_w 0.5
    //   456: dmul
    //   457: dsub
    //   458: aload_1
    //   459: invokevirtual m_20189_ : ()D
    //   462: invokevirtual m_6021_ : (DDD)V
    //   465: aload #18
    //   467: instanceof net/minecraft/server/level/ServerPlayer
    //   470: ifeq -> 526
    //   473: aload #18
    //   475: checkcast net/minecraft/server/level/ServerPlayer
    //   478: astore #19
    //   480: aload #19
    //   482: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
    //   485: aload_1
    //   486: invokevirtual m_20185_ : ()D
    //   489: aload_1
    //   490: invokevirtual m_20186_ : ()D
    //   493: dload #15
    //   495: dload #5
    //   497: ddiv
    //   498: ldc2_w 1.5
    //   501: invokestatic max : (DD)D
    //   504: ldc2_w 0.5
    //   507: dmul
    //   508: dsub
    //   509: aload_1
    //   510: invokevirtual m_20189_ : ()D
    //   513: aload #18
    //   515: invokevirtual m_146908_ : ()F
    //   518: aload #18
    //   520: invokevirtual m_146909_ : ()F
    //   523: invokevirtual m_9774_ : (DDDFF)V
    //   526: aload_0
    //   527: instanceof net/minecraft/world/level/Level
    //   530: ifeq -> 749
    //   533: aload_0
    //   534: checkcast net/minecraft/world/level/Level
    //   537: astore #17
    //   539: aload #17
    //   541: invokevirtual m_5776_ : ()Z
    //   544: ifne -> 651
    //   547: aload #17
    //   549: aconst_null
    //   550: dload #9
    //   552: dload #11
    //   554: dload #13
    //   556: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   559: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   562: new net/minecraft/resources/ResourceLocation
    //   565: dup
    //   566: ldc 'entity.generic.explode'
    //   568: invokespecial <init> : (Ljava/lang/String;)V
    //   571: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   576: checkcast net/minecraft/sounds/SoundEvent
    //   579: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   582: aload_1
    //   583: instanceof net/minecraft/world/entity/LivingEntity
    //   586: ifeq -> 635
    //   589: aload_1
    //   590: checkcast net/minecraft/world/entity/LivingEntity
    //   593: astore #18
    //   595: aload #18
    //   597: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   600: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   603: invokevirtual get : ()Ljava/lang/Object;
    //   606: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   609: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   612: ifeq -> 635
    //   615: aload #18
    //   617: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   620: invokevirtual get : ()Ljava/lang/Object;
    //   623: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   626: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   629: invokevirtual m_22115_ : ()D
    //   632: goto -> 636
    //   635: dconst_0
    //   636: ldc2_w 0.1
    //   639: dmul
    //   640: dconst_1
    //   641: dadd
    //   642: d2f
    //   643: ldc 0.5
    //   645: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
    //   648: goto -> 749
    //   651: aload #17
    //   653: dload #9
    //   655: dload #11
    //   657: dload #13
    //   659: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
    //   662: new net/minecraft/resources/ResourceLocation
    //   665: dup
    //   666: ldc 'entity.generic.explode'
    //   668: invokespecial <init> : (Ljava/lang/String;)V
    //   671: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
    //   676: checkcast net/minecraft/sounds/SoundEvent
    //   679: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
    //   682: aload_1
    //   683: instanceof net/minecraft/world/entity/LivingEntity
    //   686: ifeq -> 735
    //   689: aload_1
    //   690: checkcast net/minecraft/world/entity/LivingEntity
    //   693: astore #18
    //   695: aload #18
    //   697: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   700: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   703: invokevirtual get : ()Ljava/lang/Object;
    //   706: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   709: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   712: ifeq -> 735
    //   715: aload #18
    //   717: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   720: invokevirtual get : ()Ljava/lang/Object;
    //   723: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   726: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   729: invokevirtual m_22115_ : ()D
    //   732: goto -> 736
    //   735: dconst_0
    //   736: ldc2_w 0.1
    //   739: dmul
    //   740: dconst_1
    //   741: dadd
    //   742: d2f
    //   743: ldc 0.5
    //   745: iconst_0
    //   746: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
    //   749: aload_1
    //   750: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   753: ldc 'Damage'
    //   755: aload_1
    //   756: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   759: ldc 'cnt1'
    //   761: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   764: dload #15
    //   766: ldc2_w 6.0
    //   769: dsub
    //   770: dcmpl
    //   771: ifle -> 779
    //   774: bipush #18
    //   776: goto -> 781
    //   779: bipush #16
    //   781: i2d
    //   782: dload_3
    //   783: dmul
    //   784: aload_1
    //   785: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   788: ldc 'cnt1'
    //   790: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   793: ldc2_w 0.001
    //   796: dmul
    //   797: dadd
    //   798: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   801: aload_1
    //   802: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   805: ldc 'Range'
    //   807: ldc2_w 1.5
    //   810: dload #7
    //   812: dmul
    //   813: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   816: aload_1
    //   817: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   820: ldc 'knockback'
    //   822: aload_1
    //   823: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   826: ldc 'cnt1'
    //   828: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   831: dload #15
    //   833: ldc2_w 6.0
    //   836: dsub
    //   837: dcmpl
    //   838: ifle -> 855
    //   841: ldc2_w 0.5
    //   844: dload_3
    //   845: dmul
    //   846: ldc2_w 2.0
    //   849: invokestatic min : (DD)D
    //   852: goto -> 858
    //   855: ldc2_w 0.1
    //   858: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   861: aload_1
    //   862: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   865: ldc 'effect'
    //   867: dconst_0
    //   868: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   871: aload_0
    //   872: dload #9
    //   874: dload #11
    //   876: dload #13
    //   878: aload_1
    //   879: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   882: aload_1
    //   883: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   886: ldc 'cnt1'
    //   888: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   891: ldc2_w 6.0
    //   894: drem
    //   895: dconst_1
    //   896: dcmpl
    //   897: ifne -> 948
    //   900: aload_1
    //   901: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   904: ldc 'BlockRange'
    //   906: ldc2_w 0.5
    //   909: dload #7
    //   911: dmul
    //   912: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   915: aload_1
    //   916: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   919: ldc 'BlockDamage'
    //   921: ldc2_w 8.0
    //   924: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   927: aload_1
    //   928: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   931: ldc 'noParticle'
    //   933: iconst_1
    //   934: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   937: aload_0
    //   938: dload #9
    //   940: dload #11
    //   942: dload #13
    //   944: aload_1
    //   945: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   948: aload_1
    //   949: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   952: ldc 'Range'
    //   954: ldc2_w 1.5
    //   957: dload #7
    //   959: dmul
    //   960: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   963: aload_1
    //   964: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   967: ldc 'knockback'
    //   969: aload_1
    //   970: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   973: ldc 'cnt1'
    //   975: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   978: dload #15
    //   980: ldc2_w 6.0
    //   983: dsub
    //   984: dcmpl
    //   985: ifle -> 1002
    //   988: ldc2_w 0.5
    //   991: dload_3
    //   992: dmul
    //   993: ldc2_w 2.0
    //   996: invokestatic min : (DD)D
    //   999: goto -> 1005
    //   1002: ldc2_w 0.1
    //   1005: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1008: aload_0
    //   1009: dload #9
    //   1011: dload #11
    //   1013: dload #13
    //   1015: aload_1
    //   1016: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1019: aload_0
    //   1020: instanceof net/minecraft/server/level/ServerLevel
    //   1023: ifeq -> 1123
    //   1026: aload_0
    //   1027: checkcast net/minecraft/server/level/ServerLevel
    //   1030: astore #17
    //   1032: aload #17
    //   1034: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1037: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1040: new net/minecraft/commands/CommandSourceStack
    //   1043: dup
    //   1044: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1047: new net/minecraft/world/phys/Vec3
    //   1050: dup
    //   1051: dload #9
    //   1053: dload #11
    //   1055: dload #13
    //   1057: invokespecial <init> : (DDD)V
    //   1060: getstatic net/minecraft/world/phys/Vec2.f_82462_ : Lnet/minecraft/world/phys/Vec2;
    //   1063: aload #17
    //   1065: iconst_4
    //   1066: ldc_w ''
    //   1069: ldc_w ''
    //   1072: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1075: aload #17
    //   1077: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1080: aconst_null
    //   1081: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1084: invokevirtual m_81324_ : ()Lnet/minecraft/commands/CommandSourceStack;
    //   1087: dload #7
    //   1089: ldc2_w 0.1
    //   1092: dmul
    //   1093: dload #7
    //   1095: ldc2_w 0.1
    //   1098: dmul
    //   1099: dload #7
    //   1101: ldc2_w 0.1
    //   1104: dmul
    //   1105: ldc2_w 2.0
    //   1108: dload #7
    //   1110: dmul
    //   1111: invokestatic round : (D)J
    //   1114: <illegal opcode> makeConcatWithConstants : (DDDJ)Ljava/lang/String;
    //   1119: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1122: pop
    //   1123: aload_1
    //   1124: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1127: ldc 'cnt1'
    //   1129: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1132: dload #15
    //   1134: dcmpl
    //   1135: ifle -> 1152
    //   1138: aload_1
    //   1139: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1142: invokevirtual m_5776_ : ()Z
    //   1145: ifne -> 1152
    //   1148: aload_1
    //   1149: invokevirtual m_146870_ : ()V
    //   1152: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #25	-> 0
    //   #26	-> 4
    //   #27	-> 5
    //   #28	-> 7
    //   #29	-> 9
    //   #30	-> 12
    //   #31	-> 15
    //   #32	-> 18
    //   #33	-> 21
    //   #34	-> 24
    //   #35	-> 27
    //   #36	-> 33
    //   #37	-> 39
    //   #38	-> 55
    //   #39	-> 61
    //   #40	-> 81
    //   #41	-> 97
    //   #42	-> 111
    //   #43	-> 131
    //   #44	-> 169
    //   #45	-> 174
    //   #46	-> 182
    //   #47	-> 220
    //   #48	-> 225
    //   #50	-> 243
    //   #51	-> 248
    //   #53	-> 253
    //   #54	-> 313
    //   #55	-> 346
    //   #56	-> 360
    //   #57	-> 422
    //   #55	-> 426
    //   #59	-> 429
    //   #60	-> 432
    //   #61	-> 465
    //   #62	-> 480
    //   #65	-> 526
    //   #66	-> 539
    //   #67	-> 547
    //   #68	-> 582
    //   #69	-> 615
    //   #70	-> 635
    //   #67	-> 645
    //   #73	-> 651
    //   #74	-> 682
    //   #75	-> 715
    //   #76	-> 735
    //   #73	-> 746
    //   #80	-> 749
    //   #81	-> 801
    //   #82	-> 816
    //   #83	-> 861
    //   #84	-> 871
    //   #85	-> 882
    //   #86	-> 900
    //   #87	-> 915
    //   #88	-> 927
    //   #89	-> 937
    //   #91	-> 948
    //   #92	-> 963
    //   #93	-> 1008
    //   #94	-> 1019
    //   #95	-> 1032
    //   #96	-> 1111
    //   #95	-> 1119
    //   #97	-> 1123
    //   #98	-> 1138
    //   #99	-> 1148
    //   #101	-> 1152
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   144	20	17	_datEntI	Lnet/mcreator/jujutsucraft/entity/EntityImpactWaveEntity;
    //   195	20	18	_datEntI	Lnet/mcreator/jujutsucraft/entity/EntityImpactWaveEntity;
    //   266	40	17	_livingEntity13	Lnet/minecraft/world/entity/LivingEntity;
    //   373	40	19	_livingEntity14	Lnet/minecraft/world/entity/LivingEntity;
    //   326	103	18	_livingEntity15	Lnet/minecraft/world/entity/LivingEntity;
    //   480	46	19	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
    //   432	94	18	_ent	Lnet/minecraft/world/entity/Entity;
    //   595	40	18	_livingEntity20	Lnet/minecraft/world/entity/LivingEntity;
    //   695	40	18	_livingEntity20	Lnet/minecraft/world/entity/LivingEntity;
    //   539	210	17	_level	Lnet/minecraft/world/level/Level;
    //   1032	91	17	_level	Lnet/minecraft/server/level/ServerLevel;
    //   0	1153	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1153	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	1146	2	logic_a	Z
    //   9	1144	3	CNT6	D
    //   12	1141	5	size	D
    //   15	1138	7	range	D
    //   18	1135	9	x_pos	D
    //   21	1132	11	y_pos	D
    //   24	1129	13	z_pos	D
    //   27	1126	15	life	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIImpactWaveProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */