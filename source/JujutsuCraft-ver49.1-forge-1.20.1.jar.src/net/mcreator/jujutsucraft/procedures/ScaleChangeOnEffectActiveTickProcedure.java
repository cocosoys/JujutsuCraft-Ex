package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;

public class ScaleChangeOnEffectActiveTickProcedure {
  public static void execute(Entity entity) {
    // Byte code:
    //   0: aload_0
    //   1: ifnonnull -> 5
    //   4: return
    //   5: dconst_0
    //   6: dstore_1
    //   7: aload_0
    //   8: instanceof net/minecraft/world/entity/LivingEntity
    //   11: ifeq -> 35
    //   14: aload_0
    //   15: checkcast net/minecraft/world/entity/LivingEntity
    //   18: astore_3
    //   19: aload_3
    //   20: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SCALE_CHANGE : Lnet/minecraftforge/registries/RegistryObject;
    //   23: invokevirtual get : ()Ljava/lang/Object;
    //   26: checkcast net/minecraft/world/effect/MobEffect
    //   29: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   32: ifne -> 983
    //   35: aload_0
    //   36: astore #4
    //   38: aload #4
    //   40: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   43: invokevirtual m_5776_ : ()Z
    //   46: ifne -> 156
    //   49: aload #4
    //   51: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   54: ifnull -> 156
    //   57: aload #4
    //   59: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   62: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   65: new net/minecraft/commands/CommandSourceStack
    //   68: dup
    //   69: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   72: aload #4
    //   74: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   77: aload #4
    //   79: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   82: aload #4
    //   84: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   87: instanceof net/minecraft/server/level/ServerLevel
    //   90: ifeq -> 104
    //   93: aload #4
    //   95: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   98: checkcast net/minecraft/server/level/ServerLevel
    //   101: goto -> 105
    //   104: aconst_null
    //   105: iconst_4
    //   106: aload #4
    //   108: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   111: invokeinterface getString : ()Ljava/lang/String;
    //   116: aload #4
    //   118: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   121: aload #4
    //   123: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   126: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   129: aload #4
    //   131: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   134: dconst_1
    //   135: invokestatic random : ()D
    //   138: ldc2_w 0.5
    //   141: dsub
    //   142: ldc2_w 0.01
    //   145: dmul
    //   146: dadd
    //   147: <illegal opcode> makeConcatWithConstants : (D)Ljava/lang/String;
    //   152: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   155: pop
    //   156: aload_0
    //   157: astore #4
    //   159: aload #4
    //   161: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   164: invokevirtual m_5776_ : ()Z
    //   167: ifne -> 277
    //   170: aload #4
    //   172: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   175: ifnull -> 277
    //   178: aload #4
    //   180: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   183: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   186: new net/minecraft/commands/CommandSourceStack
    //   189: dup
    //   190: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   193: aload #4
    //   195: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   198: aload #4
    //   200: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   203: aload #4
    //   205: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   208: instanceof net/minecraft/server/level/ServerLevel
    //   211: ifeq -> 225
    //   214: aload #4
    //   216: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   219: checkcast net/minecraft/server/level/ServerLevel
    //   222: goto -> 226
    //   225: aconst_null
    //   226: iconst_4
    //   227: aload #4
    //   229: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   232: invokeinterface getString : ()Ljava/lang/String;
    //   237: aload #4
    //   239: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   242: aload #4
    //   244: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   247: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   250: aload #4
    //   252: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   255: dconst_1
    //   256: invokestatic random : ()D
    //   259: ldc2_w 0.5
    //   262: dsub
    //   263: ldc2_w 0.01
    //   266: dmul
    //   267: dadd
    //   268: <illegal opcode> makeConcatWithConstants : (D)Ljava/lang/String;
    //   273: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   276: pop
    //   277: aload_0
    //   278: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   281: ldc 'SCALE_EFFECT_NUM'
    //   283: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   286: dstore_1
    //   287: dload_1
    //   288: dconst_0
    //   289: dcmpl
    //   290: ifle -> 963
    //   293: aload_0
    //   294: astore #4
    //   296: aload #4
    //   298: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   301: invokevirtual m_5776_ : ()Z
    //   304: ifne -> 398
    //   307: aload #4
    //   309: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   312: ifnull -> 398
    //   315: aload #4
    //   317: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   320: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   323: new net/minecraft/commands/CommandSourceStack
    //   326: dup
    //   327: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   330: aload #4
    //   332: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   335: aload #4
    //   337: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   340: aload #4
    //   342: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   345: instanceof net/minecraft/server/level/ServerLevel
    //   348: ifeq -> 362
    //   351: aload #4
    //   353: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   356: checkcast net/minecraft/server/level/ServerLevel
    //   359: goto -> 363
    //   362: aconst_null
    //   363: iconst_4
    //   364: aload #4
    //   366: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   369: invokeinterface getString : ()Ljava/lang/String;
    //   374: aload #4
    //   376: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   379: aload #4
    //   381: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   384: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   387: aload #4
    //   389: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   392: ldc 'scale delay set pehkui:height 0 @s'
    //   394: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   397: pop
    //   398: aload_0
    //   399: astore #4
    //   401: aload #4
    //   403: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   406: invokevirtual m_5776_ : ()Z
    //   409: ifne -> 503
    //   412: aload #4
    //   414: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   417: ifnull -> 503
    //   420: aload #4
    //   422: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   425: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   428: new net/minecraft/commands/CommandSourceStack
    //   431: dup
    //   432: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   435: aload #4
    //   437: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   440: aload #4
    //   442: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   445: aload #4
    //   447: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   450: instanceof net/minecraft/server/level/ServerLevel
    //   453: ifeq -> 467
    //   456: aload #4
    //   458: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   461: checkcast net/minecraft/server/level/ServerLevel
    //   464: goto -> 468
    //   467: aconst_null
    //   468: iconst_4
    //   469: aload #4
    //   471: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   474: invokeinterface getString : ()Ljava/lang/String;
    //   479: aload #4
    //   481: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   484: aload #4
    //   486: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   489: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   492: aload #4
    //   494: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   497: ldc 'scale delay set pehkui:width 0 @s'
    //   499: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   502: pop
    //   503: aload_0
    //   504: astore #4
    //   506: aload #4
    //   508: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   511: invokevirtual m_5776_ : ()Z
    //   514: ifne -> 612
    //   517: aload #4
    //   519: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   522: ifnull -> 612
    //   525: aload #4
    //   527: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   530: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   533: new net/minecraft/commands/CommandSourceStack
    //   536: dup
    //   537: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   540: aload #4
    //   542: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   545: aload #4
    //   547: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   550: aload #4
    //   552: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   555: instanceof net/minecraft/server/level/ServerLevel
    //   558: ifeq -> 572
    //   561: aload #4
    //   563: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   566: checkcast net/minecraft/server/level/ServerLevel
    //   569: goto -> 573
    //   572: aconst_null
    //   573: iconst_4
    //   574: aload #4
    //   576: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   579: invokeinterface getString : ()Ljava/lang/String;
    //   584: aload #4
    //   586: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   589: aload #4
    //   591: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   594: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   597: aload #4
    //   599: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   602: dload_1
    //   603: <illegal opcode> makeConcatWithConstants : (D)Ljava/lang/String;
    //   608: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   611: pop
    //   612: aload_0
    //   613: astore #4
    //   615: aload #4
    //   617: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   620: invokevirtual m_5776_ : ()Z
    //   623: ifne -> 721
    //   626: aload #4
    //   628: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   631: ifnull -> 721
    //   634: aload #4
    //   636: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   639: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   642: new net/minecraft/commands/CommandSourceStack
    //   645: dup
    //   646: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   649: aload #4
    //   651: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   654: aload #4
    //   656: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   659: aload #4
    //   661: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   664: instanceof net/minecraft/server/level/ServerLevel
    //   667: ifeq -> 681
    //   670: aload #4
    //   672: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   675: checkcast net/minecraft/server/level/ServerLevel
    //   678: goto -> 682
    //   681: aconst_null
    //   682: iconst_4
    //   683: aload #4
    //   685: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   688: invokeinterface getString : ()Ljava/lang/String;
    //   693: aload #4
    //   695: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   698: aload #4
    //   700: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   703: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   706: aload #4
    //   708: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   711: dload_1
    //   712: <illegal opcode> makeConcatWithConstants : (D)Ljava/lang/String;
    //   717: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   720: pop
    //   721: aload_0
    //   722: astore #4
    //   724: aload #4
    //   726: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   729: invokevirtual m_5776_ : ()Z
    //   732: ifne -> 842
    //   735: aload #4
    //   737: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   740: ifnull -> 842
    //   743: aload #4
    //   745: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   748: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   751: new net/minecraft/commands/CommandSourceStack
    //   754: dup
    //   755: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   758: aload #4
    //   760: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   763: aload #4
    //   765: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   768: aload #4
    //   770: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   773: instanceof net/minecraft/server/level/ServerLevel
    //   776: ifeq -> 790
    //   779: aload #4
    //   781: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   784: checkcast net/minecraft/server/level/ServerLevel
    //   787: goto -> 791
    //   790: aconst_null
    //   791: iconst_4
    //   792: aload #4
    //   794: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   797: invokeinterface getString : ()Ljava/lang/String;
    //   802: aload #4
    //   804: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   807: aload #4
    //   809: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   812: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   815: aload #4
    //   817: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   820: dconst_1
    //   821: invokestatic random : ()D
    //   824: ldc2_w 0.5
    //   827: dsub
    //   828: ldc2_w 0.01
    //   831: dmul
    //   832: dadd
    //   833: <illegal opcode> makeConcatWithConstants : (D)Ljava/lang/String;
    //   838: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   841: pop
    //   842: aload_0
    //   843: astore #4
    //   845: aload #4
    //   847: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   850: invokevirtual m_5776_ : ()Z
    //   853: ifne -> 963
    //   856: aload #4
    //   858: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   861: ifnull -> 963
    //   864: aload #4
    //   866: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   869: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   872: new net/minecraft/commands/CommandSourceStack
    //   875: dup
    //   876: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   879: aload #4
    //   881: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   884: aload #4
    //   886: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   889: aload #4
    //   891: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   894: instanceof net/minecraft/server/level/ServerLevel
    //   897: ifeq -> 911
    //   900: aload #4
    //   902: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   905: checkcast net/minecraft/server/level/ServerLevel
    //   908: goto -> 912
    //   911: aconst_null
    //   912: iconst_4
    //   913: aload #4
    //   915: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   918: invokeinterface getString : ()Ljava/lang/String;
    //   923: aload #4
    //   925: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   928: aload #4
    //   930: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   933: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   936: aload #4
    //   938: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   941: dconst_1
    //   942: invokestatic random : ()D
    //   945: ldc2_w 0.5
    //   948: dsub
    //   949: ldc2_w 0.01
    //   952: dmul
    //   953: dadd
    //   954: <illegal opcode> makeConcatWithConstants : (D)Ljava/lang/String;
    //   959: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   962: pop
    //   963: aload_0
    //   964: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   967: ldc 'SCALE_EFFECT_NUM'
    //   969: dconst_0
    //   970: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   973: aload_0
    //   974: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   977: ldc 'SCALE_NOCHANGE'
    //   979: iconst_0
    //   980: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
    //   983: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #13	-> 0
    //   #14	-> 4
    //   #15	-> 5
    //   #16	-> 7
    //   #18	-> 35
    //   #19	-> 38
    //   #20	-> 57
    //   #21	-> 108
    //   #20	-> 152
    //   #25	-> 156
    //   #26	-> 159
    //   #27	-> 178
    //   #28	-> 229
    //   #27	-> 273
    //   #31	-> 277
    //   #32	-> 287
    //   #34	-> 293
    //   #35	-> 296
    //   #36	-> 315
    //   #37	-> 366
    //   #36	-> 394
    //   #41	-> 398
    //   #42	-> 401
    //   #43	-> 420
    //   #44	-> 471
    //   #43	-> 499
    //   #48	-> 503
    //   #49	-> 506
    //   #50	-> 525
    //   #51	-> 576
    //   #50	-> 608
    //   #55	-> 612
    //   #56	-> 615
    //   #57	-> 634
    //   #58	-> 685
    //   #57	-> 717
    //   #62	-> 721
    //   #63	-> 724
    //   #64	-> 743
    //   #65	-> 794
    //   #64	-> 838
    //   #69	-> 842
    //   #70	-> 845
    //   #71	-> 864
    //   #72	-> 915
    //   #71	-> 959
    //   #76	-> 963
    //   #77	-> 973
    //   #79	-> 983
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   19	16	3	_livEnt0	Lnet/minecraft/world/entity/LivingEntity;
    //   38	118	4	_ent	Lnet/minecraft/world/entity/Entity;
    //   159	118	4	_ent	Lnet/minecraft/world/entity/Entity;
    //   296	102	4	_ent	Lnet/minecraft/world/entity/Entity;
    //   401	102	4	_ent	Lnet/minecraft/world/entity/Entity;
    //   506	106	4	_ent	Lnet/minecraft/world/entity/Entity;
    //   615	106	4	_ent	Lnet/minecraft/world/entity/Entity;
    //   724	118	4	_ent	Lnet/minecraft/world/entity/Entity;
    //   845	118	4	_ent	Lnet/minecraft/world/entity/Entity;
    //   0	984	0	entity	Lnet/minecraft/world/entity/Entity;
    //   7	977	1	size	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\ScaleChangeOnEffectActiveTickProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */