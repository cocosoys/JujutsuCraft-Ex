/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import java.util.Comparator;
/*    */ import net.mcreator.jujutsucraft.entity.MeiMeiEntity;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class AICrowProcedure {
/*    */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*    */     // Byte code:
/*    */     //   0: aload #7
/*    */     //   2: ifnonnull -> 6
/*    */     //   5: return
/*    */     //   6: dconst_0
/*    */     //   7: dstore #8
/*    */     //   9: dconst_0
/*    */     //   10: dstore #10
/*    */     //   12: dconst_0
/*    */     //   13: dstore #12
/*    */     //   15: dconst_0
/*    */     //   16: dstore #14
/*    */     //   18: dconst_0
/*    */     //   19: dstore #16
/*    */     //   21: dconst_0
/*    */     //   22: dstore #18
/*    */     //   24: dconst_0
/*    */     //   25: dstore #20
/*    */     //   27: iconst_0
/*    */     //   28: istore #22
/*    */     //   30: aconst_null
/*    */     //   31: astore #23
/*    */     //   33: aload #7
/*    */     //   35: invokevirtual m_6084_ : ()Z
/*    */     //   38: ifeq -> 3697
/*    */     //   41: aload #7
/*    */     //   43: instanceof net/mcreator/jujutsucraft/entity/CrowEntity
/*    */     //   46: ifeq -> 218
/*    */     //   49: aload #7
/*    */     //   51: checkcast net/mcreator/jujutsucraft/entity/CrowEntity
/*    */     //   54: astore #24
/*    */     //   56: aload #24
/*    */     //   58: invokevirtual m_20088_ : ()Lnet/minecraft/network/syncher/SynchedEntityData;
/*    */     //   61: getstatic net/mcreator/jujutsucraft/entity/CrowEntity.DATA_object : Lnet/minecraft/network/syncher/EntityDataAccessor;
/*    */     //   64: invokevirtual m_135370_ : (Lnet/minecraft/network/syncher/EntityDataAccessor;)Ljava/lang/Object;
/*    */     //   67: checkcast java/lang/Boolean
/*    */     //   70: invokevirtual booleanValue : ()Z
/*    */     //   73: ifeq -> 218
/*    */     //   76: aload #7
/*    */     //   78: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   81: ldc 'cnt_life'
/*    */     //   83: aload #7
/*    */     //   85: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   88: ldc 'cnt_life'
/*    */     //   90: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   93: dconst_1
/*    */     //   94: dadd
/*    */     //   95: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   98: aload #7
/*    */     //   100: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   103: ldc 'cnt_life'
/*    */     //   105: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   108: ldc2_w 160.0
/*    */     //   111: dcmpl
/*    */     //   112: ifle -> 131
/*    */     //   115: aload #7
/*    */     //   117: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   120: invokevirtual m_5776_ : ()Z
/*    */     //   123: ifne -> 131
/*    */     //   126: aload #7
/*    */     //   128: invokevirtual m_146870_ : ()V
/*    */     //   131: aload #7
/*    */     //   133: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   136: ifeq -> 163
/*    */     //   139: aload #7
/*    */     //   141: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   144: astore #25
/*    */     //   146: aload #25
/*    */     //   148: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   151: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   154: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   157: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   160: ifne -> 218
/*    */     //   163: aload #7
/*    */     //   165: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   168: ldc 'cnt_life2'
/*    */     //   170: aload #7
/*    */     //   172: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   175: ldc 'cnt_life2'
/*    */     //   177: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   180: dconst_1
/*    */     //   181: dadd
/*    */     //   182: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   185: aload #7
/*    */     //   187: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   190: ldc 'cnt_life2'
/*    */     //   192: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   195: ldc2_w 40.0
/*    */     //   198: dcmpl
/*    */     //   199: ifle -> 218
/*    */     //   202: aload #7
/*    */     //   204: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   207: invokevirtual m_5776_ : ()Z
/*    */     //   210: ifne -> 218
/*    */     //   213: aload #7
/*    */     //   215: invokevirtual m_146870_ : ()V
/*    */     //   218: aload #7
/*    */     //   220: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   223: ldc 'NameRanged_ranged'
/*    */     //   225: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   228: dconst_0
/*    */     //   229: dcmpl
/*    */     //   230: ifne -> 1330
/*    */     //   233: aload_0
/*    */     //   234: dload_1
/*    */     //   235: dload_3
/*    */     //   236: dload #5
/*    */     //   238: aload #7
/*    */     //   240: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
/*    */     //   243: aload #7
/*    */     //   245: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   248: ldc 'cnt_x'
/*    */     //   250: aload #7
/*    */     //   252: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   255: ldc 'cnt_x'
/*    */     //   257: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   260: dconst_1
/*    */     //   261: dadd
/*    */     //   262: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   265: aload #7
/*    */     //   267: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   270: ldc 'cnt_x'
/*    */     //   272: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   275: ldc2_w 20.0
/*    */     //   278: dcmpl
/*    */     //   279: ifle -> 3697
/*    */     //   282: aload #7
/*    */     //   284: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   287: ldc 'cnt_x'
/*    */     //   289: dconst_0
/*    */     //   290: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   293: iconst_0
/*    */     //   294: istore #22
/*    */     //   296: aload #7
/*    */     //   298: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   301: ldc 'OWNER_UUID'
/*    */     //   303: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   306: invokevirtual isEmpty : ()Z
/*    */     //   309: ifne -> 548
/*    */     //   312: aload_0
/*    */     //   313: aload #7
/*    */     //   315: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   318: ldc 'OWNER_UUID'
/*    */     //   320: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   323: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
/*    */     //   326: astore #23
/*    */     //   328: aload #23
/*    */     //   330: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   333: ifeq -> 548
/*    */     //   336: aload #7
/*    */     //   338: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   341: ldc 'FOLLOW_ID'
/*    */     //   343: aload #7
/*    */     //   345: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   348: ldc 'OWNER_UUID'
/*    */     //   350: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   353: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
/*    */     //   356: invokestatic random : ()D
/*    */     //   359: ldc2_w 0.25
/*    */     //   362: dcmpg
/*    */     //   363: ifge -> 548
/*    */     //   366: aload #23
/*    */     //   368: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   371: ldc 'NameRanged'
/*    */     //   373: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   376: dconst_0
/*    */     //   377: dcmpl
/*    */     //   378: ifne -> 394
/*    */     //   381: aload #7
/*    */     //   383: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   386: ldc 'NameRanged'
/*    */     //   388: invokestatic random : ()D
/*    */     //   391: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   394: aload #7
/*    */     //   396: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   399: ldc 'NameRanged_ranged'
/*    */     //   401: aload #23
/*    */     //   403: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   406: ldc 'NameRanged'
/*    */     //   408: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   411: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   414: aload #7
/*    */     //   416: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   419: ifeq -> 501
/*    */     //   422: aload #7
/*    */     //   424: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   427: astore #24
/*    */     //   429: aload #24
/*    */     //   431: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   434: invokevirtual m_5776_ : ()Z
/*    */     //   437: ifne -> 501
/*    */     //   440: aload #24
/*    */     //   442: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   445: dup
/*    */     //   446: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   449: ldc 2147483647
/*    */     //   451: aload #23
/*    */     //   453: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   456: ifeq -> 491
/*    */     //   459: aload #23
/*    */     //   461: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   464: astore #25
/*    */     //   466: aload #25
/*    */     //   468: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   471: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   474: ifeq -> 491
/*    */     //   477: aload #25
/*    */     //   479: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   482: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   485: invokevirtual m_19564_ : ()I
/*    */     //   488: goto -> 492
/*    */     //   491: iconst_0
/*    */     //   492: iconst_0
/*    */     //   493: iconst_0
/*    */     //   494: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   497: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   500: pop
/*    */     //   501: aload #7
/*    */     //   503: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   506: ifeq -> 548
/*    */     //   509: aload #7
/*    */     //   511: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   514: astore #24
/*    */     //   516: aload #24
/*    */     //   518: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   521: invokevirtual m_5776_ : ()Z
/*    */     //   524: ifne -> 548
/*    */     //   527: aload #24
/*    */     //   529: new net/minecraft/world/effect/MobEffectInstance
/*    */     //   532: dup
/*    */     //   533: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
/*    */     //   536: ldc 2147483647
/*    */     //   538: iconst_5
/*    */     //   539: iconst_0
/*    */     //   540: iconst_0
/*    */     //   541: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*    */     //   544: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*    */     //   547: pop
/*    */     //   548: aload #7
/*    */     //   550: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   553: ldc 'FOLLOW_ID'
/*    */     //   555: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   558: invokevirtual isEmpty : ()Z
/*    */     //   561: ifeq -> 805
/*    */     //   564: aload #7
/*    */     //   566: instanceof net/minecraft/world/entity/TamableAnimal
/*    */     //   569: ifeq -> 657
/*    */     //   572: aload #7
/*    */     //   574: checkcast net/minecraft/world/entity/TamableAnimal
/*    */     //   577: astore #24
/*    */     //   579: aload #24
/*    */     //   581: invokevirtual m_21824_ : ()Z
/*    */     //   584: ifeq -> 657
/*    */     //   587: aload #7
/*    */     //   589: instanceof net/minecraft/world/entity/TamableAnimal
/*    */     //   592: ifeq -> 610
/*    */     //   595: aload #7
/*    */     //   597: checkcast net/minecraft/world/entity/TamableAnimal
/*    */     //   600: astore #25
/*    */     //   602: aload #25
/*    */     //   604: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   607: goto -> 611
/*    */     //   610: aconst_null
/*    */     //   611: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   614: ifeq -> 657
/*    */     //   617: aload #7
/*    */     //   619: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   622: ldc 'FOLLOW_ID'
/*    */     //   624: aload #7
/*    */     //   626: instanceof net/minecraft/world/entity/TamableAnimal
/*    */     //   629: ifeq -> 647
/*    */     //   632: aload #7
/*    */     //   634: checkcast net/minecraft/world/entity/TamableAnimal
/*    */     //   637: astore #26
/*    */     //   639: aload #26
/*    */     //   641: invokevirtual m_269323_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   644: goto -> 648
/*    */     //   647: aconst_null
/*    */     //   648: invokevirtual m_20149_ : ()Ljava/lang/String;
/*    */     //   651: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
/*    */     //   654: goto -> 869
/*    */     //   657: aload_0
/*    */     //   658: ldc net/mcreator/jujutsucraft/entity/MeiMeiEntity
/*    */     //   660: new net/minecraft/world/phys/Vec3
/*    */     //   663: dup
/*    */     //   664: dload_1
/*    */     //   665: dload_3
/*    */     //   666: dload #5
/*    */     //   668: invokespecial <init> : (DDD)V
/*    */     //   671: ldc2_w 64.0
/*    */     //   674: ldc2_w 64.0
/*    */     //   677: ldc2_w 64.0
/*    */     //   680: invokestatic m_165882_ : (Lnet/minecraft/world/phys/Vec3;DDD)Lnet/minecraft/world/phys/AABB;
/*    */     //   683: <illegal opcode> test : ()Ljava/util/function/Predicate;
/*    */     //   688: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
/*    */     //   693: invokeinterface isEmpty : ()Z
/*    */     //   698: ifne -> 789
/*    */     //   701: aload #7
/*    */     //   703: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   706: ldc 'FOLLOW_ID'
/*    */     //   708: aload_0
/*    */     //   709: ldc net/mcreator/jujutsucraft/entity/MeiMeiEntity
/*    */     //   711: new net/minecraft/world/phys/Vec3
/*    */     //   714: dup
/*    */     //   715: dload_1
/*    */     //   716: dload_3
/*    */     //   717: dload #5
/*    */     //   719: invokespecial <init> : (DDD)V
/*    */     //   722: ldc2_w 64.0
/*    */     //   725: ldc2_w 64.0
/*    */     //   728: ldc2_w 64.0
/*    */     //   731: invokestatic m_165882_ : (Lnet/minecraft/world/phys/Vec3;DDD)Lnet/minecraft/world/phys/AABB;
/*    */     //   734: <illegal opcode> test : ()Ljava/util/function/Predicate;
/*    */     //   739: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
/*    */     //   744: invokeinterface stream : ()Ljava/util/stream/Stream;
/*    */     //   749: new net/mcreator/jujutsucraft/procedures/AICrowProcedure$1
/*    */     //   752: dup
/*    */     //   753: invokespecial <init> : ()V
/*    */     //   756: dload_1
/*    */     //   757: dload_3
/*    */     //   758: dload #5
/*    */     //   760: invokevirtual compareDistOf : (DDD)Ljava/util/Comparator;
/*    */     //   763: invokeinterface sorted : (Ljava/util/Comparator;)Ljava/util/stream/Stream;
/*    */     //   768: invokeinterface findFirst : ()Ljava/util/Optional;
/*    */     //   773: aconst_null
/*    */     //   774: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*    */     //   777: checkcast net/minecraft/world/entity/Entity
/*    */     //   780: invokevirtual m_20149_ : ()Ljava/lang/String;
/*    */     //   783: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
/*    */     //   786: goto -> 869
/*    */     //   789: aload #7
/*    */     //   791: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   794: ldc 'cnt_x'
/*    */     //   796: ldc2_w -80.0
/*    */     //   799: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   802: goto -> 869
/*    */     //   805: aload_0
/*    */     //   806: aload #7
/*    */     //   808: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   811: ldc 'FOLLOW_ID'
/*    */     //   813: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   816: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
/*    */     //   819: astore #23
/*    */     //   821: aload #23
/*    */     //   823: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   826: ifeq -> 856
/*    */     //   829: iconst_1
/*    */     //   830: istore #22
/*    */     //   832: aload #23
/*    */     //   834: invokevirtual m_20185_ : ()D
/*    */     //   837: dstore #10
/*    */     //   839: aload #23
/*    */     //   841: invokevirtual m_20186_ : ()D
/*    */     //   844: dstore #12
/*    */     //   846: aload #23
/*    */     //   848: invokevirtual m_20189_ : ()D
/*    */     //   851: dstore #14
/*    */     //   853: goto -> 869
/*    */     //   856: aload #7
/*    */     //   858: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   861: ldc 'FOLLOW_ID'
/*    */     //   863: ldc_w ''
/*    */     //   866: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
/*    */     //   869: iload #22
/*    */     //   871: ifeq -> 3697
/*    */     //   874: aload #7
/*    */     //   876: invokevirtual m_20185_ : ()D
/*    */     //   879: dload #10
/*    */     //   881: dsub
/*    */     //   882: ldc2_w 2.0
/*    */     //   885: invokestatic pow : (DD)D
/*    */     //   888: aload #7
/*    */     //   890: invokevirtual m_20186_ : ()D
/*    */     //   893: dload #12
/*    */     //   895: dsub
/*    */     //   896: ldc2_w 2.0
/*    */     //   899: invokestatic pow : (DD)D
/*    */     //   902: dadd
/*    */     //   903: aload #7
/*    */     //   905: invokevirtual m_20189_ : ()D
/*    */     //   908: dload #14
/*    */     //   910: dsub
/*    */     //   911: ldc2_w 2.0
/*    */     //   914: invokestatic pow : (DD)D
/*    */     //   917: dadd
/*    */     //   918: invokestatic sqrt : (D)D
/*    */     //   921: dstore #8
/*    */     //   923: dload #8
/*    */     //   925: ldc2_w 24.0
/*    */     //   928: dcmpg
/*    */     //   929: ifge -> 1002
/*    */     //   932: aload #7
/*    */     //   934: instanceof net/minecraft/world/entity/Mob
/*    */     //   937: ifeq -> 999
/*    */     //   940: aload #7
/*    */     //   942: checkcast net/minecraft/world/entity/Mob
/*    */     //   945: astore #24
/*    */     //   947: aload #24
/*    */     //   949: invokevirtual m_21573_ : ()Lnet/minecraft/world/entity/ai/navigation/PathNavigation;
/*    */     //   952: dload #10
/*    */     //   954: invokestatic random : ()D
/*    */     //   957: ldc2_w 0.5
/*    */     //   960: dsub
/*    */     //   961: ldc2_w 16.0
/*    */     //   964: dmul
/*    */     //   965: dadd
/*    */     //   966: dload #12
/*    */     //   968: ldc2_w 8.0
/*    */     //   971: dadd
/*    */     //   972: invokestatic random : ()D
/*    */     //   975: ldc2_w 8.0
/*    */     //   978: dmul
/*    */     //   979: dadd
/*    */     //   980: dload #14
/*    */     //   982: invokestatic random : ()D
/*    */     //   985: ldc2_w 0.5
/*    */     //   988: dsub
/*    */     //   989: ldc2_w 16.0
/*    */     //   992: dmul
/*    */     //   993: dadd
/*    */     //   994: dconst_1
/*    */     //   995: invokevirtual m_26519_ : (DDDD)Z
/*    */     //   998: pop
/*    */     //   999: goto -> 3697
/*    */     //   1002: aload #7
/*    */     //   1004: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1007: ldc_w 'canFly'
/*    */     //   1010: iconst_1
/*    */     //   1011: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*    */     //   1014: dload #10
/*    */     //   1016: invokestatic random : ()D
/*    */     //   1019: ldc2_w 0.5
/*    */     //   1022: dsub
/*    */     //   1023: ldc2_w 16.0
/*    */     //   1026: dmul
/*    */     //   1027: dadd
/*    */     //   1028: dload #12
/*    */     //   1030: ldc2_w 8.0
/*    */     //   1033: dadd
/*    */     //   1034: invokestatic random : ()D
/*    */     //   1037: ldc2_w 8.0
/*    */     //   1040: dmul
/*    */     //   1041: dadd
/*    */     //   1042: dload #14
/*    */     //   1044: invokestatic random : ()D
/*    */     //   1047: ldc2_w 0.5
/*    */     //   1050: dsub
/*    */     //   1051: ldc2_w 16.0
/*    */     //   1054: dmul
/*    */     //   1055: dadd
/*    */     //   1056: aload #7
/*    */     //   1058: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
/*    */     //   1061: aload #7
/*    */     //   1063: new net/minecraft/world/phys/Vec3
/*    */     //   1066: dup
/*    */     //   1067: aload #7
/*    */     //   1069: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1072: ldc_w 'x_power'
/*    */     //   1075: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   1078: ldc2_w 0.25
/*    */     //   1081: dmul
/*    */     //   1082: aload #7
/*    */     //   1084: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1087: ldc_w 'y_power'
/*    */     //   1090: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   1093: ldc2_w 0.25
/*    */     //   1096: dmul
/*    */     //   1097: aload #7
/*    */     //   1099: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1102: ldc_w 'z_power'
/*    */     //   1105: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   1108: ldc2_w 0.25
/*    */     //   1111: dmul
/*    */     //   1112: invokespecial <init> : (DDD)V
/*    */     //   1115: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
/*    */     //   1118: aload #7
/*    */     //   1120: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1123: new net/minecraft/world/level/ClipContext
/*    */     //   1126: dup
/*    */     //   1127: aload #7
/*    */     //   1129: fconst_1
/*    */     //   1130: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   1133: aload #7
/*    */     //   1135: fconst_1
/*    */     //   1136: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   1139: aload #7
/*    */     //   1141: fconst_1
/*    */     //   1142: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   1145: dconst_0
/*    */     //   1146: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
/*    */     //   1149: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
/*    */     //   1152: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
/*    */     //   1155: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
/*    */     //   1158: aload #7
/*    */     //   1160: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   1163: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
/*    */     //   1166: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
/*    */     //   1169: invokevirtual m_123341_ : ()I
/*    */     //   1172: i2d
/*    */     //   1173: aload #7
/*    */     //   1175: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   1178: invokevirtual m_7096_ : ()D
/*    */     //   1181: ldc2_w 10.0
/*    */     //   1184: dmul
/*    */     //   1185: dadd
/*    */     //   1186: aload #7
/*    */     //   1188: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1191: new net/minecraft/world/level/ClipContext
/*    */     //   1194: dup
/*    */     //   1195: aload #7
/*    */     //   1197: fconst_1
/*    */     //   1198: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   1201: aload #7
/*    */     //   1203: fconst_1
/*    */     //   1204: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   1207: aload #7
/*    */     //   1209: fconst_1
/*    */     //   1210: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   1213: dconst_0
/*    */     //   1214: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
/*    */     //   1217: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
/*    */     //   1220: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
/*    */     //   1223: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
/*    */     //   1226: aload #7
/*    */     //   1228: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   1231: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
/*    */     //   1234: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
/*    */     //   1237: invokevirtual m_123342_ : ()I
/*    */     //   1240: i2d
/*    */     //   1241: aload #7
/*    */     //   1243: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   1246: invokevirtual m_7098_ : ()D
/*    */     //   1249: ldc2_w 10.0
/*    */     //   1252: dmul
/*    */     //   1253: dadd
/*    */     //   1254: aload #7
/*    */     //   1256: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1259: new net/minecraft/world/level/ClipContext
/*    */     //   1262: dup
/*    */     //   1263: aload #7
/*    */     //   1265: fconst_1
/*    */     //   1266: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   1269: aload #7
/*    */     //   1271: fconst_1
/*    */     //   1272: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   1275: aload #7
/*    */     //   1277: fconst_1
/*    */     //   1278: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   1281: dconst_0
/*    */     //   1282: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
/*    */     //   1285: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
/*    */     //   1288: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
/*    */     //   1291: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
/*    */     //   1294: aload #7
/*    */     //   1296: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   1299: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
/*    */     //   1302: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
/*    */     //   1305: invokevirtual m_123343_ : ()I
/*    */     //   1308: i2d
/*    */     //   1309: aload #7
/*    */     //   1311: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   1314: invokevirtual m_7094_ : ()D
/*    */     //   1317: ldc2_w 10.0
/*    */     //   1320: dmul
/*    */     //   1321: dadd
/*    */     //   1322: aload #7
/*    */     //   1324: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
/*    */     //   1327: goto -> 3697
/*    */     //   1330: aload #7
/*    */     //   1332: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1335: ldc_w 'skill'
/*    */     //   1338: dconst_1
/*    */     //   1339: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   1342: aload #7
/*    */     //   1344: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1347: ldc_w 'cnt1'
/*    */     //   1350: aload #7
/*    */     //   1352: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1355: ldc_w 'cnt1'
/*    */     //   1358: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   1361: dconst_1
/*    */     //   1362: dadd
/*    */     //   1363: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   1366: iconst_0
/*    */     //   1367: istore #22
/*    */     //   1369: aload #7
/*    */     //   1371: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1374: ldc_w 'cnt1'
/*    */     //   1377: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   1380: ldc2_w 3.0
/*    */     //   1383: dcmpg
/*    */     //   1384: ifge -> 2566
/*    */     //   1387: aload_0
/*    */     //   1388: aload #7
/*    */     //   1390: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)Z
/*    */     //   1393: ifeq -> 2504
/*    */     //   1396: aload_0
/*    */     //   1397: aload #7
/*    */     //   1399: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1402: ldc 'OWNER_UUID'
/*    */     //   1404: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*    */     //   1407: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
/*    */     //   1410: astore #23
/*    */     //   1412: aload #7
/*    */     //   1414: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1417: ldc 'NameRanged_ranged'
/*    */     //   1419: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   1422: aload #23
/*    */     //   1424: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1427: ldc 'NameRanged'
/*    */     //   1429: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   1432: dcmpl
/*    */     //   1433: ifne -> 2504
/*    */     //   1436: iconst_1
/*    */     //   1437: istore #22
/*    */     //   1439: aload #23
/*    */     //   1441: instanceof net/minecraft/world/entity/Mob
/*    */     //   1444: ifeq -> 1462
/*    */     //   1447: aload #23
/*    */     //   1449: checkcast net/minecraft/world/entity/Mob
/*    */     //   1452: astore #24
/*    */     //   1454: aload #24
/*    */     //   1456: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1459: goto -> 1463
/*    */     //   1462: aconst_null
/*    */     //   1463: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   1466: ifeq -> 1895
/*    */     //   1469: aload #7
/*    */     //   1471: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1474: ldc_w 'x_pos'
/*    */     //   1477: aload #23
/*    */     //   1479: instanceof net/minecraft/world/entity/Mob
/*    */     //   1482: ifeq -> 1500
/*    */     //   1485: aload #23
/*    */     //   1487: checkcast net/minecraft/world/entity/Mob
/*    */     //   1490: astore #25
/*    */     //   1492: aload #25
/*    */     //   1494: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1497: goto -> 1501
/*    */     //   1500: aconst_null
/*    */     //   1501: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1504: new net/minecraft/world/level/ClipContext
/*    */     //   1507: dup
/*    */     //   1508: aload #23
/*    */     //   1510: instanceof net/minecraft/world/entity/Mob
/*    */     //   1513: ifeq -> 1531
/*    */     //   1516: aload #23
/*    */     //   1518: checkcast net/minecraft/world/entity/Mob
/*    */     //   1521: astore #25
/*    */     //   1523: aload #25
/*    */     //   1525: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1528: goto -> 1532
/*    */     //   1531: aconst_null
/*    */     //   1532: fconst_1
/*    */     //   1533: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   1536: aload #23
/*    */     //   1538: instanceof net/minecraft/world/entity/Mob
/*    */     //   1541: ifeq -> 1559
/*    */     //   1544: aload #23
/*    */     //   1546: checkcast net/minecraft/world/entity/Mob
/*    */     //   1549: astore #25
/*    */     //   1551: aload #25
/*    */     //   1553: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1556: goto -> 1560
/*    */     //   1559: aconst_null
/*    */     //   1560: fconst_1
/*    */     //   1561: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   1564: aload #23
/*    */     //   1566: instanceof net/minecraft/world/entity/Mob
/*    */     //   1569: ifeq -> 1587
/*    */     //   1572: aload #23
/*    */     //   1574: checkcast net/minecraft/world/entity/Mob
/*    */     //   1577: astore #25
/*    */     //   1579: aload #25
/*    */     //   1581: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1584: goto -> 1588
/*    */     //   1587: aconst_null
/*    */     //   1588: fconst_1
/*    */     //   1589: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   1592: dconst_0
/*    */     //   1593: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
/*    */     //   1596: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
/*    */     //   1599: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
/*    */     //   1602: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
/*    */     //   1605: aload #23
/*    */     //   1607: instanceof net/minecraft/world/entity/Mob
/*    */     //   1610: ifeq -> 1628
/*    */     //   1613: aload #23
/*    */     //   1615: checkcast net/minecraft/world/entity/Mob
/*    */     //   1618: astore #25
/*    */     //   1620: aload #25
/*    */     //   1622: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1625: goto -> 1629
/*    */     //   1628: aconst_null
/*    */     //   1629: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   1632: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
/*    */     //   1635: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
/*    */     //   1638: invokevirtual m_123341_ : ()I
/*    */     //   1641: i2d
/*    */     //   1642: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   1645: aload #7
/*    */     //   1647: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1650: ldc_w 'y_pos'
/*    */     //   1653: aload #23
/*    */     //   1655: instanceof net/minecraft/world/entity/Mob
/*    */     //   1658: ifeq -> 1676
/*    */     //   1661: aload #23
/*    */     //   1663: checkcast net/minecraft/world/entity/Mob
/*    */     //   1666: astore #26
/*    */     //   1668: aload #26
/*    */     //   1670: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1673: goto -> 1677
/*    */     //   1676: aconst_null
/*    */     //   1677: invokevirtual m_20186_ : ()D
/*    */     //   1680: aload #23
/*    */     //   1682: instanceof net/minecraft/world/entity/Mob
/*    */     //   1685: ifeq -> 1703
/*    */     //   1688: aload #23
/*    */     //   1690: checkcast net/minecraft/world/entity/Mob
/*    */     //   1693: astore #25
/*    */     //   1695: aload #25
/*    */     //   1697: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1700: goto -> 1704
/*    */     //   1703: aconst_null
/*    */     //   1704: invokevirtual m_20206_ : ()F
/*    */     //   1707: f2d
/*    */     //   1708: ldc2_w 0.5
/*    */     //   1711: dmul
/*    */     //   1712: dadd
/*    */     //   1713: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   1716: aload #7
/*    */     //   1718: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   1721: ldc_w 'z_pos'
/*    */     //   1724: aload #23
/*    */     //   1726: instanceof net/minecraft/world/entity/Mob
/*    */     //   1729: ifeq -> 1747
/*    */     //   1732: aload #23
/*    */     //   1734: checkcast net/minecraft/world/entity/Mob
/*    */     //   1737: astore #25
/*    */     //   1739: aload #25
/*    */     //   1741: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1744: goto -> 1748
/*    */     //   1747: aconst_null
/*    */     //   1748: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1751: new net/minecraft/world/level/ClipContext
/*    */     //   1754: dup
/*    */     //   1755: aload #23
/*    */     //   1757: instanceof net/minecraft/world/entity/Mob
/*    */     //   1760: ifeq -> 1778
/*    */     //   1763: aload #23
/*    */     //   1765: checkcast net/minecraft/world/entity/Mob
/*    */     //   1768: astore #25
/*    */     //   1770: aload #25
/*    */     //   1772: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1775: goto -> 1779
/*    */     //   1778: aconst_null
/*    */     //   1779: fconst_1
/*    */     //   1780: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   1783: aload #23
/*    */     //   1785: instanceof net/minecraft/world/entity/Mob
/*    */     //   1788: ifeq -> 1806
/*    */     //   1791: aload #23
/*    */     //   1793: checkcast net/minecraft/world/entity/Mob
/*    */     //   1796: astore #25
/*    */     //   1798: aload #25
/*    */     //   1800: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1803: goto -> 1807
/*    */     //   1806: aconst_null
/*    */     //   1807: fconst_1
/*    */     //   1808: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   1811: aload #23
/*    */     //   1813: instanceof net/minecraft/world/entity/Mob
/*    */     //   1816: ifeq -> 1834
/*    */     //   1819: aload #23
/*    */     //   1821: checkcast net/minecraft/world/entity/Mob
/*    */     //   1824: astore #25
/*    */     //   1826: aload #25
/*    */     //   1828: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1831: goto -> 1835
/*    */     //   1834: aconst_null
/*    */     //   1835: fconst_1
/*    */     //   1836: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   1839: dconst_0
/*    */     //   1840: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
/*    */     //   1843: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
/*    */     //   1846: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
/*    */     //   1849: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
/*    */     //   1852: aload #23
/*    */     //   1854: instanceof net/minecraft/world/entity/Mob
/*    */     //   1857: ifeq -> 1875
/*    */     //   1860: aload #23
/*    */     //   1862: checkcast net/minecraft/world/entity/Mob
/*    */     //   1865: astore #25
/*    */     //   1867: aload #25
/*    */     //   1869: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   1872: goto -> 1876
/*    */     //   1875: aconst_null
/*    */     //   1876: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   1879: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
/*    */     //   1882: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
/*    */     //   1885: invokevirtual m_123343_ : ()I
/*    */     //   1888: i2d
/*    */     //   1889: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   1892: goto -> 2504
/*    */     //   1895: aload #23
/*    */     //   1897: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1900: new net/minecraft/world/level/ClipContext
/*    */     //   1903: dup
/*    */     //   1904: aload #23
/*    */     //   1906: fconst_1
/*    */     //   1907: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   1910: aload #23
/*    */     //   1912: fconst_1
/*    */     //   1913: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   1916: aload #23
/*    */     //   1918: fconst_1
/*    */     //   1919: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   1922: ldc2_w 64.0
/*    */     //   1925: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
/*    */     //   1928: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
/*    */     //   1931: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
/*    */     //   1934: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
/*    */     //   1937: aload #23
/*    */     //   1939: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   1942: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
/*    */     //   1945: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
/*    */     //   1948: invokevirtual m_123341_ : ()I
/*    */     //   1951: i2d
/*    */     //   1952: dstore #10
/*    */     //   1954: aload #23
/*    */     //   1956: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   1959: new net/minecraft/world/level/ClipContext
/*    */     //   1962: dup
/*    */     //   1963: aload #23
/*    */     //   1965: fconst_1
/*    */     //   1966: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   1969: aload #23
/*    */     //   1971: fconst_1
/*    */     //   1972: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   1975: aload #23
/*    */     //   1977: fconst_1
/*    */     //   1978: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   1981: ldc2_w 64.0
/*    */     //   1984: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
/*    */     //   1987: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
/*    */     //   1990: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
/*    */     //   1993: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
/*    */     //   1996: aload #23
/*    */     //   1998: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   2001: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
/*    */     //   2004: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
/*    */     //   2007: invokevirtual m_123342_ : ()I
/*    */     //   2010: i2d
/*    */     //   2011: dstore #12
/*    */     //   2013: aload #23
/*    */     //   2015: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   2018: new net/minecraft/world/level/ClipContext
/*    */     //   2021: dup
/*    */     //   2022: aload #23
/*    */     //   2024: fconst_1
/*    */     //   2025: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   2028: aload #23
/*    */     //   2030: fconst_1
/*    */     //   2031: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   2034: aload #23
/*    */     //   2036: fconst_1
/*    */     //   2037: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   2040: ldc2_w 64.0
/*    */     //   2043: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
/*    */     //   2046: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
/*    */     //   2049: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
/*    */     //   2052: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
/*    */     //   2055: aload #23
/*    */     //   2057: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   2060: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
/*    */     //   2063: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
/*    */     //   2066: invokevirtual m_123343_ : ()I
/*    */     //   2069: i2d
/*    */     //   2070: dstore #14
/*    */     //   2072: aload #7
/*    */     //   2074: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   2077: ldc_w 'x_pos'
/*    */     //   2080: dload #10
/*    */     //   2082: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   2085: aload #7
/*    */     //   2087: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   2090: ldc_w 'y_pos'
/*    */     //   2093: dload #12
/*    */     //   2095: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   2098: aload #7
/*    */     //   2100: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   2103: ldc_w 'z_pos'
/*    */     //   2106: dload #14
/*    */     //   2108: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   2111: ldc2_w 8.0
/*    */     //   2114: dstore #8
/*    */     //   2116: iconst_0
/*    */     //   2117: istore #22
/*    */     //   2119: iconst_0
/*    */     //   2120: istore #25
/*    */     //   2122: iload #25
/*    */     //   2124: bipush #8
/*    */     //   2126: if_icmpge -> 2504
/*    */     //   2129: new net/minecraft/world/phys/Vec3
/*    */     //   2132: dup
/*    */     //   2133: aload #23
/*    */     //   2135: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   2138: new net/minecraft/world/level/ClipContext
/*    */     //   2141: dup
/*    */     //   2142: aload #23
/*    */     //   2144: fconst_1
/*    */     //   2145: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   2148: aload #23
/*    */     //   2150: fconst_1
/*    */     //   2151: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   2154: aload #23
/*    */     //   2156: fconst_1
/*    */     //   2157: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   2160: dload #8
/*    */     //   2162: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
/*    */     //   2165: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
/*    */     //   2168: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
/*    */     //   2171: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
/*    */     //   2174: aload #23
/*    */     //   2176: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   2179: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
/*    */     //   2182: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
/*    */     //   2185: invokevirtual m_123341_ : ()I
/*    */     //   2188: i2d
/*    */     //   2189: aload #23
/*    */     //   2191: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   2194: new net/minecraft/world/level/ClipContext
/*    */     //   2197: dup
/*    */     //   2198: aload #23
/*    */     //   2200: fconst_1
/*    */     //   2201: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   2204: aload #23
/*    */     //   2206: fconst_1
/*    */     //   2207: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   2210: aload #23
/*    */     //   2212: fconst_1
/*    */     //   2213: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   2216: dload #8
/*    */     //   2218: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
/*    */     //   2221: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
/*    */     //   2224: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
/*    */     //   2227: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
/*    */     //   2230: aload #23
/*    */     //   2232: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   2235: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
/*    */     //   2238: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
/*    */     //   2241: invokevirtual m_123342_ : ()I
/*    */     //   2244: i2d
/*    */     //   2245: aload #23
/*    */     //   2247: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   2250: new net/minecraft/world/level/ClipContext
/*    */     //   2253: dup
/*    */     //   2254: aload #23
/*    */     //   2256: fconst_1
/*    */     //   2257: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   2260: aload #23
/*    */     //   2262: fconst_1
/*    */     //   2263: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   2266: aload #23
/*    */     //   2268: fconst_1
/*    */     //   2269: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   2272: dload #8
/*    */     //   2274: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
/*    */     //   2277: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
/*    */     //   2280: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
/*    */     //   2283: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
/*    */     //   2286: aload #23
/*    */     //   2288: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   2291: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
/*    */     //   2294: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
/*    */     //   2297: invokevirtual m_123343_ : ()I
/*    */     //   2300: i2d
/*    */     //   2301: invokespecial <init> : (DDD)V
/*    */     //   2304: astore #26
/*    */     //   2306: aload_0
/*    */     //   2307: ldc net/minecraft/world/entity/Entity
/*    */     //   2309: new net/minecraft/world/phys/AABB
/*    */     //   2312: dup
/*    */     //   2313: aload #26
/*    */     //   2315: aload #26
/*    */     //   2317: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
/*    */     //   2320: ldc2_w 8.0
/*    */     //   2323: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
/*    */     //   2326: <illegal opcode> test : ()Ljava/util/function/Predicate;
/*    */     //   2331: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
/*    */     //   2336: astore #27
/*    */     //   2338: aload #27
/*    */     //   2340: invokeinterface iterator : ()Ljava/util/Iterator;
/*    */     //   2345: astore #28
/*    */     //   2347: aload #28
/*    */     //   2349: invokeinterface hasNext : ()Z
/*    */     //   2354: ifeq -> 2482
/*    */     //   2357: aload #28
/*    */     //   2359: invokeinterface next : ()Ljava/lang/Object;
/*    */     //   2364: checkcast net/minecraft/world/entity/Entity
/*    */     //   2367: astore #29
/*    */     //   2369: aload #7
/*    */     //   2371: aload #29
/*    */     //   2373: if_acmpeq -> 2479
/*    */     //   2376: aload_0
/*    */     //   2377: aload #7
/*    */     //   2379: aload #29
/*    */     //   2381: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
/*    */     //   2384: ifeq -> 2479
/*    */     //   2387: aload #29
/*    */     //   2389: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
/*    */     //   2392: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   2395: new net/minecraft/resources/ResourceLocation
/*    */     //   2398: dup
/*    */     //   2399: ldc_w 'forge:ranged_ammo'
/*    */     //   2402: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   2405: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*    */     //   2408: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
/*    */     //   2411: ifne -> 2479
/*    */     //   2414: iconst_1
/*    */     //   2415: istore #22
/*    */     //   2417: aload #7
/*    */     //   2419: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   2422: ldc_w 'x_pos'
/*    */     //   2425: aload #29
/*    */     //   2427: invokevirtual m_20185_ : ()D
/*    */     //   2430: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   2433: aload #7
/*    */     //   2435: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   2438: ldc_w 'y_pos'
/*    */     //   2441: aload #29
/*    */     //   2443: invokevirtual m_20186_ : ()D
/*    */     //   2446: aload #29
/*    */     //   2448: invokevirtual m_20206_ : ()F
/*    */     //   2451: f2d
/*    */     //   2452: ldc2_w 0.5
/*    */     //   2455: dmul
/*    */     //   2456: dadd
/*    */     //   2457: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   2460: aload #7
/*    */     //   2462: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   2465: ldc_w 'z_pos'
/*    */     //   2468: aload #29
/*    */     //   2470: invokevirtual m_20189_ : ()D
/*    */     //   2473: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   2476: goto -> 2482
/*    */     //   2479: goto -> 2347
/*    */     //   2482: dload #8
/*    */     //   2484: ldc2_w 8.0
/*    */     //   2487: dadd
/*    */     //   2488: dstore #8
/*    */     //   2490: iload #22
/*    */     //   2492: ifeq -> 2498
/*    */     //   2495: goto -> 2504
/*    */     //   2498: iinc #25, 1
/*    */     //   2501: goto -> 2122
/*    */     //   2504: aload #7
/*    */     //   2506: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   2509: ldc_w 'x_pos'
/*    */     //   2512: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   2515: dstore #10
/*    */     //   2517: aload #7
/*    */     //   2519: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   2522: ldc_w 'y_pos'
/*    */     //   2525: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   2528: dstore #12
/*    */     //   2530: aload #7
/*    */     //   2532: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   2535: ldc_w 'z_pos'
/*    */     //   2538: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   2541: dstore #14
/*    */     //   2543: aload #7
/*    */     //   2545: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   2548: ldc_w 'canFly'
/*    */     //   2551: iconst_1
/*    */     //   2552: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*    */     //   2555: dload #10
/*    */     //   2557: dload #12
/*    */     //   2559: dload #14
/*    */     //   2561: aload #7
/*    */     //   2563: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
/*    */     //   2566: aload #7
/*    */     //   2568: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   2571: ldc_w 'cnt1'
/*    */     //   2574: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   2577: dconst_1
/*    */     //   2578: dcmpl
/*    */     //   2579: ifne -> 2815
/*    */     //   2582: aload #7
/*    */     //   2584: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   2587: ldc_w 'x_power'
/*    */     //   2590: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   2593: ldc2_w 2.0
/*    */     //   2596: dmul
/*    */     //   2597: dstore #16
/*    */     //   2599: aload #7
/*    */     //   2601: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   2604: ldc_w 'y_power'
/*    */     //   2607: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   2610: ldc2_w 2.0
/*    */     //   2613: dmul
/*    */     //   2614: dstore #18
/*    */     //   2616: aload #7
/*    */     //   2618: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   2621: ldc_w 'z_power'
/*    */     //   2624: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   2627: ldc2_w 2.0
/*    */     //   2630: dmul
/*    */     //   2631: dstore #20
/*    */     //   2633: aload #7
/*    */     //   2635: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   2638: ldc_w 'old_x'
/*    */     //   2641: dload_1
/*    */     //   2642: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   2645: aload #7
/*    */     //   2647: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   2650: ldc_w 'old_y'
/*    */     //   2653: dload_3
/*    */     //   2654: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   2657: aload #7
/*    */     //   2659: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   2662: ldc_w 'old_z'
/*    */     //   2665: dload #5
/*    */     //   2667: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   2670: aload_0
/*    */     //   2671: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   2674: ifeq -> 2709
/*    */     //   2677: aload_0
/*    */     //   2678: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   2681: astore #24
/*    */     //   2683: aload #24
/*    */     //   2685: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
/*    */     //   2688: dload_1
/*    */     //   2689: dload_3
/*    */     //   2690: dload #5
/*    */     //   2692: iconst_5
/*    */     //   2693: ldc2_w 0.1
/*    */     //   2696: ldc2_w 0.1
/*    */     //   2699: ldc2_w 0.1
/*    */     //   2702: ldc2_w 0.4
/*    */     //   2705: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
/*    */     //   2708: pop
/*    */     //   2709: aload_0
/*    */     //   2710: instanceof net/minecraft/world/level/Level
/*    */     //   2713: ifeq -> 2812
/*    */     //   2716: aload_0
/*    */     //   2717: checkcast net/minecraft/world/level/Level
/*    */     //   2720: astore #24
/*    */     //   2722: aload #24
/*    */     //   2724: invokevirtual m_5776_ : ()Z
/*    */     //   2727: ifne -> 2774
/*    */     //   2730: aload #24
/*    */     //   2732: aconst_null
/*    */     //   2733: dload_1
/*    */     //   2734: dload_3
/*    */     //   2735: dload #5
/*    */     //   2737: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*    */     //   2740: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*    */     //   2743: new net/minecraft/resources/ResourceLocation
/*    */     //   2746: dup
/*    */     //   2747: ldc_w 'entity.bat.takeoff'
/*    */     //   2750: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   2753: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*    */     //   2758: checkcast net/minecraft/sounds/SoundEvent
/*    */     //   2761: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*    */     //   2764: ldc_w 3.0
/*    */     //   2767: fconst_1
/*    */     //   2768: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
/*    */     //   2771: goto -> 2812
/*    */     //   2774: aload #24
/*    */     //   2776: dload_1
/*    */     //   2777: dload_3
/*    */     //   2778: dload #5
/*    */     //   2780: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*    */     //   2783: new net/minecraft/resources/ResourceLocation
/*    */     //   2786: dup
/*    */     //   2787: ldc_w 'entity.bat.takeoff'
/*    */     //   2790: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   2793: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*    */     //   2798: checkcast net/minecraft/sounds/SoundEvent
/*    */     //   2801: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*    */     //   2804: ldc_w 3.0
/*    */     //   2807: fconst_1
/*    */     //   2808: iconst_0
/*    */     //   2809: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
/*    */     //   2812: goto -> 2989
/*    */     //   2815: aload #7
/*    */     //   2817: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   2820: invokevirtual m_7096_ : ()D
/*    */     //   2823: aload #7
/*    */     //   2825: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   2828: ldc_w 'x_power'
/*    */     //   2831: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   2834: ldc2_w 2.0
/*    */     //   2837: dmul
/*    */     //   2838: dcmpl
/*    */     //   2839: ifle -> 2859
/*    */     //   2842: aload #7
/*    */     //   2844: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   2847: invokevirtual m_7096_ : ()D
/*    */     //   2850: ldc2_w 0.15
/*    */     //   2853: dsub
/*    */     //   2854: dstore #16
/*    */     //   2856: goto -> 2873
/*    */     //   2859: aload #7
/*    */     //   2861: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   2864: invokevirtual m_7096_ : ()D
/*    */     //   2867: ldc2_w 0.15
/*    */     //   2870: dadd
/*    */     //   2871: dstore #16
/*    */     //   2873: aload #7
/*    */     //   2875: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   2878: invokevirtual m_7098_ : ()D
/*    */     //   2881: aload #7
/*    */     //   2883: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   2886: ldc_w 'y_power'
/*    */     //   2889: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   2892: ldc2_w 2.0
/*    */     //   2895: dmul
/*    */     //   2896: dcmpl
/*    */     //   2897: ifle -> 2917
/*    */     //   2900: aload #7
/*    */     //   2902: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   2905: invokevirtual m_7098_ : ()D
/*    */     //   2908: ldc2_w 0.15
/*    */     //   2911: dsub
/*    */     //   2912: dstore #18
/*    */     //   2914: goto -> 2931
/*    */     //   2917: aload #7
/*    */     //   2919: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   2922: invokevirtual m_7098_ : ()D
/*    */     //   2925: ldc2_w 0.15
/*    */     //   2928: dadd
/*    */     //   2929: dstore #18
/*    */     //   2931: aload #7
/*    */     //   2933: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   2936: invokevirtual m_7094_ : ()D
/*    */     //   2939: aload #7
/*    */     //   2941: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   2944: ldc_w 'z_power'
/*    */     //   2947: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   2950: ldc2_w 2.0
/*    */     //   2953: dmul
/*    */     //   2954: dcmpl
/*    */     //   2955: ifle -> 2975
/*    */     //   2958: aload #7
/*    */     //   2960: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   2963: invokevirtual m_7094_ : ()D
/*    */     //   2966: ldc2_w 0.15
/*    */     //   2969: dsub
/*    */     //   2970: dstore #20
/*    */     //   2972: goto -> 2989
/*    */     //   2975: aload #7
/*    */     //   2977: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   2980: invokevirtual m_7094_ : ()D
/*    */     //   2983: ldc2_w 0.15
/*    */     //   2986: dadd
/*    */     //   2987: dstore #20
/*    */     //   2989: aload #7
/*    */     //   2991: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   2994: ldc_w 'Stop'
/*    */     //   2997: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*    */     //   3000: ifne -> 3272
/*    */     //   3003: aload #7
/*    */     //   3005: new net/minecraft/world/phys/Vec3
/*    */     //   3008: dup
/*    */     //   3009: dload #16
/*    */     //   3011: dload #18
/*    */     //   3013: dload #20
/*    */     //   3015: invokespecial <init> : (DDD)V
/*    */     //   3018: invokevirtual m_20256_ : (Lnet/minecraft/world/phys/Vec3;)V
/*    */     //   3021: aload #7
/*    */     //   3023: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   3026: new net/minecraft/world/level/ClipContext
/*    */     //   3029: dup
/*    */     //   3030: aload #7
/*    */     //   3032: fconst_1
/*    */     //   3033: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   3036: aload #7
/*    */     //   3038: fconst_1
/*    */     //   3039: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   3042: aload #7
/*    */     //   3044: fconst_1
/*    */     //   3045: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   3048: dconst_0
/*    */     //   3049: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
/*    */     //   3052: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
/*    */     //   3055: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
/*    */     //   3058: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
/*    */     //   3061: aload #7
/*    */     //   3063: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   3066: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
/*    */     //   3069: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
/*    */     //   3072: invokevirtual m_123341_ : ()I
/*    */     //   3075: i2d
/*    */     //   3076: aload #7
/*    */     //   3078: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   3081: invokevirtual m_7096_ : ()D
/*    */     //   3084: ldc2_w 10.0
/*    */     //   3087: dmul
/*    */     //   3088: dadd
/*    */     //   3089: aload #7
/*    */     //   3091: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   3094: new net/minecraft/world/level/ClipContext
/*    */     //   3097: dup
/*    */     //   3098: aload #7
/*    */     //   3100: fconst_1
/*    */     //   3101: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   3104: aload #7
/*    */     //   3106: fconst_1
/*    */     //   3107: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   3110: aload #7
/*    */     //   3112: fconst_1
/*    */     //   3113: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   3116: dconst_0
/*    */     //   3117: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
/*    */     //   3120: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
/*    */     //   3123: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
/*    */     //   3126: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
/*    */     //   3129: aload #7
/*    */     //   3131: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   3134: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
/*    */     //   3137: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
/*    */     //   3140: invokevirtual m_123342_ : ()I
/*    */     //   3143: i2d
/*    */     //   3144: aload #7
/*    */     //   3146: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   3149: invokevirtual m_7098_ : ()D
/*    */     //   3152: ldc2_w 10.0
/*    */     //   3155: dmul
/*    */     //   3156: dadd
/*    */     //   3157: aload #7
/*    */     //   3159: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*    */     //   3162: new net/minecraft/world/level/ClipContext
/*    */     //   3165: dup
/*    */     //   3166: aload #7
/*    */     //   3168: fconst_1
/*    */     //   3169: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   3172: aload #7
/*    */     //   3174: fconst_1
/*    */     //   3175: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   3178: aload #7
/*    */     //   3180: fconst_1
/*    */     //   3181: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
/*    */     //   3184: dconst_0
/*    */     //   3185: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
/*    */     //   3188: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
/*    */     //   3191: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
/*    */     //   3194: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
/*    */     //   3197: aload #7
/*    */     //   3199: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
/*    */     //   3202: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
/*    */     //   3205: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
/*    */     //   3208: invokevirtual m_123343_ : ()I
/*    */     //   3211: i2d
/*    */     //   3212: aload #7
/*    */     //   3214: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   3217: invokevirtual m_7094_ : ()D
/*    */     //   3220: ldc2_w 10.0
/*    */     //   3223: dmul
/*    */     //   3224: dadd
/*    */     //   3225: aload #7
/*    */     //   3227: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
/*    */     //   3230: aload_0
/*    */     //   3231: instanceof net/minecraft/server/level/ServerLevel
/*    */     //   3234: ifeq -> 3269
/*    */     //   3237: aload_0
/*    */     //   3238: checkcast net/minecraft/server/level/ServerLevel
/*    */     //   3241: astore #24
/*    */     //   3243: aload #24
/*    */     //   3245: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
/*    */     //   3248: dload_1
/*    */     //   3249: dload_3
/*    */     //   3250: dload #5
/*    */     //   3252: iconst_1
/*    */     //   3253: ldc2_w 0.1
/*    */     //   3256: ldc2_w 0.1
/*    */     //   3259: ldc2_w 0.1
/*    */     //   3262: ldc2_w 0.1
/*    */     //   3265: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
/*    */     //   3268: pop
/*    */     //   3269: goto -> 3284
/*    */     //   3272: aload #7
/*    */     //   3274: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   3277: ldc_w 'Stop'
/*    */     //   3280: iconst_0
/*    */     //   3281: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*    */     //   3284: aload #7
/*    */     //   3286: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   3289: ldc_w 'old_x'
/*    */     //   3292: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   3295: dstore #10
/*    */     //   3297: aload #7
/*    */     //   3299: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   3302: ldc_w 'old_y'
/*    */     //   3305: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   3308: dstore #12
/*    */     //   3310: aload #7
/*    */     //   3312: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   3315: ldc_w 'old_z'
/*    */     //   3318: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   3321: dstore #14
/*    */     //   3323: dload #10
/*    */     //   3325: dload_1
/*    */     //   3326: dsub
/*    */     //   3327: dstore #16
/*    */     //   3329: dload #12
/*    */     //   3331: dload_3
/*    */     //   3332: dsub
/*    */     //   3333: dstore #18
/*    */     //   3335: dload #14
/*    */     //   3337: dload #5
/*    */     //   3339: dsub
/*    */     //   3340: dstore #20
/*    */     //   3342: dload #16
/*    */     //   3344: ldc2_w 2.0
/*    */     //   3347: invokestatic pow : (DD)D
/*    */     //   3350: dload #18
/*    */     //   3352: ldc2_w 2.0
/*    */     //   3355: invokestatic pow : (DD)D
/*    */     //   3358: dadd
/*    */     //   3359: dload #20
/*    */     //   3361: ldc2_w 2.0
/*    */     //   3364: invokestatic pow : (DD)D
/*    */     //   3367: dadd
/*    */     //   3368: invokestatic sqrt : (D)D
/*    */     //   3371: dstore #8
/*    */     //   3373: dload #8
/*    */     //   3375: dconst_0
/*    */     //   3376: dcmpl
/*    */     //   3377: ifle -> 3536
/*    */     //   3380: dload #16
/*    */     //   3382: dload #8
/*    */     //   3384: ddiv
/*    */     //   3385: dstore #16
/*    */     //   3387: dload #18
/*    */     //   3389: dload #8
/*    */     //   3391: ddiv
/*    */     //   3392: dstore #18
/*    */     //   3394: dload #20
/*    */     //   3396: dload #8
/*    */     //   3398: ddiv
/*    */     //   3399: dstore #20
/*    */     //   3401: iconst_0
/*    */     //   3402: istore #24
/*    */     //   3404: iload #24
/*    */     //   3406: dload #8
/*    */     //   3408: ldc2_w 2.0
/*    */     //   3411: dmul
/*    */     //   3412: invokestatic ceil : (D)D
/*    */     //   3415: d2i
/*    */     //   3416: if_icmpge -> 3536
/*    */     //   3419: aload #7
/*    */     //   3421: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   3424: ldc_w 'Damage'
/*    */     //   3427: ldc2_w 24.0
/*    */     //   3430: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   3433: aload #7
/*    */     //   3435: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   3438: ldc_w 'Range'
/*    */     //   3441: ldc2_w 3.0
/*    */     //   3444: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   3447: aload #7
/*    */     //   3449: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   3452: ldc_w 'knockback'
/*    */     //   3455: ldc2_w 0.25
/*    */     //   3458: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   3461: aload #7
/*    */     //   3463: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   3466: ldc_w 'effect'
/*    */     //   3469: dconst_1
/*    */     //   3470: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   3473: aload #7
/*    */     //   3475: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   3478: ldc_w 'attack'
/*    */     //   3481: iconst_1
/*    */     //   3482: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*    */     //   3485: aload_0
/*    */     //   3486: dload #10
/*    */     //   3488: dload #12
/*    */     //   3490: dload #14
/*    */     //   3492: aload #7
/*    */     //   3494: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
/*    */     //   3497: dload #10
/*    */     //   3499: dload #16
/*    */     //   3501: ldc2_w 0.5
/*    */     //   3504: dmul
/*    */     //   3505: dadd
/*    */     //   3506: dstore #10
/*    */     //   3508: dload #12
/*    */     //   3510: dload #18
/*    */     //   3512: ldc2_w 0.5
/*    */     //   3515: dmul
/*    */     //   3516: dadd
/*    */     //   3517: dstore #12
/*    */     //   3519: dload #14
/*    */     //   3521: dload #20
/*    */     //   3523: ldc2_w 0.5
/*    */     //   3526: dmul
/*    */     //   3527: dadd
/*    */     //   3528: dstore #14
/*    */     //   3530: iinc #24, 1
/*    */     //   3533: goto -> 3404
/*    */     //   3536: aload #7
/*    */     //   3538: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   3541: ldc_w 'old_x'
/*    */     //   3544: dload_1
/*    */     //   3545: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   3548: aload #7
/*    */     //   3550: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   3553: ldc_w 'old_y'
/*    */     //   3556: dload_3
/*    */     //   3557: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   3560: aload #7
/*    */     //   3562: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   3565: ldc_w 'old_z'
/*    */     //   3568: dload #5
/*    */     //   3570: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   3573: aload #7
/*    */     //   3575: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   3578: ldc_w 'BlockRange'
/*    */     //   3581: dconst_1
/*    */     //   3582: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   3585: aload #7
/*    */     //   3587: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   3590: ldc_w 'BlockDamage'
/*    */     //   3593: dconst_1
/*    */     //   3594: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*    */     //   3597: aload_0
/*    */     //   3598: dload_1
/*    */     //   3599: dload_3
/*    */     //   3600: dload #5
/*    */     //   3602: aload #7
/*    */     //   3604: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;DDDLnet/minecraft/world/entity/Entity;)V
/*    */     //   3607: aload #7
/*    */     //   3609: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   3612: ldc_w 'cnt1'
/*    */     //   3615: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   3618: ldc2_w 15.0
/*    */     //   3621: dcmpl
/*    */     //   3622: ifle -> 3697
/*    */     //   3625: aload #7
/*    */     //   3627: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   3630: ifeq -> 3646
/*    */     //   3633: aload #7
/*    */     //   3635: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   3638: astore #24
/*    */     //   3640: aload #24
/*    */     //   3642: fconst_0
/*    */     //   3643: invokevirtual m_21153_ : (F)V
/*    */     //   3646: aload #7
/*    */     //   3648: new net/minecraft/world/damagesource/DamageSource
/*    */     //   3651: dup
/*    */     //   3652: aload_0
/*    */     //   3653: invokeinterface m_9598_ : ()Lnet/minecraft/core/RegistryAccess;
/*    */     //   3658: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   3661: invokeinterface m_175515_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/core/Registry;
/*    */     //   3666: getstatic net/minecraft/core/registries/Registries.f_268580_ : Lnet/minecraft/resources/ResourceKey;
/*    */     //   3669: new net/minecraft/resources/ResourceLocation
/*    */     //   3672: dup
/*    */     //   3673: ldc_w 'jujutsucraft:damage_combat'
/*    */     //   3676: invokespecial <init> : (Ljava/lang/String;)V
/*    */     //   3679: invokestatic m_135785_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/resources/ResourceKey;
/*    */     //   3682: invokeinterface m_246971_ : (Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/core/Holder$Reference;
/*    */     //   3687: invokespecial <init> : (Lnet/minecraft/core/Holder;)V
/*    */     //   3690: ldc_w 9999.0
/*    */     //   3693: invokevirtual m_6469_ : (Lnet/minecraft/world/damagesource/DamageSource;F)Z
/*    */     //   3696: pop
/*    */     //   3697: return
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #35	-> 0
/*    */     //   #36	-> 5
/*    */     //   #37	-> 6
/*    */     //   #38	-> 9
/*    */     //   #39	-> 12
/*    */     //   #40	-> 15
/*    */     //   #41	-> 18
/*    */     //   #42	-> 21
/*    */     //   #43	-> 24
/*    */     //   #44	-> 27
/*    */     //   #45	-> 30
/*    */     //   #46	-> 33
/*    */     //   #47	-> 41
/*    */     //   #48	-> 76
/*    */     //   #49	-> 98
/*    */     //   #50	-> 115
/*    */     //   #51	-> 126
/*    */     //   #53	-> 131
/*    */     //   #54	-> 163
/*    */     //   #55	-> 185
/*    */     //   #56	-> 202
/*    */     //   #57	-> 213
/*    */     //   #61	-> 218
/*    */     //   #62	-> 233
/*    */     //   #63	-> 243
/*    */     //   #64	-> 265
/*    */     //   #65	-> 282
/*    */     //   #66	-> 293
/*    */     //   #67	-> 296
/*    */     //   #68	-> 312
/*    */     //   #69	-> 328
/*    */     //   #70	-> 336
/*    */     //   #71	-> 356
/*    */     //   #72	-> 366
/*    */     //   #73	-> 381
/*    */     //   #75	-> 394
/*    */     //   #76	-> 414
/*    */     //   #77	-> 440
/*    */     //   #78	-> 451
/*    */     //   #77	-> 497
/*    */     //   #79	-> 501
/*    */     //   #80	-> 527
/*    */     //   #84	-> 548
/*    */     //   #85	-> 564
/*    */     //   #86	-> 617
/*    */     //   #87	-> 657
/*    */     //   #88	-> 701
/*    */     //   #92	-> 760
/*    */     //   #88	-> 763
/*    */     //   #92	-> 768
/*    */     //   #88	-> 783
/*    */     //   #94	-> 789
/*    */     //   #97	-> 805
/*    */     //   #98	-> 821
/*    */     //   #99	-> 829
/*    */     //   #100	-> 832
/*    */     //   #101	-> 839
/*    */     //   #102	-> 846
/*    */     //   #104	-> 856
/*    */     //   #107	-> 869
/*    */     //   #108	-> 874
/*    */     //   #109	-> 923
/*    */     //   #110	-> 932
/*    */     //   #111	-> 947
/*    */     //   #113	-> 1002
/*    */     //   #114	-> 1014
/*    */     //   #115	-> 1061
/*    */     //   #116	-> 1118
/*    */     //   #117	-> 1120
/*    */     //   #118	-> 1175
/*    */     //   #119	-> 1188
/*    */     //   #120	-> 1243
/*    */     //   #121	-> 1256
/*    */     //   #122	-> 1311
/*    */     //   #116	-> 1324
/*    */     //   #128	-> 1330
/*    */     //   #129	-> 1342
/*    */     //   #130	-> 1366
/*    */     //   #131	-> 1369
/*    */     //   #132	-> 1387
/*    */     //   #133	-> 1396
/*    */     //   #134	-> 1412
/*    */     //   #135	-> 1436
/*    */     //   #136	-> 1439
/*    */     //   #137	-> 1469
/*    */     //   #138	-> 1508
/*    */     //   #139	-> 1536
/*    */     //   #140	-> 1605
/*    */     //   #138	-> 1632
/*    */     //   #141	-> 1635
/*    */     //   #137	-> 1642
/*    */     //   #142	-> 1645
/*    */     //   #143	-> 1653
/*    */     //   #142	-> 1713
/*    */     //   #144	-> 1716
/*    */     //   #145	-> 1755
/*    */     //   #146	-> 1783
/*    */     //   #147	-> 1852
/*    */     //   #145	-> 1879
/*    */     //   #148	-> 1882
/*    */     //   #144	-> 1889
/*    */     //   #150	-> 1895
/*    */     //   #151	-> 1945
/*    */     //   #152	-> 1954
/*    */     //   #153	-> 2004
/*    */     //   #154	-> 2013
/*    */     //   #155	-> 2063
/*    */     //   #156	-> 2072
/*    */     //   #157	-> 2085
/*    */     //   #158	-> 2098
/*    */     //   #159	-> 2111
/*    */     //   #160	-> 2116
/*    */     //   #161	-> 2119
/*    */     //   #163	-> 2129
/*    */     //   #164	-> 2135
/*    */     //   #165	-> 2182
/*    */     //   #166	-> 2191
/*    */     //   #167	-> 2238
/*    */     //   #168	-> 2247
/*    */     //   #169	-> 2294
/*    */     //   #170	-> 2306
/*    */     //   #171	-> 2338
/*    */     //   #172	-> 2369
/*    */     //   #173	-> 2376
/*    */     //   #174	-> 2414
/*    */     //   #175	-> 2417
/*    */     //   #176	-> 2433
/*    */     //   #177	-> 2460
/*    */     //   #178	-> 2476
/*    */     //   #181	-> 2479
/*    */     //   #183	-> 2482
/*    */     //   #184	-> 2490
/*    */     //   #185	-> 2495
/*    */     //   #161	-> 2498
/*    */     //   #191	-> 2504
/*    */     //   #192	-> 2517
/*    */     //   #193	-> 2530
/*    */     //   #194	-> 2543
/*    */     //   #195	-> 2555
/*    */     //   #197	-> 2566
/*    */     //   #198	-> 2582
/*    */     //   #199	-> 2599
/*    */     //   #200	-> 2616
/*    */     //   #201	-> 2633
/*    */     //   #202	-> 2645
/*    */     //   #203	-> 2657
/*    */     //   #204	-> 2670
/*    */     //   #205	-> 2683
/*    */     //   #206	-> 2709
/*    */     //   #207	-> 2722
/*    */     //   #208	-> 2730
/*    */     //   #210	-> 2774
/*    */     //   #214	-> 2815
/*    */     //   #215	-> 2842
/*    */     //   #217	-> 2859
/*    */     //   #219	-> 2873
/*    */     //   #220	-> 2900
/*    */     //   #222	-> 2917
/*    */     //   #224	-> 2931
/*    */     //   #225	-> 2958
/*    */     //   #227	-> 2975
/*    */     //   #230	-> 2989
/*    */     //   #231	-> 3003
/*    */     //   #232	-> 3021
/*    */     //   #233	-> 3023
/*    */     //   #234	-> 3078
/*    */     //   #235	-> 3091
/*    */     //   #236	-> 3146
/*    */     //   #237	-> 3159
/*    */     //   #238	-> 3214
/*    */     //   #232	-> 3227
/*    */     //   #240	-> 3230
/*    */     //   #241	-> 3243
/*    */     //   #243	-> 3272
/*    */     //   #245	-> 3284
/*    */     //   #246	-> 3297
/*    */     //   #247	-> 3310
/*    */     //   #248	-> 3323
/*    */     //   #249	-> 3329
/*    */     //   #250	-> 3335
/*    */     //   #251	-> 3342
/*    */     //   #252	-> 3373
/*    */     //   #253	-> 3380
/*    */     //   #254	-> 3387
/*    */     //   #255	-> 3394
/*    */     //   #256	-> 3401
/*    */     //   #257	-> 3419
/*    */     //   #258	-> 3433
/*    */     //   #259	-> 3447
/*    */     //   #260	-> 3461
/*    */     //   #261	-> 3473
/*    */     //   #262	-> 3485
/*    */     //   #263	-> 3497
/*    */     //   #264	-> 3508
/*    */     //   #265	-> 3519
/*    */     //   #256	-> 3530
/*    */     //   #268	-> 3536
/*    */     //   #269	-> 3548
/*    */     //   #270	-> 3560
/*    */     //   #271	-> 3573
/*    */     //   #272	-> 3585
/*    */     //   #273	-> 3597
/*    */     //   #274	-> 3607
/*    */     //   #275	-> 3625
/*    */     //   #276	-> 3640
/*    */     //   #277	-> 3646
/*    */     //   #281	-> 3697
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   146	17	25	_livEnt6	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   56	162	24	_datEntL1	Lnet/mcreator/jujutsucraft/entity/CrowEntity;
/*    */     //   466	25	25	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   429	72	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   516	32	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   602	8	25	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
/*    */     //   639	8	26	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
/*    */     //   579	78	24	_tamEnt	Lnet/minecraft/world/entity/TamableAnimal;
/*    */     //   947	52	24	_entity	Lnet/minecraft/world/entity/Mob;
/*    */     //   1454	8	24	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*    */     //   1492	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*    */     //   1523	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*    */     //   1551	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*    */     //   1579	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*    */     //   1620	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*    */     //   1668	8	26	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*    */     //   1695	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*    */     //   1739	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*    */     //   1770	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*    */     //   1798	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*    */     //   1826	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*    */     //   1867	8	25	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*    */     //   2369	110	29	entityiterator	Lnet/minecraft/world/entity/Entity;
/*    */     //   2306	176	26	_center	Lnet/minecraft/world/phys/Vec3;
/*    */     //   2338	144	27	_entfound	Ljava/util/List;
/*    */     //   2122	382	25	index0	I
/*    */     //   2683	26	24	_level	Lnet/minecraft/server/level/ServerLevel;
/*    */     //   2722	90	24	_level	Lnet/minecraft/world/level/Level;
/*    */     //   3243	26	24	_level	Lnet/minecraft/server/level/ServerLevel;
/*    */     //   3404	132	24	index1	I
/*    */     //   3640	6	24	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   0	3698	0	world	Lnet/minecraft/world/level/LevelAccessor;
/*    */     //   0	3698	1	x	D
/*    */     //   0	3698	3	y	D
/*    */     //   0	3698	5	z	D
/*    */     //   0	3698	7	entity	Lnet/minecraft/world/entity/Entity;
/*    */     //   9	3689	8	dis	D
/*    */     //   12	3686	10	x_pos	D
/*    */     //   15	3683	12	y_pos	D
/*    */     //   18	3680	14	z_pos	D
/*    */     //   21	3677	16	x_power	D
/*    */     //   24	3674	18	y_power	D
/*    */     //   27	3671	20	z_power	D
/*    */     //   30	3668	22	logic_a	Z
/*    */     //   33	3665	23	entity_a	Lnet/minecraft/world/entity/Entity;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   2338	144	27	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AICrowProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */