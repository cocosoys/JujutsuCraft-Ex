package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AISukunaProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   9: astore #8
    //   11: dconst_0
    //   12: dstore #9
    //   14: dconst_0
    //   15: dstore #11
    //   17: dconst_0
    //   18: dstore #13
    //   20: dconst_0
    //   21: dstore #15
    //   23: iconst_0
    //   24: istore #17
    //   26: iconst_0
    //   27: istore #18
    //   29: iconst_0
    //   30: istore #19
    //   32: iconst_0
    //   33: istore #20
    //   35: iconst_0
    //   36: istore #21
    //   38: iconst_0
    //   39: istore #22
    //   41: aconst_null
    //   42: astore #23
    //   44: aload #7
    //   46: instanceof net/minecraft/world/entity/Mob
    //   49: ifeq -> 67
    //   52: aload #7
    //   54: checkcast net/minecraft/world/entity/Mob
    //   57: astore #24
    //   59: aload #24
    //   61: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   64: goto -> 68
    //   67: aconst_null
    //   68: astore #23
    //   70: aload #7
    //   72: invokevirtual m_6084_ : ()Z
    //   75: ifeq -> 4399
    //   78: aload_0
    //   79: dload_1
    //   80: dload_3
    //   81: dload #5
    //   83: aload #7
    //   85: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   88: aload #7
    //   90: instanceof net/mcreator/jujutsucraft/entity/SukunaFushiguroEntity
    //   93: istore #19
    //   95: aload #7
    //   97: instanceof net/minecraft/world/entity/LivingEntity
    //   100: ifeq -> 121
    //   103: aload #7
    //   105: checkcast net/minecraft/world/entity/LivingEntity
    //   108: astore #24
    //   110: aload #24
    //   112: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   115: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
    //   118: goto -> 124
    //   121: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   124: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   127: astore #8
    //   129: iload #19
    //   131: ifeq -> 241
    //   134: aload #7
    //   136: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   139: ldc 'flag_start'
    //   141: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   144: ifne -> 241
    //   147: aload #7
    //   149: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   152: ldc 'flag_start'
    //   154: iconst_1
    //   155: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   158: ldc2_w 4.0
    //   161: dstore #9
    //   163: iconst_0
    //   164: istore #24
    //   166: iload #24
    //   168: bipush #7
    //   170: if_icmpge -> 204
    //   173: aload #7
    //   175: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   178: dload #9
    //   180: invokestatic round : (D)J
    //   183: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   188: dconst_1
    //   189: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   192: dload #9
    //   194: dconst_1
    //   195: dadd
    //   196: dstore #9
    //   198: iinc #24, 1
    //   201: goto -> 166
    //   204: aload #7
    //   206: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   209: ldc 'TenShadowsTechnique1'
    //   211: ldc2_w -2.0
    //   214: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   217: aload #7
    //   219: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   222: ldc 'TenShadowsTechnique5'
    //   224: ldc2_w -2.0
    //   227: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   230: aload #7
    //   232: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   235: ldc 'TenShadowsTechnique14'
    //   237: dconst_1
    //   238: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   241: aload #7
    //   243: instanceof net/minecraft/world/entity/LivingEntity
    //   246: ifeq -> 267
    //   249: aload #7
    //   251: checkcast net/minecraft/world/entity/LivingEntity
    //   254: astore #24
    //   256: aload #24
    //   258: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   261: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   264: ifne -> 471
    //   267: aload #7
    //   269: instanceof net/mcreator/jujutsucraft/entity/SukunaPerfectEntity
    //   272: ifne -> 310
    //   275: aload #7
    //   277: instanceof net/mcreator/jujutsucraft/entity/SukunaFushiguroEntity
    //   280: ifeq -> 329
    //   283: aload #7
    //   285: checkcast net/mcreator/jujutsucraft/entity/SukunaFushiguroEntity
    //   288: astore #25
    //   290: aload #25
    //   292: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   295: getstatic net/mcreator/jujutsucraft/entity/SukunaFushiguroEntity.DATA_perfect_mode : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   298: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   301: checkcast java/lang/Boolean
    //   304: invokevirtual booleanValue : ()Z
    //   307: ifeq -> 329
    //   310: ldc2_w 35.0
    //   313: dstore #9
    //   315: aload #7
    //   317: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   320: ldc 'KnockbackFix'
    //   322: dconst_1
    //   323: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   326: goto -> 347
    //   329: iload #19
    //   331: ifeq -> 342
    //   334: ldc2_w 30.0
    //   337: dstore #9
    //   339: goto -> 347
    //   342: ldc2_w 25.0
    //   345: dstore #9
    //   347: aload #7
    //   349: instanceof net/minecraft/world/entity/LivingEntity
    //   352: ifeq -> 399
    //   355: aload #7
    //   357: checkcast net/minecraft/world/entity/LivingEntity
    //   360: astore #25
    //   362: aload #25
    //   364: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   367: invokevirtual m_5776_ : ()Z
    //   370: ifne -> 399
    //   373: aload #25
    //   375: new net/minecraft/world/effect/MobEffectInstance
    //   378: dup
    //   379: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   382: ldc 2147483647
    //   384: dload #9
    //   386: invokestatic round : (D)J
    //   389: l2i
    //   390: iconst_0
    //   391: iconst_0
    //   392: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   395: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   398: pop
    //   399: aload #7
    //   401: instanceof net/minecraft/world/entity/LivingEntity
    //   404: ifeq -> 471
    //   407: aload #7
    //   409: checkcast net/minecraft/world/entity/LivingEntity
    //   412: astore #25
    //   414: aload #25
    //   416: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   419: invokevirtual m_5776_ : ()Z
    //   422: ifne -> 471
    //   425: aload #25
    //   427: new net/minecraft/world/effect/MobEffectInstance
    //   430: dup
    //   431: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   434: invokevirtual get : ()Ljava/lang/Object;
    //   437: checkcast net/minecraft/world/effect/MobEffect
    //   440: ldc 2147483647
    //   442: dload #9
    //   444: ldc2_w 11.0
    //   447: dsub
    //   448: dconst_0
    //   449: invokestatic max : (DD)D
    //   452: ldc2_w 19.0
    //   455: invokestatic min : (DD)D
    //   458: invokestatic round : (D)J
    //   461: l2i
    //   462: iconst_0
    //   463: iconst_0
    //   464: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   467: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   470: pop
    //   471: aload #7
    //   473: instanceof net/minecraft/world/entity/LivingEntity
    //   476: ifeq -> 497
    //   479: aload #7
    //   481: checkcast net/minecraft/world/entity/LivingEntity
    //   484: astore #24
    //   486: aload #24
    //   488: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   491: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   494: ifne -> 544
    //   497: aload #7
    //   499: instanceof net/minecraft/world/entity/LivingEntity
    //   502: ifeq -> 544
    //   505: aload #7
    //   507: checkcast net/minecraft/world/entity/LivingEntity
    //   510: astore #25
    //   512: aload #25
    //   514: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   517: invokevirtual m_5776_ : ()Z
    //   520: ifne -> 544
    //   523: aload #25
    //   525: new net/minecraft/world/effect/MobEffectInstance
    //   528: dup
    //   529: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   532: ldc 2147483647
    //   534: iconst_3
    //   535: iconst_0
    //   536: iconst_0
    //   537: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   540: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   543: pop
    //   544: aload #7
    //   546: instanceof net/mcreator/jujutsucraft/entity/SukunaEntity
    //   549: ifeq -> 1172
    //   552: aload #23
    //   554: instanceof net/mcreator/jujutsucraft/entity/JogoEntity
    //   557: ifeq -> 1172
    //   560: aload #7
    //   562: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   565: ldc 'cnt_target'
    //   567: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   570: ldc2_w 6.0
    //   573: dcmpl
    //   574: ifle -> 1172
    //   577: aload #23
    //   579: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   582: ldc 'skill'
    //   584: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   587: ldc2_w 415.0
    //   590: dcmpl
    //   591: ifne -> 727
    //   594: aload #7
    //   596: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   599: ldc 'flag2'
    //   601: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   604: ifne -> 618
    //   607: aload #7
    //   609: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   612: ldc 'flag2'
    //   614: iconst_1
    //   615: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   618: aload #7
    //   620: instanceof net/minecraft/world/entity/LivingEntity
    //   623: ifeq -> 671
    //   626: aload #7
    //   628: checkcast net/minecraft/world/entity/LivingEntity
    //   631: astore #24
    //   633: aload #24
    //   635: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   638: invokevirtual m_5776_ : ()Z
    //   641: ifne -> 671
    //   644: aload #24
    //   646: new net/minecraft/world/effect/MobEffectInstance
    //   649: dup
    //   650: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   653: invokevirtual get : ()Ljava/lang/Object;
    //   656: checkcast net/minecraft/world/effect/MobEffect
    //   659: bipush #10
    //   661: iconst_0
    //   662: iconst_0
    //   663: iconst_0
    //   664: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   667: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   670: pop
    //   671: aload #7
    //   673: instanceof net/minecraft/world/entity/LivingEntity
    //   676: ifeq -> 724
    //   679: aload #7
    //   681: checkcast net/minecraft/world/entity/LivingEntity
    //   684: astore #24
    //   686: aload #24
    //   688: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   691: invokevirtual m_5776_ : ()Z
    //   694: ifne -> 724
    //   697: aload #24
    //   699: new net/minecraft/world/effect/MobEffectInstance
    //   702: dup
    //   703: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   706: invokevirtual get : ()Ljava/lang/Object;
    //   709: checkcast net/minecraft/world/effect/MobEffect
    //   712: bipush #10
    //   714: iconst_0
    //   715: iconst_0
    //   716: iconst_0
    //   717: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   720: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   723: pop
    //   724: goto -> 1172
    //   727: aload #7
    //   729: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   732: ldc 'flag2'
    //   734: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   737: ifeq -> 1172
    //   740: aload #7
    //   742: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   745: dstore #15
    //   747: dload #15
    //   749: ldc2_w 32.0
    //   752: dcmpg
    //   753: ifge -> 1172
    //   756: dload #15
    //   758: ldc2_w 6.0
    //   761: dcmpg
    //   762: ifge -> 825
    //   765: aload #7
    //   767: invokevirtual m_20096_ : ()Z
    //   770: ifeq -> 825
    //   773: aload #7
    //   775: instanceof net/minecraft/world/entity/LivingEntity
    //   778: ifeq -> 797
    //   781: aload #7
    //   783: checkcast net/minecraft/world/entity/LivingEntity
    //   786: astore #24
    //   788: aload #24
    //   790: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   793: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   796: pop
    //   797: aload #7
    //   799: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   802: ldc 'PRESS_S'
    //   804: iconst_1
    //   805: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   808: aload_0
    //   809: aload #7
    //   811: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   814: aload #7
    //   816: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   819: ldc 'PRESS_S'
    //   821: iconst_0
    //   822: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   825: aload #7
    //   827: instanceof net/minecraft/world/entity/LivingEntity
    //   830: ifeq -> 849
    //   833: aload #7
    //   835: checkcast net/minecraft/world/entity/LivingEntity
    //   838: astore #24
    //   840: aload #24
    //   842: getstatic net/minecraft/world/effect/MobEffects.f_19596_ : Lnet/minecraft/world/effect/MobEffect;
    //   845: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   848: pop
    //   849: aload #7
    //   851: instanceof net/minecraft/world/entity/LivingEntity
    //   854: ifeq -> 897
    //   857: aload #7
    //   859: checkcast net/minecraft/world/entity/LivingEntity
    //   862: astore #24
    //   864: aload #24
    //   866: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   869: invokevirtual m_5776_ : ()Z
    //   872: ifne -> 897
    //   875: aload #24
    //   877: new net/minecraft/world/effect/MobEffectInstance
    //   880: dup
    //   881: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   884: bipush #10
    //   886: bipush #9
    //   888: iconst_0
    //   889: iconst_0
    //   890: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   893: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   896: pop
    //   897: aload #7
    //   899: instanceof net/minecraft/world/entity/LivingEntity
    //   902: ifeq -> 950
    //   905: aload #7
    //   907: checkcast net/minecraft/world/entity/LivingEntity
    //   910: astore #24
    //   912: aload #24
    //   914: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   917: invokevirtual m_5776_ : ()Z
    //   920: ifne -> 950
    //   923: aload #24
    //   925: new net/minecraft/world/effect/MobEffectInstance
    //   928: dup
    //   929: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   932: invokevirtual get : ()Ljava/lang/Object;
    //   935: checkcast net/minecraft/world/effect/MobEffect
    //   938: bipush #10
    //   940: iconst_0
    //   941: iconst_0
    //   942: iconst_0
    //   943: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   946: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   949: pop
    //   950: aload #23
    //   952: instanceof net/minecraft/world/entity/LivingEntity
    //   955: ifeq -> 974
    //   958: aload #23
    //   960: checkcast net/minecraft/world/entity/LivingEntity
    //   963: astore #24
    //   965: aload #24
    //   967: getstatic net/minecraft/world/effect/MobEffects.f_19596_ : Lnet/minecraft/world/effect/MobEffect;
    //   970: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   973: pop
    //   974: aload #23
    //   976: instanceof net/minecraft/world/entity/LivingEntity
    //   979: ifeq -> 1022
    //   982: aload #23
    //   984: checkcast net/minecraft/world/entity/LivingEntity
    //   987: astore #24
    //   989: aload #24
    //   991: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   994: invokevirtual m_5776_ : ()Z
    //   997: ifne -> 1022
    //   1000: aload #24
    //   1002: new net/minecraft/world/effect/MobEffectInstance
    //   1005: dup
    //   1006: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
    //   1009: bipush #10
    //   1011: bipush #9
    //   1013: iconst_0
    //   1014: iconst_0
    //   1015: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1018: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1021: pop
    //   1022: aload #23
    //   1024: instanceof net/minecraft/world/entity/LivingEntity
    //   1027: ifeq -> 1075
    //   1030: aload #23
    //   1032: checkcast net/minecraft/world/entity/LivingEntity
    //   1035: astore #24
    //   1037: aload #24
    //   1039: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1042: invokevirtual m_5776_ : ()Z
    //   1045: ifne -> 1075
    //   1048: aload #24
    //   1050: new net/minecraft/world/effect/MobEffectInstance
    //   1053: dup
    //   1054: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   1057: invokevirtual get : ()Ljava/lang/Object;
    //   1060: checkcast net/minecraft/world/effect/MobEffect
    //   1063: bipush #10
    //   1065: iconst_0
    //   1066: iconst_0
    //   1067: iconst_0
    //   1068: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1071: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1074: pop
    //   1075: aload #23
    //   1077: invokevirtual m_20096_ : ()Z
    //   1080: ifeq -> 1172
    //   1083: aload #23
    //   1085: instanceof net/minecraft/world/entity/LivingEntity
    //   1088: ifeq -> 1135
    //   1091: aload #23
    //   1093: checkcast net/minecraft/world/entity/LivingEntity
    //   1096: astore #24
    //   1098: aload #24
    //   1100: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   1103: invokevirtual get : ()Ljava/lang/Object;
    //   1106: checkcast net/minecraft/world/effect/MobEffect
    //   1109: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1112: ifeq -> 1135
    //   1115: aload #24
    //   1117: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   1120: invokevirtual get : ()Ljava/lang/Object;
    //   1123: checkcast net/minecraft/world/effect/MobEffect
    //   1126: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   1129: invokevirtual m_19557_ : ()I
    //   1132: goto -> 1136
    //   1135: iconst_0
    //   1136: sipush #200
    //   1139: if_icmpge -> 1172
    //   1142: aload #23
    //   1144: instanceof net/minecraft/world/entity/LivingEntity
    //   1147: ifeq -> 1172
    //   1150: aload #23
    //   1152: checkcast net/minecraft/world/entity/LivingEntity
    //   1155: astore #25
    //   1157: aload #25
    //   1159: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   1162: invokevirtual get : ()Ljava/lang/Object;
    //   1165: checkcast net/minecraft/world/effect/MobEffect
    //   1168: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1171: pop
    //   1172: aload #23
    //   1174: instanceof net/minecraft/world/entity/LivingEntity
    //   1177: ifeq -> 4290
    //   1180: aload #7
    //   1182: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1185: ldc 'cnt_target'
    //   1187: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1190: ldc2_w 6.0
    //   1193: dcmpl
    //   1194: ifle -> 4290
    //   1197: iload #19
    //   1199: ifeq -> 1784
    //   1202: aload #7
    //   1204: instanceof net/mcreator/jujutsucraft/entity/SukunaFushiguroEntity
    //   1207: ifeq -> 1237
    //   1210: aload #7
    //   1212: checkcast net/mcreator/jujutsucraft/entity/SukunaFushiguroEntity
    //   1215: astore #24
    //   1217: aload #24
    //   1219: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   1222: getstatic net/mcreator/jujutsucraft/entity/SukunaFushiguroEntity.DATA_perfect_mode : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   1225: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   1228: checkcast java/lang/Boolean
    //   1231: invokevirtual booleanValue : ()Z
    //   1234: ifne -> 1784
    //   1237: aload #23
    //   1239: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruEntity
    //   1242: ifne -> 1784
    //   1245: aload #23
    //   1247: instanceof net/mcreator/jujutsucraft/entity/PurpleEntity
    //   1250: ifne -> 1784
    //   1253: aload #7
    //   1255: instanceof net/minecraft/world/entity/LivingEntity
    //   1258: ifeq -> 1276
    //   1261: aload #7
    //   1263: checkcast net/minecraft/world/entity/LivingEntity
    //   1266: astore #25
    //   1268: aload #25
    //   1270: invokevirtual m_21223_ : ()F
    //   1273: goto -> 1279
    //   1276: ldc_w -1.0
    //   1279: f2d
    //   1280: aload #7
    //   1282: instanceof net/minecraft/world/entity/LivingEntity
    //   1285: ifeq -> 1303
    //   1288: aload #7
    //   1290: checkcast net/minecraft/world/entity/LivingEntity
    //   1293: astore #26
    //   1295: aload #26
    //   1297: invokevirtual m_21233_ : ()F
    //   1300: goto -> 1306
    //   1303: ldc_w -1.0
    //   1306: f2d
    //   1307: ldc2_w 0.3
    //   1310: dmul
    //   1311: dcmpg
    //   1312: ifgt -> 1784
    //   1315: aload #7
    //   1317: instanceof net/mcreator/jujutsucraft/entity/SukunaFushiguroEntity
    //   1320: ifeq -> 1345
    //   1323: aload #7
    //   1325: checkcast net/mcreator/jujutsucraft/entity/SukunaFushiguroEntity
    //   1328: astore #27
    //   1330: aload #27
    //   1332: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   1335: getstatic net/mcreator/jujutsucraft/entity/SukunaFushiguroEntity.DATA_perfect_mode : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   1338: iconst_1
    //   1339: invokestatic valueOf : (Z)Ljava/lang/Boolean;
    //   1342: invokevirtual m_135381_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;)V
    //   1345: aload #7
    //   1347: instanceof net/mcreator/jujutsucraft/entity/SukunaFushiguroEntity
    //   1350: ifeq -> 1368
    //   1353: aload #7
    //   1355: checkcast net/mcreator/jujutsucraft/entity/SukunaFushiguroEntity
    //   1358: astore #27
    //   1360: aload #27
    //   1362: ldc_w 'sukuna_perfect'
    //   1365: invokevirtual setTexture : (Ljava/lang/String;)V
    //   1368: aload #7
    //   1370: instanceof net/minecraft/world/entity/LivingEntity
    //   1373: ifeq -> 1416
    //   1376: aload #7
    //   1378: checkcast net/minecraft/world/entity/LivingEntity
    //   1381: astore #27
    //   1383: aload #27
    //   1385: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1388: invokevirtual m_5776_ : ()Z
    //   1391: ifne -> 1416
    //   1394: aload #27
    //   1396: new net/minecraft/world/effect/MobEffectInstance
    //   1399: dup
    //   1400: getstatic net/minecraft/world/effect/MobEffects.f_19601_ : Lnet/minecraft/world/effect/MobEffect;
    //   1403: bipush #10
    //   1405: bipush #10
    //   1407: iconst_0
    //   1408: iconst_0
    //   1409: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   1412: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   1415: pop
    //   1416: aload #7
    //   1418: astore #27
    //   1420: aload #27
    //   1422: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1425: invokevirtual m_5776_ : ()Z
    //   1428: ifne -> 1523
    //   1431: aload #27
    //   1433: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1436: ifnull -> 1523
    //   1439: aload #27
    //   1441: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1444: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1447: new net/minecraft/commands/CommandSourceStack
    //   1450: dup
    //   1451: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1454: aload #27
    //   1456: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1459: aload #27
    //   1461: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1464: aload #27
    //   1466: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1469: instanceof net/minecraft/server/level/ServerLevel
    //   1472: ifeq -> 1486
    //   1475: aload #27
    //   1477: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1480: checkcast net/minecraft/server/level/ServerLevel
    //   1483: goto -> 1487
    //   1486: aconst_null
    //   1487: iconst_4
    //   1488: aload #27
    //   1490: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1493: invokeinterface getString : ()Ljava/lang/String;
    //   1498: aload #27
    //   1500: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1503: aload #27
    //   1505: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1508: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1511: aload #27
    //   1513: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1516: ldc_w 'item replace entity @s weapon.offhand with jujutsucraft:supreme_martial_solution'
    //   1519: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1522: pop
    //   1523: aload #7
    //   1525: astore #27
    //   1527: aload #27
    //   1529: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1532: invokevirtual m_5776_ : ()Z
    //   1535: ifne -> 1630
    //   1538: aload #27
    //   1540: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1543: ifnull -> 1630
    //   1546: aload #27
    //   1548: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1551: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1554: new net/minecraft/commands/CommandSourceStack
    //   1557: dup
    //   1558: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1561: aload #27
    //   1563: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1566: aload #27
    //   1568: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1571: aload #27
    //   1573: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1576: instanceof net/minecraft/server/level/ServerLevel
    //   1579: ifeq -> 1593
    //   1582: aload #27
    //   1584: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1587: checkcast net/minecraft/server/level/ServerLevel
    //   1590: goto -> 1594
    //   1593: aconst_null
    //   1594: iconst_4
    //   1595: aload #27
    //   1597: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1600: invokeinterface getString : ()Ljava/lang/String;
    //   1605: aload #27
    //   1607: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1610: aload #27
    //   1612: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1615: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1618: aload #27
    //   1620: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1623: ldc_w 'item replace entity @s armor.chest with jujutsucraft:sukuna_body_chestplate'
    //   1626: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1629: pop
    //   1630: aload #7
    //   1632: instanceof net/minecraft/world/entity/LivingEntity
    //   1635: ifeq -> 1654
    //   1638: aload #7
    //   1640: checkcast net/minecraft/world/entity/LivingEntity
    //   1643: astore #27
    //   1645: aload #27
    //   1647: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   1650: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1653: pop
    //   1654: aload #7
    //   1656: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1659: ldc_w 'cnt_reverse_lim'
    //   1662: dconst_0
    //   1663: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1666: aload #7
    //   1668: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1671: ldc 'skill'
    //   1673: dconst_1
    //   1674: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1677: aload_0
    //   1678: dload_1
    //   1679: dload_3
    //   1680: dload #5
    //   1682: aload #7
    //   1684: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   1687: aload #7
    //   1689: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1692: ldc 'skill'
    //   1694: dconst_0
    //   1695: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1698: aload #8
    //   1700: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1703: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHORAGA_WHEEL_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   1706: invokevirtual get : ()Ljava/lang/Object;
    //   1709: if_acmpne -> 1784
    //   1712: aload #7
    //   1714: astore #27
    //   1716: aload #27
    //   1718: instanceof net/minecraft/world/entity/player/Player
    //   1721: ifeq -> 1758
    //   1724: aload #27
    //   1726: checkcast net/minecraft/world/entity/player/Player
    //   1729: astore #28
    //   1731: aload #28
    //   1733: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   1736: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
    //   1739: iconst_3
    //   1740: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1743: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
    //   1746: pop
    //   1747: aload #28
    //   1749: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   1752: invokevirtual m_6596_ : ()V
    //   1755: goto -> 1784
    //   1758: aload #27
    //   1760: instanceof net/minecraft/world/entity/LivingEntity
    //   1763: ifeq -> 1784
    //   1766: aload #27
    //   1768: checkcast net/minecraft/world/entity/LivingEntity
    //   1771: astore #29
    //   1773: aload #29
    //   1775: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   1778: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1781: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
    //   1784: aload #23
    //   1786: instanceof net/minecraft/world/entity/LivingEntity
    //   1789: ifeq -> 1820
    //   1792: aload #23
    //   1794: checkcast net/minecraft/world/entity/LivingEntity
    //   1797: astore #24
    //   1799: aload #24
    //   1801: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INFINITY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   1804: invokevirtual get : ()Ljava/lang/Object;
    //   1807: checkcast net/minecraft/world/effect/MobEffect
    //   1810: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   1813: ifeq -> 1820
    //   1816: iconst_1
    //   1817: goto -> 1821
    //   1820: iconst_0
    //   1821: istore #18
    //   1823: aload #7
    //   1825: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1828: ldc_w 'cnt_x'
    //   1831: aload #7
    //   1833: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1836: ldc_w 'cnt_x'
    //   1839: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1842: dconst_1
    //   1843: dadd
    //   1844: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1847: aload #7
    //   1849: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1852: ldc_w 'cnt_rest'
    //   1855: dconst_0
    //   1856: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1859: aload #7
    //   1861: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1864: ldc_w 'cnt_x'
    //   1867: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1870: ldc2_w 10.0
    //   1873: dcmpl
    //   1874: ifle -> 4211
    //   1877: aload #7
    //   1879: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1882: ldc 'skill'
    //   1884: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1887: dconst_0
    //   1888: dcmpl
    //   1889: ifne -> 4211
    //   1892: aload #7
    //   1894: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1897: ldc 'TenShadowsTechnique14'
    //   1899: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1902: ldc2_w -1.0
    //   1905: dcmpl
    //   1906: ifne -> 1913
    //   1909: iconst_1
    //   1910: goto -> 1914
    //   1913: iconst_0
    //   1914: istore #20
    //   1916: aload #23
    //   1918: instanceof net/mcreator/jujutsucraft/entity/EightHandledSwordDivergentSilaDivineGeneralMahoragaEntity
    //   1921: istore #21
    //   1923: aload #7
    //   1925: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   1928: dstore #15
    //   1930: iload #21
    //   1932: ifeq -> 1981
    //   1935: aload #7
    //   1937: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1940: ldc 'cnt_target'
    //   1942: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1945: ldc2_w 2400.0
    //   1948: dcmpl
    //   1949: iflt -> 1981
    //   1952: aload #7
    //   1954: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1957: ldc 'cnt_target'
    //   1959: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1962: ldc2_w 3600.0
    //   1965: dcmpg
    //   1966: ifgt -> 1981
    //   1969: aload #7
    //   1971: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1974: ldc_w 'flag_domain'
    //   1977: iconst_1
    //   1978: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1981: aload_0
    //   1982: dload_1
    //   1983: dload_3
    //   1984: dload #5
    //   1986: aload #7
    //   1988: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)Z
    //   1991: ifeq -> 2003
    //   1994: iload #20
    //   1996: ifne -> 2003
    //   1999: iconst_1
    //   2000: goto -> 2004
    //   2003: iconst_0
    //   2004: istore #17
    //   2006: aload #7
    //   2008: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   2011: iload #19
    //   2013: ifeq -> 2195
    //   2016: aload #7
    //   2018: instanceof net/mcreator/jujutsucraft/entity/SukunaFushiguroEntity
    //   2021: ifeq -> 2051
    //   2024: aload #7
    //   2026: checkcast net/mcreator/jujutsucraft/entity/SukunaFushiguroEntity
    //   2029: astore #24
    //   2031: aload #24
    //   2033: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   2036: getstatic net/mcreator/jujutsucraft/entity/SukunaFushiguroEntity.DATA_perfect_mode : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   2039: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   2042: checkcast java/lang/Boolean
    //   2045: invokevirtual booleanValue : ()Z
    //   2048: ifne -> 2195
    //   2051: aload #7
    //   2053: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2056: ldc 'cnt_target'
    //   2058: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2061: ldc2_w 200.0
    //   2064: dcmpl
    //   2065: ifle -> 2195
    //   2068: aload #7
    //   2070: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2073: ldc 'TenShadowsTechnique14'
    //   2075: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2078: dconst_1
    //   2079: dcmpl
    //   2080: iflt -> 2195
    //   2083: aload #8
    //   2085: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   2088: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHORAGA_WHEEL_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   2091: invokevirtual get : ()Ljava/lang/Object;
    //   2094: if_acmpeq -> 2195
    //   2097: aload #7
    //   2099: astore #25
    //   2101: aload #25
    //   2103: instanceof net/minecraft/world/entity/player/Player
    //   2106: ifeq -> 2156
    //   2109: aload #25
    //   2111: checkcast net/minecraft/world/entity/player/Player
    //   2114: astore #26
    //   2116: aload #26
    //   2118: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   2121: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
    //   2124: iconst_3
    //   2125: new net/minecraft/world/item/ItemStack
    //   2128: dup
    //   2129: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHORAGA_WHEEL_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   2132: invokevirtual get : ()Ljava/lang/Object;
    //   2135: checkcast net/minecraft/world/level/ItemLike
    //   2138: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   2141: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
    //   2144: pop
    //   2145: aload #26
    //   2147: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   2150: invokevirtual m_6596_ : ()V
    //   2153: goto -> 2195
    //   2156: aload #25
    //   2158: instanceof net/minecraft/world/entity/LivingEntity
    //   2161: ifeq -> 2195
    //   2164: aload #25
    //   2166: checkcast net/minecraft/world/entity/LivingEntity
    //   2169: astore #27
    //   2171: aload #27
    //   2173: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
    //   2176: new net/minecraft/world/item/ItemStack
    //   2179: dup
    //   2180: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.MAHORAGA_WHEEL_HELMET : Lnet/minecraftforge/registries/RegistryObject;
    //   2183: invokevirtual get : ()Ljava/lang/Object;
    //   2186: checkcast net/minecraft/world/level/ItemLike
    //   2189: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   2192: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
    //   2195: aload #7
    //   2197: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2200: ldc_w 'flag1'
    //   2203: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2206: ifne -> 2241
    //   2209: aload #7
    //   2211: instanceof net/minecraft/world/entity/LivingEntity
    //   2214: ifeq -> 2241
    //   2217: aload #7
    //   2219: checkcast net/minecraft/world/entity/LivingEntity
    //   2222: astore #24
    //   2224: aload #24
    //   2226: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   2229: invokevirtual get : ()Ljava/lang/Object;
    //   2232: checkcast net/minecraft/world/effect/MobEffect
    //   2235: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2238: ifne -> 2254
    //   2241: aload #7
    //   2243: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2246: ldc 'flag2'
    //   2248: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2251: ifeq -> 2310
    //   2254: dload #15
    //   2256: ldc2_w 48.0
    //   2259: dcmpg
    //   2260: ifge -> 2310
    //   2263: aload #7
    //   2265: instanceof net/minecraft/world/entity/LivingEntity
    //   2268: ifeq -> 2310
    //   2271: aload #7
    //   2273: checkcast net/minecraft/world/entity/LivingEntity
    //   2276: astore #25
    //   2278: aload #25
    //   2280: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2283: invokevirtual m_5776_ : ()Z
    //   2286: ifne -> 2310
    //   2289: aload #25
    //   2291: new net/minecraft/world/effect/MobEffectInstance
    //   2294: dup
    //   2295: getstatic net/minecraft/world/effect/MobEffects.f_19612_ : Lnet/minecraft/world/effect/MobEffect;
    //   2298: bipush #20
    //   2300: iconst_0
    //   2301: iconst_0
    //   2302: iconst_0
    //   2303: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2306: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2309: pop
    //   2310: iload #19
    //   2312: ifeq -> 2660
    //   2315: aload #7
    //   2317: instanceof net/mcreator/jujutsucraft/entity/SukunaFushiguroEntity
    //   2320: ifeq -> 2350
    //   2323: aload #7
    //   2325: checkcast net/mcreator/jujutsucraft/entity/SukunaFushiguroEntity
    //   2328: astore #24
    //   2330: aload #24
    //   2332: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   2335: getstatic net/mcreator/jujutsucraft/entity/SukunaFushiguroEntity.DATA_perfect_mode : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   2338: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   2341: checkcast java/lang/Boolean
    //   2344: invokevirtual booleanValue : ()Z
    //   2347: ifne -> 2660
    //   2350: aload #7
    //   2352: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2355: ldc_w 'flag_mahoraga'
    //   2358: aload #7
    //   2360: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2363: ldc 'TenShadowsTechnique14'
    //   2365: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2368: dconst_0
    //   2369: dcmpl
    //   2370: ifle -> 2377
    //   2373: iconst_1
    //   2374: goto -> 2378
    //   2377: iconst_0
    //   2378: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2381: aload #7
    //   2383: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2386: ldc_w 'flag_mahoraga'
    //   2389: aload #7
    //   2391: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2394: ldc_w 'flag_mahoraga'
    //   2397: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2400: ifeq -> 2492
    //   2403: aload #7
    //   2405: instanceof net/minecraft/world/entity/LivingEntity
    //   2408: ifeq -> 2426
    //   2411: aload #7
    //   2413: checkcast net/minecraft/world/entity/LivingEntity
    //   2416: astore #26
    //   2418: aload #26
    //   2420: invokevirtual m_21223_ : ()F
    //   2423: goto -> 2429
    //   2426: ldc_w -1.0
    //   2429: f2d
    //   2430: aload #7
    //   2432: instanceof net/minecraft/world/entity/LivingEntity
    //   2435: ifeq -> 2453
    //   2438: aload #7
    //   2440: checkcast net/minecraft/world/entity/LivingEntity
    //   2443: astore #25
    //   2445: aload #25
    //   2447: invokevirtual m_21233_ : ()F
    //   2450: goto -> 2456
    //   2453: ldc_w -1.0
    //   2456: f2d
    //   2457: ldc2_w 0.6
    //   2460: dmul
    //   2461: dcmpg
    //   2462: iflt -> 2488
    //   2465: aload #8
    //   2467: invokevirtual m_41784_ : ()Lnet/minecraft/nbt/CompoundTag;
    //   2470: ldc_w 'skill205'
    //   2473: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2476: ldc2_w 100.0
    //   2479: dcmpl
    //   2480: iflt -> 2492
    //   2483: iload #18
    //   2485: ifeq -> 2492
    //   2488: iconst_1
    //   2489: goto -> 2493
    //   2492: iconst_0
    //   2493: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2496: aload #7
    //   2498: instanceof net/minecraft/world/entity/LivingEntity
    //   2501: ifeq -> 2519
    //   2504: aload #7
    //   2506: checkcast net/minecraft/world/entity/LivingEntity
    //   2509: astore #25
    //   2511: aload #25
    //   2513: invokevirtual m_21223_ : ()F
    //   2516: goto -> 2522
    //   2519: ldc_w -1.0
    //   2522: f2d
    //   2523: aload #7
    //   2525: instanceof net/minecraft/world/entity/LivingEntity
    //   2528: ifeq -> 2546
    //   2531: aload #7
    //   2533: checkcast net/minecraft/world/entity/LivingEntity
    //   2536: astore #26
    //   2538: aload #26
    //   2540: invokevirtual m_21233_ : ()F
    //   2543: goto -> 2549
    //   2546: ldc_w -1.0
    //   2549: f2d
    //   2550: ldc2_w 0.6
    //   2553: dmul
    //   2554: dcmpl
    //   2555: ifle -> 2672
    //   2558: aload #7
    //   2560: instanceof net/minecraft/world/entity/Mob
    //   2563: ifeq -> 2581
    //   2566: aload #7
    //   2568: checkcast net/minecraft/world/entity/Mob
    //   2571: astore #27
    //   2573: aload #27
    //   2575: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   2578: goto -> 2582
    //   2581: aconst_null
    //   2582: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruEntity
    //   2585: ifeq -> 2672
    //   2588: aload #7
    //   2590: instanceof net/minecraft/world/entity/LivingEntity
    //   2593: ifeq -> 2640
    //   2596: aload #7
    //   2598: checkcast net/minecraft/world/entity/LivingEntity
    //   2601: astore #28
    //   2603: aload #28
    //   2605: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.BRAIN_DAMAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   2608: invokevirtual get : ()Ljava/lang/Object;
    //   2611: checkcast net/minecraft/world/effect/MobEffect
    //   2614: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2617: ifeq -> 2640
    //   2620: aload #28
    //   2622: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.BRAIN_DAMAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   2625: invokevirtual get : ()Ljava/lang/Object;
    //   2628: checkcast net/minecraft/world/effect/MobEffect
    //   2631: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   2634: invokevirtual m_19564_ : ()I
    //   2637: goto -> 2641
    //   2640: iconst_0
    //   2641: iconst_1
    //   2642: if_icmpge -> 2672
    //   2645: aload #7
    //   2647: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2650: ldc_w 'flag_mahoraga'
    //   2653: iconst_0
    //   2654: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2657: goto -> 2672
    //   2660: aload #7
    //   2662: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2665: ldc_w 'flag_mahoraga'
    //   2668: iconst_0
    //   2669: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   2672: iload #19
    //   2674: ifeq -> 2831
    //   2677: aload #7
    //   2679: instanceof net/mcreator/jujutsucraft/entity/SukunaFushiguroEntity
    //   2682: ifeq -> 2712
    //   2685: aload #7
    //   2687: checkcast net/mcreator/jujutsucraft/entity/SukunaFushiguroEntity
    //   2690: astore #25
    //   2692: aload #25
    //   2694: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   2697: getstatic net/mcreator/jujutsucraft/entity/SukunaFushiguroEntity.DATA_perfect_mode : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   2700: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   2703: checkcast java/lang/Boolean
    //   2706: invokevirtual booleanValue : ()Z
    //   2709: ifne -> 2831
    //   2712: aload #7
    //   2714: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2717: ldc_w 'flag_mahoraga'
    //   2720: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2723: ifne -> 2741
    //   2726: invokestatic random : ()D
    //   2729: ldc2_w 0.2
    //   2732: dcmpg
    //   2733: ifge -> 2793
    //   2736: iload #18
    //   2738: ifne -> 2793
    //   2741: aload #7
    //   2743: instanceof net/minecraft/world/entity/LivingEntity
    //   2746: ifeq -> 2773
    //   2749: aload #7
    //   2751: checkcast net/minecraft/world/entity/LivingEntity
    //   2754: astore #24
    //   2756: aload #24
    //   2758: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   2761: invokevirtual get : ()Ljava/lang/Object;
    //   2764: checkcast net/minecraft/world/effect/MobEffect
    //   2767: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2770: ifne -> 2793
    //   2773: iload #17
    //   2775: ifne -> 2793
    //   2778: aload #7
    //   2780: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2783: ldc 'TenShadowsTechnique14'
    //   2785: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2788: dconst_1
    //   2789: dcmpl
    //   2790: ifge -> 2823
    //   2793: aload #7
    //   2795: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2798: ldc_w 'flag_agito'
    //   2801: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2804: ifeq -> 2827
    //   2807: aload #7
    //   2809: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2812: ldc_w 'TenShadowsTechnique13'
    //   2815: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2818: dconst_0
    //   2819: dcmpl
    //   2820: iflt -> 2827
    //   2823: iconst_1
    //   2824: goto -> 2832
    //   2827: iconst_0
    //   2828: goto -> 2832
    //   2831: iconst_0
    //   2832: istore #22
    //   2834: aload #7
    //   2836: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   2839: ifeq -> 2901
    //   2842: invokestatic random : ()D
    //   2845: iload #18
    //   2847: ifeq -> 2856
    //   2850: ldc2_w 0.75
    //   2853: goto -> 2857
    //   2856: dconst_0
    //   2857: dcmpl
    //   2858: ifle -> 2870
    //   2861: dload #15
    //   2863: ldc2_w 48.0
    //   2866: dcmpg
    //   2867: iflt -> 2906
    //   2870: aload #7
    //   2872: instanceof net/minecraft/world/entity/LivingEntity
    //   2875: ifeq -> 2896
    //   2878: aload #7
    //   2880: checkcast net/minecraft/world/entity/LivingEntity
    //   2883: astore #24
    //   2885: aload #24
    //   2887: getstatic net/minecraft/world/effect/MobEffects.f_19612_ : Lnet/minecraft/world/effect/MobEffect;
    //   2890: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2893: ifne -> 2906
    //   2896: iload #22
    //   2898: ifne -> 2906
    //   2901: iload #17
    //   2903: ifeq -> 3920
    //   2906: iload #22
    //   2908: ifeq -> 2924
    //   2911: aload_0
    //   2912: dload_1
    //   2913: dload_3
    //   2914: dload #5
    //   2916: aload #7
    //   2918: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   2921: goto -> 4211
    //   2924: aload #7
    //   2926: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2929: ldc_w 'cnt_x'
    //   2932: dconst_0
    //   2933: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2936: iload #17
    //   2938: ifeq -> 2954
    //   2941: ldc2_w 20.0
    //   2944: dstore #9
    //   2946: ldc2_w 20.0
    //   2949: dstore #11
    //   2951: goto -> 3681
    //   2954: aload #7
    //   2956: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2959: ldc 'flag2'
    //   2961: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   2964: ifeq -> 3167
    //   2967: aload #23
    //   2969: instanceof net/minecraft/world/entity/LivingEntity
    //   2972: ifeq -> 3019
    //   2975: aload #23
    //   2977: checkcast net/minecraft/world/entity/LivingEntity
    //   2980: astore #27
    //   2982: aload #27
    //   2984: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   2987: invokevirtual get : ()Ljava/lang/Object;
    //   2990: checkcast net/minecraft/world/effect/MobEffect
    //   2993: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2996: ifeq -> 3019
    //   2999: aload #27
    //   3001: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   3004: invokevirtual get : ()Ljava/lang/Object;
    //   3007: checkcast net/minecraft/world/effect/MobEffect
    //   3010: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   3013: invokevirtual m_19557_ : ()I
    //   3016: goto -> 3020
    //   3019: iconst_0
    //   3020: bipush #20
    //   3022: if_icmpgt -> 3681
    //   3025: aload #23
    //   3027: instanceof net/minecraft/world/entity/LivingEntity
    //   3030: ifeq -> 3077
    //   3033: aload #23
    //   3035: checkcast net/minecraft/world/entity/LivingEntity
    //   3038: astore #28
    //   3040: aload #28
    //   3042: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   3045: invokevirtual get : ()Ljava/lang/Object;
    //   3048: checkcast net/minecraft/world/effect/MobEffect
    //   3051: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   3054: ifeq -> 3077
    //   3057: aload #28
    //   3059: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   3062: invokevirtual get : ()Ljava/lang/Object;
    //   3065: checkcast net/minecraft/world/effect/MobEffect
    //   3068: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   3071: invokevirtual m_19557_ : ()I
    //   3074: goto -> 3078
    //   3077: iconst_0
    //   3078: bipush #20
    //   3080: if_icmpgt -> 3681
    //   3083: aload #7
    //   3085: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3088: ldc 'flag2'
    //   3090: iconst_0
    //   3091: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3094: ldc2_w 7.0
    //   3097: dstore #9
    //   3099: ldc2_w 250.0
    //   3102: dstore #11
    //   3104: aload #7
    //   3106: instanceof net/minecraft/world/entity/LivingEntity
    //   3109: ifeq -> 3134
    //   3112: aload #7
    //   3114: checkcast net/minecraft/world/entity/LivingEntity
    //   3117: astore #29
    //   3119: aload #29
    //   3121: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   3124: invokevirtual get : ()Ljava/lang/Object;
    //   3127: checkcast net/minecraft/world/effect/MobEffect
    //   3130: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   3133: pop
    //   3134: aload #7
    //   3136: instanceof net/minecraft/world/entity/LivingEntity
    //   3139: ifeq -> 3164
    //   3142: aload #7
    //   3144: checkcast net/minecraft/world/entity/LivingEntity
    //   3147: astore #29
    //   3149: aload #29
    //   3151: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   3154: invokevirtual get : ()Ljava/lang/Object;
    //   3157: checkcast net/minecraft/world/effect/MobEffect
    //   3160: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   3163: pop
    //   3164: goto -> 3681
    //   3167: aload #7
    //   3169: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3172: ldc_w 'flag1'
    //   3175: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   3178: ifne -> 3350
    //   3181: aload #23
    //   3183: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruEntity
    //   3186: ifeq -> 3197
    //   3189: aload #7
    //   3191: instanceof net/mcreator/jujutsucraft/entity/SukunaFushiguroEntity
    //   3194: ifne -> 3350
    //   3197: aload #7
    //   3199: instanceof net/minecraft/world/entity/LivingEntity
    //   3202: ifeq -> 3350
    //   3205: aload #7
    //   3207: checkcast net/minecraft/world/entity/LivingEntity
    //   3210: astore #25
    //   3212: aload #25
    //   3214: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   3217: invokevirtual get : ()Ljava/lang/Object;
    //   3220: checkcast net/minecraft/world/effect/MobEffect
    //   3223: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   3226: ifeq -> 3350
    //   3229: aload #7
    //   3231: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3234: ldc_w 'Failed'
    //   3237: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   3240: ifne -> 3350
    //   3243: aload #7
    //   3245: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3248: ldc_w 'dust_amount'
    //   3251: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3254: ldc2_w 100.0
    //   3257: dcmpl
    //   3258: ifle -> 3350
    //   3261: aload #7
    //   3263: instanceof net/minecraft/world/entity/LivingEntity
    //   3266: ifeq -> 3313
    //   3269: aload #7
    //   3271: checkcast net/minecraft/world/entity/LivingEntity
    //   3274: astore #26
    //   3276: aload #26
    //   3278: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   3281: invokevirtual get : ()Ljava/lang/Object;
    //   3284: checkcast net/minecraft/world/effect/MobEffect
    //   3287: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   3290: ifeq -> 3313
    //   3293: aload #26
    //   3295: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   3298: invokevirtual get : ()Ljava/lang/Object;
    //   3301: checkcast net/minecraft/world/effect/MobEffect
    //   3304: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   3307: invokevirtual m_19557_ : ()I
    //   3310: goto -> 3314
    //   3313: iconst_0
    //   3314: sipush #1200
    //   3317: if_icmplt -> 3325
    //   3320: iload #21
    //   3322: ifeq -> 3350
    //   3325: aload #7
    //   3327: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3330: ldc_w 'flag1'
    //   3333: iconst_1
    //   3334: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   3337: ldc2_w 7.0
    //   3340: dstore #9
    //   3342: ldc2_w 250.0
    //   3345: dstore #11
    //   3347: goto -> 3681
    //   3350: iload #18
    //   3352: ifeq -> 3404
    //   3355: aload #7
    //   3357: instanceof net/mcreator/jujutsucraft/entity/SukunaFushiguroEntity
    //   3360: ifeq -> 3390
    //   3363: aload #7
    //   3365: checkcast net/mcreator/jujutsucraft/entity/SukunaFushiguroEntity
    //   3368: astore #27
    //   3370: aload #27
    //   3372: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
    //   3375: getstatic net/mcreator/jujutsucraft/entity/SukunaFushiguroEntity.DATA_world_cut : Lnet/minecraft/network/syncher/EntityDataAccessor;
    //   3378: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
    //   3381: checkcast java/lang/Boolean
    //   3384: invokevirtual booleanValue : ()Z
    //   3387: ifne -> 3404
    //   3390: aload #7
    //   3392: instanceof net/mcreator/jujutsucraft/entity/SukunaPerfectEntity
    //   3395: ifne -> 3404
    //   3398: dconst_0
    //   3399: dstore #9
    //   3401: goto -> 3681
    //   3404: iconst_0
    //   3405: istore #28
    //   3407: iload #28
    //   3409: sipush #256
    //   3412: if_icmpge -> 3681
    //   3415: invokestatic m_216327_ : ()Lnet/minecraft/util/RandomSource;
    //   3418: iconst_5
    //   3419: bipush #8
    //   3421: invokestatic m_216271_ : (Lnet/minecraft/util/RandomSource;II)I
    //   3424: i2d
    //   3425: dstore #9
    //   3427: dload #9
    //   3429: ldc2_w 5.0
    //   3432: dcmpl
    //   3433: ifne -> 3444
    //   3436: ldc2_w 50.0
    //   3439: dstore #11
    //   3441: goto -> 3681
    //   3444: dload #9
    //   3446: ldc2_w 6.0
    //   3449: dcmpl
    //   3450: ifne -> 3502
    //   3453: dconst_0
    //   3454: dstore #9
    //   3456: ldc2_w 100.0
    //   3459: dstore #11
    //   3461: iload #18
    //   3463: ifne -> 3675
    //   3466: iload #21
    //   3468: ifne -> 3675
    //   3471: aload #23
    //   3473: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruEntity
    //   3476: ifeq -> 3482
    //   3479: goto -> 3675
    //   3482: dload #15
    //   3484: ldc2_w 5.0
    //   3487: dcmpl
    //   3488: ifle -> 3494
    //   3491: goto -> 3675
    //   3494: ldc2_w 6.0
    //   3497: dstore #9
    //   3499: goto -> 3681
    //   3502: dload #9
    //   3504: ldc2_w 7.0
    //   3507: dcmpl
    //   3508: ifne -> 3626
    //   3511: dconst_0
    //   3512: dstore #9
    //   3514: ldc2_w 250.0
    //   3517: dstore #11
    //   3519: iload #18
    //   3521: ifne -> 3675
    //   3524: aload #7
    //   3526: instanceof net/mcreator/jujutsucraft/entity/SukunaFushiguroEntity
    //   3529: ifeq -> 3540
    //   3532: aload #23
    //   3534: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruEntity
    //   3537: ifne -> 3675
    //   3540: aload #23
    //   3542: instanceof net/mcreator/jujutsucraft/entity/JogoEntity
    //   3545: ifeq -> 3551
    //   3548: goto -> 3675
    //   3551: aload #7
    //   3553: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3556: ldc 'cnt_target'
    //   3558: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   3561: ldc2_w 1200.0
    //   3564: dcmpg
    //   3565: ifgt -> 3571
    //   3568: goto -> 3675
    //   3571: iload #21
    //   3573: ifeq -> 3593
    //   3576: aload #7
    //   3578: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3581: ldc_w 'flag1'
    //   3584: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   3587: ifne -> 3593
    //   3590: goto -> 3675
    //   3593: invokestatic random : ()D
    //   3596: ldc2_w 0.95
    //   3599: dcmpg
    //   3600: ifge -> 3606
    //   3603: goto -> 3675
    //   3606: dload #15
    //   3608: ldc2_w 8.0
    //   3611: dcmpg
    //   3612: ifge -> 3618
    //   3615: goto -> 3675
    //   3618: ldc2_w 7.0
    //   3621: dstore #9
    //   3623: goto -> 3681
    //   3626: dload #9
    //   3628: ldc2_w 20.0
    //   3631: dcmpl
    //   3632: ifne -> 3675
    //   3635: dconst_0
    //   3636: dstore #9
    //   3638: ldc2_w 20.0
    //   3641: dstore #11
    //   3643: iload #20
    //   3645: ifeq -> 3651
    //   3648: goto -> 3675
    //   3651: aload_0
    //   3652: dload_1
    //   3653: dload_3
    //   3654: dload #5
    //   3656: aload #7
    //   3658: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)Z
    //   3661: ifeq -> 3667
    //   3664: goto -> 3675
    //   3667: ldc2_w 20.0
    //   3670: dstore #9
    //   3672: goto -> 3681
    //   3675: iinc #28, 1
    //   3678: goto -> 3407
    //   3681: dload #9
    //   3683: dconst_0
    //   3684: dcmpl
    //   3685: ifle -> 3911
    //   3688: dload #9
    //   3690: ldc2_w 20.0
    //   3693: dcmpl
    //   3694: ifne -> 3750
    //   3697: aload #7
    //   3699: instanceof net/minecraft/world/entity/LivingEntity
    //   3702: ifeq -> 3729
    //   3705: aload #7
    //   3707: checkcast net/minecraft/world/entity/LivingEntity
    //   3710: astore #25
    //   3712: aload #25
    //   3714: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.BRAIN_DAMAGE : Lnet/minecraftforge/registries/RegistryObject;
    //   3717: invokevirtual get : ()Ljava/lang/Object;
    //   3720: checkcast net/minecraft/world/effect/MobEffect
    //   3723: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   3726: ifne -> 3750
    //   3729: aload #7
    //   3731: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3734: ldc 'skill'
    //   3736: dconst_1
    //   3737: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3740: aload_0
    //   3741: dload_1
    //   3742: dload_3
    //   3743: dload #5
    //   3745: aload #7
    //   3747: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   3750: iload #20
    //   3752: ifeq -> 3785
    //   3755: dload #9
    //   3757: ldc2_w 7.0
    //   3760: dcmpl
    //   3761: ifne -> 3785
    //   3764: ldc2_w 100.0
    //   3767: dstore #11
    //   3769: aload #7
    //   3771: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3774: ldc 'skill'
    //   3776: ldc2_w 1007.0
    //   3779: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3782: goto -> 3801
    //   3785: aload #7
    //   3787: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3790: ldc 'skill'
    //   3792: ldc2_w 100.0
    //   3795: dload #9
    //   3797: dadd
    //   3798: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3801: aload #7
    //   3803: instanceof net/minecraft/world/entity/LivingEntity
    //   3806: ifeq -> 3855
    //   3809: aload #7
    //   3811: checkcast net/minecraft/world/entity/LivingEntity
    //   3814: astore #25
    //   3816: aload #25
    //   3818: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3821: invokevirtual m_5776_ : ()Z
    //   3824: ifne -> 3855
    //   3827: aload #25
    //   3829: new net/minecraft/world/effect/MobEffectInstance
    //   3832: dup
    //   3833: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   3836: invokevirtual get : ()Ljava/lang/Object;
    //   3839: checkcast net/minecraft/world/effect/MobEffect
    //   3842: dload #11
    //   3844: d2i
    //   3845: iconst_0
    //   3846: iconst_0
    //   3847: iconst_0
    //   3848: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   3851: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   3854: pop
    //   3855: aload #7
    //   3857: instanceof net/minecraft/world/entity/LivingEntity
    //   3860: ifeq -> 3908
    //   3863: aload #7
    //   3865: checkcast net/minecraft/world/entity/LivingEntity
    //   3868: astore #25
    //   3870: aload #25
    //   3872: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   3875: invokevirtual m_5776_ : ()Z
    //   3878: ifne -> 3908
    //   3881: aload #25
    //   3883: new net/minecraft/world/effect/MobEffectInstance
    //   3886: dup
    //   3887: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   3890: invokevirtual get : ()Ljava/lang/Object;
    //   3893: checkcast net/minecraft/world/effect/MobEffect
    //   3896: ldc 2147483647
    //   3898: iconst_0
    //   3899: iconst_0
    //   3900: iconst_0
    //   3901: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   3904: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   3907: pop
    //   3908: goto -> 4211
    //   3911: aload_0
    //   3912: aload #7
    //   3914: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   3917: goto -> 4211
    //   3920: aload #7
    //   3922: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   3925: ldc_w 'cnt_x'
    //   3928: dconst_0
    //   3929: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   3932: dconst_0
    //   3933: dstore #9
    //   3935: dconst_0
    //   3936: dstore #11
    //   3938: aload #7
    //   3940: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   3943: ifne -> 4076
    //   3946: iload #18
    //   3948: ifne -> 4076
    //   3951: aload #7
    //   3953: instanceof net/minecraft/world/entity/LivingEntity
    //   3956: ifeq -> 3981
    //   3959: aload #7
    //   3961: checkcast net/minecraft/world/entity/LivingEntity
    //   3964: astore #25
    //   3966: aload #25
    //   3968: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_AMPLIFICATION : Lnet/minecraftforge/registries/RegistryObject;
    //   3971: invokevirtual get : ()Ljava/lang/Object;
    //   3974: checkcast net/minecraft/world/effect/MobEffect
    //   3977: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   3980: pop
    //   3981: aload #7
    //   3983: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   3986: ifeq -> 4076
    //   3989: dload #15
    //   3991: ldc2_w 16.0
    //   3994: dcmpg
    //   3995: ifge -> 4018
    //   3998: invokestatic random : ()D
    //   4001: ldc2_w 0.5
    //   4004: dcmpg
    //   4005: ifge -> 4018
    //   4008: ldc2_w 111.0
    //   4011: dstore #9
    //   4013: ldc2_w 50.0
    //   4016: dstore #11
    //   4018: dload #15
    //   4020: ldc2_w 10.0
    //   4023: dcmpg
    //   4024: ifge -> 4047
    //   4027: invokestatic random : ()D
    //   4030: ldc2_w 0.75
    //   4033: dcmpg
    //   4034: ifge -> 4047
    //   4037: ldc2_w 112.0
    //   4040: dstore #9
    //   4042: ldc2_w 50.0
    //   4045: dstore #11
    //   4047: dload #15
    //   4049: ldc2_w 48.0
    //   4052: dcmpg
    //   4053: ifge -> 4076
    //   4056: invokestatic random : ()D
    //   4059: ldc2_w 0.25
    //   4062: dcmpg
    //   4063: ifge -> 4076
    //   4066: ldc2_w 113.0
    //   4069: dstore #9
    //   4071: ldc2_w 50.0
    //   4074: dstore #11
    //   4076: dload #9
    //   4078: dconst_0
    //   4079: dcmpl
    //   4080: ifeq -> 4205
    //   4083: aload #7
    //   4085: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4088: ldc 'skill'
    //   4090: dload #9
    //   4092: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4095: aload #7
    //   4097: instanceof net/minecraft/world/entity/LivingEntity
    //   4100: ifeq -> 4149
    //   4103: aload #7
    //   4105: checkcast net/minecraft/world/entity/LivingEntity
    //   4108: astore #25
    //   4110: aload #25
    //   4112: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   4115: invokevirtual m_5776_ : ()Z
    //   4118: ifne -> 4149
    //   4121: aload #25
    //   4123: new net/minecraft/world/effect/MobEffectInstance
    //   4126: dup
    //   4127: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   4130: invokevirtual get : ()Ljava/lang/Object;
    //   4133: checkcast net/minecraft/world/effect/MobEffect
    //   4136: dload #11
    //   4138: d2i
    //   4139: iconst_0
    //   4140: iconst_0
    //   4141: iconst_0
    //   4142: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   4145: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   4148: pop
    //   4149: aload #7
    //   4151: instanceof net/minecraft/world/entity/LivingEntity
    //   4154: ifeq -> 4202
    //   4157: aload #7
    //   4159: checkcast net/minecraft/world/entity/LivingEntity
    //   4162: astore #25
    //   4164: aload #25
    //   4166: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   4169: invokevirtual m_5776_ : ()Z
    //   4172: ifne -> 4202
    //   4175: aload #25
    //   4177: new net/minecraft/world/effect/MobEffectInstance
    //   4180: dup
    //   4181: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   4184: invokevirtual get : ()Ljava/lang/Object;
    //   4187: checkcast net/minecraft/world/effect/MobEffect
    //   4190: ldc 2147483647
    //   4192: iconst_0
    //   4193: iconst_0
    //   4194: iconst_0
    //   4195: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   4198: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   4201: pop
    //   4202: goto -> 4211
    //   4205: aload_0
    //   4206: aload #7
    //   4208: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   4211: aload #7
    //   4213: instanceof net/minecraft/world/entity/LivingEntity
    //   4216: ifeq -> 4287
    //   4219: aload #7
    //   4221: checkcast net/minecraft/world/entity/LivingEntity
    //   4224: astore #24
    //   4226: aload #24
    //   4228: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
    //   4231: invokevirtual get : ()Ljava/lang/Object;
    //   4234: checkcast net/minecraft/world/effect/MobEffect
    //   4237: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   4240: ifeq -> 4287
    //   4243: aload #7
    //   4245: instanceof net/minecraft/world/entity/LivingEntity
    //   4248: ifeq -> 4275
    //   4251: aload #7
    //   4253: checkcast net/minecraft/world/entity/LivingEntity
    //   4256: astore #25
    //   4258: aload #25
    //   4260: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
    //   4263: invokevirtual get : ()Ljava/lang/Object;
    //   4266: checkcast net/minecraft/world/effect/MobEffect
    //   4269: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   4272: ifne -> 4287
    //   4275: aload #7
    //   4277: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4280: ldc_w 'flag1'
    //   4283: iconst_0
    //   4284: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   4287: goto -> 4399
    //   4290: aload #7
    //   4292: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4295: ldc 'flag2'
    //   4297: iconst_0
    //   4298: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   4301: aload #7
    //   4303: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4306: ldc_w 'cnt_x'
    //   4309: dconst_0
    //   4310: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4313: aload #7
    //   4315: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4318: ldc_w 'cnt_rest'
    //   4321: aload #7
    //   4323: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4326: ldc_w 'cnt_rest'
    //   4329: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4332: dconst_1
    //   4333: dadd
    //   4334: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4337: aload #7
    //   4339: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4342: ldc_w 'cnt_rest'
    //   4345: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   4348: ldc2_w 120.0
    //   4351: dcmpl
    //   4352: ifle -> 4399
    //   4355: aload #7
    //   4357: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4360: ldc_w 'cnt_rest'
    //   4363: dconst_0
    //   4364: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4367: aload #7
    //   4369: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4372: ldc 'skill'
    //   4374: dconst_1
    //   4375: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4378: aload_0
    //   4379: dload_1
    //   4380: dload_3
    //   4381: dload #5
    //   4383: aload #7
    //   4385: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   4388: aload #7
    //   4390: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   4393: ldc 'skill'
    //   4395: dconst_0
    //   4396: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   4399: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #30	-> 0
    //   #31	-> 5
    //   #32	-> 6
    //   #33	-> 11
    //   #34	-> 14
    //   #35	-> 17
    //   #36	-> 20
    //   #37	-> 23
    //   #38	-> 26
    //   #39	-> 29
    //   #40	-> 32
    //   #41	-> 35
    //   #42	-> 38
    //   #43	-> 41
    //   #44	-> 44
    //   #45	-> 70
    //   #46	-> 78
    //   #47	-> 88
    //   #48	-> 95
    //   #49	-> 129
    //   #50	-> 134
    //   #51	-> 147
    //   #52	-> 158
    //   #53	-> 163
    //   #54	-> 173
    //   #55	-> 192
    //   #53	-> 198
    //   #57	-> 204
    //   #58	-> 217
    //   #59	-> 230
    //   #62	-> 241
    //   #63	-> 267
    //   #64	-> 310
    //   #65	-> 315
    //   #66	-> 329
    //   #67	-> 334
    //   #69	-> 342
    //   #71	-> 347
    //   #72	-> 373
    //   #73	-> 399
    //   #74	-> 425
    //   #76	-> 471
    //   #77	-> 497
    //   #78	-> 523
    //   #80	-> 544
    //   #81	-> 552
    //   #82	-> 577
    //   #83	-> 594
    //   #84	-> 607
    //   #86	-> 618
    //   #87	-> 644
    //   #88	-> 671
    //   #89	-> 697
    //   #90	-> 727
    //   #91	-> 740
    //   #92	-> 747
    //   #93	-> 756
    //   #94	-> 765
    //   #95	-> 773
    //   #96	-> 788
    //   #97	-> 797
    //   #98	-> 808
    //   #99	-> 814
    //   #102	-> 825
    //   #103	-> 840
    //   #104	-> 849
    //   #105	-> 875
    //   #106	-> 897
    //   #107	-> 923
    //   #108	-> 950
    //   #109	-> 965
    //   #110	-> 974
    //   #111	-> 1000
    //   #112	-> 1022
    //   #113	-> 1048
    //   #114	-> 1075
    //   #115	-> 1083
    //   #116	-> 1142
    //   #117	-> 1157
    //   #124	-> 1172
    //   #125	-> 1197
    //   #126	-> 1237
    //   #127	-> 1253
    //   #128	-> 1315
    //   #129	-> 1330
    //   #130	-> 1345
    //   #131	-> 1360
    //   #132	-> 1368
    //   #133	-> 1394
    //   #135	-> 1416
    //   #136	-> 1420
    //   #137	-> 1439
    //   #138	-> 1490
    //   #137	-> 1519
    //   #142	-> 1523
    //   #143	-> 1527
    //   #144	-> 1546
    //   #145	-> 1597
    //   #144	-> 1626
    //   #148	-> 1630
    //   #149	-> 1645
    //   #150	-> 1654
    //   #151	-> 1666
    //   #152	-> 1677
    //   #153	-> 1687
    //   #154	-> 1698
    //   #156	-> 1712
    //   #157	-> 1716
    //   #158	-> 1731
    //   #159	-> 1747
    //   #160	-> 1758
    //   #161	-> 1773
    //   #168	-> 1784
    //   #169	-> 1823
    //   #170	-> 1847
    //   #171	-> 1859
    //   #172	-> 1892
    //   #173	-> 1916
    //   #174	-> 1923
    //   #175	-> 1930
    //   #176	-> 1935
    //   #177	-> 1969
    //   #180	-> 1981
    //   #181	-> 2006
    //   #182	-> 2011
    //   #183	-> 2068
    //   #184	-> 2083
    //   #186	-> 2097
    //   #187	-> 2101
    //   #188	-> 2116
    //   #189	-> 2145
    //   #190	-> 2156
    //   #191	-> 2171
    //   #197	-> 2195
    //   #198	-> 2254
    //   #199	-> 2263
    //   #200	-> 2289
    //   #203	-> 2310
    //   #204	-> 2350
    //   #205	-> 2381
    //   #206	-> 2389
    //   #207	-> 2467
    //   #205	-> 2493
    //   #208	-> 2496
    //   #209	-> 2558
    //   #210	-> 2588
    //   #211	-> 2645
    //   #216	-> 2660
    //   #218	-> 2672
    //   #220	-> 2712
    //   #219	-> 2714
    //   #220	-> 2780
    //   #221	-> 2831
    //   #222	-> 2834
    //   #223	-> 2906
    //   #224	-> 2911
    //   #226	-> 2924
    //   #227	-> 2936
    //   #228	-> 2941
    //   #229	-> 2946
    //   #231	-> 2954
    //   #232	-> 2967
    //   #233	-> 3025
    //   #234	-> 3083
    //   #235	-> 3094
    //   #236	-> 3099
    //   #237	-> 3104
    //   #238	-> 3119
    //   #239	-> 3134
    //   #240	-> 3149
    //   #242	-> 3167
    //   #243	-> 3217
    //   #244	-> 3261
    //   #246	-> 3325
    //   #247	-> 3337
    //   #248	-> 3342
    //   #250	-> 3350
    //   #251	-> 3398
    //   #253	-> 3404
    //   #254	-> 3415
    //   #255	-> 3427
    //   #256	-> 3436
    //   #257	-> 3444
    //   #258	-> 3453
    //   #259	-> 3456
    //   #260	-> 3461
    //   #261	-> 3479
    //   #263	-> 3482
    //   #264	-> 3491
    //   #266	-> 3494
    //   #267	-> 3502
    //   #268	-> 3511
    //   #269	-> 3514
    //   #270	-> 3519
    //   #271	-> 3548
    //   #273	-> 3551
    //   #274	-> 3568
    //   #276	-> 3571
    //   #277	-> 3590
    //   #279	-> 3593
    //   #280	-> 3603
    //   #282	-> 3606
    //   #283	-> 3615
    //   #285	-> 3618
    //   #286	-> 3626
    //   #287	-> 3635
    //   #288	-> 3638
    //   #289	-> 3643
    //   #290	-> 3648
    //   #292	-> 3651
    //   #293	-> 3664
    //   #295	-> 3667
    //   #253	-> 3675
    //   #304	-> 3681
    //   #305	-> 3688
    //   #306	-> 3729
    //   #307	-> 3740
    //   #309	-> 3750
    //   #310	-> 3764
    //   #311	-> 3769
    //   #313	-> 3785
    //   #315	-> 3801
    //   #316	-> 3827
    //   #317	-> 3855
    //   #318	-> 3881
    //   #320	-> 3911
    //   #324	-> 3920
    //   #325	-> 3932
    //   #326	-> 3935
    //   #327	-> 3938
    //   #328	-> 3946
    //   #329	-> 3951
    //   #330	-> 3966
    //   #331	-> 3981
    //   #332	-> 3989
    //   #333	-> 3998
    //   #334	-> 4008
    //   #335	-> 4013
    //   #338	-> 4018
    //   #339	-> 4027
    //   #340	-> 4037
    //   #341	-> 4042
    //   #344	-> 4047
    //   #345	-> 4056
    //   #346	-> 4066
    //   #347	-> 4071
    //   #353	-> 4076
    //   #354	-> 4083
    //   #355	-> 4095
    //   #356	-> 4121
    //   #357	-> 4149
    //   #358	-> 4175
    //   #360	-> 4205
    //   #364	-> 4211
    //   #365	-> 4251
    //   #366	-> 4275
    //   #369	-> 4290
    //   #370	-> 4301
    //   #371	-> 4313
    //   #372	-> 4337
    //   #373	-> 4355
    //   #374	-> 4367
    //   #375	-> 4378
    //   #376	-> 4388
    //   #380	-> 4399
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   59	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   110	11	24	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
    //   166	38	24	index0	I
    //   256	11	24	_livEnt10	Lnet/minecraft/world/entity/LivingEntity;
    //   290	20	25	_datEntL12	Lnet/mcreator/jujutsucraft/entity/SukunaFushiguroEntity;
    //   362	37	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   414	57	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   486	11	24	_livEnt16	Lnet/minecraft/world/entity/LivingEntity;
    //   512	32	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   633	38	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   686	38	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   788	9	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   840	9	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   864	33	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   912	38	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   965	9	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   989	33	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1037	38	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1098	37	24	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1157	15	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1217	20	24	_datEntL42	Lnet/mcreator/jujutsucraft/entity/SukunaFushiguroEntity;
    //   1268	8	25	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1295	8	26	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1330	15	27	_datEntSetL	Lnet/mcreator/jujutsucraft/entity/SukunaFushiguroEntity;
    //   1360	8	27	animatable	Lnet/mcreator/jujutsucraft/entity/SukunaFushiguroEntity;
    //   1383	33	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1420	103	27	_ent	Lnet/minecraft/world/entity/Entity;
    //   1527	103	27	_ent	Lnet/minecraft/world/entity/Entity;
    //   1645	9	27	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1731	27	28	_player	Lnet/minecraft/world/entity/player/Player;
    //   1773	11	29	_living	Lnet/minecraft/world/entity/LivingEntity;
    //   1716	68	27	_entity	Lnet/minecraft/world/entity/Entity;
    //   1799	21	24	_livEnt59	Lnet/minecraft/world/entity/LivingEntity;
    //   2031	20	24	_datEntL70	Lnet/mcreator/jujutsucraft/entity/SukunaFushiguroEntity;
    //   2116	40	26	_player	Lnet/minecraft/world/entity/player/Player;
    //   2171	24	27	_living	Lnet/minecraft/world/entity/LivingEntity;
    //   2101	94	25	_entity	Lnet/minecraft/world/entity/Entity;
    //   2224	17	24	_livEnt76	Lnet/minecraft/world/entity/LivingEntity;
    //   2278	32	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2330	20	24	_datEntL79	Lnet/mcreator/jujutsucraft/entity/SukunaFushiguroEntity;
    //   2418	8	26	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2445	8	25	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2511	8	25	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2538	8	26	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2573	8	27	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   2603	37	28	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   2692	20	25	_datEntL94	Lnet/mcreator/jujutsucraft/entity/SukunaFushiguroEntity;
    //   2756	17	24	_livEnt96	Lnet/minecraft/world/entity/LivingEntity;
    //   2885	11	24	_livEnt100	Lnet/minecraft/world/entity/LivingEntity;
    //   2982	37	27	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   3040	37	28	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   3119	15	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   3149	15	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   3276	37	26	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   3212	138	25	_livEnt111	Lnet/minecraft/world/entity/LivingEntity;
    //   3370	20	27	_datEntL116	Lnet/mcreator/jujutsucraft/entity/SukunaFushiguroEntity;
    //   3407	274	28	index1	I
    //   3712	17	25	_livEnt125	Lnet/minecraft/world/entity/LivingEntity;
    //   3816	39	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   3870	38	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   3966	15	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   4110	39	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   4164	38	25	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   4258	17	25	_livEnt137	Lnet/minecraft/world/entity/LivingEntity;
    //   4226	61	24	_livEnt136	Lnet/minecraft/world/entity/LivingEntity;
    //   0	4400	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	4400	1	x	D
    //   0	4400	3	y	D
    //   0	4400	5	z	D
    //   0	4400	7	entity	Lnet/minecraft/world/entity/Entity;
    //   11	4389	8	item_head	Lnet/minecraft/world/item/ItemStack;
    //   14	4386	9	rnd	D
    //   17	4383	11	tick	D
    //   20	4380	13	NUM_SUM	D
    //   23	4377	15	distance	D
    //   26	4374	17	domain	Z
    //   29	4371	18	infinity	Z
    //   32	4368	19	fushiguro_body	Z
    //   35	4365	20	mahoraga_exist	Z
    //   38	4362	21	vsMahoraga	Z
    //   41	4359	22	flag_megumiTechnique	Z
    //   44	4356	23	target_entity	Lnet/minecraft/world/entity/Entity;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AISukunaProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */