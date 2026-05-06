package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SkillProjectionSorceryProcedure {
  public static void execute(LevelAccessor world, Entity entity) {
    // Byte code:
    //   0: aload_1
    //   1: ifnonnull -> 5
    //   4: return
    //   5: iconst_0
    //   6: istore_2
    //   7: iconst_0
    //   8: istore_3
    //   9: iconst_0
    //   10: istore #4
    //   12: ldc ''
    //   14: astore #5
    //   16: dconst_0
    //   17: dstore #6
    //   19: dconst_0
    //   20: dstore #8
    //   22: dconst_0
    //   23: dstore #10
    //   25: dconst_0
    //   26: dstore #12
    //   28: dconst_0
    //   29: dstore #14
    //   31: dconst_0
    //   32: dstore #16
    //   34: dconst_0
    //   35: dstore #18
    //   37: dconst_0
    //   38: dstore #20
    //   40: dconst_0
    //   41: dstore #22
    //   43: dconst_0
    //   44: dstore #24
    //   46: dconst_0
    //   47: dstore #26
    //   49: dconst_0
    //   50: dstore #28
    //   52: dconst_0
    //   53: dstore #30
    //   55: iconst_0
    //   56: istore #32
    //   58: iload #32
    //   60: iconst_2
    //   61: if_icmpge -> 2759
    //   64: aload_1
    //   65: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   68: invokeinterface getString : ()Ljava/lang/String;
    //   73: astore #5
    //   75: ldc2_w 0.5
    //   78: aload_1
    //   79: instanceof net/minecraft/world/entity/LivingEntity
    //   82: ifeq -> 116
    //   85: aload_1
    //   86: checkcast net/minecraft/world/entity/LivingEntity
    //   89: astore #33
    //   91: aload #33
    //   93: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   96: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   99: ifeq -> 116
    //   102: aload #33
    //   104: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   107: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
    //   110: invokevirtual m_19564_ : ()I
    //   113: goto -> 117
    //   116: iconst_0
    //   117: bipush #10
    //   119: invokestatic min : (II)I
    //   122: i2d
    //   123: ldc2_w 0.1
    //   126: dmul
    //   127: ldc2_w 0.5
    //   130: dmul
    //   131: dadd
    //   132: dstore #30
    //   134: aload_1
    //   135: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   138: ldc 'cnt1'
    //   140: aload_1
    //   141: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   144: ldc 'cnt1'
    //   146: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   149: dconst_1
    //   150: dadd
    //   151: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   154: aload_1
    //   155: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   158: ldc 'cnt1'
    //   160: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   163: dconst_1
    //   164: dcmpl
    //   165: ifne -> 847
    //   168: aload_1
    //   169: instanceof net/minecraft/world/entity/LivingEntity
    //   172: ifeq -> 274
    //   175: aload_1
    //   176: checkcast net/minecraft/world/entity/LivingEntity
    //   179: astore #33
    //   181: aload #33
    //   183: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   186: invokevirtual m_6188_ : ()Lnet/minecraft/world/scores/Scoreboard;
    //   189: aload #33
    //   191: instanceof net/minecraft/world/entity/player/Player
    //   194: ifeq -> 215
    //   197: aload #33
    //   199: checkcast net/minecraft/world/entity/player/Player
    //   202: astore #34
    //   204: aload #34
    //   206: invokevirtual m_36316_ : ()Lcom/mojang/authlib/GameProfile;
    //   209: invokevirtual getName : ()Ljava/lang/String;
    //   212: goto -> 220
    //   215: aload #33
    //   217: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   220: invokevirtual m_83500_ : (Ljava/lang/String;)Lnet/minecraft/world/scores/PlayerTeam;
    //   223: ifnull -> 274
    //   226: aload #33
    //   228: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   231: invokevirtual m_6188_ : ()Lnet/minecraft/world/scores/Scoreboard;
    //   234: aload #33
    //   236: instanceof net/minecraft/world/entity/player/Player
    //   239: ifeq -> 260
    //   242: aload #33
    //   244: checkcast net/minecraft/world/entity/player/Player
    //   247: astore #35
    //   249: aload #35
    //   251: invokevirtual m_36316_ : ()Lcom/mojang/authlib/GameProfile;
    //   254: invokevirtual getName : ()Ljava/lang/String;
    //   257: goto -> 265
    //   260: aload #33
    //   262: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   265: invokevirtual m_83500_ : (Ljava/lang/String;)Lnet/minecraft/world/scores/PlayerTeam;
    //   268: invokevirtual m_5758_ : ()Ljava/lang/String;
    //   271: goto -> 276
    //   274: ldc ''
    //   276: aload #5
    //   278: invokevirtual equals : (Ljava/lang/Object;)Z
    //   281: ifeq -> 294
    //   284: aload_1
    //   285: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   288: ldc 'cnt10'
    //   290: dconst_1
    //   291: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   294: aload_1
    //   295: astore #33
    //   297: aload #33
    //   299: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   302: invokevirtual m_5776_ : ()Z
    //   305: ifne -> 404
    //   308: aload #33
    //   310: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   313: ifnull -> 404
    //   316: aload #33
    //   318: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   321: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   324: new net/minecraft/commands/CommandSourceStack
    //   327: dup
    //   328: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   331: aload #33
    //   333: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   336: aload #33
    //   338: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   341: aload #33
    //   343: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   346: instanceof net/minecraft/server/level/ServerLevel
    //   349: ifeq -> 363
    //   352: aload #33
    //   354: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   357: checkcast net/minecraft/server/level/ServerLevel
    //   360: goto -> 364
    //   363: aconst_null
    //   364: iconst_4
    //   365: aload #33
    //   367: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   370: invokeinterface getString : ()Ljava/lang/String;
    //   375: aload #33
    //   377: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   380: aload #33
    //   382: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   385: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   388: aload #33
    //   390: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   393: aload #5
    //   395: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   400: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   403: pop
    //   404: aload_1
    //   405: astore #33
    //   407: aload #33
    //   409: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   412: invokevirtual m_5776_ : ()Z
    //   415: ifne -> 514
    //   418: aload #33
    //   420: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   423: ifnull -> 514
    //   426: aload #33
    //   428: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   431: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   434: new net/minecraft/commands/CommandSourceStack
    //   437: dup
    //   438: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   441: aload #33
    //   443: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   446: aload #33
    //   448: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   451: aload #33
    //   453: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   456: instanceof net/minecraft/server/level/ServerLevel
    //   459: ifeq -> 473
    //   462: aload #33
    //   464: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   467: checkcast net/minecraft/server/level/ServerLevel
    //   470: goto -> 474
    //   473: aconst_null
    //   474: iconst_4
    //   475: aload #33
    //   477: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   480: invokeinterface getString : ()Ljava/lang/String;
    //   485: aload #33
    //   487: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   490: aload #33
    //   492: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   495: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   498: aload #33
    //   500: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   503: aload #5
    //   505: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   510: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   513: pop
    //   514: aload_1
    //   515: astore #33
    //   517: aload #33
    //   519: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   522: invokevirtual m_5776_ : ()Z
    //   525: ifne -> 624
    //   528: aload #33
    //   530: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   533: ifnull -> 624
    //   536: aload #33
    //   538: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   541: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   544: new net/minecraft/commands/CommandSourceStack
    //   547: dup
    //   548: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   551: aload #33
    //   553: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   556: aload #33
    //   558: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   561: aload #33
    //   563: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   566: instanceof net/minecraft/server/level/ServerLevel
    //   569: ifeq -> 583
    //   572: aload #33
    //   574: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   577: checkcast net/minecraft/server/level/ServerLevel
    //   580: goto -> 584
    //   583: aconst_null
    //   584: iconst_4
    //   585: aload #33
    //   587: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   590: invokeinterface getString : ()Ljava/lang/String;
    //   595: aload #33
    //   597: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   600: aload #33
    //   602: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   605: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   608: aload #33
    //   610: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   613: aload #5
    //   615: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   620: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   623: pop
    //   624: aload_1
    //   625: astore #33
    //   627: aload #33
    //   629: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   632: invokevirtual m_5776_ : ()Z
    //   635: ifne -> 734
    //   638: aload #33
    //   640: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   643: ifnull -> 734
    //   646: aload #33
    //   648: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   651: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   654: new net/minecraft/commands/CommandSourceStack
    //   657: dup
    //   658: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   661: aload #33
    //   663: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   666: aload #33
    //   668: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   671: aload #33
    //   673: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   676: instanceof net/minecraft/server/level/ServerLevel
    //   679: ifeq -> 693
    //   682: aload #33
    //   684: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   687: checkcast net/minecraft/server/level/ServerLevel
    //   690: goto -> 694
    //   693: aconst_null
    //   694: iconst_4
    //   695: aload #33
    //   697: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   700: invokeinterface getString : ()Ljava/lang/String;
    //   705: aload #33
    //   707: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   710: aload #33
    //   712: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   715: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   718: aload #33
    //   720: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   723: aload #5
    //   725: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   730: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   733: pop
    //   734: aload_1
    //   735: astore #33
    //   737: aload #33
    //   739: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   742: invokevirtual m_5776_ : ()Z
    //   745: ifne -> 844
    //   748: aload #33
    //   750: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   753: ifnull -> 844
    //   756: aload #33
    //   758: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   761: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   764: new net/minecraft/commands/CommandSourceStack
    //   767: dup
    //   768: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   771: aload #33
    //   773: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   776: aload #33
    //   778: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   781: aload #33
    //   783: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   786: instanceof net/minecraft/server/level/ServerLevel
    //   789: ifeq -> 803
    //   792: aload #33
    //   794: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   797: checkcast net/minecraft/server/level/ServerLevel
    //   800: goto -> 804
    //   803: aconst_null
    //   804: iconst_4
    //   805: aload #33
    //   807: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   810: invokeinterface getString : ()Ljava/lang/String;
    //   815: aload #33
    //   817: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   820: aload #33
    //   822: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   825: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   828: aload #33
    //   830: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   833: aload #5
    //   835: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   840: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   843: pop
    //   844: goto -> 2714
    //   847: aload_1
    //   848: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   851: ldc 'cnt4'
    //   853: aload_1
    //   854: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   857: ldc 'old_x'
    //   859: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   862: aload_1
    //   863: invokevirtual m_20185_ : ()D
    //   866: dsub
    //   867: ldc2_w 2.0
    //   870: invokestatic pow : (DD)D
    //   873: aload_1
    //   874: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   877: ldc 'old_y'
    //   879: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   882: aload_1
    //   883: invokevirtual m_20186_ : ()D
    //   886: dsub
    //   887: ldc2_w 2.0
    //   890: invokestatic pow : (DD)D
    //   893: dadd
    //   894: aload_1
    //   895: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   898: ldc 'old_z'
    //   900: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   903: aload_1
    //   904: invokevirtual m_20189_ : ()D
    //   907: dsub
    //   908: ldc2_w 2.0
    //   911: invokestatic pow : (DD)D
    //   914: dadd
    //   915: invokestatic sqrt : (D)D
    //   918: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   921: aload_1
    //   922: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   925: ldc 'cnt2'
    //   927: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   930: dconst_0
    //   931: dcmpl
    //   932: ifne -> 953
    //   935: aload_1
    //   936: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   939: ldc 'cnt2'
    //   941: aload_1
    //   942: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   945: ldc 'cnt4'
    //   947: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   950: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   953: aload_1
    //   954: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   957: ldc 'cnt2'
    //   959: aload_1
    //   960: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   963: ldc 'cnt2'
    //   965: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   968: aload_1
    //   969: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   972: ldc 'cnt1'
    //   974: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   977: ldc2_w 0.5
    //   980: dmul
    //   981: dconst_1
    //   982: invokestatic max : (DD)D
    //   985: invokestatic sqrt : (D)D
    //   988: ldc2_w 0.5
    //   991: dmul
    //   992: ldc2_w 0.5
    //   995: dadd
    //   996: dload #30
    //   998: dmul
    //   999: dadd
    //   1000: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1003: aload_1
    //   1004: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1007: ldc 'cnt2'
    //   1009: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1012: dstore #20
    //   1014: aload_1
    //   1015: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1018: ldc 'x_pos'
    //   1020: aload_1
    //   1021: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1024: new net/minecraft/world/level/ClipContext
    //   1027: dup
    //   1028: aload_1
    //   1029: fconst_1
    //   1030: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1033: aload_1
    //   1034: fconst_1
    //   1035: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1038: aload_1
    //   1039: fconst_1
    //   1040: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1043: dload #20
    //   1045: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1048: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1051: getstatic net/minecraft/world/level/ClipContext$Block.COLLIDER : Lnet/minecraft/world/level/ClipContext$Block;
    //   1054: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1057: aload_1
    //   1058: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1061: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1064: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1067: invokevirtual m_123341_ : ()I
    //   1070: i2d
    //   1071: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1074: aload_1
    //   1075: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1078: ldc_w 'y_pos'
    //   1081: aload_1
    //   1082: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1085: new net/minecraft/world/level/ClipContext
    //   1088: dup
    //   1089: aload_1
    //   1090: fconst_1
    //   1091: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1094: aload_1
    //   1095: fconst_1
    //   1096: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1099: aload_1
    //   1100: fconst_1
    //   1101: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1104: dload #20
    //   1106: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1109: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1112: getstatic net/minecraft/world/level/ClipContext$Block.COLLIDER : Lnet/minecraft/world/level/ClipContext$Block;
    //   1115: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1118: aload_1
    //   1119: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1122: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1125: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1128: invokevirtual m_123342_ : ()I
    //   1131: i2d
    //   1132: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1135: aload_1
    //   1136: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1139: ldc_w 'z_pos'
    //   1142: aload_1
    //   1143: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1146: new net/minecraft/world/level/ClipContext
    //   1149: dup
    //   1150: aload_1
    //   1151: fconst_1
    //   1152: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1155: aload_1
    //   1156: fconst_1
    //   1157: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1160: aload_1
    //   1161: fconst_1
    //   1162: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
    //   1165: dload #20
    //   1167: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
    //   1170: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
    //   1173: getstatic net/minecraft/world/level/ClipContext$Block.COLLIDER : Lnet/minecraft/world/level/ClipContext$Block;
    //   1176: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
    //   1179: aload_1
    //   1180: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
    //   1183: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
    //   1186: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
    //   1189: invokevirtual m_123343_ : ()I
    //   1192: i2d
    //   1193: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1196: aload_1
    //   1197: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1200: ldc 'cnt1'
    //   1202: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1205: ldc2_w 21.0
    //   1208: dcmpg
    //   1209: ifgt -> 1800
    //   1212: aload_1
    //   1213: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1216: ldc 'cnt1'
    //   1218: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1221: ldc2_w 2.0
    //   1224: dcmpl
    //   1225: ifne -> 1800
    //   1228: aload_1
    //   1229: invokevirtual m_146908_ : ()F
    //   1232: f2d
    //   1233: dstore #14
    //   1235: aload_1
    //   1236: invokevirtual m_146909_ : ()F
    //   1239: f2d
    //   1240: dstore #16
    //   1242: aload_1
    //   1243: invokevirtual m_20185_ : ()D
    //   1246: dstore #6
    //   1248: aload_1
    //   1249: invokevirtual m_20186_ : ()D
    //   1252: dstore #8
    //   1254: aload_1
    //   1255: invokevirtual m_20189_ : ()D
    //   1258: dstore #10
    //   1260: aload_1
    //   1261: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1264: ldc_w 'NameRanged'
    //   1267: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1270: dconst_0
    //   1271: dcmpl
    //   1272: ifne -> 1288
    //   1275: aload_1
    //   1276: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1279: ldc_w 'NameRanged'
    //   1282: invokestatic random : ()D
    //   1285: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1288: aload_0
    //   1289: instanceof net/minecraft/server/level/ServerLevel
    //   1292: ifeq -> 1800
    //   1295: aload_0
    //   1296: checkcast net/minecraft/server/level/ServerLevel
    //   1299: astore #33
    //   1301: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModEntities.ENTITY_PROJECTION_SORCERY : Lnet/minecraftforge/registries/RegistryObject;
    //   1304: invokevirtual get : ()Ljava/lang/Object;
    //   1307: checkcast net/minecraft/world/entity/EntityType
    //   1310: aload #33
    //   1312: aconst_null
    //   1313: aconst_null
    //   1314: dload #6
    //   1316: dload #8
    //   1318: dload #10
    //   1320: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
    //   1323: getstatic net/minecraft/world/entity/MobSpawnType.MOB_SUMMONED : Lnet/minecraft/world/entity/MobSpawnType;
    //   1326: iconst_0
    //   1327: iconst_0
    //   1328: invokevirtual m_262451_ : (Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/nbt/CompoundTag;Ljava/util/function/Consumer;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/MobSpawnType;ZZ)Lnet/minecraft/world/entity/Entity;
    //   1331: astore #34
    //   1333: aload #34
    //   1335: ifnull -> 1800
    //   1338: aload #34
    //   1340: aload_0
    //   1341: invokeinterface m_213780_ : ()Lnet/minecraft/util/RandomSource;
    //   1346: invokeinterface m_188501_ : ()F
    //   1351: ldc_w 360.0
    //   1354: fmul
    //   1355: invokevirtual m_146922_ : (F)V
    //   1358: aload #34
    //   1360: astore #35
    //   1362: aload #35
    //   1364: dload #14
    //   1366: d2f
    //   1367: invokevirtual m_146922_ : (F)V
    //   1370: aload #35
    //   1372: dload #16
    //   1374: d2f
    //   1375: invokevirtual m_146926_ : (F)V
    //   1378: aload #35
    //   1380: aload #35
    //   1382: invokevirtual m_146908_ : ()F
    //   1385: invokevirtual m_5618_ : (F)V
    //   1388: aload #35
    //   1390: aload #35
    //   1392: invokevirtual m_146908_ : ()F
    //   1395: invokevirtual m_5616_ : (F)V
    //   1398: aload #35
    //   1400: aload #35
    //   1402: invokevirtual m_146908_ : ()F
    //   1405: putfield f_19859_ : F
    //   1408: aload #35
    //   1410: aload #35
    //   1412: invokevirtual m_146909_ : ()F
    //   1415: putfield f_19860_ : F
    //   1418: aload #35
    //   1420: instanceof net/minecraft/world/entity/LivingEntity
    //   1423: ifeq -> 1453
    //   1426: aload #35
    //   1428: checkcast net/minecraft/world/entity/LivingEntity
    //   1431: astore #36
    //   1433: aload #36
    //   1435: aload #36
    //   1437: invokevirtual m_146908_ : ()F
    //   1440: putfield f_20884_ : F
    //   1443: aload #36
    //   1445: aload #36
    //   1447: invokevirtual m_146908_ : ()F
    //   1450: putfield f_20886_ : F
    //   1453: aload #34
    //   1455: astore #35
    //   1457: aload #35
    //   1459: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1462: invokevirtual m_5776_ : ()Z
    //   1465: ifne -> 1560
    //   1468: aload #35
    //   1470: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1473: ifnull -> 1560
    //   1476: aload #35
    //   1478: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1481: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   1484: new net/minecraft/commands/CommandSourceStack
    //   1487: dup
    //   1488: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   1491: aload #35
    //   1493: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   1496: aload #35
    //   1498: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   1501: aload #35
    //   1503: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1506: instanceof net/minecraft/server/level/ServerLevel
    //   1509: ifeq -> 1523
    //   1512: aload #35
    //   1514: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1517: checkcast net/minecraft/server/level/ServerLevel
    //   1520: goto -> 1524
    //   1523: aconst_null
    //   1524: iconst_4
    //   1525: aload #35
    //   1527: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   1530: invokeinterface getString : ()Ljava/lang/String;
    //   1535: aload #35
    //   1537: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   1540: aload #35
    //   1542: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1545: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   1548: aload #35
    //   1550: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   1553: ldc_w 'data merge entity @s {Invulnerable:1b,NoAI:1b}'
    //   1556: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   1559: pop
    //   1560: aload #34
    //   1562: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1565: ldc_w 'NameRanged_ranged'
    //   1568: aload_1
    //   1569: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1572: ldc_w 'NameRanged'
    //   1575: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1578: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1581: aload #34
    //   1583: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1586: ldc_w 'cnt5'
    //   1589: fconst_1
    //   1590: invokestatic round : (F)I
    //   1593: i2d
    //   1594: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1597: aload #34
    //   1599: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1602: ldc 'x_pos'
    //   1604: aload_1
    //   1605: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1608: ldc 'x_pos'
    //   1610: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1613: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1616: aload #34
    //   1618: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1621: ldc_w 'y_pos'
    //   1624: aload_1
    //   1625: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1628: ldc_w 'y_pos'
    //   1631: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1634: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1637: aload #34
    //   1639: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1642: ldc_w 'z_pos'
    //   1645: aload_1
    //   1646: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1649: ldc_w 'z_pos'
    //   1652: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1655: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1658: aload #34
    //   1660: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1663: ldc_w 'owner_name'
    //   1666: aload #5
    //   1668: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1671: aload #34
    //   1673: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1676: ldc_w 'OWNER_UUID'
    //   1679: aload_1
    //   1680: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   1683: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
    //   1686: aload #34
    //   1688: iconst_1
    //   1689: invokevirtual m_6842_ : (Z)V
    //   1692: aload #34
    //   1694: fconst_1
    //   1695: invokestatic round : (F)I
    //   1698: <illegal opcode> makeConcatWithConstants : (I)Ljava/lang/String;
    //   1703: invokestatic m_237113_ : (Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;
    //   1706: invokevirtual m_6593_ : (Lnet/minecraft/network/chat/Component;)V
    //   1709: aload #34
    //   1711: astore #35
    //   1713: aload #35
    //   1715: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1718: invokevirtual m_6188_ : ()Lnet/minecraft/world/scores/Scoreboard;
    //   1721: aload #5
    //   1723: invokevirtual m_83489_ : (Ljava/lang/String;)Lnet/minecraft/world/scores/PlayerTeam;
    //   1726: astore #36
    //   1728: aload #36
    //   1730: ifnull -> 1792
    //   1733: aload #35
    //   1735: instanceof net/minecraft/world/entity/player/Player
    //   1738: ifeq -> 1773
    //   1741: aload #35
    //   1743: checkcast net/minecraft/world/entity/player/Player
    //   1746: astore #37
    //   1748: aload #35
    //   1750: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1753: invokevirtual m_6188_ : ()Lnet/minecraft/world/scores/Scoreboard;
    //   1756: aload #37
    //   1758: invokevirtual m_36316_ : ()Lcom/mojang/authlib/GameProfile;
    //   1761: invokevirtual getName : ()Ljava/lang/String;
    //   1764: aload #36
    //   1766: invokevirtual m_6546_ : (Ljava/lang/String;Lnet/minecraft/world/scores/PlayerTeam;)Z
    //   1769: pop
    //   1770: goto -> 1792
    //   1773: aload #35
    //   1775: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   1778: invokevirtual m_6188_ : ()Lnet/minecraft/world/scores/Scoreboard;
    //   1781: aload #35
    //   1783: invokevirtual m_20149_ : ()Ljava/lang/String;
    //   1786: aload #36
    //   1788: invokevirtual m_6546_ : (Ljava/lang/String;Lnet/minecraft/world/scores/PlayerTeam;)Z
    //   1791: pop
    //   1792: aload #33
    //   1794: aload #34
    //   1796: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
    //   1799: pop
    //   1800: aload_1
    //   1801: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1804: ldc 'cnt1'
    //   1806: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1809: ldc2_w 6.0
    //   1812: dcmpl
    //   1813: iflt -> 2714
    //   1816: aload_1
    //   1817: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1820: ldc_w 'cnt3'
    //   1823: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1826: dconst_0
    //   1827: dcmpl
    //   1828: ifne -> 1869
    //   1831: aload_1
    //   1832: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1835: ldc_w 'PRESS_Z'
    //   1838: invokevirtual m_128471_ : (Ljava/lang/String;)Z
    //   1841: ifne -> 2714
    //   1844: aload_1
    //   1845: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1848: ldc_w 'cnt3'
    //   1851: dconst_1
    //   1852: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1855: aload_1
    //   1856: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1859: ldc_w 'cnt5'
    //   1862: dconst_0
    //   1863: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1866: goto -> 2714
    //   1869: aload_1
    //   1870: fconst_0
    //   1871: putfield f_19789_ : F
    //   1874: aload_1
    //   1875: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1878: ldc_w 'cnt7'
    //   1881: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1884: dconst_0
    //   1885: dcmpl
    //   1886: ifne -> 2525
    //   1889: aload_1
    //   1890: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1893: ldc_w 'cnt5'
    //   1896: aload_1
    //   1897: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1900: ldc_w 'cnt5'
    //   1903: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1906: dconst_1
    //   1907: dadd
    //   1908: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   1911: aload_1
    //   1912: invokevirtual m_20185_ : ()D
    //   1915: aload_1
    //   1916: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1919: ldc 'old_x'
    //   1921: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1924: dsub
    //   1925: dstore #22
    //   1927: aload_1
    //   1928: invokevirtual m_20186_ : ()D
    //   1931: aload_1
    //   1932: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1935: ldc 'old_y'
    //   1937: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1940: dsub
    //   1941: dstore #24
    //   1943: aload_1
    //   1944: invokevirtual m_20189_ : ()D
    //   1947: aload_1
    //   1948: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   1951: ldc 'old_z'
    //   1953: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   1956: dsub
    //   1957: dstore #26
    //   1959: dload #22
    //   1961: ldc2_w 2.0
    //   1964: invokestatic pow : (DD)D
    //   1967: dload #24
    //   1969: ldc2_w 2.0
    //   1972: invokestatic pow : (DD)D
    //   1975: dadd
    //   1976: dload #26
    //   1978: ldc2_w 2.0
    //   1981: invokestatic pow : (DD)D
    //   1984: dadd
    //   1985: invokestatic sqrt : (D)D
    //   1988: dstore #20
    //   1990: dload #20
    //   1992: dconst_0
    //   1993: dcmpl
    //   1994: ifle -> 2370
    //   1997: aload_1
    //   1998: invokevirtual m_20185_ : ()D
    //   2001: dstore #6
    //   2003: aload_1
    //   2004: invokevirtual m_20186_ : ()D
    //   2007: dstore #8
    //   2009: aload_1
    //   2010: invokevirtual m_20189_ : ()D
    //   2013: dstore #10
    //   2015: dload #22
    //   2017: dload #20
    //   2019: ddiv
    //   2020: dstore #22
    //   2022: dload #24
    //   2024: dload #20
    //   2026: ddiv
    //   2027: dstore #24
    //   2029: dload #26
    //   2031: dload #20
    //   2033: ddiv
    //   2034: dstore #26
    //   2036: iconst_0
    //   2037: istore #33
    //   2039: iload #33
    //   2041: dload #20
    //   2043: invokestatic round : (D)J
    //   2046: l2i
    //   2047: if_icmpge -> 2370
    //   2050: new net/minecraft/world/phys/Vec3
    //   2053: dup
    //   2054: dload #6
    //   2056: dload #8
    //   2058: aload_1
    //   2059: invokevirtual m_20206_ : ()F
    //   2062: f2d
    //   2063: ldc2_w 0.5
    //   2066: dmul
    //   2067: dadd
    //   2068: dload #10
    //   2070: invokespecial <init> : (DDD)V
    //   2073: astore #34
    //   2075: aload_0
    //   2076: ldc net/minecraft/world/entity/Entity
    //   2078: new net/minecraft/world/phys/AABB
    //   2081: dup
    //   2082: aload #34
    //   2084: aload #34
    //   2086: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
    //   2089: ldc2_w 2.0
    //   2092: aload_1
    //   2093: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
    //   2096: dadd
    //   2097: ldc2_w 2.0
    //   2100: ddiv
    //   2101: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
    //   2104: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   2109: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
    //   2114: astore #35
    //   2116: aload #35
    //   2118: invokeinterface iterator : ()Ljava/util/Iterator;
    //   2123: astore #36
    //   2125: aload #36
    //   2127: invokeinterface hasNext : ()Z
    //   2132: ifeq -> 2337
    //   2135: aload #36
    //   2137: invokeinterface next : ()Ljava/lang/Object;
    //   2142: checkcast net/minecraft/world/entity/Entity
    //   2145: astore #37
    //   2147: aload_1
    //   2148: aload #37
    //   2150: if_acmpeq -> 2334
    //   2153: aload_0
    //   2154: aload_1
    //   2155: aload #37
    //   2157: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
    //   2160: ifeq -> 2334
    //   2163: aload #37
    //   2165: instanceof net/mcreator/jujutsucraft/entity/FrameEntity
    //   2168: ifne -> 2334
    //   2171: aload #37
    //   2173: instanceof net/mcreator/jujutsucraft/entity/DomainExpansionEntityEntity
    //   2176: ifne -> 2334
    //   2179: aload #37
    //   2181: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2184: ldc_w 'select'
    //   2187: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2190: dconst_0
    //   2191: dcmpl
    //   2192: ifne -> 2334
    //   2195: aload #37
    //   2197: instanceof net/minecraft/world/entity/LivingEntity
    //   2200: ifeq -> 2227
    //   2203: aload #37
    //   2205: checkcast net/minecraft/world/entity/LivingEntity
    //   2208: astore #38
    //   2210: aload #38
    //   2212: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PROJECTION_SORCERY : Lnet/minecraftforge/registries/RegistryObject;
    //   2215: invokevirtual get : ()Ljava/lang/Object;
    //   2218: checkcast net/minecraft/world/effect/MobEffect
    //   2221: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2224: ifne -> 2334
    //   2227: aload #37
    //   2229: instanceof net/minecraft/world/entity/LivingEntity
    //   2232: ifeq -> 2259
    //   2235: aload #37
    //   2237: checkcast net/minecraft/world/entity/LivingEntity
    //   2240: astore #39
    //   2242: aload #39
    //   2244: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INFINITY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
    //   2247: invokevirtual get : ()Ljava/lang/Object;
    //   2250: checkcast net/minecraft/world/effect/MobEffect
    //   2253: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   2256: ifne -> 2334
    //   2259: aload_1
    //   2260: instanceof net/minecraft/world/entity/LivingEntity
    //   2263: ifeq -> 2281
    //   2266: aload_1
    //   2267: checkcast net/minecraft/world/entity/LivingEntity
    //   2270: astore #40
    //   2272: aload #40
    //   2274: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
    //   2277: iconst_1
    //   2278: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
    //   2281: aload #37
    //   2283: instanceof net/minecraft/world/entity/LivingEntity
    //   2286: ifeq -> 2334
    //   2289: aload #37
    //   2291: checkcast net/minecraft/world/entity/LivingEntity
    //   2294: astore #40
    //   2296: aload #40
    //   2298: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2301: invokevirtual m_5776_ : ()Z
    //   2304: ifne -> 2334
    //   2307: aload #40
    //   2309: new net/minecraft/world/effect/MobEffectInstance
    //   2312: dup
    //   2313: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PROJECTION_SORCERY : Lnet/minecraftforge/registries/RegistryObject;
    //   2316: invokevirtual get : ()Ljava/lang/Object;
    //   2319: checkcast net/minecraft/world/effect/MobEffect
    //   2322: bipush #30
    //   2324: iconst_0
    //   2325: iconst_0
    //   2326: iconst_0
    //   2327: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2330: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2333: pop
    //   2334: goto -> 2125
    //   2337: dload #6
    //   2339: dload #22
    //   2341: dconst_1
    //   2342: dmul
    //   2343: dadd
    //   2344: dstore #6
    //   2346: dload #8
    //   2348: dload #24
    //   2350: dconst_1
    //   2351: dmul
    //   2352: dadd
    //   2353: dstore #8
    //   2355: dload #10
    //   2357: dload #26
    //   2359: dconst_1
    //   2360: dmul
    //   2361: dadd
    //   2362: dstore #10
    //   2364: iinc #33, 1
    //   2367: goto -> 2039
    //   2370: aload_1
    //   2371: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2374: ldc_w 'cnt5'
    //   2377: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2380: ldc2_w 20.0
    //   2383: dcmpl
    //   2384: iflt -> 2714
    //   2387: aload_1
    //   2388: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2391: ldc_w 'skill'
    //   2394: dconst_0
    //   2395: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2398: aload_1
    //   2399: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2402: ldc 'cnt10'
    //   2404: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2407: dconst_0
    //   2408: dcmpl
    //   2409: ifne -> 2759
    //   2412: aload_1
    //   2413: astore #33
    //   2415: aload #33
    //   2417: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2420: invokevirtual m_5776_ : ()Z
    //   2423: ifne -> 2522
    //   2426: aload #33
    //   2428: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2431: ifnull -> 2522
    //   2434: aload #33
    //   2436: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2439: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2442: new net/minecraft/commands/CommandSourceStack
    //   2445: dup
    //   2446: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2449: aload #33
    //   2451: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2454: aload #33
    //   2456: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2459: aload #33
    //   2461: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2464: instanceof net/minecraft/server/level/ServerLevel
    //   2467: ifeq -> 2481
    //   2470: aload #33
    //   2472: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2475: checkcast net/minecraft/server/level/ServerLevel
    //   2478: goto -> 2482
    //   2481: aconst_null
    //   2482: iconst_4
    //   2483: aload #33
    //   2485: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2488: invokeinterface getString : ()Ljava/lang/String;
    //   2493: aload #33
    //   2495: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2498: aload #33
    //   2500: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2503: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2506: aload #33
    //   2508: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2511: aload #5
    //   2513: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   2518: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2521: pop
    //   2522: goto -> 2759
    //   2525: aload_1
    //   2526: instanceof net/minecraft/world/entity/LivingEntity
    //   2529: ifeq -> 2576
    //   2532: aload_1
    //   2533: checkcast net/minecraft/world/entity/LivingEntity
    //   2536: astore #33
    //   2538: aload #33
    //   2540: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2543: invokevirtual m_5776_ : ()Z
    //   2546: ifne -> 2576
    //   2549: aload #33
    //   2551: new net/minecraft/world/effect/MobEffectInstance
    //   2554: dup
    //   2555: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.PROJECTION_SORCERY : Lnet/minecraftforge/registries/RegistryObject;
    //   2558: invokevirtual get : ()Ljava/lang/Object;
    //   2561: checkcast net/minecraft/world/effect/MobEffect
    //   2564: bipush #20
    //   2566: iconst_0
    //   2567: iconst_0
    //   2568: iconst_0
    //   2569: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   2572: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   2575: pop
    //   2576: aload_1
    //   2577: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2580: ldc_w 'skill'
    //   2583: dconst_0
    //   2584: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2587: aload_1
    //   2588: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2591: ldc 'cnt10'
    //   2593: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   2596: dconst_0
    //   2597: dcmpl
    //   2598: ifne -> 2759
    //   2601: aload_1
    //   2602: astore #33
    //   2604: aload #33
    //   2606: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2609: invokevirtual m_5776_ : ()Z
    //   2612: ifne -> 2711
    //   2615: aload #33
    //   2617: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2620: ifnull -> 2711
    //   2623: aload #33
    //   2625: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2628: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   2631: new net/minecraft/commands/CommandSourceStack
    //   2634: dup
    //   2635: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   2638: aload #33
    //   2640: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   2643: aload #33
    //   2645: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   2648: aload #33
    //   2650: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2653: instanceof net/minecraft/server/level/ServerLevel
    //   2656: ifeq -> 2670
    //   2659: aload #33
    //   2661: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2664: checkcast net/minecraft/server/level/ServerLevel
    //   2667: goto -> 2671
    //   2670: aconst_null
    //   2671: iconst_4
    //   2672: aload #33
    //   2674: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   2677: invokeinterface getString : ()Ljava/lang/String;
    //   2682: aload #33
    //   2684: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   2687: aload #33
    //   2689: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   2692: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   2695: aload #33
    //   2697: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   2700: aload #5
    //   2702: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   2707: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   2710: pop
    //   2711: goto -> 2759
    //   2714: aload_1
    //   2715: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2718: ldc 'old_x'
    //   2720: aload_1
    //   2721: invokevirtual m_20185_ : ()D
    //   2724: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2727: aload_1
    //   2728: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2731: ldc 'old_y'
    //   2733: aload_1
    //   2734: invokevirtual m_20186_ : ()D
    //   2737: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2740: aload_1
    //   2741: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   2744: ldc 'old_z'
    //   2746: aload_1
    //   2747: invokevirtual m_20189_ : ()D
    //   2750: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   2753: iinc #32, 1
    //   2756: goto -> 58
    //   2759: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #30	-> 0
    //   #31	-> 4
    //   #32	-> 5
    //   #33	-> 7
    //   #34	-> 9
    //   #35	-> 12
    //   #36	-> 16
    //   #37	-> 19
    //   #38	-> 22
    //   #39	-> 25
    //   #40	-> 28
    //   #41	-> 31
    //   #42	-> 34
    //   #43	-> 37
    //   #44	-> 40
    //   #45	-> 43
    //   #46	-> 46
    //   #47	-> 49
    //   #48	-> 52
    //   #49	-> 55
    //   #50	-> 64
    //   #51	-> 75
    //   #52	-> 134
    //   #53	-> 154
    //   #54	-> 168
    //   #55	-> 226
    //   #56	-> 274
    //   #57	-> 284
    //   #60	-> 294
    //   #61	-> 297
    //   #62	-> 316
    //   #63	-> 367
    //   #62	-> 400
    //   #67	-> 404
    //   #68	-> 407
    //   #69	-> 426
    //   #70	-> 477
    //   #69	-> 510
    //   #74	-> 514
    //   #75	-> 517
    //   #76	-> 536
    //   #77	-> 587
    //   #76	-> 620
    //   #81	-> 624
    //   #82	-> 627
    //   #83	-> 646
    //   #84	-> 697
    //   #83	-> 730
    //   #88	-> 734
    //   #89	-> 737
    //   #90	-> 756
    //   #91	-> 807
    //   #90	-> 840
    //   #93	-> 844
    //   #95	-> 847
    //   #96	-> 895
    //   #95	-> 915
    //   #97	-> 921
    //   #98	-> 935
    //   #100	-> 953
    //   #101	-> 1003
    //   #102	-> 1014
    //   #103	-> 1021
    //   #102	-> 1071
    //   #104	-> 1074
    //   #105	-> 1082
    //   #104	-> 1132
    //   #106	-> 1135
    //   #107	-> 1143
    //   #106	-> 1193
    //   #108	-> 1196
    //   #109	-> 1212
    //   #110	-> 1228
    //   #111	-> 1235
    //   #112	-> 1242
    //   #113	-> 1248
    //   #114	-> 1254
    //   #115	-> 1260
    //   #116	-> 1275
    //   #118	-> 1288
    //   #119	-> 1301
    //   #120	-> 1333
    //   #121	-> 1338
    //   #123	-> 1358
    //   #124	-> 1362
    //   #125	-> 1370
    //   #126	-> 1378
    //   #127	-> 1388
    //   #128	-> 1398
    //   #129	-> 1408
    //   #130	-> 1418
    //   #131	-> 1433
    //   #132	-> 1443
    //   #136	-> 1453
    //   #137	-> 1457
    //   #138	-> 1476
    //   #139	-> 1501
    //   #138	-> 1556
    //   #143	-> 1560
    //   #144	-> 1581
    //   #145	-> 1597
    //   #146	-> 1616
    //   #147	-> 1637
    //   #148	-> 1658
    //   #149	-> 1671
    //   #150	-> 1686
    //   #151	-> 1692
    //   #153	-> 1709
    //   #154	-> 1713
    //   #155	-> 1728
    //   #156	-> 1733
    //   #157	-> 1748
    //   #159	-> 1773
    //   #162	-> 1792
    //   #167	-> 1800
    //   #168	-> 1816
    //   #169	-> 1831
    //   #170	-> 1844
    //   #171	-> 1855
    //   #174	-> 1869
    //   #175	-> 1874
    //   #176	-> 1889
    //   #177	-> 1911
    //   #178	-> 1927
    //   #179	-> 1943
    //   #180	-> 1959
    //   #181	-> 1990
    //   #182	-> 1997
    //   #183	-> 2003
    //   #184	-> 2009
    //   #185	-> 2015
    //   #186	-> 2022
    //   #187	-> 2029
    //   #188	-> 2036
    //   #190	-> 2050
    //   #191	-> 2075
    //   #192	-> 2116
    //   #193	-> 2147
    //   #194	-> 2153
    //   #195	-> 2163
    //   #196	-> 2179
    //   #197	-> 2235
    //   #198	-> 2259
    //   #199	-> 2272
    //   #200	-> 2281
    //   #201	-> 2307
    //   #206	-> 2334
    //   #208	-> 2337
    //   #209	-> 2346
    //   #210	-> 2355
    //   #188	-> 2364
    //   #213	-> 2370
    //   #214	-> 2387
    //   #215	-> 2398
    //   #217	-> 2412
    //   #218	-> 2415
    //   #219	-> 2434
    //   #220	-> 2459
    //   #219	-> 2518
    //   #222	-> 2522
    //   #227	-> 2525
    //   #228	-> 2549
    //   #229	-> 2576
    //   #230	-> 2587
    //   #232	-> 2601
    //   #233	-> 2604
    //   #234	-> 2623
    //   #235	-> 2648
    //   #234	-> 2707
    //   #237	-> 2711
    //   #244	-> 2714
    //   #245	-> 2727
    //   #246	-> 2740
    //   #49	-> 2753
    //   #248	-> 2759
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   91	25	33	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   204	11	34	_pl	Lnet/minecraft/world/entity/player/Player;
    //   249	11	35	_pl	Lnet/minecraft/world/entity/player/Player;
    //   181	93	33	_teamEnt	Lnet/minecraft/world/entity/LivingEntity;
    //   297	107	33	_ent	Lnet/minecraft/world/entity/Entity;
    //   407	107	33	_ent	Lnet/minecraft/world/entity/Entity;
    //   517	107	33	_ent	Lnet/minecraft/world/entity/Entity;
    //   627	107	33	_ent	Lnet/minecraft/world/entity/Entity;
    //   737	107	33	_ent	Lnet/minecraft/world/entity/Entity;
    //   1433	20	36	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   1362	91	35	_ent	Lnet/minecraft/world/entity/Entity;
    //   1457	103	35	_ent	Lnet/minecraft/world/entity/Entity;
    //   1748	25	37	_player	Lnet/minecraft/world/entity/player/Player;
    //   1713	79	35	_entityTeam	Lnet/minecraft/world/entity/Entity;
    //   1728	64	36	_pt	Lnet/minecraft/world/scores/PlayerTeam;
    //   1333	467	34	entityinstance	Lnet/minecraft/world/entity/Entity;
    //   1301	499	33	_serverLevel	Lnet/minecraft/server/level/ServerLevel;
    //   2210	17	38	_livEnt94	Lnet/minecraft/world/entity/LivingEntity;
    //   2242	17	39	_livEnt95	Lnet/minecraft/world/entity/LivingEntity;
    //   2272	9	40	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2296	38	40	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2147	187	37	entityiterator	Lnet/minecraft/world/entity/Entity;
    //   2075	262	34	_center	Lnet/minecraft/world/phys/Vec3;
    //   2116	221	35	_entfound	Ljava/util/List;
    //   2039	331	33	index1	I
    //   2415	107	33	_ent	Lnet/minecraft/world/entity/Entity;
    //   2538	38	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   2604	107	33	_ent	Lnet/minecraft/world/entity/Entity;
    //   58	2701	32	index0	I
    //   0	2760	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	2760	1	entity	Lnet/minecraft/world/entity/Entity;
    //   7	2753	2	logic_a	Z
    //   9	2751	3	SUCCESS	Z
    //   12	2748	4	move_flag	Z
    //   16	2744	5	STR1	Ljava/lang/String;
    //   19	2741	6	x_pos	D
    //   22	2738	8	y_pos	D
    //   25	2735	10	z_pos	D
    //   28	2732	12	HP	D
    //   31	2729	14	yaw	D
    //   34	2726	16	pitch	D
    //   37	2723	18	size	D
    //   40	2720	20	dis	D
    //   43	2717	22	x_power	D
    //   46	2714	24	y_power	D
    //   49	2711	26	z_power	D
    //   52	2708	28	max_num	D
    //   55	2705	30	strength	D
    // Local variable type table:
    //   start	length	slot	name	signature
    //   2116	221	35	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SkillProjectionSorceryProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */