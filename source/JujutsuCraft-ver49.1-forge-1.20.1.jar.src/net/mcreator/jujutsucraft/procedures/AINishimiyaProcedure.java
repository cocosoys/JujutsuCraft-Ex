package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AINishimiyaProcedure {
  public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
    // Byte code:
    //   0: aload #7
    //   2: ifnonnull -> 6
    //   5: return
    //   6: iconst_0
    //   7: istore #8
    //   9: iconst_0
    //   10: istore #9
    //   12: dconst_0
    //   13: dstore #10
    //   15: dconst_0
    //   16: dstore #12
    //   18: dconst_0
    //   19: dstore #14
    //   21: aload #7
    //   23: invokevirtual m_6084_ : ()Z
    //   26: ifeq -> 1062
    //   29: aload_0
    //   30: dload_1
    //   31: dload_3
    //   32: dload #5
    //   34: aload #7
    //   36: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   39: aload #7
    //   41: invokevirtual m_20159_ : ()Z
    //   44: ifeq -> 53
    //   47: aload_0
    //   48: aload #7
    //   50: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   53: aload #7
    //   55: instanceof net/minecraft/world/entity/LivingEntity
    //   58: ifeq -> 85
    //   61: aload #7
    //   63: checkcast net/minecraft/world/entity/LivingEntity
    //   66: astore #16
    //   68: aload #16
    //   70: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   73: invokevirtual get : ()Ljava/lang/Object;
    //   76: checkcast net/minecraft/world/effect/MobEffect
    //   79: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   82: ifne -> 138
    //   85: aload #7
    //   87: instanceof net/minecraft/world/entity/LivingEntity
    //   90: ifeq -> 138
    //   93: aload #7
    //   95: checkcast net/minecraft/world/entity/LivingEntity
    //   98: astore #17
    //   100: aload #17
    //   102: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   105: invokevirtual m_5776_ : ()Z
    //   108: ifne -> 138
    //   111: aload #17
    //   113: new net/minecraft/world/effect/MobEffectInstance
    //   116: dup
    //   117: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   120: invokevirtual get : ()Ljava/lang/Object;
    //   123: checkcast net/minecraft/world/effect/MobEffect
    //   126: ldc 2147483647
    //   128: iconst_0
    //   129: iconst_0
    //   130: iconst_0
    //   131: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   134: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   137: pop
    //   138: aload #7
    //   140: instanceof net/minecraft/world/entity/LivingEntity
    //   143: ifeq -> 164
    //   146: aload #7
    //   148: checkcast net/minecraft/world/entity/LivingEntity
    //   151: astore #16
    //   153: aload #16
    //   155: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   158: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   161: ifne -> 211
    //   164: aload #7
    //   166: instanceof net/minecraft/world/entity/LivingEntity
    //   169: ifeq -> 211
    //   172: aload #7
    //   174: checkcast net/minecraft/world/entity/LivingEntity
    //   177: astore #17
    //   179: aload #17
    //   181: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   184: invokevirtual m_5776_ : ()Z
    //   187: ifne -> 211
    //   190: aload #17
    //   192: new net/minecraft/world/effect/MobEffectInstance
    //   195: dup
    //   196: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   199: ldc 2147483647
    //   201: iconst_5
    //   202: iconst_0
    //   203: iconst_0
    //   204: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   207: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   210: pop
    //   211: aload #7
    //   213: instanceof net/minecraft/world/entity/LivingEntity
    //   216: ifeq -> 237
    //   219: aload #7
    //   221: checkcast net/minecraft/world/entity/LivingEntity
    //   224: astore #16
    //   226: aload #16
    //   228: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   231: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   234: ifne -> 284
    //   237: aload #7
    //   239: instanceof net/minecraft/world/entity/LivingEntity
    //   242: ifeq -> 284
    //   245: aload #7
    //   247: checkcast net/minecraft/world/entity/LivingEntity
    //   250: astore #17
    //   252: aload #17
    //   254: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   257: invokevirtual m_5776_ : ()Z
    //   260: ifne -> 284
    //   263: aload #17
    //   265: new net/minecraft/world/effect/MobEffectInstance
    //   268: dup
    //   269: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   272: ldc 2147483647
    //   274: iconst_1
    //   275: iconst_0
    //   276: iconst_0
    //   277: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   280: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   283: pop
    //   284: aload #7
    //   286: instanceof net/minecraft/world/entity/Mob
    //   289: ifeq -> 307
    //   292: aload #7
    //   294: checkcast net/minecraft/world/entity/Mob
    //   297: astore #16
    //   299: aload #16
    //   301: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   304: goto -> 308
    //   307: aconst_null
    //   308: instanceof net/minecraft/world/entity/LivingEntity
    //   311: ifeq -> 861
    //   314: aload #7
    //   316: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   319: ldc 'cnt_target'
    //   321: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   324: ldc2_w 10.0
    //   327: dcmpl
    //   328: ifle -> 861
    //   331: aload #7
    //   333: invokevirtual m_20202_ : ()Lnet/minecraft/world/entity/Entity;
    //   336: instanceof net/mcreator/jujutsucraft/entity/EntityBroomEntity
    //   339: ifne -> 501
    //   342: aload #7
    //   344: instanceof net/minecraft/world/entity/LivingEntity
    //   347: ifeq -> 365
    //   350: aload #7
    //   352: checkcast net/minecraft/world/entity/LivingEntity
    //   355: astore #17
    //   357: aload #17
    //   359: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   362: goto -> 368
    //   365: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   368: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   371: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.BROOM : Lnet/minecraftforge/registries/RegistryObject;
    //   374: invokevirtual get : ()Ljava/lang/Object;
    //   377: if_acmpne -> 501
    //   380: aload #7
    //   382: invokevirtual m_8127_ : ()V
    //   385: aload_0
    //   386: dload_1
    //   387: dload_3
    //   388: dload #5
    //   390: aload #7
    //   392: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   395: aload #7
    //   397: astore #18
    //   399: aload #18
    //   401: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   404: invokevirtual m_5776_ : ()Z
    //   407: ifne -> 501
    //   410: aload #18
    //   412: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   415: ifnull -> 501
    //   418: aload #18
    //   420: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   423: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   426: new net/minecraft/commands/CommandSourceStack
    //   429: dup
    //   430: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   433: aload #18
    //   435: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   438: aload #18
    //   440: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   443: aload #18
    //   445: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   448: instanceof net/minecraft/server/level/ServerLevel
    //   451: ifeq -> 465
    //   454: aload #18
    //   456: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   459: checkcast net/minecraft/server/level/ServerLevel
    //   462: goto -> 466
    //   465: aconst_null
    //   466: iconst_4
    //   467: aload #18
    //   469: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   472: invokeinterface getString : ()Ljava/lang/String;
    //   477: aload #18
    //   479: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   482: aload #18
    //   484: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   487: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   490: aload #18
    //   492: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   495: ldc 'item replace entity @s weapon.mainhand with air'
    //   497: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   500: pop
    //   501: aload #7
    //   503: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   506: ldc 'cnt_x'
    //   508: aload #7
    //   510: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   513: ldc 'cnt_x'
    //   515: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   518: dconst_1
    //   519: dadd
    //   520: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   523: aload #7
    //   525: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   528: ldc 'cnt_x2'
    //   530: dconst_0
    //   531: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   534: aload #7
    //   536: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   539: ldc 'cnt_x'
    //   541: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   544: ldc2_w 10.0
    //   547: dcmpl
    //   548: ifle -> 1062
    //   551: aload #7
    //   553: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   556: ldc 'skill'
    //   558: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   561: dconst_0
    //   562: dcmpl
    //   563: ifne -> 1062
    //   566: aload #7
    //   568: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   571: ldc 'cnt_x'
    //   573: ldc2_w -10.0
    //   576: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   579: aload #7
    //   581: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   584: aload_0
    //   585: aload #7
    //   587: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   590: dstore #12
    //   592: aload #7
    //   594: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   597: istore #9
    //   599: dload #12
    //   601: ldc2_w 4.0
    //   604: dcmpl
    //   605: ifgt -> 618
    //   608: invokestatic random : ()D
    //   611: ldc2_w 0.1
    //   614: dcmpg
    //   615: ifge -> 728
    //   618: iload #9
    //   620: ifeq -> 728
    //   623: aload #7
    //   625: invokevirtual m_20202_ : ()Lnet/minecraft/world/entity/Entity;
    //   628: instanceof net/mcreator/jujutsucraft/entity/EntityBroomEntity
    //   631: ifne -> 672
    //   634: aload #7
    //   636: instanceof net/minecraft/world/entity/LivingEntity
    //   639: ifeq -> 657
    //   642: aload #7
    //   644: checkcast net/minecraft/world/entity/LivingEntity
    //   647: astore #17
    //   649: aload #17
    //   651: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
    //   654: goto -> 660
    //   657: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
    //   660: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
    //   663: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.BROOM : Lnet/minecraftforge/registries/RegistryObject;
    //   666: invokevirtual get : ()Ljava/lang/Object;
    //   669: if_acmpne -> 728
    //   672: invokestatic random : ()D
    //   675: ldc2_w 0.5
    //   678: dcmpg
    //   679: ifge -> 695
    //   682: ldc2_w 3605.0
    //   685: dstore #10
    //   687: ldc2_w 25.0
    //   690: dstore #14
    //   692: goto -> 728
    //   695: invokestatic random : ()D
    //   698: ldc2_w 0.5
    //   701: dcmpg
    //   702: ifge -> 718
    //   705: ldc2_w 3606.0
    //   708: dstore #10
    //   710: ldc2_w 60.0
    //   713: dstore #14
    //   715: goto -> 728
    //   718: ldc2_w 3610.0
    //   721: dstore #10
    //   723: ldc2_w 200.0
    //   726: dstore #14
    //   728: dload #10
    //   730: dconst_0
    //   731: dcmpl
    //   732: ifle -> 1062
    //   735: aload #7
    //   737: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   740: ldc 'skill'
    //   742: dload #10
    //   744: invokestatic round : (D)J
    //   747: l2d
    //   748: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   751: aload #7
    //   753: instanceof net/minecraft/world/entity/LivingEntity
    //   756: ifeq -> 804
    //   759: aload #7
    //   761: checkcast net/minecraft/world/entity/LivingEntity
    //   764: astore #17
    //   766: aload #17
    //   768: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   771: invokevirtual m_5776_ : ()Z
    //   774: ifne -> 804
    //   777: aload #17
    //   779: new net/minecraft/world/effect/MobEffectInstance
    //   782: dup
    //   783: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   786: invokevirtual get : ()Ljava/lang/Object;
    //   789: checkcast net/minecraft/world/effect/MobEffect
    //   792: ldc 2147483647
    //   794: iconst_0
    //   795: iconst_0
    //   796: iconst_0
    //   797: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   800: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   803: pop
    //   804: aload #7
    //   806: instanceof net/minecraft/world/entity/LivingEntity
    //   809: ifeq -> 858
    //   812: aload #7
    //   814: checkcast net/minecraft/world/entity/LivingEntity
    //   817: astore #17
    //   819: aload #17
    //   821: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   824: invokevirtual m_5776_ : ()Z
    //   827: ifne -> 858
    //   830: aload #17
    //   832: new net/minecraft/world/effect/MobEffectInstance
    //   835: dup
    //   836: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   839: invokevirtual get : ()Ljava/lang/Object;
    //   842: checkcast net/minecraft/world/effect/MobEffect
    //   845: dload #14
    //   847: d2i
    //   848: iconst_0
    //   849: iconst_0
    //   850: iconst_0
    //   851: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   854: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   857: pop
    //   858: goto -> 1062
    //   861: aload #7
    //   863: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   866: ldc 'cnt_x'
    //   868: dconst_0
    //   869: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   872: aload #7
    //   874: invokevirtual m_20202_ : ()Lnet/minecraft/world/entity/Entity;
    //   877: instanceof net/mcreator/jujutsucraft/entity/EntityBroomEntity
    //   880: ifeq -> 1062
    //   883: aload #7
    //   885: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   888: ldc 'cnt_x2'
    //   890: aload #7
    //   892: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   895: ldc 'cnt_x2'
    //   897: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   900: dconst_1
    //   901: dadd
    //   902: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   905: aload #7
    //   907: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   910: ldc 'cnt_x2'
    //   912: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   915: ldc2_w 200.0
    //   918: dcmpl
    //   919: ifle -> 1062
    //   922: aload #7
    //   924: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   927: ldc 'cnt_x2'
    //   929: dconst_0
    //   930: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   933: aload #7
    //   935: invokevirtual m_20202_ : ()Lnet/minecraft/world/entity/Entity;
    //   938: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   941: invokevirtual m_5776_ : ()Z
    //   944: ifne -> 955
    //   947: aload #7
    //   949: invokevirtual m_20202_ : ()Lnet/minecraft/world/entity/Entity;
    //   952: invokevirtual m_146870_ : ()V
    //   955: aload #7
    //   957: astore #17
    //   959: aload #17
    //   961: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   964: invokevirtual m_5776_ : ()Z
    //   967: ifne -> 1062
    //   970: aload #17
    //   972: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   975: ifnull -> 1062
    //   978: aload #17
    //   980: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   983: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   986: new net/minecraft/commands/CommandSourceStack
    //   989: dup
    //   990: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   993: aload #17
    //   995: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   998: aload #17
    //   1000: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1003: aload #17
    //   1005: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1008: instanceof net/minecraft/server/level/ServerLevel
    //   1011: ifeq -> 1025
    //   1014: aload #17
    //   1016: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1019: checkcast net/minecraft/server/level/ServerLevel
    //   1022: goto -> 1026
    //   1025: aconst_null
    //   1026: iconst_4
    //   1027: aload #17
    //   1029: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1032: invokeinterface getString : ()Ljava/lang/String;
    //   1037: aload #17
    //   1039: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1042: aload #17
    //   1044: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1047: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1050: aload #17
    //   1052: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1055: ldc_w 'item replace entity @s weapon.mainhand with jujutsucraft:broom'
    //   1058: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1061: pop
    //   1062: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #20	-> 0
    //   #21	-> 5
    //   #22	-> 6
    //   #23	-> 9
    //   #24	-> 12
    //   #25	-> 15
    //   #26	-> 18
    //   #27	-> 21
    //   #28	-> 29
    //   #29	-> 39
    //   #30	-> 47
    //   #32	-> 53
    //   #33	-> 85
    //   #34	-> 111
    //   #36	-> 138
    //   #37	-> 164
    //   #38	-> 190
    //   #40	-> 211
    //   #41	-> 237
    //   #42	-> 263
    //   #44	-> 284
    //   #45	-> 331
    //   #46	-> 342
    //   #47	-> 380
    //   #48	-> 385
    //   #50	-> 395
    //   #51	-> 399
    //   #52	-> 418
    //   #53	-> 469
    //   #52	-> 497
    //   #58	-> 501
    //   #59	-> 523
    //   #60	-> 534
    //   #61	-> 566
    //   #62	-> 579
    //   #63	-> 584
    //   #64	-> 592
    //   #65	-> 599
    //   #66	-> 618
    //   #67	-> 672
    //   #68	-> 682
    //   #69	-> 687
    //   #70	-> 695
    //   #71	-> 705
    //   #72	-> 710
    //   #74	-> 718
    //   #75	-> 723
    //   #79	-> 728
    //   #80	-> 735
    //   #81	-> 751
    //   #82	-> 777
    //   #83	-> 804
    //   #84	-> 830
    //   #88	-> 861
    //   #89	-> 872
    //   #90	-> 883
    //   #91	-> 905
    //   #92	-> 922
    //   #93	-> 933
    //   #94	-> 947
    //   #96	-> 955
    //   #97	-> 959
    //   #98	-> 978
    //   #99	-> 1029
    //   #98	-> 1058
    //   #106	-> 1062
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   68	17	16	_livEnt2	Lnet/minecraft/world/entity/LivingEntity;
    //   100	38	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   153	11	16	_livEnt4	Lnet/minecraft/world/entity/LivingEntity;
    //   179	32	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   226	11	16	_livEnt6	Lnet/minecraft/world/entity/LivingEntity;
    //   252	32	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   299	8	16	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   357	8	17	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   399	102	18	_ent	Lnet/minecraft/world/entity/Entity;
    //   649	8	17	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   766	38	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   819	39	17	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   959	103	17	_ent	Lnet/minecraft/world/entity/Entity;
    //   0	1063	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	1063	1	x	D
    //   0	1063	3	y	D
    //   0	1063	5	z	D
    //   0	1063	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	1054	8	weapon	Z
    //   12	1051	9	logicStart	Z
    //   15	1048	10	rnd	D
    //   18	1045	12	distance	D
    //   21	1042	14	tick	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AINishimiyaProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */