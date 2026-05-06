package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AIShikigamiDhruvLakdawallaProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
    //   9: iconst_0
    //   10: istore #9
    //   12: aconst_null
    //   13: astore #10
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
    //   39: dconst_0
    //   40: dstore #27
    //   42: aload #7
    //   44: invokevirtual m_6084_ : ()Z
    //   47: ifeq -> 1557
    //   50: aload #7
    //   52: instanceof net/minecraft/world/entity/LivingEntity
    //   55: ifeq -> 104
    //   58: aload #7
    //   60: checkcast net/minecraft/world/entity/LivingEntity
    //   63: astore #29
    //   65: aload #29
    //   67: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   70: invokevirtual m_5776_ : ()Z
    //   73: ifne -> 104
    //   76: aload #29
    //   78: new net/minecraft/world/effect/MobEffectInstance
    //   81: dup
    //   82: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_BACK_STEP : Lnet/minecraftforge/registries/RegistryObject;
    //   85: invokevirtual get : ()Ljava/lang/Object;
    //   88: checkcast net/minecraft/world/effect/MobEffect
    //   91: bipush #10
    //   93: bipush #9
    //   95: iconst_0
    //   96: iconst_0
    //   97: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   100: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   103: pop
    //   104: aload #7
    //   106: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   109: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   112: new net/minecraft/resources/ResourceLocation
    //   115: dup
    //   116: ldc 'forge:ranged_ammo'
    //   118: invokespecial <init> : (Ljava/lang/String;)V
    //   121: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   124: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   127: ifne -> 631
    //   130: aload_0
    //   131: dload_1
    //   132: dload_3
    //   133: dload #5
    //   135: aload #7
    //   137: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   140: aload #7
    //   142: instanceof net/mcreator/jujutsucraft/entity/ShikigamiPterosaurEntity
    //   145: ifeq -> 157
    //   148: aload_0
    //   149: aload #7
    //   151: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   154: goto -> 362
    //   157: aload #7
    //   159: instanceof net/mcreator/jujutsucraft/entity/ShikigamiHeterocephalusGlaberEntity
    //   162: ifeq -> 362
    //   165: aload #7
    //   167: instanceof net/minecraft/world/entity/LivingEntity
    //   170: ifeq -> 220
    //   173: aload #7
    //   175: checkcast net/minecraft/world/entity/LivingEntity
    //   178: astore #29
    //   180: aload #29
    //   182: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   185: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   188: invokevirtual get : ()Ljava/lang/Object;
    //   191: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   194: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   197: ifeq -> 220
    //   200: aload #29
    //   202: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   205: invokevirtual get : ()Ljava/lang/Object;
    //   208: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   211: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   214: invokevirtual m_22115_ : ()D
    //   217: goto -> 221
    //   220: dconst_0
    //   221: ldc2_w 6.0
    //   224: dcmpg
    //   225: ifge -> 362
    //   228: aload #7
    //   230: instanceof net/minecraft/world/entity/LivingEntity
    //   233: ifeq -> 346
    //   236: aload #7
    //   238: checkcast net/minecraft/world/entity/LivingEntity
    //   241: astore #30
    //   243: aload #30
    //   245: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   248: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   251: invokevirtual get : ()Ljava/lang/Object;
    //   254: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   257: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   260: ifeq -> 346
    //   263: aload #30
    //   265: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   268: invokevirtual get : ()Ljava/lang/Object;
    //   271: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   274: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   277: aload #7
    //   279: instanceof net/minecraft/world/entity/LivingEntity
    //   282: ifeq -> 332
    //   285: aload #7
    //   287: checkcast net/minecraft/world/entity/LivingEntity
    //   290: astore #31
    //   292: aload #31
    //   294: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   297: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   300: invokevirtual get : ()Ljava/lang/Object;
    //   303: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   306: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   309: ifeq -> 332
    //   312: aload #31
    //   314: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.SIZE : Lnet/minecraftforge/registries/RegistryObject;
    //   317: invokevirtual get : ()Ljava/lang/Object;
    //   320: checkcast net/minecraft/world/entity/ai/attributes/Attribute
    //   323: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   326: invokevirtual m_22115_ : ()D
    //   329: goto -> 333
    //   332: dconst_0
    //   333: ldc2_w 0.1
    //   336: dadd
    //   337: ldc2_w 6.0
    //   340: invokestatic min : (DD)D
    //   343: invokevirtual m_22100_ : (D)V
    //   346: aload #7
    //   348: aload #7
    //   350: invokevirtual getStepHeight : ()F
    //   353: f2d
    //   354: ldc2_w 0.01
    //   357: dadd
    //   358: d2f
    //   359: invokevirtual m_274367_ : (F)V
    //   362: ldc2_w 2
    //   365: aload #7
    //   367: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   370: ldc 'Strength'
    //   372: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   375: ldc2_w 0.5
    //   378: dmul
    //   379: invokestatic round : (D)J
    //   382: ladd
    //   383: l2d
    //   384: dstore #27
    //   386: dload #27
    //   388: aload #7
    //   390: instanceof net/minecraft/world/entity/LivingEntity
    //   393: ifeq -> 431
    //   396: aload #7
    //   398: checkcast net/minecraft/world/entity/LivingEntity
    //   401: astore #29
    //   403: aload #29
    //   405: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
    //   408: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   411: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
    //   414: ifeq -> 431
    //   417: aload #29
    //   419: getstatic net/minecraft/world/entity/ai/attributes/Attributes.f_22281_ : Lnet/minecraft/world/entity/ai/attributes/Attribute;
    //   422: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
    //   425: invokevirtual m_22115_ : ()D
    //   428: goto -> 432
    //   431: dconst_0
    //   432: ldc2_w 3.0
    //   435: dmul
    //   436: dadd
    //   437: ldc2_w 4.0
    //   440: ddiv
    //   441: ldc2_w 3.0
    //   444: invokestatic min : (DD)D
    //   447: invokestatic floor : (D)D
    //   450: invokestatic round : (D)J
    //   453: l2d
    //   454: dstore #15
    //   456: aload #7
    //   458: instanceof net/minecraft/world/entity/LivingEntity
    //   461: ifeq -> 482
    //   464: aload #7
    //   466: checkcast net/minecraft/world/entity/LivingEntity
    //   469: astore #29
    //   471: aload #29
    //   473: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   476: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   479: ifne -> 531
    //   482: aload #7
    //   484: instanceof net/minecraft/world/entity/LivingEntity
    //   487: ifeq -> 531
    //   490: aload #7
    //   492: checkcast net/minecraft/world/entity/LivingEntity
    //   495: astore #30
    //   497: aload #30
    //   499: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   502: invokevirtual m_5776_ : ()Z
    //   505: ifne -> 531
    //   508: aload #30
    //   510: new net/minecraft/world/effect/MobEffectInstance
    //   513: dup
    //   514: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   517: ldc 2147483647
    //   519: dload #27
    //   521: d2i
    //   522: iconst_0
    //   523: iconst_0
    //   524: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   527: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   530: pop
    //   531: aload #7
    //   533: instanceof net/minecraft/world/entity/LivingEntity
    //   536: ifeq -> 571
    //   539: aload #7
    //   541: checkcast net/minecraft/world/entity/LivingEntity
    //   544: astore #29
    //   546: aload #29
    //   548: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   551: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   554: ifeq -> 571
    //   557: aload #29
    //   559: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   562: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   565: invokevirtual m_19564_ : ()I
    //   568: goto -> 572
    //   571: iconst_0
    //   572: i2d
    //   573: dload #15
    //   575: dcmpg
    //   576: ifge -> 722
    //   579: aload #7
    //   581: instanceof net/minecraft/world/entity/LivingEntity
    //   584: ifeq -> 628
    //   587: aload #7
    //   589: checkcast net/minecraft/world/entity/LivingEntity
    //   592: astore #30
    //   594: aload #30
    //   596: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   599: invokevirtual m_5776_ : ()Z
    //   602: ifne -> 628
    //   605: aload #30
    //   607: new net/minecraft/world/effect/MobEffectInstance
    //   610: dup
    //   611: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   614: ldc 2147483647
    //   616: dload #15
    //   618: d2i
    //   619: iconst_0
    //   620: iconst_0
    //   621: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   624: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   627: pop
    //   628: goto -> 722
    //   631: aload #7
    //   633: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   636: ldc 'skill'
    //   638: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   641: dconst_0
    //   642: dcmpg
    //   643: ifgt -> 722
    //   646: aload_0
    //   647: instanceof net/minecraft/server/level/ServerLevel
    //   650: ifeq -> 706
    //   653: aload_0
    //   654: checkcast net/minecraft/server/level/ServerLevel
    //   657: astore #29
    //   659: aload #29
    //   661: getstatic net/minecraft/core/particles/ParticleTypes.f_123765_ : Lnet/minecraft/core/particles/SimpleParticleType;
    //   664: aload #7
    //   666: invokevirtual m_20185_ : ()D
    //   669: aload #7
    //   671: invokevirtual m_20186_ : ()D
    //   674: aload #7
    //   676: invokevirtual m_20206_ : ()F
    //   679: f2d
    //   680: ldc2_w 0.5
    //   683: dmul
    //   684: dadd
    //   685: aload #7
    //   687: invokevirtual m_20189_ : ()D
    //   690: bipush #10
    //   692: ldc2_w 0.25
    //   695: ldc2_w 0.25
    //   698: ldc2_w 0.25
    //   701: dconst_0
    //   702: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
    //   705: pop
    //   706: aload #7
    //   708: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   711: invokevirtual m_5776_ : ()Z
    //   714: ifne -> 722
    //   717: aload #7
    //   719: invokevirtual m_146870_ : ()V
    //   722: aload #7
    //   724: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   727: ldc 'skill'
    //   729: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   732: dconst_1
    //   733: dcmpl
    //   734: ifne -> 831
    //   737: aload_0
    //   738: dload_1
    //   739: dload_3
    //   740: dload #5
    //   742: aload #7
    //   744: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   747: aload #7
    //   749: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   752: ldc 'cnt_x'
    //   754: ldc2_w -100.0
    //   757: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   760: aload #7
    //   762: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   765: ldc 'skill'
    //   767: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   770: dconst_0
    //   771: dcmpl
    //   772: ifne -> 1065
    //   775: aload #7
    //   777: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   780: ldc 'continue'
    //   782: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   785: dconst_0
    //   786: dcmpl
    //   787: ifle -> 823
    //   790: aload #7
    //   792: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   795: ldc 'continue'
    //   797: aload #7
    //   799: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   802: ldc 'continue'
    //   804: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   807: dconst_1
    //   808: dsub
    //   809: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   812: aload #7
    //   814: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   817: ldc 'skill'
    //   819: dconst_1
    //   820: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   823: aload #7
    //   825: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   828: goto -> 1065
    //   831: aload #7
    //   833: instanceof net/minecraft/world/entity/Mob
    //   836: ifeq -> 854
    //   839: aload #7
    //   841: checkcast net/minecraft/world/entity/Mob
    //   844: astore #29
    //   846: aload #29
    //   848: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   851: goto -> 855
    //   854: aconst_null
    //   855: instanceof net/minecraft/world/entity/LivingEntity
    //   858: ifeq -> 1054
    //   861: aload #7
    //   863: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   866: ldc 'cnt_x'
    //   868: aload #7
    //   870: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   873: ldc 'cnt_x'
    //   875: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   878: dconst_1
    //   879: dadd
    //   880: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   883: aload #7
    //   885: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   888: ldc 'cnt_x'
    //   890: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   893: ldc2_w 10.0
    //   896: dcmpl
    //   897: ifle -> 1065
    //   900: aload #7
    //   902: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   905: ldc 'skill'
    //   907: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   910: dconst_0
    //   911: dcmpl
    //   912: ifne -> 1065
    //   915: aload #7
    //   917: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   920: ldc 'cnt_x'
    //   922: dconst_0
    //   923: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   926: aload #7
    //   928: instanceof net/mcreator/jujutsucraft/entity/ShikigamiPterosaurEntity
    //   931: ifeq -> 1045
    //   934: aload #7
    //   936: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   939: aload #7
    //   941: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   944: ldc 'cnt_x'
    //   946: ldc2_w -50.0
    //   949: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   952: aload #7
    //   954: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   957: ldc 'skill'
    //   959: dconst_1
    //   960: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   963: aload #7
    //   965: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   968: ldc 'continue'
    //   970: invokestatic random : ()D
    //   973: ldc2_w 0.75
    //   976: dcmpg
    //   977: ifge -> 984
    //   980: iconst_1
    //   981: goto -> 985
    //   984: iconst_0
    //   985: i2d
    //   986: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   989: aload #7
    //   991: instanceof net/minecraft/world/entity/LivingEntity
    //   994: ifeq -> 1042
    //   997: aload #7
    //   999: checkcast net/minecraft/world/entity/LivingEntity
    //   1002: astore #30
    //   1004: aload #30
    //   1006: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1009: invokevirtual m_5776_ : ()Z
    //   1012: ifne -> 1042
    //   1015: aload #30
    //   1017: new net/minecraft/world/effect/MobEffectInstance
    //   1020: dup
    //   1021: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   1024: invokevirtual get : ()Ljava/lang/Object;
    //   1027: checkcast net/minecraft/world/effect/MobEffect
    //   1030: ldc 2147483647
    //   1032: iconst_0
    //   1033: iconst_0
    //   1034: iconst_0
    //   1035: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1038: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1041: pop
    //   1042: goto -> 1065
    //   1045: aload_0
    //   1046: aload #7
    //   1048: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1051: goto -> 1065
    //   1054: aload #7
    //   1056: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1059: ldc 'cnt_x'
    //   1061: dconst_0
    //   1062: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1065: aload #7
    //   1067: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1070: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1073: new net/minecraft/resources/ResourceLocation
    //   1076: dup
    //   1077: ldc 'forge:ranged_ammo'
    //   1079: invokespecial <init> : (Ljava/lang/String;)V
    //   1082: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1085: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1088: ifeq -> 1097
    //   1091: iconst_1
    //   1092: istore #9
    //   1094: goto -> 1159
    //   1097: aload #7
    //   1099: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1102: ldc 'skill'
    //   1104: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1107: dconst_0
    //   1108: dcmpl
    //   1109: ifle -> 1131
    //   1112: aload_0
    //   1113: aload #7
    //   1115: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   1118: ldc2_w 15.0
    //   1121: dcmpg
    //   1122: ifge -> 1159
    //   1125: iconst_1
    //   1126: istore #9
    //   1128: goto -> 1159
    //   1131: aload #7
    //   1133: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1136: ldc 'skill'
    //   1138: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1141: dconst_0
    //   1142: dcmpl
    //   1143: ifne -> 1159
    //   1146: invokestatic random : ()D
    //   1149: ldc2_w 0.1
    //   1152: dcmpg
    //   1153: ifge -> 1159
    //   1156: iconst_1
    //   1157: istore #9
    //   1159: iload #9
    //   1161: ifeq -> 1557
    //   1164: dload_1
    //   1165: invokestatic random : ()D
    //   1168: ldc2_w 0.5
    //   1171: dsub
    //   1172: aload #7
    //   1174: invokevirtual m_20205_ : ()F
    //   1177: f2d
    //   1178: dmul
    //   1179: ldc2_w 0.5
    //   1182: dmul
    //   1183: dadd
    //   1184: dstore #19
    //   1186: dload_3
    //   1187: invokestatic random : ()D
    //   1190: aload #7
    //   1192: invokevirtual m_20205_ : ()F
    //   1195: f2d
    //   1196: dmul
    //   1197: ldc2_w 0.5
    //   1200: dmul
    //   1201: dadd
    //   1202: dstore #23
    //   1204: dload #5
    //   1206: invokestatic random : ()D
    //   1209: ldc2_w 0.5
    //   1212: dsub
    //   1213: aload #7
    //   1215: invokevirtual m_20205_ : ()F
    //   1218: f2d
    //   1219: dmul
    //   1220: ldc2_w 0.5
    //   1223: dmul
    //   1224: dadd
    //   1225: dstore #25
    //   1227: aload_0
    //   1228: instanceof net/minecraft/server/level/ServerLevel
    //   1231: ifeq -> 1302
    //   1234: aload_0
    //   1235: checkcast net/minecraft/server/level/ServerLevel
    //   1238: astore #29
    //   1240: aload #29
    //   1242: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1245: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1248: new net/minecraft/commands/CommandSourceStack
    //   1251: dup
    //   1252: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1255: new net/minecraft/world/phys/Vec3
    //   1258: dup
    //   1259: dload #19
    //   1261: dload #23
    //   1263: dload #25
    //   1265: invokespecial <init> : (DDD)V
    //   1268: getstatic net/minecraft/world/phys/Vec2.f_82462_ : Lnet/minecraft/world/phys/Vec2;
    //   1271: aload #29
    //   1273: iconst_4
    //   1274: ldc_w ''
    //   1277: ldc_w ''
    //   1280: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1283: aload #29
    //   1285: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1288: aconst_null
    //   1289: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1292: invokevirtual m_81324_ : ()Lnet/minecraft/commands/CommandSourceStack;
    //   1295: ldc_w 'setblock ~ ~ ~ jujutsucraft:domain keep'
    //   1298: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1301: pop
    //   1302: aload_0
    //   1303: dload #19
    //   1305: dload #23
    //   1307: dload #25
    //   1309: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1312: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1317: invokevirtual m_60734_ : ()Lnet/minecraft/world/level/block/Block;
    //   1320: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModBlocks.DOMAIN : Lnet/minecraftforge/registries/RegistryObject;
    //   1323: invokevirtual get : ()Ljava/lang/Object;
    //   1326: if_acmpne -> 1557
    //   1329: aload #7
    //   1331: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
    //   1334: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
    //   1337: new net/minecraft/resources/ResourceLocation
    //   1340: dup
    //   1341: ldc 'forge:ranged_ammo'
    //   1343: invokespecial <init> : (Ljava/lang/String;)V
    //   1346: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
    //   1349: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
    //   1352: ifeq -> 1471
    //   1355: aload_0
    //   1356: aload #7
    //   1358: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1361: ldc_w 'OWNER_UUID'
    //   1364: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   1367: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   1370: instanceof net/minecraft/world/entity/LivingEntity
    //   1373: ifeq -> 1471
    //   1376: aload_0
    //   1377: invokeinterface m_5776_ : ()Z
    //   1382: ifne -> 1557
    //   1385: dload #19
    //   1387: dload #23
    //   1389: dload #25
    //   1391: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1394: astore #29
    //   1396: aload_0
    //   1397: aload #29
    //   1399: invokeinterface m_7702_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/entity/BlockEntity;
    //   1404: astore #30
    //   1406: aload_0
    //   1407: aload #29
    //   1409: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1414: astore #31
    //   1416: aload #30
    //   1418: ifnull -> 1443
    //   1421: aload #30
    //   1423: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1426: ldc_w 'OWNER_UUID'
    //   1429: aload #7
    //   1431: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1434: ldc_w 'OWNER_UUID'
    //   1437: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   1440: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1443: aload_0
    //   1444: instanceof net/minecraft/world/level/Level
    //   1447: ifeq -> 1468
    //   1450: aload_0
    //   1451: checkcast net/minecraft/world/level/Level
    //   1454: astore #32
    //   1456: aload #32
    //   1458: aload #29
    //   1460: aload #31
    //   1462: aload #31
    //   1464: iconst_3
    //   1465: invokevirtual m_7260_ : (Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/block/state/BlockState;I)V
    //   1468: goto -> 1557
    //   1471: aload_0
    //   1472: invokeinterface m_5776_ : ()Z
    //   1477: ifne -> 1557
    //   1480: dload #19
    //   1482: dload #23
    //   1484: dload #25
    //   1486: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1489: astore #29
    //   1491: aload_0
    //   1492: aload #29
    //   1494: invokeinterface m_7702_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/entity/BlockEntity;
    //   1499: astore #30
    //   1501: aload_0
    //   1502: aload #29
    //   1504: invokeinterface m_8055_ : (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;
    //   1509: astore #31
    //   1511: aload #30
    //   1513: ifnull -> 1532
    //   1516: aload #30
    //   1518: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1521: ldc_w 'OWNER_UUID'
    //   1524: aload #7
    //   1526: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   1529: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1532: aload_0
    //   1533: instanceof net/minecraft/world/level/Level
    //   1536: ifeq -> 1557
    //   1539: aload_0
    //   1540: checkcast net/minecraft/world/level/Level
    //   1543: astore #32
    //   1545: aload #32
    //   1547: aload #29
    //   1549: aload #31
    //   1551: aload #31
    //   1553: iconst_3
    //   1554: invokevirtual m_7260_ : (Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/block/state/BlockState;I)V
    //   1557: aload #7
    //   1559: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1562: ldc_w 'Shikigami'
    //   1565: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1568: ifeq -> 1976
    //   1571: aload_0
    //   1572: aload #7
    //   1574: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1577: ldc_w 'OWNER_UUID'
    //   1580: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
    //   1583: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
    //   1586: astore #10
    //   1588: aload #10
    //   1590: instanceof net/minecraft/world/entity/LivingEntity
    //   1593: ifeq -> 1714
    //   1596: aload #10
    //   1598: invokevirtual m_6084_ : ()Z
    //   1601: ifne -> 1821
    //   1604: aload #7
    //   1606: astore #29
    //   1608: aload #29
    //   1610: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1613: invokevirtual m_5776_ : ()Z
    //   1616: ifne -> 1711
    //   1619: aload #29
    //   1621: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1624: ifnull -> 1711
    //   1627: aload #29
    //   1629: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1632: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1635: new net/minecraft/commands/CommandSourceStack
    //   1638: dup
    //   1639: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1642: aload #29
    //   1644: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1647: aload #29
    //   1649: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1652: aload #29
    //   1654: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1657: instanceof net/minecraft/server/level/ServerLevel
    //   1660: ifeq -> 1674
    //   1663: aload #29
    //   1665: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1668: checkcast net/minecraft/server/level/ServerLevel
    //   1671: goto -> 1675
    //   1674: aconst_null
    //   1675: iconst_4
    //   1676: aload #29
    //   1678: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1681: invokeinterface getString : ()Ljava/lang/String;
    //   1686: aload #29
    //   1688: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1691: aload #29
    //   1693: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1696: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1699: aload #29
    //   1701: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1704: ldc_w 'kill @s'
    //   1707: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1710: pop
    //   1711: goto -> 1821
    //   1714: aload #7
    //   1716: astore #29
    //   1718: aload #29
    //   1720: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1723: invokevirtual m_5776_ : ()Z
    //   1726: ifne -> 1821
    //   1729: aload #29
    //   1731: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1734: ifnull -> 1821
    //   1737: aload #29
    //   1739: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1742: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1745: new net/minecraft/commands/CommandSourceStack
    //   1748: dup
    //   1749: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1752: aload #29
    //   1754: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1757: aload #29
    //   1759: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1762: aload #29
    //   1764: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1767: instanceof net/minecraft/server/level/ServerLevel
    //   1770: ifeq -> 1784
    //   1773: aload #29
    //   1775: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1778: checkcast net/minecraft/server/level/ServerLevel
    //   1781: goto -> 1785
    //   1784: aconst_null
    //   1785: iconst_4
    //   1786: aload #29
    //   1788: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1791: invokeinterface getString : ()Ljava/lang/String;
    //   1796: aload #29
    //   1798: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1801: aload #29
    //   1803: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1806: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1809: aload #29
    //   1811: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1814: ldc_w 'kill @s'
    //   1817: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1820: pop
    //   1821: aload #10
    //   1823: instanceof net/minecraft/world/entity/LivingEntity
    //   1826: ifeq -> 1976
    //   1829: aload #10
    //   1831: checkcast net/minecraft/world/entity/LivingEntity
    //   1834: astore #29
    //   1836: aload #29
    //   1838: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   1841: invokevirtual get : ()Ljava/lang/Object;
    //   1844: checkcast net/minecraft/world/effect/MobEffect
    //   1847: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1850: ifeq -> 1976
    //   1853: aload #7
    //   1855: astore #30
    //   1857: aload #30
    //   1859: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1862: invokevirtual m_5776_ : ()Z
    //   1865: ifne -> 1960
    //   1868: aload #30
    //   1870: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1873: ifnull -> 1960
    //   1876: aload #30
    //   1878: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1881: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1884: new net/minecraft/commands/CommandSourceStack
    //   1887: dup
    //   1888: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1891: aload #30
    //   1893: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1896: aload #30
    //   1898: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1901: aload #30
    //   1903: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1906: instanceof net/minecraft/server/level/ServerLevel
    //   1909: ifeq -> 1923
    //   1912: aload #30
    //   1914: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1917: checkcast net/minecraft/server/level/ServerLevel
    //   1920: goto -> 1924
    //   1923: aconst_null
    //   1924: iconst_4
    //   1925: aload #30
    //   1927: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1930: invokeinterface getString : ()Ljava/lang/String;
    //   1935: aload #30
    //   1937: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1940: aload #30
    //   1942: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1945: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1948: aload #30
    //   1950: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1953: ldc_w 'kill @s'
    //   1956: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1959: pop
    //   1960: aload #7
    //   1962: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1965: invokevirtual m_5776_ : ()Z
    //   1968: ifne -> 1976
    //   1971: aload #7
    //   1973: invokevirtual m_146870_ : ()V
    //   1976: return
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
    //   #47	-> 42
    //   #48	-> 50
    //   #49	-> 76
    //   #50	-> 104
    //   #51	-> 130
    //   #52	-> 140
    //   #53	-> 148
    //   #54	-> 157
    //   #55	-> 165
    //   #56	-> 228
    //   #57	-> 263
    //   #58	-> 277
    //   #59	-> 312
    //   #60	-> 332
    //   #58	-> 340
    //   #61	-> 346
    //   #64	-> 362
    //   #66	-> 386
    //   #65	-> 444
    //   #67	-> 456
    //   #68	-> 482
    //   #69	-> 508
    //   #71	-> 531
    //   #72	-> 579
    //   #73	-> 605
    //   #76	-> 631
    //   #77	-> 646
    //   #78	-> 659
    //   #79	-> 706
    //   #80	-> 717
    //   #83	-> 722
    //   #84	-> 737
    //   #85	-> 747
    //   #86	-> 760
    //   #87	-> 775
    //   #88	-> 790
    //   #89	-> 812
    //   #91	-> 823
    //   #94	-> 831
    //   #95	-> 861
    //   #96	-> 883
    //   #97	-> 915
    //   #98	-> 926
    //   #99	-> 934
    //   #100	-> 939
    //   #101	-> 952
    //   #102	-> 963
    //   #103	-> 989
    //   #104	-> 1015
    //   #106	-> 1045
    //   #110	-> 1054
    //   #113	-> 1065
    //   #114	-> 1091
    //   #116	-> 1097
    //   #117	-> 1112
    //   #118	-> 1125
    //   #120	-> 1131
    //   #121	-> 1146
    //   #122	-> 1156
    //   #126	-> 1159
    //   #127	-> 1164
    //   #128	-> 1186
    //   #129	-> 1204
    //   #130	-> 1227
    //   #131	-> 1240
    //   #133	-> 1302
    //   #134	-> 1329
    //   #135	-> 1358
    //   #136	-> 1376
    //   #137	-> 1385
    //   #138	-> 1396
    //   #139	-> 1406
    //   #140	-> 1416
    //   #141	-> 1421
    //   #142	-> 1443
    //   #143	-> 1456
    //   #144	-> 1468
    //   #146	-> 1471
    //   #147	-> 1480
    //   #148	-> 1491
    //   #149	-> 1501
    //   #150	-> 1511
    //   #151	-> 1516
    //   #152	-> 1532
    //   #153	-> 1545
    //   #159	-> 1557
    //   #160	-> 1571
    //   #161	-> 1588
    //   #162	-> 1596
    //   #164	-> 1604
    //   #165	-> 1608
    //   #166	-> 1627
    //   #167	-> 1678
    //   #166	-> 1707
    //   #169	-> 1711
    //   #173	-> 1714
    //   #174	-> 1718
    //   #175	-> 1737
    //   #176	-> 1788
    //   #175	-> 1817
    //   #180	-> 1821
    //   #182	-> 1853
    //   #183	-> 1857
    //   #184	-> 1876
    //   #185	-> 1927
    //   #184	-> 1956
    //   #188	-> 1960
    //   #189	-> 1971
    //   #192	-> 1976
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   65	39	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   180	40	29	_livingEntity5	Lnet/minecraft/world/entity/LivingEntity;
    //   292	40	31	_livingEntity6	Lnet/minecraft/world/entity/LivingEntity;
    //   243	103	30	_livingEntity7	Lnet/minecraft/world/entity/LivingEntity;
    //   403	28	29	_livingEntity11	Lnet/minecraft/world/entity/LivingEntity;
    //   471	11	29	_livEnt12	Lnet/minecraft/world/entity/LivingEntity;
    //   497	34	30	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   546	25	29	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   594	34	30	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   659	47	29	_level	Lnet/minecraft/server/level/ServerLevel;
    //   846	8	29	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   1004	38	30	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1240	62	29	_level	Lnet/minecraft/server/level/ServerLevel;
    //   1456	12	32	_level	Lnet/minecraft/world/level/Level;
    //   1396	72	29	_bp	Lnet/minecraft/core/BlockPos;
    //   1406	62	30	_blockEntity	Lnet/minecraft/world/level/block/entity/BlockEntity;
    //   1416	52	31	_bs	Lnet/minecraft/world/level/block/state/BlockState;
    //   1545	12	32	_level	Lnet/minecraft/world/level/Level;
    //   1491	66	29	_bp	Lnet/minecraft/core/BlockPos;
    //   1501	56	30	_blockEntity	Lnet/minecraft/world/level/block/entity/BlockEntity;
    //   1511	46	31	_bs	Lnet/minecraft/world/level/block/state/BlockState;
    //   1608	103	29	_ent	Lnet/minecraft/world/entity/Entity;
    //   1718	103	29	_ent	Lnet/minecraft/world/entity/Entity;
    //   1857	103	30	_ent	Lnet/minecraft/world/entity/Entity;
    //   1836	140	29	_livEnt67	Lnet/minecraft/world/entity/LivingEntity;
    //   0	1977	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1977	1	x	D
    //   0	1977	3	y	D
    //   0	1977	5	z	D
    //   0	1977	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1968	8	logicStart	Z
    //   12	1965	9	placed	Z
    //   15	1962	10	owner_uuid	Lnet/minecraft/world/entity/Entity;
    //   18	1959	11	distance	D
    //   21	1956	13	level	D
    //   24	1953	15	NUM2	D
    //   27	1950	17	rnd	D
    //   30	1947	19	x_pos	D
    //   33	1944	21	tick	D
    //   36	1941	23	y_pos	D
    //   39	1938	25	z_pos	D
    //   42	1935	27	NUM1	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIShikigamiDhruvLakdawallaProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */