/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import java.util.Comparator;
/*    */ import net.mcreator.jujutsucraft.entity.SukunaFushiguroEntity;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class AIGojoSchoolDaysProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*    */     // Byte code:
/*    */     //   0: aload #7
/*    */     //   2: ifnonnull -> 6
/*    */     //   5: return
/*    */     //   6: iconst_0
/*    */     //   7: istore #8
/*    */     //   9: iconst_0
/*    */     //   10: istore #9
/*    */     //   12: iconst_0
/*    */     //   13: istore #10
/*    */     //   15: iconst_0
/*    */     //   16: istore #11
/*    */     //   18: iconst_0
/*    */     //   19: istore #12
/*    */     //   21: iconst_0
/*    */     //   22: istore #13
/*    */     //   24: iconst_0
/*    */     //   25: istore #14
/*    */     //   27: aconst_null
/*    */     //   28: astore #15
/*    */     //   30: dconst_0
/*    */     //   31: dstore #16
/*    */     //   33: dconst_0
/*    */     //   34: dstore #18
/*    */     //   36: dconst_0
/*    */     //   37: dstore #20
/*    */     //   39: dconst_0
/*    */     //   40: dstore #22
/*    */     //   42: dconst_0
/*    */     //   43: dstore #24
/*    */     //   45: dconst_0
/*    */     //   46: dstore #26
/*    */     //   48: dconst_0
/*    */     //   49: dstore #28
/*    */     //   51: aload #7
/*    */     //   53: invokevirtual m_6084_ : ()Z
/*    */     //   56: ifeq -> 3915
/*    */     //   59: aload #7
/*    */     //   61: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
/*    */     //   64: ifeq -> 550
/*    */     //   67: aload #7
/*    */     //   69: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
/*    */     //   72: ifeq -> 550
/*    */     //   75: aload #7
/*    */     //   77: checkcast net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
/*    */     //   80: astore #30
/*    */     //   82: aload #30
/*    */     //   84: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
/*    */     //   87: getstatic net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity.DATA_dying : Lnet/minecraft/network/syncher/EntityDataAccessor;
/*    */     //   90: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
/*    */     //   93: checkcast java/lang/Boolean
/*    */     //   96: invokevirtual booleanValue : ()Z
/*    */     //   99: ifeq -> 550
/*    */     //   102: aload #7
/*    */     //   104: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   107: ldc 'cnt_target'
/*    */     //   109: dconst_0
/*    */     //   110: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   113: aload #7
/*    */     //   115: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   118: ifeq -> 161
/*    */     //   121: aload #7
/*    */     //   123: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   126: astore #31
/*    */     //   128: aload #31
/*    */     //   130: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   133: invokevirtual m_5776_ : ()Z
/*    */     //   136: ifne -> 161
/*    */     //   139: aload #31
/*    */     //   141: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   144: dup
/*    */     //   145: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   148: bipush #20
/*    */     //   150: bipush #99
/*    */     //   152: iconst_0
/*    */     //   153: iconst_0
/*    */     //   154: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   157: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   160: pop
/*    */     //   161: aload #7
/*    */     //   163: checkcast net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
/*    */     //   166: invokevirtual getSyncedAnimation : ()Ljava/lang/String;
/*    */     //   169: ldc 'death'
/*    */     //   171: invokevirtual equals : (Ljava/lang/Object;)Z
/*    */     //   174: ifne -> 192
/*    */     //   177: aload #7
/*    */     //   179: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
/*    */     //   182: ifeq -> 192
/*    */     //   185: aload #7
/*    */     //   187: ldc 'death'
/*    */     //   189: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Ljava/lang/String;)V
/*    */     //   192: aload #7
/*    */     //   194: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   197: ldc 'cnt_dying'
/*    */     //   199: aload #7
/*    */     //   201: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   204: ldc 'cnt_dying'
/*    */     //   206: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   209: dconst_1
/*    */     //   210: dadd
/*    */     //   211: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   214: aload #7
/*    */     //   216: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   219: ldc 'cnt_dying'
/*    */     //   221: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   224: ldc2_w 200.0
/*    */     //   227: dcmpl
/*    */     //   228: ifle -> 3915
/*    */     //   231: aload #7
/*    */     //   233: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
/*    */     //   236: ifeq -> 261
/*    */     //   239: aload #7
/*    */     //   241: checkcast net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
/*    */     //   244: astore #31
/*    */     //   246: aload #31
/*    */     //   248: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
/*    */     //   251: getstatic net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity.DATA_awaking : Lnet/minecraft/network/syncher/EntityDataAccessor;
/*    */     //   254: iconst_1
/*    */     //   255: invokestatic valueOf : (Z)Ljava/lang/Boolean;
/*    */     //   258: invokevirtual m_135381_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;)V
/*    */     //   261: aload #7
/*    */     //   263: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
/*    */     //   266: ifeq -> 291
/*    */     //   269: aload #7
/*    */     //   271: checkcast net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
/*    */     //   274: astore #31
/*    */     //   276: aload #31
/*    */     //   278: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
/*    */     //   281: getstatic net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity.DATA_dying : Lnet/minecraft/network/syncher/EntityDataAccessor;
/*    */     //   284: iconst_0
/*    */     //   285: invokestatic valueOf : (Z)Ljava/lang/Boolean;
/*    */     //   288: invokevirtual m_135381_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;Ljava/lang/Object;)V
/*    */     //   291: aload #7
/*    */     //   293: astore #31
/*    */     //   295: aload #31
/*    */     //   297: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   300: invokevirtual m_5776_ : ()Z
/*    */     //   303: ifne -> 397
/*    */     //   306: aload #31
/*    */     //   308: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   311: ifnull -> 397
/*    */     //   314: aload #31
/*    */     //   316: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   319: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*    */     //   322: new net/minecraft/commands/CommandSourceStack
/*    */     //   325: dup
/*    */     //   326: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*    */     //   329: aload #31
/*    */     //   331: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   334: aload #31
/*    */     //   336: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
/*    */     //   339: aload #31
/*    */     //   341: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   344: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   347: ifeq -> 361
/*    */     //   350: aload #31
/*    */     //   352: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   355: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   358: goto -> 362
/*    */     //   361: aconst_null
/*    */     //   362: iconst_4
/*    */     //   363: aload #31
/*    */     //   365: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   368: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   373: aload #31
/*    */     //   375: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   378: aload #31
/*    */     //   380: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   383: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   386: aload #31
/*    */     //   388: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   391: ldc 'data merge entity @s {Invulnerable:0b}'
/*    */     //   393: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*    */     //   396: pop
/*    */     //   397: aload #7
/*    */     //   399: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   402: ifeq -> 421
/*    */     //   405: aload #7
/*    */     //   407: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   410: astore #31
/*    */     //   412: aload #31
/*    */     //   414: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   417: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   420: pop
/*    */     //   421: aload #7
/*    */     //   423: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   426: ifeq -> 451
/*    */     //   429: aload #7
/*    */     //   431: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   434: astore #31
/*    */     //   436: aload #31
/*    */     //   438: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   441: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   444: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   447: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   450: pop
/*    */     //   451: aload #7
/*    */     //   453: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   456: ifeq -> 481
/*    */     //   459: aload #7
/*    */     //   461: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   464: astore #31
/*    */     //   466: aload #31
/*    */     //   468: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME_COMBAT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   471: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   474: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   477: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   480: pop
/*    */     //   481: aload #7
/*    */     //   483: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   486: ifeq -> 526
/*    */     //   489: aload #7
/*    */     //   491: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   494: astore #31
/*    */     //   496: aload #31
/*    */     //   498: aload #7
/*    */     //   500: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   503: ifeq -> 521
/*    */     //   506: aload #7
/*    */     //   508: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   511: astore #32
/*    */     //   513: aload #32
/*    */     //   515: invokevirtual m_21233_ : ()F
/*    */     //   518: goto -> 523
/*    */     //   521: ldc -1.0
/*    */     //   523: invokevirtual m_21153_ : (F)V
/*    */     //   526: aload #7
/*    */     //   528: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
/*    */     //   531: aload #7
/*    */     //   533: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   536: ldc 'cnt_x'
/*    */     //   538: dconst_0
/*    */     //   539: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   542: aload #7
/*    */     //   544: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
/*    */     //   547: goto -> 3915
/*    */     //   550: aload_0
/*    */     //   551: dload_1
/*    */     //   552: dload_3
/*    */     //   553: dload #5
/*    */     //   555: aload #7
/*    */     //   557: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
/*    */     //   560: aload #7
/*    */     //   562: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   565: ldc 'infinity'
/*    */     //   567: iconst_1
/*    */     //   568: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*    */     //   571: aload #7
/*    */     //   573: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
/*    */     //   576: aload #7
/*    */     //   578: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   581: ldc 'GojoNoUseInfinity'
/*    */     //   583: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*    */     //   586: ifeq -> 875
/*    */     //   589: aload #7
/*    */     //   591: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   594: ldc 'cnt_target'
/*    */     //   596: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   599: ldc2_w 50.0
/*    */     //   602: dcmpl
/*    */     //   603: ifle -> 620
/*    */     //   606: aload #7
/*    */     //   608: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   611: ldc 'GojoNoUseInfinity'
/*    */     //   613: iconst_0
/*    */     //   614: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*    */     //   617: goto -> 875
/*    */     //   620: aload #7
/*    */     //   622: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   625: ldc 'cnt_target'
/*    */     //   627: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   630: ldc2_w 3.0
/*    */     //   633: dcmpl
/*    */     //   634: ifle -> 688
/*    */     //   637: aload #7
/*    */     //   639: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   642: ifeq -> 685
/*    */     //   645: aload #7
/*    */     //   647: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   650: astore #31
/*    */     //   652: aload #31
/*    */     //   654: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   657: invokevirtual m_5776_ : ()Z
/*    */     //   660: ifne -> 685
/*    */     //   663: aload #31
/*    */     //   665: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   668: dup
/*    */     //   669: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   672: bipush #20
/*    */     //   674: bipush #9
/*    */     //   676: iconst_0
/*    */     //   677: iconst_0
/*    */     //   678: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   681: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   684: pop
/*    */     //   685: goto -> 875
/*    */     //   688: aload #7
/*    */     //   690: instanceof net/minecraft/world/entity/Mob
/*    */     //   693: ifeq -> 711
/*    */     //   696: aload #7
/*    */     //   698: checkcast net/minecraft/world/entity/Mob
/*    */     //   701: astore #31
/*    */     //   703: aload #31
/*    */     //   705: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   708: goto -> 712
/*    */     //   711: aconst_null
/*    */     //   712: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   715: ifne -> 875
/*    */     //   718: aload_0
/*    */     //   719: ldc_w net/mcreator/jujutsucraft/entity/SukunaFushiguroEntity
/*    */     //   722: new net/minecraft/world/phys/Vec3
/*    */     //   725: dup
/*    */     //   726: dload_1
/*    */     //   727: dload_3
/*    */     //   728: dload #5
/*    */     //   730: invokespecial <init> : (DDD)V
/*    */     //   733: ldc2_w 256.0
/*    */     //   736: ldc2_w 256.0
/*    */     //   739: ldc2_w 256.0
/*    */     //   742: invokestatic m_165882_ : (Lnet/minecraft/world/phys/Vec3;DDD)Lnet/minecraft/world/phys/AABB;
/*    */     //   745: <illegal opcode> test : ()Ljava/util/function/Predicate;
/*    */     //   750: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
/*    */     //   755: invokeinterface isEmpty : ()Z
/*    */     //   760: ifne -> 875
/*    */     //   763: aload_0
/*    */     //   764: ldc_w net/mcreator/jujutsucraft/entity/SukunaFushiguroEntity
/*    */     //   767: new net/minecraft/world/phys/Vec3
/*    */     //   770: dup
/*    */     //   771: dload_1
/*    */     //   772: dload_3
/*    */     //   773: dload #5
/*    */     //   775: invokespecial <init> : (DDD)V
/*    */     //   778: ldc2_w 256.0
/*    */     //   781: ldc2_w 256.0
/*    */     //   784: ldc2_w 256.0
/*    */     //   787: invokestatic m_165882_ : (Lnet/minecraft/world/phys/Vec3;DDD)Lnet/minecraft/world/phys/AABB;
/*    */     //   790: <illegal opcode> test : ()Ljava/util/function/Predicate;
/*    */     //   795: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
/*    */     //   800: invokeinterface stream : ()Ljava/util/stream/Stream;
/*    */     //   805: new net/mcreator/jujutsucraft/procedures/AIGojoSchoolDaysProcedure$1
/*    */     //   808: dup
/*    */     //   809: invokespecial <init> : ()V
/*    */     //   812: dload_1
/*    */     //   813: dload_3
/*    */     //   814: dload #5
/*    */     //   816: invokevirtual compareDistOf : (DDD)Ljava/util/Comparator;
/*    */     //   819: invokeinterface sorted : (Ljava/util/Comparator;)Ljava/util/stream/Stream;
/*    */     //   824: invokeinterface findFirst : ()Ljava/util/Optional;
/*    */     //   829: aconst_null
/*    */     //   830: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*    */     //   833: checkcast net/minecraft/world/entity/Entity
/*    */     //   836: astore #15
/*    */     //   838: aload #7
/*    */     //   840: instanceof net/minecraft/world/entity/Mob
/*    */     //   843: ifeq -> 875
/*    */     //   846: aload #7
/*    */     //   848: checkcast net/minecraft/world/entity/Mob
/*    */     //   851: astore #32
/*    */     //   853: aload #15
/*    */     //   855: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   858: ifeq -> 875
/*    */     //   861: aload #15
/*    */     //   863: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   866: astore #33
/*    */     //   868: aload #32
/*    */     //   870: aload #33
/*    */     //   872: invokevirtual m_6710_ : (Lnet/minecraft/world/entity/LivingEntity;)V
/*    */     //   875: aload #7
/*    */     //   877: instanceof net/minecraft/world/entity/Mob
/*    */     //   880: ifeq -> 898
/*    */     //   883: aload #7
/*    */     //   885: checkcast net/minecraft/world/entity/Mob
/*    */     //   888: astore #31
/*    */     //   890: aload #31
/*    */     //   892: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   895: goto -> 899
/*    */     //   898: aconst_null
/*    */     //   899: astore #15
/*    */     //   901: aload #7
/*    */     //   903: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruEntity
/*    */     //   906: istore #8
/*    */     //   908: aload #15
/*    */     //   910: instanceof net/mcreator/jujutsucraft/entity/SukunaFushiguroEntity
/*    */     //   913: istore #14
/*    */     //   915: aload #7
/*    */     //   917: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   920: ifeq -> 941
/*    */     //   923: aload #7
/*    */     //   925: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   928: astore #31
/*    */     //   930: aload #31
/*    */     //   932: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   935: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   938: ifne -> 1144
/*    */     //   941: aload #7
/*    */     //   943: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
/*    */     //   946: ifeq -> 1085
/*    */     //   949: aload #7
/*    */     //   951: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
/*    */     //   954: ifeq -> 1085
/*    */     //   957: aload #7
/*    */     //   959: checkcast net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
/*    */     //   962: astore #32
/*    */     //   964: aload #32
/*    */     //   966: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
/*    */     //   969: getstatic net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity.DATA_awaking : Lnet/minecraft/network/syncher/EntityDataAccessor;
/*    */     //   972: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
/*    */     //   975: checkcast java/lang/Boolean
/*    */     //   978: invokevirtual booleanValue : ()Z
/*    */     //   981: ifeq -> 1085
/*    */     //   984: aload #7
/*    */     //   986: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   989: ifeq -> 1033
/*    */     //   992: aload #7
/*    */     //   994: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   997: astore #33
/*    */     //   999: aload #33
/*    */     //   1001: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1004: invokevirtual m_5776_ : ()Z
/*    */     //   1007: ifne -> 1033
/*    */     //   1010: aload #33
/*    */     //   1012: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   1015: dup
/*    */     //   1016: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   1019: ldc_w 2147483647
/*    */     //   1022: bipush #26
/*    */     //   1024: iconst_0
/*    */     //   1025: iconst_0
/*    */     //   1026: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   1029: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   1032: pop
/*    */     //   1033: aload #7
/*    */     //   1035: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1038: ifeq -> 1082
/*    */     //   1041: aload #7
/*    */     //   1043: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1046: astore #33
/*    */     //   1048: aload #33
/*    */     //   1050: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1053: invokevirtual m_5776_ : ()Z
/*    */     //   1056: ifne -> 1082
/*    */     //   1059: aload #33
/*    */     //   1061: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   1064: dup
/*    */     //   1065: getstatic net/minecraft/world/effect/MobEffects.f_19591_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   1068: ldc_w 2147483647
/*    */     //   1071: bipush #26
/*    */     //   1073: iconst_0
/*    */     //   1074: iconst_0
/*    */     //   1075: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   1078: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   1081: pop
/*    */     //   1082: goto -> 1144
/*    */     //   1085: aload #7
/*    */     //   1087: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1090: ifeq -> 1144
/*    */     //   1093: aload #7
/*    */     //   1095: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1098: astore #33
/*    */     //   1100: aload #33
/*    */     //   1102: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1105: invokevirtual m_5776_ : ()Z
/*    */     //   1108: ifne -> 1144
/*    */     //   1111: aload #33
/*    */     //   1113: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   1116: dup
/*    */     //   1117: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   1120: ldc_w 2147483647
/*    */     //   1123: iload #8
/*    */     //   1125: ifeq -> 1133
/*    */     //   1128: bipush #29
/*    */     //   1130: goto -> 1135
/*    */     //   1133: bipush #20
/*    */     //   1135: iconst_0
/*    */     //   1136: iconst_0
/*    */     //   1137: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   1140: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   1143: pop
/*    */     //   1144: aload #7
/*    */     //   1146: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1149: ifeq -> 1170
/*    */     //   1152: aload #7
/*    */     //   1154: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1157: astore #31
/*    */     //   1159: aload #31
/*    */     //   1161: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   1164: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   1167: ifne -> 1218
/*    */     //   1170: aload #7
/*    */     //   1172: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1175: ifeq -> 1218
/*    */     //   1178: aload #7
/*    */     //   1180: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1183: astore #32
/*    */     //   1185: aload #32
/*    */     //   1187: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1190: invokevirtual m_5776_ : ()Z
/*    */     //   1193: ifne -> 1218
/*    */     //   1196: aload #32
/*    */     //   1198: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   1201: dup
/*    */     //   1202: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   1205: ldc_w 2147483647
/*    */     //   1208: iconst_3
/*    */     //   1209: iconst_0
/*    */     //   1210: iconst_0
/*    */     //   1211: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   1214: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   1217: pop
/*    */     //   1218: aload #7
/*    */     //   1220: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1223: ifeq -> 1250
/*    */     //   1226: aload #7
/*    */     //   1228: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1231: astore #31
/*    */     //   1233: aload #31
/*    */     //   1235: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIX_EYES : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1238: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1241: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   1244: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   1247: ifne -> 1304
/*    */     //   1250: aload #7
/*    */     //   1252: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1255: ifeq -> 1304
/*    */     //   1258: aload #7
/*    */     //   1260: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1263: astore #32
/*    */     //   1265: aload #32
/*    */     //   1267: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1270: invokevirtual m_5776_ : ()Z
/*    */     //   1273: ifne -> 1304
/*    */     //   1276: aload #32
/*    */     //   1278: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   1281: dup
/*    */     //   1282: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SIX_EYES : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1285: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1288: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   1291: ldc_w 2147483647
/*    */     //   1294: iconst_4
/*    */     //   1295: iconst_0
/*    */     //   1296: iconst_0
/*    */     //   1297: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   1300: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   1303: pop
/*    */     //   1304: aload #7
/*    */     //   1306: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruEntity
/*    */     //   1309: ifeq -> 1525
/*    */     //   1312: aload #7
/*    */     //   1314: checkcast net/mcreator/jujutsucraft/entity/GojoSatoruEntity
/*    */     //   1317: astore #31
/*    */     //   1319: aload #31
/*    */     //   1321: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
/*    */     //   1324: getstatic net/mcreator/jujutsucraft/entity/GojoSatoruEntity.DATA_ghost : Lnet/minecraft/network/syncher/EntityDataAccessor;
/*    */     //   1327: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
/*    */     //   1330: checkcast java/lang/Boolean
/*    */     //   1333: invokevirtual booleanValue : ()Z
/*    */     //   1336: ifeq -> 1525
/*    */     //   1339: aload #7
/*    */     //   1341: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1344: ifeq -> 1386
/*    */     //   1347: aload #7
/*    */     //   1349: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1352: astore #32
/*    */     //   1354: aload #32
/*    */     //   1356: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1359: invokevirtual m_5776_ : ()Z
/*    */     //   1362: ifne -> 1386
/*    */     //   1365: aload #32
/*    */     //   1367: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   1370: dup
/*    */     //   1371: getstatic net/minecraft/world/effect/MobEffects.f_19613_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   1374: bipush #60
/*    */     //   1376: iconst_1
/*    */     //   1377: iconst_0
/*    */     //   1378: iconst_0
/*    */     //   1379: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   1382: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   1385: pop
/*    */     //   1386: aload #7
/*    */     //   1388: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1391: ifeq -> 1525
/*    */     //   1394: aload #7
/*    */     //   1396: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1399: astore #32
/*    */     //   1401: aload #32
/*    */     //   1403: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.UNSTABLE : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1406: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1409: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   1412: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   1415: ifeq -> 1525
/*    */     //   1418: aload #7
/*    */     //   1420: astore #33
/*    */     //   1422: aload #33
/*    */     //   1424: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1427: invokevirtual m_5776_ : ()Z
/*    */     //   1430: ifne -> 1525
/*    */     //   1433: aload #33
/*    */     //   1435: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1438: ifnull -> 1525
/*    */     //   1441: aload #33
/*    */     //   1443: invokevirtual m_20194_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1446: invokevirtual m_129892_ : ()Lnet/minecraft/commands/Commands;
/*    */     //   1449: new net/minecraft/commands/CommandSourceStack
/*    */     //   1452: dup
/*    */     //   1453: getstatic net/minecraft/commands/CommandSource.f_80164_ : Lnet/minecraft/commands/CommandSource;
/*    */     //   1456: aload #33
/*    */     //   1458: invokevirtual m_20182_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   1461: aload #33
/*    */     //   1463: invokevirtual m_20155_ : ()Lnet/minecraft/world/phys/Vec2;
/*    */     //   1466: aload #33
/*    */     //   1468: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1471: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   1474: ifeq -> 1488
/*    */     //   1477: aload #33
/*    */     //   1479: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1482: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   1485: goto -> 1489
/*    */     //   1488: aconst_null
/*    */     //   1489: iconst_4
/*    */     //   1490: aload #33
/*    */     //   1492: invokevirtual m_7755_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   1495: invokeinterface getString : ()Ljava/lang/String;
/*    */     //   1500: aload #33
/*    */     //   1502: invokevirtual m_5446_ : ()Lnet/minecraft/network/chat/Component;
/*    */     //   1505: aload #33
/*    */     //   1507: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1510: invokevirtual m_7654_ : ()Lnet/minecraft/server/MinecraftServer;
/*    */     //   1513: aload #33
/*    */     //   1515: invokespecial <init> : (Lnet/minecraft/commands/CommandSource;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec2;Lnet/minecraft/server/level/ServerLevel;ILjava/lang/String;Lnet/minecraft/network/chat/Component;Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   1518: ldc_w 'kill @s'
/*    */     //   1521: invokevirtual m_230957_ : (Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)I
/*    */     //   1524: pop
/*    */     //   1525: aload #15
/*    */     //   1527: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1530: ifeq -> 3862
/*    */     //   1533: aload #7
/*    */     //   1535: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1538: ldc 'cnt_target'
/*    */     //   1540: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   1543: ldc2_w 150.0
/*    */     //   1546: dcmpl
/*    */     //   1547: ifle -> 1622
/*    */     //   1550: iload #14
/*    */     //   1552: ifeq -> 1622
/*    */     //   1555: aload #15
/*    */     //   1557: instanceof net/minecraft/world/entity/Mob
/*    */     //   1560: ifeq -> 1578
/*    */     //   1563: aload #15
/*    */     //   1565: checkcast net/minecraft/world/entity/Mob
/*    */     //   1568: astore #31
/*    */     //   1570: aload #31
/*    */     //   1572: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1575: goto -> 1579
/*    */     //   1578: aconst_null
/*    */     //   1579: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1582: ifne -> 1622
/*    */     //   1585: aload #15
/*    */     //   1587: instanceof net/minecraft/world/entity/Mob
/*    */     //   1590: ifeq -> 1622
/*    */     //   1593: aload #15
/*    */     //   1595: checkcast net/minecraft/world/entity/Mob
/*    */     //   1598: astore #32
/*    */     //   1600: aload #7
/*    */     //   1602: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1605: ifeq -> 1622
/*    */     //   1608: aload #7
/*    */     //   1610: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1613: astore #33
/*    */     //   1615: aload #32
/*    */     //   1617: aload #33
/*    */     //   1619: invokevirtual m_6710_ : (Lnet/minecraft/world/entity/LivingEntity;)V
/*    */     //   1622: aload #15
/*    */     //   1624: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1627: ifeq -> 1645
/*    */     //   1630: aload #15
/*    */     //   1632: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1635: astore #32
/*    */     //   1637: aload #32
/*    */     //   1639: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
/*    */     //   1642: goto -> 1648
/*    */     //   1645: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   1648: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   1651: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.INVERTED_SPEAR_OF_HEAVEN : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1654: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1657: if_acmpeq -> 1698
/*    */     //   1660: aload #15
/*    */     //   1662: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1665: ifeq -> 1683
/*    */     //   1668: aload #15
/*    */     //   1670: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1673: astore #31
/*    */     //   1675: aload #31
/*    */     //   1677: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
/*    */     //   1680: goto -> 1686
/*    */     //   1683: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   1686: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   1689: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.BLACK_ROPE : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1692: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1695: if_acmpne -> 1702
/*    */     //   1698: iconst_1
/*    */     //   1699: goto -> 1703
/*    */     //   1702: iconst_0
/*    */     //   1703: istore #9
/*    */     //   1705: aload_0
/*    */     //   1706: dload_1
/*    */     //   1707: dload_3
/*    */     //   1708: dload #5
/*    */     //   1710: aload #7
/*    */     //   1712: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)Z
/*    */     //   1715: ifeq -> 1727
/*    */     //   1718: iload #8
/*    */     //   1720: ifeq -> 1727
/*    */     //   1723: iconst_1
/*    */     //   1724: goto -> 1728
/*    */     //   1727: iconst_0
/*    */     //   1728: istore #10
/*    */     //   1730: aload #7
/*    */     //   1732: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1735: ldc 'cnt_x'
/*    */     //   1737: aload #7
/*    */     //   1739: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1742: ldc 'cnt_x'
/*    */     //   1744: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   1747: dconst_1
/*    */     //   1748: dadd
/*    */     //   1749: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   1752: aload #7
/*    */     //   1754: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1757: ldc 'cnt_x'
/*    */     //   1759: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   1762: ldc2_w 10.0
/*    */     //   1765: dcmpl
/*    */     //   1766: ifle -> 3915
/*    */     //   1769: aload #7
/*    */     //   1771: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1774: ldc_w 'skill'
/*    */     //   1777: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   1780: dconst_0
/*    */     //   1781: dcmpl
/*    */     //   1782: ifne -> 3915
/*    */     //   1785: aload #7
/*    */     //   1787: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1790: ldc 'cnt_x'
/*    */     //   1792: dconst_0
/*    */     //   1793: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   1796: aload #7
/*    */     //   1798: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1801: ldc 'GojoNoUseInfinity'
/*    */     //   1803: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*    */     //   1806: ifne -> 2123
/*    */     //   1809: iload #14
/*    */     //   1811: ifeq -> 2123
/*    */     //   1814: aload #7
/*    */     //   1816: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1819: ifeq -> 1840
/*    */     //   1822: aload #7
/*    */     //   1824: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1827: astore #31
/*    */     //   1829: aload #31
/*    */     //   1831: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
/*    */     //   1834: invokevirtual m_6844_ : (Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;
/*    */     //   1837: goto -> 1843
/*    */     //   1840: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   1843: invokevirtual m_41720_ : ()Lnet/minecraft/world/item/Item;
/*    */     //   1846: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.CLOTHES_DECISIVE_BATTLE_CHESTPLATE : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1849: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1852: if_acmpne -> 2123
/*    */     //   1855: aload #7
/*    */     //   1857: astore #32
/*    */     //   1859: aload #32
/*    */     //   1861: instanceof net/minecraft/world/entity/player/Player
/*    */     //   1864: ifeq -> 1901
/*    */     //   1867: aload #32
/*    */     //   1869: checkcast net/minecraft/world/entity/player/Player
/*    */     //   1872: astore #33
/*    */     //   1874: aload #33
/*    */     //   1876: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*    */     //   1879: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
/*    */     //   1882: iconst_3
/*    */     //   1883: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   1886: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
/*    */     //   1889: pop
/*    */     //   1890: aload #33
/*    */     //   1892: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*    */     //   1895: invokevirtual m_6596_ : ()V
/*    */     //   1898: goto -> 1927
/*    */     //   1901: aload #32
/*    */     //   1903: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1906: ifeq -> 1927
/*    */     //   1909: aload #32
/*    */     //   1911: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1914: astore #34
/*    */     //   1916: aload #34
/*    */     //   1918: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
/*    */     //   1921: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   1924: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
/*    */     //   1927: aload #7
/*    */     //   1929: astore #32
/*    */     //   1931: aload #32
/*    */     //   1933: instanceof net/minecraft/world/entity/player/Player
/*    */     //   1936: ifeq -> 1986
/*    */     //   1939: aload #32
/*    */     //   1941: checkcast net/minecraft/world/entity/player/Player
/*    */     //   1944: astore #33
/*    */     //   1946: aload #33
/*    */     //   1948: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*    */     //   1951: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
/*    */     //   1954: iconst_2
/*    */     //   1955: new net/minecraft/world/item/ItemStack
/*    */     //   1958: dup
/*    */     //   1959: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.CLOTHES_FUSHIGURO_TOJI_CHESTPLATE : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   1962: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   1965: checkcast net/minecraft/world/level/ItemLike
/*    */     //   1968: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
/*    */     //   1971: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
/*    */     //   1974: pop
/*    */     //   1975: aload #33
/*    */     //   1977: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*    */     //   1980: invokevirtual m_6596_ : ()V
/*    */     //   1983: goto -> 2025
/*    */     //   1986: aload #32
/*    */     //   1988: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1991: ifeq -> 2025
/*    */     //   1994: aload #32
/*    */     //   1996: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   1999: astore #34
/*    */     //   2001: aload #34
/*    */     //   2003: getstatic net/minecraft/world/entity/EquipmentSlot.CHEST : Lnet/minecraft/world/entity/EquipmentSlot;
/*    */     //   2006: new net/minecraft/world/item/ItemStack
/*    */     //   2009: dup
/*    */     //   2010: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.CLOTHES_FUSHIGURO_TOJI_CHESTPLATE : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   2013: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   2016: checkcast net/minecraft/world/level/ItemLike
/*    */     //   2019: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
/*    */     //   2022: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
/*    */     //   2025: aload #7
/*    */     //   2027: astore #32
/*    */     //   2029: aload #32
/*    */     //   2031: instanceof net/minecraft/world/entity/player/Player
/*    */     //   2034: ifeq -> 2084
/*    */     //   2037: aload #32
/*    */     //   2039: checkcast net/minecraft/world/entity/player/Player
/*    */     //   2042: astore #33
/*    */     //   2044: aload #33
/*    */     //   2046: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*    */     //   2049: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
/*    */     //   2052: iconst_1
/*    */     //   2053: new net/minecraft/world/item/ItemStack
/*    */     //   2056: dup
/*    */     //   2057: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.CLOTHES_FUSHIGURO_TOJI_LEGGINGS : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   2060: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   2063: checkcast net/minecraft/world/level/ItemLike
/*    */     //   2066: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
/*    */     //   2069: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
/*    */     //   2072: pop
/*    */     //   2073: aload #33
/*    */     //   2075: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*    */     //   2078: invokevirtual m_6596_ : ()V
/*    */     //   2081: goto -> 2123
/*    */     //   2084: aload #32
/*    */     //   2086: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   2089: ifeq -> 2123
/*    */     //   2092: aload #32
/*    */     //   2094: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   2097: astore #34
/*    */     //   2099: aload #34
/*    */     //   2101: getstatic net/minecraft/world/entity/EquipmentSlot.LEGS : Lnet/minecraft/world/entity/EquipmentSlot;
/*    */     //   2104: new net/minecraft/world/item/ItemStack
/*    */     //   2107: dup
/*    */     //   2108: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.CLOTHES_FUSHIGURO_TOJI_LEGGINGS : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   2111: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   2114: checkcast net/minecraft/world/level/ItemLike
/*    */     //   2117: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
/*    */     //   2120: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
/*    */     //   2123: aload #7
/*    */     //   2125: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
/*    */     //   2128: aload #7
/*    */     //   2130: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
/*    */     //   2133: dstore #28
/*    */     //   2135: aload #7
/*    */     //   2137: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   2140: ifeq -> 2158
/*    */     //   2143: aload #7
/*    */     //   2145: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   2148: astore #32
/*    */     //   2150: aload #32
/*    */     //   2152: invokevirtual m_21223_ : ()F
/*    */     //   2155: goto -> 2160
/*    */     //   2158: ldc -1.0
/*    */     //   2160: aload #7
/*    */     //   2162: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   2165: ifeq -> 2183
/*    */     //   2168: aload #7
/*    */     //   2170: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   2173: astore #31
/*    */     //   2175: aload #31
/*    */     //   2177: invokevirtual m_21233_ : ()F
/*    */     //   2180: goto -> 2185
/*    */     //   2183: ldc -1.0
/*    */     //   2185: fdiv
/*    */     //   2186: f2d
/*    */     //   2187: dstore #22
/*    */     //   2189: aload #7
/*    */     //   2191: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
/*    */     //   2194: ifeq -> 2232
/*    */     //   2197: aload #7
/*    */     //   2199: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
/*    */     //   2202: ifeq -> 2348
/*    */     //   2205: aload #7
/*    */     //   2207: checkcast net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
/*    */     //   2210: astore #31
/*    */     //   2212: aload #31
/*    */     //   2214: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
/*    */     //   2217: getstatic net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity.DATA_awaking : Lnet/minecraft/network/syncher/EntityDataAccessor;
/*    */     //   2220: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
/*    */     //   2223: checkcast java/lang/Boolean
/*    */     //   2226: invokevirtual booleanValue : ()Z
/*    */     //   2229: ifeq -> 2348
/*    */     //   2232: aload #7
/*    */     //   2234: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   2237: ldc 'GojoNoUseInfinity'
/*    */     //   2239: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*    */     //   2242: ifeq -> 2258
/*    */     //   2245: dload #28
/*    */     //   2247: ldc2_w 32.0
/*    */     //   2250: dcmpl
/*    */     //   2251: ifle -> 2258
/*    */     //   2254: iconst_1
/*    */     //   2255: goto -> 2259
/*    */     //   2258: iconst_0
/*    */     //   2259: istore #12
/*    */     //   2261: aload #7
/*    */     //   2263: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   2266: ldc_w 'flag1'
/*    */     //   2269: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*    */     //   2272: ifne -> 2348
/*    */     //   2275: dload #22
/*    */     //   2277: ldc2_w 0.3
/*    */     //   2280: dcmpg
/*    */     //   2281: ifge -> 2348
/*    */     //   2284: iload #8
/*    */     //   2286: ifeq -> 2298
/*    */     //   2289: dload #28
/*    */     //   2291: ldc2_w 32.0
/*    */     //   2294: dcmpg
/*    */     //   2295: ifge -> 2348
/*    */     //   2298: aload #7
/*    */     //   2300: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   2303: ifeq -> 2345
/*    */     //   2306: aload #7
/*    */     //   2308: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   2311: astore #32
/*    */     //   2313: aload #32
/*    */     //   2315: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   2318: invokevirtual m_5776_ : ()Z
/*    */     //   2321: ifne -> 2345
/*    */     //   2324: aload #32
/*    */     //   2326: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   2329: dup
/*    */     //   2330: getstatic net/minecraft/world/effect/MobEffects.f_19612_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   2333: bipush #20
/*    */     //   2335: iconst_0
/*    */     //   2336: iconst_0
/*    */     //   2337: iconst_0
/*    */     //   2338: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   2341: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   2344: pop
/*    */     //   2345: iconst_1
/*    */     //   2346: istore #12
/*    */     //   2348: iload #10
/*    */     //   2350: ifne -> 2531
/*    */     //   2353: aload #7
/*    */     //   2355: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
/*    */     //   2358: ifeq -> 2396
/*    */     //   2361: aload #7
/*    */     //   2363: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
/*    */     //   2366: ifeq -> 2531
/*    */     //   2369: aload #7
/*    */     //   2371: checkcast net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
/*    */     //   2374: astore #31
/*    */     //   2376: aload #31
/*    */     //   2378: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
/*    */     //   2381: getstatic net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity.DATA_awaking : Lnet/minecraft/network/syncher/EntityDataAccessor;
/*    */     //   2384: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
/*    */     //   2387: checkcast java/lang/Boolean
/*    */     //   2390: invokevirtual booleanValue : ()Z
/*    */     //   2393: ifeq -> 2531
/*    */     //   2396: dload #28
/*    */     //   2398: ldc2_w 24.0
/*    */     //   2401: dcmpg
/*    */     //   2402: ifge -> 2531
/*    */     //   2405: aload #15
/*    */     //   2407: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   2410: ifeq -> 2531
/*    */     //   2413: aload #15
/*    */     //   2415: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   2418: astore #32
/*    */     //   2420: aload #32
/*    */     //   2422: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   2425: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   2428: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   2431: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   2434: ifeq -> 2531
/*    */     //   2437: aload #7
/*    */     //   2439: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   2442: ifeq -> 2469
/*    */     //   2445: aload #7
/*    */     //   2447: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   2450: astore #33
/*    */     //   2452: aload #33
/*    */     //   2454: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   2457: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   2460: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   2463: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   2466: ifne -> 2531
/*    */     //   2469: aload #15
/*    */     //   2471: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   2474: ifeq -> 2521
/*    */     //   2477: aload #15
/*    */     //   2479: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   2482: astore #34
/*    */     //   2484: aload #34
/*    */     //   2486: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   2489: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   2492: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   2495: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   2498: ifeq -> 2521
/*    */     //   2501: aload #34
/*    */     //   2503: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   2506: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   2509: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   2512: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   2515: invokevirtual m_19557_ : ()I
/*    */     //   2518: goto -> 2522
/*    */     //   2521: iconst_0
/*    */     //   2522: sipush #600
/*    */     //   2525: if_icmpgt -> 2531
/*    */     //   2528: iconst_1
/*    */     //   2529: istore #13
/*    */     //   2531: aload #7
/*    */     //   2533: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
/*    */     //   2536: ifeq -> 2616
/*    */     //   2539: invokestatic random : ()D
/*    */     //   2542: iload #9
/*    */     //   2544: ifeq -> 2553
/*    */     //   2547: ldc2_w 0.3
/*    */     //   2550: goto -> 2556
/*    */     //   2553: ldc2_w 0.5
/*    */     //   2556: dcmpl
/*    */     //   2557: ifgt -> 2621
/*    */     //   2560: iload #12
/*    */     //   2562: ifne -> 2570
/*    */     //   2565: iload #13
/*    */     //   2567: ifeq -> 2616
/*    */     //   2570: aload #7
/*    */     //   2572: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
/*    */     //   2575: ifeq -> 2621
/*    */     //   2578: aload #7
/*    */     //   2580: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
/*    */     //   2583: ifeq -> 2616
/*    */     //   2586: aload #7
/*    */     //   2588: checkcast net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
/*    */     //   2591: astore #31
/*    */     //   2593: aload #31
/*    */     //   2595: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
/*    */     //   2598: getstatic net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity.DATA_awaking : Lnet/minecraft/network/syncher/EntityDataAccessor;
/*    */     //   2601: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
/*    */     //   2604: checkcast java/lang/Boolean
/*    */     //   2607: invokevirtual booleanValue : ()Z
/*    */     //   2610: ifeq -> 2616
/*    */     //   2613: goto -> 2621
/*    */     //   2616: iload #10
/*    */     //   2618: ifeq -> 3772
/*    */     //   2621: iload #10
/*    */     //   2623: ifeq -> 2639
/*    */     //   2626: ldc2_w 20.0
/*    */     //   2629: dstore #16
/*    */     //   2631: ldc2_w 20.0
/*    */     //   2634: dstore #20
/*    */     //   2636: goto -> 3624
/*    */     //   2639: aload #7
/*    */     //   2641: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   2644: ldc_w 'flag2'
/*    */     //   2647: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*    */     //   2650: ifne -> 2742
/*    */     //   2653: aload #7
/*    */     //   2655: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
/*    */     //   2658: ifeq -> 2699
/*    */     //   2661: aload #7
/*    */     //   2663: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
/*    */     //   2666: ifeq -> 2742
/*    */     //   2669: aload #7
/*    */     //   2671: checkcast net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
/*    */     //   2674: astore #32
/*    */     //   2676: aload #32
/*    */     //   2678: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
/*    */     //   2681: getstatic net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity.DATA_awaking : Lnet/minecraft/network/syncher/EntityDataAccessor;
/*    */     //   2684: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
/*    */     //   2687: checkcast java/lang/Boolean
/*    */     //   2690: invokevirtual booleanValue : ()Z
/*    */     //   2693: ifeq -> 2742
/*    */     //   2696: goto -> 2717
/*    */     //   2699: dload #22
/*    */     //   2701: ldc2_w 0.5
/*    */     //   2704: dcmpg
/*    */     //   2705: ifge -> 2742
/*    */     //   2708: dload #28
/*    */     //   2710: ldc2_w 16.0
/*    */     //   2713: dcmpg
/*    */     //   2714: ifge -> 2742
/*    */     //   2717: aload #7
/*    */     //   2719: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   2722: ldc_w 'flag2'
/*    */     //   2725: iconst_1
/*    */     //   2726: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*    */     //   2729: ldc2_w 7.0
/*    */     //   2732: dstore #16
/*    */     //   2734: ldc2_w 250.0
/*    */     //   2737: dstore #20
/*    */     //   2739: goto -> 3624
/*    */     //   2742: aload #7
/*    */     //   2744: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   2747: ldc_w 'flag1'
/*    */     //   2750: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*    */     //   2753: ifne -> 2854
/*    */     //   2756: aload #7
/*    */     //   2758: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
/*    */     //   2761: ifeq -> 2811
/*    */     //   2764: aload #7
/*    */     //   2766: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
/*    */     //   2769: ifeq -> 2854
/*    */     //   2772: aload #7
/*    */     //   2774: checkcast net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
/*    */     //   2777: astore #33
/*    */     //   2779: aload #33
/*    */     //   2781: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
/*    */     //   2784: getstatic net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity.DATA_awaking : Lnet/minecraft/network/syncher/EntityDataAccessor;
/*    */     //   2787: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
/*    */     //   2790: checkcast java/lang/Boolean
/*    */     //   2793: invokevirtual booleanValue : ()Z
/*    */     //   2796: ifeq -> 2854
/*    */     //   2799: dload #22
/*    */     //   2801: ldc2_w 0.5
/*    */     //   2804: dcmpg
/*    */     //   2805: ifge -> 2854
/*    */     //   2808: goto -> 2829
/*    */     //   2811: dload #22
/*    */     //   2813: ldc2_w 0.3
/*    */     //   2816: dcmpg
/*    */     //   2817: ifge -> 2854
/*    */     //   2820: dload #28
/*    */     //   2822: ldc2_w 40.0
/*    */     //   2825: dcmpg
/*    */     //   2826: ifge -> 2854
/*    */     //   2829: aload #7
/*    */     //   2831: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   2834: ldc_w 'flag1'
/*    */     //   2837: iconst_1
/*    */     //   2838: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*    */     //   2841: ldc2_w 15.0
/*    */     //   2844: dstore #16
/*    */     //   2846: ldc2_w 500.0
/*    */     //   2849: dstore #20
/*    */     //   2851: goto -> 3624
/*    */     //   2854: iload #13
/*    */     //   2856: ifeq -> 2915
/*    */     //   2859: aload #7
/*    */     //   2861: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
/*    */     //   2864: ifeq -> 2902
/*    */     //   2867: aload #7
/*    */     //   2869: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
/*    */     //   2872: ifeq -> 2915
/*    */     //   2875: aload #7
/*    */     //   2877: checkcast net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
/*    */     //   2880: astore #34
/*    */     //   2882: aload #34
/*    */     //   2884: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
/*    */     //   2887: getstatic net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity.DATA_awaking : Lnet/minecraft/network/syncher/EntityDataAccessor;
/*    */     //   2890: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
/*    */     //   2893: checkcast java/lang/Boolean
/*    */     //   2896: invokevirtual booleanValue : ()Z
/*    */     //   2899: ifeq -> 2915
/*    */     //   2902: ldc2_w 7.0
/*    */     //   2905: dstore #16
/*    */     //   2907: ldc2_w 250.0
/*    */     //   2910: dstore #20
/*    */     //   2912: goto -> 3624
/*    */     //   2915: iload #12
/*    */     //   2917: ifeq -> 2987
/*    */     //   2920: aload #7
/*    */     //   2922: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
/*    */     //   2925: ifeq -> 2963
/*    */     //   2928: aload #7
/*    */     //   2930: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
/*    */     //   2933: ifeq -> 2987
/*    */     //   2936: aload #7
/*    */     //   2938: checkcast net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
/*    */     //   2941: astore #35
/*    */     //   2943: aload #35
/*    */     //   2945: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
/*    */     //   2948: getstatic net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity.DATA_awaking : Lnet/minecraft/network/syncher/EntityDataAccessor;
/*    */     //   2951: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
/*    */     //   2954: checkcast java/lang/Boolean
/*    */     //   2957: invokevirtual booleanValue : ()Z
/*    */     //   2960: ifeq -> 2987
/*    */     //   2963: aload #7
/*    */     //   2965: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   2968: ldc 'GojoNoUseInfinity'
/*    */     //   2970: iconst_0
/*    */     //   2971: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*    */     //   2974: ldc2_w 15.0
/*    */     //   2977: dstore #16
/*    */     //   2979: ldc2_w 500.0
/*    */     //   2982: dstore #20
/*    */     //   2984: goto -> 3624
/*    */     //   2987: dconst_0
/*    */     //   2988: dstore #26
/*    */     //   2990: iconst_0
/*    */     //   2991: istore #36
/*    */     //   2993: iload #36
/*    */     //   2995: sipush #128
/*    */     //   2998: if_icmpge -> 3624
/*    */     //   3001: dload #26
/*    */     //   3003: dconst_1
/*    */     //   3004: dadd
/*    */     //   3005: dstore #26
/*    */     //   3007: dload #26
/*    */     //   3009: ldc2_w 96.0
/*    */     //   3012: dcmpl
/*    */     //   3013: ifle -> 3022
/*    */     //   3016: dconst_0
/*    */     //   3017: dstore #16
/*    */     //   3019: goto -> 3624
/*    */     //   3022: ldc2_w 4.0
/*    */     //   3025: invokestatic random : ()D
/*    */     //   3028: ldc2_w 16.0
/*    */     //   3031: dmul
/*    */     //   3032: dadd
/*    */     //   3033: invokestatic round : (D)J
/*    */     //   3036: l2d
/*    */     //   3037: dstore #16
/*    */     //   3039: aload #7
/*    */     //   3041: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
/*    */     //   3044: ifeq -> 3106
/*    */     //   3047: aload #7
/*    */     //   3049: instanceof net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
/*    */     //   3052: ifeq -> 3085
/*    */     //   3055: aload #7
/*    */     //   3057: checkcast net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity
/*    */     //   3060: astore #37
/*    */     //   3062: aload #37
/*    */     //   3064: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
/*    */     //   3067: getstatic net/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity.DATA_awaking : Lnet/minecraft/network/syncher/EntityDataAccessor;
/*    */     //   3070: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
/*    */     //   3073: checkcast java/lang/Boolean
/*    */     //   3076: invokevirtual booleanValue : ()Z
/*    */     //   3079: ifeq -> 3085
/*    */     //   3082: goto -> 3106
/*    */     //   3085: dload #16
/*    */     //   3087: ldc2_w 7.0
/*    */     //   3090: dcmpl
/*    */     //   3091: ifeq -> 3618
/*    */     //   3094: dload #16
/*    */     //   3096: ldc2_w 15.0
/*    */     //   3099: dcmpl
/*    */     //   3100: ifne -> 3106
/*    */     //   3103: goto -> 3618
/*    */     //   3106: dload #16
/*    */     //   3108: ldc2_w 6.0
/*    */     //   3111: dcmpl
/*    */     //   3112: ifne -> 3179
/*    */     //   3115: ldc2_w 100.0
/*    */     //   3118: dstore #20
/*    */     //   3120: aload #7
/*    */     //   3122: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   3125: ifeq -> 3172
/*    */     //   3128: aload #7
/*    */     //   3130: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   3133: astore #37
/*    */     //   3135: aload #37
/*    */     //   3137: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   3140: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   3143: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   3146: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   3149: ifeq -> 3172
/*    */     //   3152: aload #37
/*    */     //   3154: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   3157: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   3160: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   3163: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   3166: invokevirtual m_19564_ : ()I
/*    */     //   3169: goto -> 3173
/*    */     //   3172: iconst_0
/*    */     //   3173: ifle -> 3624
/*    */     //   3176: goto -> 3618
/*    */     //   3179: dload #16
/*    */     //   3181: ldc2_w 7.0
/*    */     //   3184: dcmpl
/*    */     //   3185: ifne -> 3315
/*    */     //   3188: ldc2_w 250.0
/*    */     //   3191: dstore #20
/*    */     //   3193: invokestatic random : ()D
/*    */     //   3196: ldc2_w 0.5
/*    */     //   3199: dcmpl
/*    */     //   3200: ifle -> 3206
/*    */     //   3203: goto -> 3618
/*    */     //   3206: dload #28
/*    */     //   3208: ldc2_w 16.0
/*    */     //   3211: dcmpl
/*    */     //   3212: ifle -> 3218
/*    */     //   3215: goto -> 3618
/*    */     //   3218: aload #7
/*    */     //   3220: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   3223: ifeq -> 3270
/*    */     //   3226: aload #7
/*    */     //   3228: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   3231: astore #37
/*    */     //   3233: aload #37
/*    */     //   3235: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   3238: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   3241: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   3244: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   3247: ifeq -> 3270
/*    */     //   3250: aload #37
/*    */     //   3252: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   3255: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   3258: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   3261: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   3264: invokevirtual m_19564_ : ()I
/*    */     //   3267: goto -> 3271
/*    */     //   3270: iconst_0
/*    */     //   3271: ifle -> 3277
/*    */     //   3274: goto -> 3618
/*    */     //   3277: aload #7
/*    */     //   3279: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   3282: ifeq -> 3312
/*    */     //   3285: aload #7
/*    */     //   3287: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   3290: astore #37
/*    */     //   3292: aload #37
/*    */     //   3294: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   3297: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   3300: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   3303: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   3306: ifeq -> 3312
/*    */     //   3309: goto -> 3618
/*    */     //   3312: goto -> 3624
/*    */     //   3315: dload #16
/*    */     //   3317: ldc2_w 8.0
/*    */     //   3320: dcmpl
/*    */     //   3321: ifne -> 3388
/*    */     //   3324: ldc2_w 100.0
/*    */     //   3327: dstore #20
/*    */     //   3329: aload #7
/*    */     //   3331: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   3334: ifeq -> 3381
/*    */     //   3337: aload #7
/*    */     //   3339: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   3342: astore #37
/*    */     //   3344: aload #37
/*    */     //   3346: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   3349: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   3352: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   3355: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   3358: ifeq -> 3381
/*    */     //   3361: aload #37
/*    */     //   3363: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   3366: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   3369: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   3372: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   3375: invokevirtual m_19564_ : ()I
/*    */     //   3378: goto -> 3382
/*    */     //   3381: iconst_0
/*    */     //   3382: ifle -> 3624
/*    */     //   3385: goto -> 3618
/*    */     //   3388: dload #16
/*    */     //   3390: ldc2_w 15.0
/*    */     //   3393: dcmpl
/*    */     //   3394: ifne -> 3529
/*    */     //   3397: ldc2_w 500.0
/*    */     //   3400: dstore #20
/*    */     //   3402: iload #14
/*    */     //   3404: ifeq -> 3410
/*    */     //   3407: goto -> 3618
/*    */     //   3410: dload #28
/*    */     //   3412: ldc2_w 8.0
/*    */     //   3415: dcmpg
/*    */     //   3416: ifge -> 3422
/*    */     //   3419: goto -> 3618
/*    */     //   3422: aload #7
/*    */     //   3424: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   3427: ifeq -> 3474
/*    */     //   3430: aload #7
/*    */     //   3432: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   3435: astore #37
/*    */     //   3437: aload #37
/*    */     //   3439: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   3442: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   3445: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   3448: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   3451: ifeq -> 3474
/*    */     //   3454: aload #37
/*    */     //   3456: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   3459: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   3462: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   3465: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   3468: invokevirtual m_19564_ : ()I
/*    */     //   3471: goto -> 3475
/*    */     //   3474: iconst_0
/*    */     //   3475: ifle -> 3481
/*    */     //   3478: goto -> 3618
/*    */     //   3481: invokestatic random : ()D
/*    */     //   3484: ldc2_w 0.1
/*    */     //   3487: dcmpl
/*    */     //   3488: ifgt -> 3618
/*    */     //   3491: aload #7
/*    */     //   3493: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   3496: ifeq -> 3526
/*    */     //   3499: aload #7
/*    */     //   3501: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   3504: astore #37
/*    */     //   3506: aload #37
/*    */     //   3508: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   3511: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   3514: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   3517: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   3520: ifeq -> 3526
/*    */     //   3523: goto -> 3618
/*    */     //   3526: goto -> 3624
/*    */     //   3529: dload #16
/*    */     //   3531: ldc2_w 20.0
/*    */     //   3534: dcmpl
/*    */     //   3535: ifne -> 3618
/*    */     //   3538: ldc2_w 20.0
/*    */     //   3541: dstore #20
/*    */     //   3543: iload #8
/*    */     //   3545: ifne -> 3551
/*    */     //   3548: goto -> 3618
/*    */     //   3551: aload_0
/*    */     //   3552: dload_1
/*    */     //   3553: dload_3
/*    */     //   3554: dload #5
/*    */     //   3556: aload #7
/*    */     //   3558: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)Z
/*    */     //   3561: ifeq -> 3567
/*    */     //   3564: goto -> 3618
/*    */     //   3567: aload #15
/*    */     //   3569: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   3572: ifeq -> 3615
/*    */     //   3575: aload #15
/*    */     //   3577: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   3580: astore #37
/*    */     //   3582: aload #37
/*    */     //   3584: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.SUKUNA_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   3587: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   3590: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   3593: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   3596: ifeq -> 3615
/*    */     //   3599: aload_0
/*    */     //   3600: dload_1
/*    */     //   3601: dload_3
/*    */     //   3602: dload #5
/*    */     //   3604: aload #7
/*    */     //   3606: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)Z
/*    */     //   3609: ifne -> 3615
/*    */     //   3612: goto -> 3618
/*    */     //   3615: goto -> 3624
/*    */     //   3618: iinc #36, 1
/*    */     //   3621: goto -> 2993
/*    */     //   3624: dload #16
/*    */     //   3626: dconst_0
/*    */     //   3627: dcmpl
/*    */     //   3628: ifle -> 3763
/*    */     //   3631: aload #7
/*    */     //   3633: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   3636: ldc_w 'skill'
/*    */     //   3639: ldc2_w 200.0
/*    */     //   3642: dload #16
/*    */     //   3644: dadd
/*    */     //   3645: invokestatic round : (D)J
/*    */     //   3648: l2d
/*    */     //   3649: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   3652: aload #7
/*    */     //   3654: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   3657: ifeq -> 3706
/*    */     //   3660: aload #7
/*    */     //   3662: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   3665: astore #32
/*    */     //   3667: aload #32
/*    */     //   3669: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   3672: invokevirtual m_5776_ : ()Z
/*    */     //   3675: ifne -> 3706
/*    */     //   3678: aload #32
/*    */     //   3680: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   3683: dup
/*    */     //   3684: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.CURSED_TECHNIQUE : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   3687: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   3690: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   3693: ldc_w 2147483647
/*    */     //   3696: iconst_0
/*    */     //   3697: iconst_0
/*    */     //   3698: iconst_0
/*    */     //   3699: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   3702: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   3705: pop
/*    */     //   3706: aload #7
/*    */     //   3708: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   3711: ifeq -> 3760
/*    */     //   3714: aload #7
/*    */     //   3716: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   3719: astore #32
/*    */     //   3721: aload #32
/*    */     //   3723: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   3726: invokevirtual m_5776_ : ()Z
/*    */     //   3729: ifne -> 3760
/*    */     //   3732: aload #32
/*    */     //   3734: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   3737: dup
/*    */     //   3738: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.COOLDOWN_TIME : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   3741: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   3744: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   3747: dload #20
/*    */     //   3749: d2i
/*    */     //   3750: iconst_0
/*    */     //   3751: iconst_0
/*    */     //   3752: iconst_0
/*    */     //   3753: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   3756: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   3759: pop
/*    */     //   3760: goto -> 3778
/*    */     //   3763: aload_0
/*    */     //   3764: aload #7
/*    */     //   3766: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   3769: goto -> 3778
/*    */     //   3772: aload_0
/*    */     //   3773: aload #7
/*    */     //   3775: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   3778: dload #16
/*    */     //   3780: ldc2_w 20.0
/*    */     //   3783: dcmpl
/*    */     //   3784: ifne -> 3915
/*    */     //   3787: aload #7
/*    */     //   3789: astore #31
/*    */     //   3791: aload #31
/*    */     //   3793: instanceof net/minecraft/world/entity/player/Player
/*    */     //   3796: ifeq -> 3833
/*    */     //   3799: aload #31
/*    */     //   3801: checkcast net/minecraft/world/entity/player/Player
/*    */     //   3804: astore #32
/*    */     //   3806: aload #32
/*    */     //   3808: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*    */     //   3811: getfield f_35975_ : Lnet/minecraft/core/NonNullList;
/*    */     //   3814: iconst_3
/*    */     //   3815: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   3818: invokevirtual set : (ILjava/lang/Object;)Ljava/lang/Object;
/*    */     //   3821: pop
/*    */     //   3822: aload #32
/*    */     //   3824: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*    */     //   3827: invokevirtual m_6596_ : ()V
/*    */     //   3830: goto -> 3859
/*    */     //   3833: aload #31
/*    */     //   3835: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   3838: ifeq -> 3859
/*    */     //   3841: aload #31
/*    */     //   3843: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   3846: astore #33
/*    */     //   3848: aload #33
/*    */     //   3850: getstatic net/minecraft/world/entity/EquipmentSlot.HEAD : Lnet/minecraft/world/entity/EquipmentSlot;
/*    */     //   3853: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*    */     //   3856: invokevirtual m_8061_ : (Lnet/minecraft/world/entity/EquipmentSlot;Lnet/minecraft/world/item/ItemStack;)V
/*    */     //   3859: goto -> 3915
/*    */     //   3862: aload #7
/*    */     //   3864: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   3867: ldc 'cnt_x'
/*    */     //   3869: dconst_0
/*    */     //   3870: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   3873: dload #22
/*    */     //   3875: ldc2_w 0.5
/*    */     //   3878: dcmpl
/*    */     //   3879: iflt -> 3894
/*    */     //   3882: aload #7
/*    */     //   3884: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   3887: ldc_w 'flag2'
/*    */     //   3890: iconst_0
/*    */     //   3891: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*    */     //   3894: dload #22
/*    */     //   3896: ldc2_w 0.3
/*    */     //   3899: dcmpl
/*    */     //   3900: iflt -> 3915
/*    */     //   3903: aload #7
/*    */     //   3905: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   3908: ldc_w 'flag1'
/*    */     //   3911: iconst_0
/*    */     //   3912: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*    */     //   3915: return
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #28	-> 0
/*    */     //   #29	-> 5
/*    */     //   #30	-> 6
/*    */     //   #31	-> 9
/*    */     //   #32	-> 12
/*    */     //   #33	-> 15
/*    */     //   #34	-> 18
/*    */     //   #35	-> 21
/*    */     //   #36	-> 24
/*    */     //   #37	-> 27
/*    */     //   #38	-> 30
/*    */     //   #39	-> 33
/*    */     //   #40	-> 36
/*    */     //   #41	-> 39
/*    */     //   #42	-> 42
/*    */     //   #43	-> 45
/*    */     //   #44	-> 48
/*    */     //   #45	-> 51
/*    */     //   #46	-> 59
/*    */     //   #47	-> 102
/*    */     //   #48	-> 113
/*    */     //   #49	-> 139
/*    */     //   #50	-> 161
/*    */     //   #51	-> 177
/*    */     //   #52	-> 185
/*    */     //   #55	-> 192
/*    */     //   #56	-> 214
/*    */     //   #57	-> 231
/*    */     //   #58	-> 246
/*    */     //   #59	-> 261
/*    */     //   #60	-> 276
/*    */     //   #62	-> 291
/*    */     //   #63	-> 295
/*    */     //   #64	-> 314
/*    */     //   #65	-> 365
/*    */     //   #64	-> 393
/*    */     //   #68	-> 397
/*    */     //   #69	-> 412
/*    */     //   #70	-> 421
/*    */     //   #71	-> 436
/*    */     //   #72	-> 451
/*    */     //   #73	-> 466
/*    */     //   #74	-> 481
/*    */     //   #75	-> 496
/*    */     //   #76	-> 526
/*    */     //   #77	-> 531
/*    */     //   #78	-> 542
/*    */     //   #81	-> 550
/*    */     //   #82	-> 560
/*    */     //   #83	-> 571
/*    */     //   #84	-> 576
/*    */     //   #85	-> 589
/*    */     //   #86	-> 606
/*    */     //   #87	-> 620
/*    */     //   #88	-> 637
/*    */     //   #89	-> 663
/*    */     //   #91	-> 688
/*    */     //   #92	-> 718
/*    */     //   #93	-> 763
/*    */     //   #97	-> 816
/*    */     //   #93	-> 819
/*    */     //   #97	-> 824
/*    */     //   #98	-> 838
/*    */     //   #99	-> 868
/*    */     //   #104	-> 875
/*    */     //   #105	-> 901
/*    */     //   #106	-> 908
/*    */     //   #107	-> 915
/*    */     //   #108	-> 941
/*    */     //   #109	-> 984
/*    */     //   #110	-> 1010
/*    */     //   #111	-> 1033
/*    */     //   #112	-> 1059
/*    */     //   #114	-> 1085
/*    */     //   #115	-> 1111
/*    */     //   #118	-> 1144
/*    */     //   #119	-> 1170
/*    */     //   #120	-> 1196
/*    */     //   #122	-> 1218
/*    */     //   #123	-> 1250
/*    */     //   #124	-> 1276
/*    */     //   #126	-> 1304
/*    */     //   #127	-> 1339
/*    */     //   #128	-> 1365
/*    */     //   #129	-> 1386
/*    */     //   #131	-> 1418
/*    */     //   #132	-> 1422
/*    */     //   #133	-> 1441
/*    */     //   #134	-> 1492
/*    */     //   #133	-> 1521
/*    */     //   #139	-> 1525
/*    */     //   #140	-> 1533
/*    */     //   #141	-> 1550
/*    */     //   #142	-> 1585
/*    */     //   #143	-> 1615
/*    */     //   #146	-> 1622
/*    */     //   #147	-> 1660
/*    */     //   #148	-> 1705
/*    */     //   #149	-> 1730
/*    */     //   #150	-> 1752
/*    */     //   #151	-> 1785
/*    */     //   #152	-> 1796
/*    */     //   #153	-> 1809
/*    */     //   #154	-> 1814
/*    */     //   #156	-> 1855
/*    */     //   #157	-> 1859
/*    */     //   #158	-> 1874
/*    */     //   #159	-> 1890
/*    */     //   #160	-> 1901
/*    */     //   #161	-> 1916
/*    */     //   #165	-> 1927
/*    */     //   #166	-> 1931
/*    */     //   #167	-> 1946
/*    */     //   #168	-> 1975
/*    */     //   #169	-> 1986
/*    */     //   #170	-> 2001
/*    */     //   #174	-> 2025
/*    */     //   #175	-> 2029
/*    */     //   #176	-> 2044
/*    */     //   #177	-> 2073
/*    */     //   #178	-> 2084
/*    */     //   #179	-> 2099
/*    */     //   #185	-> 2123
/*    */     //   #186	-> 2128
/*    */     //   #187	-> 2135
/*    */     //   #188	-> 2189
/*    */     //   #189	-> 2232
/*    */     //   #190	-> 2261
/*    */     //   #191	-> 2298
/*    */     //   #192	-> 2324
/*    */     //   #193	-> 2345
/*    */     //   #196	-> 2348
/*    */     //   #197	-> 2396
/*    */     //   #198	-> 2405
/*    */     //   #199	-> 2445
/*    */     //   #200	-> 2469
/*    */     //   #201	-> 2501
/*    */     //   #202	-> 2521
/*    */     //   #203	-> 2528
/*    */     //   #208	-> 2531
/*    */     //   #209	-> 2539
/*    */     //   #210	-> 2586
/*    */     //   #212	-> 2621
/*    */     //   #213	-> 2626
/*    */     //   #214	-> 2631
/*    */     //   #216	-> 2639
/*    */     //   #217	-> 2669
/*    */     //   #219	-> 2717
/*    */     //   #220	-> 2729
/*    */     //   #221	-> 2734
/*    */     //   #222	-> 2742
/*    */     //   #223	-> 2772
/*    */     //   #225	-> 2829
/*    */     //   #226	-> 2841
/*    */     //   #227	-> 2846
/*    */     //   #228	-> 2854
/*    */     //   #229	-> 2902
/*    */     //   #230	-> 2907
/*    */     //   #231	-> 2915
/*    */     //   #232	-> 2963
/*    */     //   #233	-> 2974
/*    */     //   #234	-> 2979
/*    */     //   #236	-> 2987
/*    */     //   #237	-> 2990
/*    */     //   #238	-> 3001
/*    */     //   #239	-> 3007
/*    */     //   #240	-> 3016
/*    */     //   #241	-> 3019
/*    */     //   #243	-> 3022
/*    */     //   #244	-> 3039
/*    */     //   #245	-> 3085
/*    */     //   #246	-> 3103
/*    */     //   #249	-> 3106
/*    */     //   #250	-> 3115
/*    */     //   #251	-> 3120
/*    */     //   #252	-> 3152
/*    */     //   #253	-> 3172
/*    */     //   #254	-> 3176
/*    */     //   #256	-> 3179
/*    */     //   #257	-> 3188
/*    */     //   #258	-> 3193
/*    */     //   #259	-> 3203
/*    */     //   #261	-> 3206
/*    */     //   #262	-> 3215
/*    */     //   #264	-> 3218
/*    */     //   #265	-> 3250
/*    */     //   #266	-> 3270
/*    */     //   #267	-> 3274
/*    */     //   #269	-> 3277
/*    */     //   #270	-> 3309
/*    */     //   #272	-> 3315
/*    */     //   #273	-> 3324
/*    */     //   #274	-> 3329
/*    */     //   #275	-> 3361
/*    */     //   #276	-> 3381
/*    */     //   #277	-> 3385
/*    */     //   #279	-> 3388
/*    */     //   #280	-> 3397
/*    */     //   #281	-> 3402
/*    */     //   #282	-> 3407
/*    */     //   #284	-> 3410
/*    */     //   #285	-> 3419
/*    */     //   #287	-> 3422
/*    */     //   #288	-> 3454
/*    */     //   #289	-> 3474
/*    */     //   #290	-> 3478
/*    */     //   #292	-> 3481
/*    */     //   #293	-> 3523
/*    */     //   #295	-> 3529
/*    */     //   #296	-> 3538
/*    */     //   #297	-> 3543
/*    */     //   #298	-> 3548
/*    */     //   #300	-> 3551
/*    */     //   #301	-> 3564
/*    */     //   #303	-> 3567
/*    */     //   #304	-> 3599
/*    */     //   #305	-> 3612
/*    */     //   #237	-> 3618
/*    */     //   #315	-> 3624
/*    */     //   #316	-> 3631
/*    */     //   #317	-> 3652
/*    */     //   #318	-> 3678
/*    */     //   #319	-> 3706
/*    */     //   #320	-> 3732
/*    */     //   #322	-> 3763
/*    */     //   #325	-> 3772
/*    */     //   #327	-> 3778
/*    */     //   #329	-> 3787
/*    */     //   #330	-> 3791
/*    */     //   #331	-> 3806
/*    */     //   #332	-> 3822
/*    */     //   #333	-> 3833
/*    */     //   #334	-> 3848
/*    */     //   #336	-> 3859
/*    */     //   #340	-> 3862
/*    */     //   #341	-> 3873
/*    */     //   #342	-> 3882
/*    */     //   #344	-> 3894
/*    */     //   #345	-> 3903
/*    */     //   #350	-> 3915
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   128	33	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   246	15	31	_datEntSetL	Lnet/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity;
/*    */     //   276	15	31	_datEntSetL	Lnet/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity;
/*    */     //   295	102	31	_ent	Lnet/minecraft/world/entity/Entity;
/*    */     //   412	9	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   436	15	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   466	15	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   513	8	32	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   496	30	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   82	468	30	_datEntL2	Lnet/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity;
/*    */     //   652	33	31	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   703	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*    */     //   853	22	32	_entity	Lnet/minecraft/world/entity/Mob;
/*    */     //   868	7	33	_ent	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   890	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*    */     //   930	11	31	_livEnt33	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   999	34	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1048	34	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   964	121	32	_datEntL35	Lnet/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity;
/*    */     //   1100	44	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1159	11	31	_livEnt39	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1185	33	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1233	17	31	_livEnt41	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1265	39	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1354	32	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1422	103	33	_ent	Lnet/minecraft/world/entity/Entity;
/*    */     //   1401	124	32	_livEnt45	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1319	206	31	_datEntL43	Lnet/mcreator/jujutsucraft/entity/GojoSatoruEntity;
/*    */     //   1570	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*    */     //   1600	22	32	_entity	Lnet/minecraft/world/entity/Mob;
/*    */     //   1615	7	33	_ent	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1637	8	32	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1675	8	31	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1829	11	31	_entGetArmor	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1874	27	33	_player	Lnet/minecraft/world/entity/player/Player;
/*    */     //   1916	11	34	_living	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1859	68	32	_entity	Lnet/minecraft/world/entity/Entity;
/*    */     //   1946	40	33	_player	Lnet/minecraft/world/entity/player/Player;
/*    */     //   2001	24	34	_living	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1931	94	32	_entity	Lnet/minecraft/world/entity/Entity;
/*    */     //   2044	40	33	_player	Lnet/minecraft/world/entity/player/Player;
/*    */     //   2099	24	34	_living	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   2029	94	32	_entity	Lnet/minecraft/world/entity/Entity;
/*    */     //   2150	8	32	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   2175	8	31	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   2212	20	31	_datEntL71	Lnet/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity;
/*    */     //   2313	32	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   2376	20	31	_datEntL76	Lnet/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity;
/*    */     //   2452	17	33	_livEnt78	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   2484	37	34	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   2420	111	32	_livEnt77	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   2593	23	31	_datEntL81	Lnet/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity;
/*    */     //   2676	23	32	_datEntL84	Lnet/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity;
/*    */     //   2779	32	33	_datEntL88	Lnet/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity;
/*    */     //   2882	20	34	_datEntL91	Lnet/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity;
/*    */     //   2943	20	35	_datEntL93	Lnet/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity;
/*    */     //   3062	23	37	_datEntL96	Lnet/mcreator/jujutsucraft/entity/GojoSatoruSchoolDaysEntity;
/*    */     //   3135	37	37	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   3233	37	37	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   3292	20	37	_livEnt99	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   3344	37	37	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   3437	37	37	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   3506	20	37	_livEnt102	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   3582	33	37	_livEnt103	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   2993	631	36	index0	I
/*    */     //   3667	39	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   3721	39	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   3806	27	32	_player	Lnet/minecraft/world/entity/player/Player;
/*    */     //   3848	11	33	_living	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   3791	68	31	_entity	Lnet/minecraft/world/entity/Entity;
/*    */     //   0	3916	0	world	Lnet/minecraft/world/level/LevelAccessor;
/*    */     //   0	3916	1	x	D
/*    */     //   0	3916	3	y	D
/*    */     //   0	3916	5	z	D
/*    */     //   0	3916	7	entity	Lnet/minecraft/world/entity/Entity;
/*    */     //   9	3907	8	adult	Z
/*    */     //   12	3904	9	defense	Z
/*    */     //   15	3901	10	domain	Z
/*    */     //   18	3898	11	simple	Z
/*    */     //   21	3895	12	purple	Z
/*    */     //   24	3892	13	red	Z
/*    */     //   27	3889	14	target_sukuna	Z
/*    */     //   30	3886	15	target_entity	Lnet/minecraft/world/entity/Entity;
/*    */     //   33	3883	16	rnd	D
/*    */     //   36	3880	18	strlv	D
/*    */     //   39	3877	20	tick	D
/*    */     //   42	3874	22	health	D
/*    */     //   45	3871	24	z_pos	D
/*    */     //   48	3868	26	num1	D
/*    */     //   51	3865	28	distance	D
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AIGojoSchoolDaysProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */