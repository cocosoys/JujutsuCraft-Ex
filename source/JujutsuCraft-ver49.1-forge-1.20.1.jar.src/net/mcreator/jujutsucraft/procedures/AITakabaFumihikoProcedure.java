package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AITakabaFumihikoProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: dconst_0
    //   7: dstore #8
    //   9: dconst_0
    //   10: dstore #10
    //   12: dconst_0
    //   13: dstore #12
    //   15: dconst_0
    //   16: dstore #14
    //   18: aload #7
    //   20: invokevirtual m_6084_ : ()Z
    //   23: ifeq -> 1217
    //   26: aload_0
    //   27: dload_1
    //   28: dload_3
    //   29: dload #5
    //   31: aload #7
    //   33: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   36: aload #7
    //   38: instanceof net/minecraft/world/entity/Mob
    //   41: ifeq -> 59
    //   44: aload #7
    //   46: checkcast net/minecraft/world/entity/Mob
    //   49: astore #16
    //   51: aload #16
    //   53: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   56: goto -> 60
    //   59: aconst_null
    //   60: instanceof net/minecraft/world/entity/LivingEntity
    //   63: ifeq -> 179
    //   66: aload #7
    //   68: instanceof net/minecraft/world/entity/LivingEntity
    //   71: ifeq -> 179
    //   74: aload #7
    //   76: checkcast net/minecraft/world/entity/LivingEntity
    //   79: astore #17
    //   81: aload #17
    //   83: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   86: invokevirtual m_5776_ : ()Z
    //   89: ifne -> 179
    //   92: aload #17
    //   94: new net/minecraft/world/effect/MobEffectInstance
    //   97: dup
    //   98: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   101: bipush #20
    //   103: aload #7
    //   105: instanceof net/minecraft/world/entity/Mob
    //   108: ifeq -> 126
    //   111: aload #7
    //   113: checkcast net/minecraft/world/entity/Mob
    //   116: astore #18
    //   118: aload #18
    //   120: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   123: goto -> 127
    //   126: aconst_null
    //   127: astore #20
    //   129: aload #20
    //   131: instanceof net/minecraft/world/entity/LivingEntity
    //   134: ifeq -> 169
    //   137: aload #20
    //   139: checkcast net/minecraft/world/entity/LivingEntity
    //   142: astore #19
    //   144: aload #19
    //   146: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   149: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   152: ifeq -> 169
    //   155: aload #19
    //   157: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   160: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   163: invokevirtual m_19564_ : ()I
    //   166: goto -> 170
    //   169: iconst_0
    //   170: iconst_0
    //   171: iconst_0
    //   172: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   175: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   178: pop
    //   179: aload #7
    //   181: instanceof net/minecraft/world/entity/LivingEntity
    //   184: ifeq -> 205
    //   187: aload #7
    //   189: checkcast net/minecraft/world/entity/LivingEntity
    //   192: astore #16
    //   194: aload #16
    //   196: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   199: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   202: ifne -> 252
    //   205: aload #7
    //   207: instanceof net/minecraft/world/entity/LivingEntity
    //   210: ifeq -> 252
    //   213: aload #7
    //   215: checkcast net/minecraft/world/entity/LivingEntity
    //   218: astore #17
    //   220: aload #17
    //   222: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   225: invokevirtual m_5776_ : ()Z
    //   228: ifne -> 252
    //   231: aload #17
    //   233: new net/minecraft/world/effect/MobEffectInstance
    //   236: dup
    //   237: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   240: ldc 2147483647
    //   242: iconst_3
    //   243: iconst_0
    //   244: iconst_0
    //   245: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   248: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   251: pop
    //   252: aload #7
    //   254: instanceof net/minecraft/world/entity/Mob
    //   257: ifeq -> 275
    //   260: aload #7
    //   262: checkcast net/minecraft/world/entity/Mob
    //   265: astore #16
    //   267: aload #16
    //   269: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   272: goto -> 276
    //   275: aconst_null
    //   276: instanceof net/minecraft/world/entity/LivingEntity
    //   279: ifeq -> 1026
    //   282: aload #7
    //   284: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   287: ldc 'cnt_x'
    //   289: aload #7
    //   291: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   294: ldc 'cnt_x'
    //   296: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   299: dconst_1
    //   300: dadd
    //   301: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   304: aload #7
    //   306: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   309: ldc 'cnt_x2'
    //   311: aload #7
    //   313: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   316: ldc 'cnt_x2'
    //   318: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   321: ldc2_w 20.0
    //   324: invokestatic max : (DD)D
    //   327: dconst_1
    //   328: dadd
    //   329: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   332: aload #7
    //   334: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   337: ldc 'skill'
    //   339: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   342: dconst_0
    //   343: dcmpl
    //   344: ifne -> 477
    //   347: aload #7
    //   349: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   352: ldc 'cnt_x2'
    //   354: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   357: ldc2_w 30.0
    //   360: dcmpl
    //   361: ifle -> 477
    //   364: aload #7
    //   366: instanceof net/minecraft/world/entity/LivingEntity
    //   369: ifeq -> 387
    //   372: aload #7
    //   374: checkcast net/minecraft/world/entity/LivingEntity
    //   377: astore #17
    //   379: aload #17
    //   381: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   384: goto -> 390
    //   387: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   390: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   393: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.HARISEN : Lnet/minecraftforge/registries/RegistryObject;
    //   396: invokevirtual get : ()Ljava/lang/Object;
    //   399: if_acmpeq -> 477
    //   402: aload #7
    //   404: instanceof net/minecraft/world/entity/LivingEntity
    //   407: ifeq -> 477
    //   410: aload #7
    //   412: checkcast net/minecraft/world/entity/LivingEntity
    //   415: astore #18
    //   417: new net/minecraft/world/item/ItemStack
    //   420: dup
    //   421: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.HARISEN : Lnet/minecraftforge/registries/RegistryObject;
    //   424: invokevirtual get : ()Ljava/lang/Object;
    //   427: checkcast net/minecraft/world/level/ItemLike
    //   430: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
    //   433: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   436: astore #19
    //   438: aload #19
    //   440: iconst_1
    //   441: invokevirtual m_41764_ : (I)V
    //   444: aload #18
    //   446: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   449: aload #19
    //   451: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   454: aload #18
    //   456: instanceof net/minecraft/world/entity/player/Player
    //   459: ifeq -> 477
    //   462: aload #18
    //   464: checkcast net/minecraft/world/entity/player/Player
    //   467: astore #20
    //   469: aload #20
    //   471: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   474: invokevirtual m_6596_ : ()V
    //   477: aload #7
    //   479: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   482: ldc 'cnt_x'
    //   484: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   487: ldc2_w 10.0
    //   490: dcmpl
    //   491: ifle -> 1217
    //   494: aload #7
    //   496: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   499: ldc 'skill'
    //   501: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   504: dconst_0
    //   505: dcmpl
    //   506: ifne -> 1217
    //   509: aload #7
    //   511: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   514: ldc 'cnt_x'
    //   516: dconst_0
    //   517: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   520: aload #7
    //   522: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   525: aload #7
    //   527: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   530: dstore #14
    //   532: dconst_0
    //   533: dstore #8
    //   535: dconst_0
    //   536: dstore #12
    //   538: dconst_0
    //   539: dstore #10
    //   541: aload #7
    //   543: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   546: ifeq -> 638
    //   549: aload #7
    //   551: instanceof net/minecraft/world/entity/LivingEntity
    //   554: ifeq -> 581
    //   557: aload #7
    //   559: checkcast net/minecraft/world/entity/LivingEntity
    //   562: astore #17
    //   564: aload #17
    //   566: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COMEDIAN : Lnet/minecraftforge/registries/RegistryObject;
    //   569: invokevirtual get : ()Ljava/lang/Object;
    //   572: checkcast net/minecraft/world/effect/MobEffect
    //   575: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   578: ifne -> 597
    //   581: ldc2_w 15.0
    //   584: dstore #8
    //   586: dconst_0
    //   587: dstore #12
    //   589: ldc2_w 100.0
    //   592: dstore #10
    //   594: goto -> 638
    //   597: dload #14
    //   599: ldc2_w 4.0
    //   602: dcmpl
    //   603: ifle -> 638
    //   606: dload #14
    //   608: ldc2_w 24.0
    //   611: dcmpg
    //   612: ifge -> 638
    //   615: invokestatic random : ()D
    //   618: ldc2_w 0.25
    //   621: dcmpg
    //   622: ifge -> 638
    //   625: ldc2_w 10.0
    //   628: dstore #8
    //   630: dconst_0
    //   631: dstore #12
    //   633: ldc2_w 200.0
    //   636: dstore #10
    //   638: dload #8
    //   640: ldc2_w 15.0
    //   643: dcmpl
    //   644: ifeq -> 720
    //   647: aload #7
    //   649: instanceof net/minecraft/world/entity/LivingEntity
    //   652: ifeq -> 679
    //   655: aload #7
    //   657: checkcast net/minecraft/world/entity/LivingEntity
    //   660: astore #17
    //   662: aload #17
    //   664: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   667: invokevirtual get : ()Ljava/lang/Object;
    //   670: checkcast net/minecraft/world/effect/MobEffect
    //   673: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   676: ifne -> 720
    //   679: dload #14
    //   681: ldc2_w 4.0
    //   684: dcmpl
    //   685: ifle -> 720
    //   688: dload #14
    //   690: ldc2_w 16.0
    //   693: dcmpg
    //   694: ifge -> 720
    //   697: invokestatic random : ()D
    //   700: ldc2_w 0.25
    //   703: dcmpg
    //   704: ifge -> 720
    //   707: ldc2_w 6.0
    //   710: dstore #8
    //   712: dconst_1
    //   713: dstore #12
    //   715: ldc2_w 50.0
    //   718: dstore #10
    //   720: dload #8
    //   722: dconst_0
    //   723: dcmpl
    //   724: ifle -> 1017
    //   727: aload #7
    //   729: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   732: ldc 'skill'
    //   734: ldc2_w 1700.0
    //   737: dload #8
    //   739: dadd
    //   740: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   743: dload #12
    //   745: dconst_0
    //   746: dcmpl
    //   747: ifle -> 807
    //   750: aload #7
    //   752: instanceof net/minecraft/world/entity/LivingEntity
    //   755: ifeq -> 804
    //   758: aload #7
    //   760: checkcast net/minecraft/world/entity/LivingEntity
    //   763: astore #17
    //   765: aload #17
    //   767: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   770: invokevirtual m_5776_ : ()Z
    //   773: ifne -> 804
    //   776: aload #17
    //   778: new net/minecraft/world/effect/MobEffectInstance
    //   781: dup
    //   782: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   785: invokevirtual get : ()Ljava/lang/Object;
    //   788: checkcast net/minecraft/world/effect/MobEffect
    //   791: dload #10
    //   793: d2i
    //   794: iconst_0
    //   795: iconst_0
    //   796: iconst_0
    //   797: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   800: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   803: pop
    //   804: goto -> 861
    //   807: aload #7
    //   809: instanceof net/minecraft/world/entity/LivingEntity
    //   812: ifeq -> 861
    //   815: aload #7
    //   817: checkcast net/minecraft/world/entity/LivingEntity
    //   820: astore #17
    //   822: aload #17
    //   824: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   827: invokevirtual m_5776_ : ()Z
    //   830: ifne -> 861
    //   833: aload #17
    //   835: new net/minecraft/world/effect/MobEffectInstance
    //   838: dup
    //   839: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   842: invokevirtual get : ()Ljava/lang/Object;
    //   845: checkcast net/minecraft/world/effect/MobEffect
    //   848: dload #10
    //   850: d2i
    //   851: iconst_0
    //   852: iconst_0
    //   853: iconst_0
    //   854: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   857: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   860: pop
    //   861: aload #7
    //   863: instanceof net/minecraft/world/entity/LivingEntity
    //   866: ifeq -> 914
    //   869: aload #7
    //   871: checkcast net/minecraft/world/entity/LivingEntity
    //   874: astore #17
    //   876: aload #17
    //   878: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   881: invokevirtual m_5776_ : ()Z
    //   884: ifne -> 914
    //   887: aload #17
    //   889: new net/minecraft/world/effect/MobEffectInstance
    //   892: dup
    //   893: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   896: invokevirtual get : ()Ljava/lang/Object;
    //   899: checkcast net/minecraft/world/effect/MobEffect
    //   902: ldc 2147483647
    //   904: iconst_0
    //   905: iconst_0
    //   906: iconst_0
    //   907: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   910: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   913: pop
    //   914: aload #7
    //   916: instanceof net/minecraft/world/entity/LivingEntity
    //   919: ifeq -> 937
    //   922: aload #7
    //   924: checkcast net/minecraft/world/entity/LivingEntity
    //   927: astore #17
    //   929: aload #17
    //   931: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   934: goto -> 940
    //   937: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   940: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   943: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.HARISEN : Lnet/minecraftforge/registries/RegistryObject;
    //   946: invokevirtual get : ()Ljava/lang/Object;
    //   949: if_acmpne -> 1217
    //   952: aload #7
    //   954: instanceof net/minecraft/world/entity/LivingEntity
    //   957: ifeq -> 1014
    //   960: aload #7
    //   962: checkcast net/minecraft/world/entity/LivingEntity
    //   965: astore #18
    //   967: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   970: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   973: astore #19
    //   975: aload #19
    //   977: iconst_1
    //   978: invokevirtual m_41764_ : (I)V
    //   981: aload #18
    //   983: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   986: aload #19
    //   988: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   991: aload #18
    //   993: instanceof net/minecraft/world/entity/player/Player
    //   996: ifeq -> 1014
    //   999: aload #18
    //   1001: checkcast net/minecraft/world/entity/player/Player
    //   1004: astore #20
    //   1006: aload #20
    //   1008: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   1011: invokevirtual m_6596_ : ()V
    //   1014: goto -> 1217
    //   1017: aload_0
    //   1018: aload #7
    //   1020: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   1023: goto -> 1217
    //   1026: aload #7
    //   1028: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1031: ldc 'cnt_x'
    //   1033: dconst_0
    //   1034: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1037: aload #7
    //   1039: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1042: ldc 'cnt_x2'
    //   1044: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1047: dconst_0
    //   1048: dcmpl
    //   1049: ifle -> 1206
    //   1052: aload #7
    //   1054: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1057: ldc 'cnt_x2'
    //   1059: aload #7
    //   1061: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1064: ldc 'cnt_x2'
    //   1066: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1069: ldc2_w 20.0
    //   1072: invokestatic min : (DD)D
    //   1075: dconst_1
    //   1076: dsub
    //   1077: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1080: aload #7
    //   1082: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1085: ldc 'cnt_x2'
    //   1087: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1090: dconst_0
    //   1091: dcmpg
    //   1092: ifgt -> 1206
    //   1095: aload #7
    //   1097: instanceof net/minecraft/world/entity/LivingEntity
    //   1100: ifeq -> 1118
    //   1103: aload #7
    //   1105: checkcast net/minecraft/world/entity/LivingEntity
    //   1108: astore #17
    //   1110: aload #17
    //   1112: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1115: goto -> 1121
    //   1118: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1121: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   1124: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.HARISEN : Lnet/minecraftforge/registries/RegistryObject;
    //   1127: invokevirtual get : ()Ljava/lang/Object;
    //   1130: if_acmpne -> 1195
    //   1133: aload #7
    //   1135: instanceof net/minecraft/world/entity/LivingEntity
    //   1138: ifeq -> 1195
    //   1141: aload #7
    //   1143: checkcast net/minecraft/world/entity/LivingEntity
    //   1146: astore #18
    //   1148: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   1151: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
    //   1154: astore #19
    //   1156: aload #19
    //   1158: iconst_1
    //   1159: invokevirtual m_41764_ : (I)V
    //   1162: aload #18
    //   1164: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   1167: aload #19
    //   1169: invokevirtual m_21008_ : (Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/ItemStack;)V
    //   1172: aload #18
    //   1174: instanceof net/minecraft/world/entity/player/Player
    //   1177: ifeq -> 1195
    //   1180: aload #18
    //   1182: checkcast net/minecraft/world/entity/player/Player
    //   1185: astore #20
    //   1187: aload #20
    //   1189: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
    //   1192: invokevirtual m_6596_ : ()V
    //   1195: aload #7
    //   1197: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1200: ldc 'cnt_x2'
    //   1202: dconst_0
    //   1203: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1206: aload #7
    //   1208: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1211: ldc 'flag1'
    //   1213: iconst_0
    //   1214: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   1217: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #18	-> 0
    //   #19	-> 5
    //   #20	-> 6
    //   #21	-> 9
    //   #22	-> 12
    //   #23	-> 15
    //   #24	-> 18
    //   #25	-> 26
    //   #26	-> 36
    //   #27	-> 66
    //   #28	-> 92
    //   #29	-> 103
    //   #28	-> 175
    //   #32	-> 179
    //   #33	-> 205
    //   #34	-> 231
    //   #36	-> 252
    //   #37	-> 282
    //   #38	-> 304
    //   #39	-> 332
    //   #40	-> 347
    //   #41	-> 364
    //   #42	-> 402
    //   #43	-> 417
    //   #44	-> 438
    //   #45	-> 444
    //   #46	-> 454
    //   #47	-> 469
    //   #52	-> 477
    //   #53	-> 509
    //   #54	-> 520
    //   #55	-> 525
    //   #56	-> 532
    //   #57	-> 535
    //   #58	-> 538
    //   #59	-> 541
    //   #60	-> 549
    //   #61	-> 581
    //   #62	-> 586
    //   #63	-> 589
    //   #64	-> 597
    //   #65	-> 615
    //   #66	-> 625
    //   #67	-> 630
    //   #68	-> 633
    //   #72	-> 638
    //   #73	-> 647
    //   #74	-> 679
    //   #75	-> 697
    //   #76	-> 707
    //   #77	-> 712
    //   #78	-> 715
    //   #83	-> 720
    //   #84	-> 727
    //   #85	-> 743
    //   #86	-> 750
    //   #87	-> 776
    //   #89	-> 807
    //   #90	-> 833
    //   #92	-> 861
    //   #93	-> 887
    //   #94	-> 914
    //   #95	-> 952
    //   #96	-> 967
    //   #97	-> 975
    //   #98	-> 981
    //   #99	-> 991
    //   #100	-> 1006
    //   #101	-> 1014
    //   #104	-> 1017
    //   #108	-> 1026
    //   #109	-> 1037
    //   #110	-> 1052
    //   #111	-> 1080
    //   #112	-> 1095
    //   #113	-> 1133
    //   #114	-> 1148
    //   #115	-> 1156
    //   #116	-> 1162
    //   #117	-> 1172
    //   #118	-> 1187
    //   #121	-> 1195
    //   #124	-> 1206
    //   #127	-> 1217
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   51	8	16	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   118	8	18	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   144	25	19	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   81	98	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   194	11	16	_livEnt6	Lnet/minecraft/world/entity/LivingEntity;
    //   220	32	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   267	8	16	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   379	8	17	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   469	8	20	_player	Lnet/minecraft/world/entity/player/Player;
    //   438	39	19	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   417	60	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   564	17	17	_livEnt22	Lnet/minecraft/world/entity/LivingEntity;
    //   597	41	17	_livEnt22	Lnet/minecraft/world/entity/LivingEntity;
    //   662	17	17	_livEnt23	Lnet/minecraft/world/entity/LivingEntity;
    //   765	39	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   822	39	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   876	38	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   929	8	17	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1006	8	20	_player	Lnet/minecraft/world/entity/player/Player;
    //   975	39	19	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   967	47	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1110	8	17	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   1187	8	20	_player	Lnet/minecraft/world/entity/player/Player;
    //   1156	39	19	_setstack	Lnet/minecraft/world/item/ItemStack;
    //   1148	47	18	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	1218	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1218	1	x	D
    //   0	1218	3	y	D
    //   0	1218	5	z	D
    //   0	1218	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1209	8	rnd	D
    //   12	1206	10	tick	D
    //   15	1203	12	level	D
    //   18	1200	14	distance	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AITakabaFumihikoProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */