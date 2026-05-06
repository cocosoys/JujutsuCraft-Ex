package net.mcreator.jujutsucraft.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AICursedSpirit15Procedure {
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
    //   15: aload #7
    //   17: invokevirtual m_6084_ : ()Z
    //   20: ifeq -> 798
    //   23: aload #7
    //   25: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   28: invokevirtual m_46472_ : ()Lnet/minecraft/resources/ResourceKey;
    //   31: getstatic net/minecraft/core/registries/Registries.f_256858_ : Lnet/minecraft/resources/ResourceKey;
    //   34: new net/minecraft/resources/ResourceLocation
    //   37: dup
    //   38: ldc 'jujutsucraft:cursed_spirit_manipulation_dimension'
    //   40: invokespecial <init> : (Ljava/lang/String;)V
    //   43: invokestatic m_135785_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/resources/ResourceKey;
    //   46: if_acmpeq -> 170
    //   49: aload #7
    //   51: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   54: ldc 'skill'
    //   56: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   59: dconst_0
    //   60: dcmpl
    //   61: ifne -> 170
    //   64: aload #7
    //   66: astore #14
    //   68: aload #14
    //   70: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   73: invokevirtual m_5776_ : ()Z
    //   76: ifne -> 170
    //   79: aload #14
    //   81: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   84: ifnull -> 170
    //   87: aload #14
    //   89: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
    //   92: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
    //   95: new net/minecraft/commands/CommandSourceStack
    //   98: dup
    //   99: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
    //   102: aload #14
    //   104: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
    //   107: aload #14
    //   109: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
    //   112: aload #14
    //   114: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   117: instanceof net/minecraft/server/level/ServerLevel
    //   120: ifeq -> 134
    //   123: aload #14
    //   125: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   128: checkcast net/minecraft/server/level/ServerLevel
    //   131: goto -> 135
    //   134: aconst_null
    //   135: iconst_4
    //   136: aload #14
    //   138: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
    //   141: invokeinterface getString : ()Ljava/lang/String;
    //   146: aload #14
    //   148: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
    //   151: aload #14
    //   153: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   156: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
    //   159: aload #14
    //   161: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
    //   164: ldc 'data merge entity @s {NoAI:0b}'
    //   166: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
    //   169: pop
    //   170: aload_0
    //   171: dload_1
    //   172: dload_3
    //   173: dload #5
    //   175: aload #7
    //   177: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   180: aload #7
    //   182: instanceof net/minecraft/world/entity/LivingEntity
    //   185: ifeq -> 206
    //   188: aload #7
    //   190: checkcast net/minecraft/world/entity/LivingEntity
    //   193: astore #14
    //   195: aload #14
    //   197: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   200: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   203: ifne -> 254
    //   206: aload #7
    //   208: instanceof net/minecraft/world/entity/LivingEntity
    //   211: ifeq -> 254
    //   214: aload #7
    //   216: checkcast net/minecraft/world/entity/LivingEntity
    //   219: astore #15
    //   221: aload #15
    //   223: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   226: invokevirtual m_5776_ : ()Z
    //   229: ifne -> 254
    //   232: aload #15
    //   234: new net/minecraft/world/effect/MobEffectInstance
    //   237: dup
    //   238: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
    //   241: ldc 2147483647
    //   243: bipush #9
    //   245: iconst_0
    //   246: iconst_0
    //   247: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   250: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   253: pop
    //   254: aload #7
    //   256: instanceof net/minecraft/world/entity/LivingEntity
    //   259: ifeq -> 280
    //   262: aload #7
    //   264: checkcast net/minecraft/world/entity/LivingEntity
    //   267: astore #14
    //   269: aload #14
    //   271: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   274: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   277: ifne -> 327
    //   280: aload #7
    //   282: instanceof net/minecraft/world/entity/LivingEntity
    //   285: ifeq -> 327
    //   288: aload #7
    //   290: checkcast net/minecraft/world/entity/LivingEntity
    //   293: astore #15
    //   295: aload #15
    //   297: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   300: invokevirtual m_5776_ : ()Z
    //   303: ifne -> 327
    //   306: aload #15
    //   308: new net/minecraft/world/effect/MobEffectInstance
    //   311: dup
    //   312: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
    //   315: ldc 2147483647
    //   317: iconst_2
    //   318: iconst_0
    //   319: iconst_0
    //   320: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   323: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   326: pop
    //   327: aload #7
    //   329: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   332: ldc 'skill'
    //   334: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   337: dconst_1
    //   338: dcmpl
    //   339: ifne -> 355
    //   342: aload_0
    //   343: dload_1
    //   344: dload_3
    //   345: dload #5
    //   347: aload #7
    //   349: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   352: goto -> 798
    //   355: aload #7
    //   357: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   360: ldc 'skill'
    //   362: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   365: ldc2_w 2.0
    //   368: dcmpl
    //   369: ifne -> 385
    //   372: aload_0
    //   373: dload_1
    //   374: dload_3
    //   375: dload #5
    //   377: aload #7
    //   379: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
    //   382: goto -> 798
    //   385: aload #7
    //   387: instanceof net/minecraft/world/entity/Mob
    //   390: ifeq -> 408
    //   393: aload #7
    //   395: checkcast net/minecraft/world/entity/Mob
    //   398: astore #14
    //   400: aload #14
    //   402: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
    //   405: goto -> 409
    //   408: aconst_null
    //   409: instanceof net/minecraft/world/entity/LivingEntity
    //   412: ifeq -> 787
    //   415: aload #7
    //   417: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   420: ldc 'cnt_x'
    //   422: aload #7
    //   424: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   427: ldc 'cnt_x'
    //   429: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   432: dconst_1
    //   433: dadd
    //   434: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   437: aload #7
    //   439: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   442: ldc 'cnt_x'
    //   444: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   447: ldc2_w 10.0
    //   450: dcmpl
    //   451: ifle -> 798
    //   454: aload #7
    //   456: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   459: ldc 'skill'
    //   461: invokevirtual m_128459_ : (Ljava/lang/String;)D
    //   464: dconst_0
    //   465: dcmpl
    //   466: ifne -> 798
    //   469: aload #7
    //   471: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   474: ldc 'cnt_x'
    //   476: dconst_0
    //   477: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   480: aload #7
    //   482: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
    //   485: aload_0
    //   486: aload #7
    //   488: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)D
    //   491: ldc2_w 8.0
    //   494: dcmpl
    //   495: ifgt -> 508
    //   498: invokestatic random : ()D
    //   501: ldc2_w 0.1
    //   504: dcmpg
    //   505: ifge -> 585
    //   508: aload #7
    //   510: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
    //   513: ifeq -> 540
    //   516: invokestatic random : ()D
    //   519: ldc2_w 0.8
    //   522: dcmpg
    //   523: ifge -> 540
    //   526: dconst_1
    //   527: dstore #8
    //   529: dconst_0
    //   530: dstore #12
    //   532: ldc2_w 50.0
    //   535: dstore #10
    //   537: goto -> 585
    //   540: aload #7
    //   542: instanceof net/minecraft/world/entity/LivingEntity
    //   545: ifeq -> 572
    //   548: aload #7
    //   550: checkcast net/minecraft/world/entity/LivingEntity
    //   553: astore #15
    //   555: aload #15
    //   557: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   560: invokevirtual get : ()Ljava/lang/Object;
    //   563: checkcast net/minecraft/world/effect/MobEffect
    //   566: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
    //   569: ifne -> 585
    //   572: ldc2_w 2.0
    //   575: dstore #8
    //   577: dconst_1
    //   578: dstore #12
    //   580: ldc2_w 75.0
    //   583: dstore #10
    //   585: dload #8
    //   587: dconst_0
    //   588: dcmpl
    //   589: ifle -> 778
    //   592: aload #7
    //   594: instanceof net/minecraft/world/entity/LivingEntity
    //   597: ifeq -> 645
    //   600: aload #7
    //   602: checkcast net/minecraft/world/entity/LivingEntity
    //   605: astore #15
    //   607: aload #15
    //   609: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   612: invokevirtual m_5776_ : ()Z
    //   615: ifne -> 645
    //   618: aload #15
    //   620: new net/minecraft/world/effect/MobEffectInstance
    //   623: dup
    //   624: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
    //   627: invokevirtual get : ()Ljava/lang/Object;
    //   630: checkcast net/minecraft/world/effect/MobEffect
    //   633: ldc 2147483647
    //   635: iconst_0
    //   636: iconst_0
    //   637: iconst_0
    //   638: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   641: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   644: pop
    //   645: aload #7
    //   647: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   650: ldc 'skill'
    //   652: dload #8
    //   654: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   657: dload #12
    //   659: dconst_0
    //   660: dcmpl
    //   661: ifle -> 721
    //   664: aload #7
    //   666: instanceof net/minecraft/world/entity/LivingEntity
    //   669: ifeq -> 718
    //   672: aload #7
    //   674: checkcast net/minecraft/world/entity/LivingEntity
    //   677: astore #15
    //   679: aload #15
    //   681: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   684: invokevirtual m_5776_ : ()Z
    //   687: ifne -> 718
    //   690: aload #15
    //   692: new net/minecraft/world/effect/MobEffectInstance
    //   695: dup
    //   696: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
    //   699: invokevirtual get : ()Ljava/lang/Object;
    //   702: checkcast net/minecraft/world/effect/MobEffect
    //   705: dload #10
    //   707: d2i
    //   708: iconst_0
    //   709: iconst_0
    //   710: iconst_0
    //   711: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   714: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   717: pop
    //   718: goto -> 798
    //   721: aload #7
    //   723: instanceof net/minecraft/world/entity/LivingEntity
    //   726: ifeq -> 775
    //   729: aload #7
    //   731: checkcast net/minecraft/world/entity/LivingEntity
    //   734: astore #15
    //   736: aload #15
    //   738: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
    //   741: invokevirtual m_5776_ : ()Z
    //   744: ifne -> 775
    //   747: aload #15
    //   749: new net/minecraft/world/effect/MobEffectInstance
    //   752: dup
    //   753: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
    //   756: invokevirtual get : ()Ljava/lang/Object;
    //   759: checkcast net/minecraft/world/effect/MobEffect
    //   762: dload #10
    //   764: d2i
    //   765: iconst_0
    //   766: iconst_0
    //   767: iconst_0
    //   768: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
    //   771: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
    //   774: pop
    //   775: goto -> 798
    //   778: aload_0
    //   779: aload #7
    //   781: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
    //   784: goto -> 798
    //   787: aload #7
    //   789: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
    //   792: ldc 'cnt_x'
    //   794: dconst_0
    //   795: invokevirtual m_128347_ : (Ljava/lang/String;D)V
    //   798: return
    // Line number table:
    //   Java source line number -> byte code offset
    //   #20	-> 0
    //   #21	-> 5
    //   #22	-> 6
    //   #23	-> 9
    //   #24	-> 12
    //   #25	-> 15
    //   #26	-> 23
    //   #27	-> 49
    //   #29	-> 64
    //   #30	-> 68
    //   #31	-> 87
    //   #32	-> 138
    //   #31	-> 166
    //   #37	-> 170
    //   #38	-> 180
    //   #39	-> 206
    //   #40	-> 232
    //   #42	-> 254
    //   #43	-> 280
    //   #44	-> 306
    //   #46	-> 327
    //   #47	-> 342
    //   #48	-> 355
    //   #49	-> 372
    //   #51	-> 385
    //   #52	-> 415
    //   #53	-> 437
    //   #54	-> 469
    //   #55	-> 480
    //   #56	-> 485
    //   #57	-> 508
    //   #58	-> 526
    //   #59	-> 529
    //   #60	-> 532
    //   #61	-> 540
    //   #62	-> 572
    //   #63	-> 577
    //   #64	-> 580
    //   #67	-> 585
    //   #68	-> 592
    //   #69	-> 618
    //   #70	-> 645
    //   #71	-> 657
    //   #72	-> 664
    //   #73	-> 690
    //   #75	-> 721
    //   #76	-> 747
    //   #79	-> 778
    //   #83	-> 787
    //   #87	-> 798
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   68	102	14	_ent	Lnet/minecraft/world/entity/Entity;
    //   195	11	14	_livEnt6	Lnet/minecraft/world/entity/LivingEntity;
    //   221	33	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   269	11	14	_livEnt8	Lnet/minecraft/world/entity/LivingEntity;
    //   295	32	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   400	8	14	_mobEnt	Lnet/minecraft/world/entity/Mob;
    //   555	17	15	_livEnt19	Lnet/minecraft/world/entity/LivingEntity;
    //   607	38	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   679	39	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   736	39	15	_entity	Lnet/minecraft/world/entity/LivingEntity;
    //   0	799	0	world	Lnet/minecraft/world/level/LevelAccessor;
    //   0	799	1	x	D
    //   0	799	3	y	D
    //   0	799	5	z	D
    //   0	799	7	entity	Lnet/minecraft/world/entity/Entity;
    //   9	790	8	rnd	D
    //   12	787	10	tick	D
    //   15	784	12	lv	D
  }
}


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AICursedSpirit15Procedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */