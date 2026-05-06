/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.mcreator.jujutsucraft.entity.BulletCursePowerProjectileEntity;
/*     */ import net.mcreator.jujutsucraft.entity.BulletPistolEntity;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.entity.projectile.Arrow;
/*     */ import net.minecraft.world.entity.projectile.Projectile;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ 
/*     */ public class AttackRifleProcedure {
/*     */   public static void execute(LevelAccessor world, Entity entity) {
/*     */     // Byte code:
/*     */     //   0: aload_1
/*     */     //   1: ifnonnull -> 5
/*     */     //   4: return
/*     */     //   5: dconst_0
/*     */     //   6: dstore_2
/*     */     //   7: dconst_0
/*     */     //   8: dstore #4
/*     */     //   10: dconst_0
/*     */     //   11: dstore #6
/*     */     //   13: dconst_0
/*     */     //   14: dstore #8
/*     */     //   16: dconst_0
/*     */     //   17: dstore #10
/*     */     //   19: dconst_0
/*     */     //   20: dstore #12
/*     */     //   22: dconst_0
/*     */     //   23: dstore #14
/*     */     //   25: dconst_0
/*     */     //   26: dstore #16
/*     */     //   28: dconst_0
/*     */     //   29: dstore #18
/*     */     //   31: dconst_0
/*     */     //   32: dstore #20
/*     */     //   34: dconst_0
/*     */     //   35: dstore #22
/*     */     //   37: dconst_0
/*     */     //   38: dstore #24
/*     */     //   40: iconst_0
/*     */     //   41: istore #26
/*     */     //   43: iconst_0
/*     */     //   44: istore #27
/*     */     //   46: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   49: astore #28
/*     */     //   51: aload_1
/*     */     //   52: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   55: ldc 'cnt1'
/*     */     //   57: aload_1
/*     */     //   58: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   61: ldc 'cnt1'
/*     */     //   63: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   66: dconst_1
/*     */     //   67: dadd
/*     */     //   68: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   71: aload_1
/*     */     //   72: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   75: ldc 'skill'
/*     */     //   77: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   80: ldc2_w 50.0
/*     */     //   83: drem
/*     */     //   84: dconst_1
/*     */     //   85: dcmpl
/*     */     //   86: ifne -> 93
/*     */     //   89: iconst_1
/*     */     //   90: goto -> 94
/*     */     //   93: iconst_0
/*     */     //   94: istore #26
/*     */     //   96: aload_1
/*     */     //   97: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   100: ifeq -> 117
/*     */     //   103: aload_1
/*     */     //   104: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   107: astore #29
/*     */     //   109: aload #29
/*     */     //   111: invokevirtual m_21205_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   114: goto -> 120
/*     */     //   117: getstatic net/minecraft/world/item/ItemStack.f_41583_ : Lnet/minecraft/world/item/ItemStack;
/*     */     //   120: invokevirtual m_41777_ : ()Lnet/minecraft/world/item/ItemStack;
/*     */     //   123: astore #28
/*     */     //   125: aload_1
/*     */     //   126: instanceof net/minecraft/world/entity/Mob
/*     */     //   129: ifeq -> 146
/*     */     //   132: aload_1
/*     */     //   133: checkcast net/minecraft/world/entity/Mob
/*     */     //   136: astore #29
/*     */     //   138: aload #29
/*     */     //   140: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   143: goto -> 147
/*     */     //   146: aconst_null
/*     */     //   147: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   150: ifeq -> 199
/*     */     //   153: aload_1
/*     */     //   154: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   157: ifeq -> 199
/*     */     //   160: aload_1
/*     */     //   161: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   164: astore #30
/*     */     //   166: aload #30
/*     */     //   168: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   171: invokevirtual m_5776_ : ()Z
/*     */     //   174: ifne -> 199
/*     */     //   177: aload #30
/*     */     //   179: new net/minecraft/world/effect/MobEffectInstance
/*     */     //   182: dup
/*     */     //   183: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   186: bipush #10
/*     */     //   188: bipush #9
/*     */     //   190: iconst_0
/*     */     //   191: iconst_0
/*     */     //   192: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*     */     //   195: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*     */     //   198: pop
/*     */     //   199: aload_1
/*     */     //   200: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   203: ifeq -> 252
/*     */     //   206: aload_1
/*     */     //   207: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   210: astore #29
/*     */     //   212: aload #29
/*     */     //   214: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*     */     //   217: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   220: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   223: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   226: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*     */     //   229: ifeq -> 252
/*     */     //   232: aload #29
/*     */     //   234: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   237: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   240: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   243: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*     */     //   246: ldc2_w -4.0
/*     */     //   249: invokevirtual m_22100_ : (D)V
/*     */     //   252: aload_0
/*     */     //   253: aload_1
/*     */     //   254: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   257: aload_1
/*     */     //   258: instanceof net/minecraft/world/entity/Mob
/*     */     //   261: ifeq -> 278
/*     */     //   264: aload_1
/*     */     //   265: checkcast net/minecraft/world/entity/Mob
/*     */     //   268: astore #29
/*     */     //   270: aload #29
/*     */     //   272: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   275: goto -> 279
/*     */     //   278: aconst_null
/*     */     //   279: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   282: ifeq -> 407
/*     */     //   285: aload_1
/*     */     //   286: instanceof net/minecraft/world/entity/Mob
/*     */     //   289: ifeq -> 306
/*     */     //   292: aload_1
/*     */     //   293: checkcast net/minecraft/world/entity/Mob
/*     */     //   296: astore #30
/*     */     //   298: aload #30
/*     */     //   300: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   303: goto -> 307
/*     */     //   306: aconst_null
/*     */     //   307: invokevirtual m_20185_ : ()D
/*     */     //   310: dstore #8
/*     */     //   312: aload_1
/*     */     //   313: instanceof net/minecraft/world/entity/Mob
/*     */     //   316: ifeq -> 333
/*     */     //   319: aload_1
/*     */     //   320: checkcast net/minecraft/world/entity/Mob
/*     */     //   323: astore #31
/*     */     //   325: aload #31
/*     */     //   327: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   330: goto -> 334
/*     */     //   333: aconst_null
/*     */     //   334: invokevirtual m_20186_ : ()D
/*     */     //   337: aload_1
/*     */     //   338: instanceof net/minecraft/world/entity/Mob
/*     */     //   341: ifeq -> 358
/*     */     //   344: aload_1
/*     */     //   345: checkcast net/minecraft/world/entity/Mob
/*     */     //   348: astore #30
/*     */     //   350: aload #30
/*     */     //   352: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   355: goto -> 359
/*     */     //   358: aconst_null
/*     */     //   359: invokevirtual m_20206_ : ()F
/*     */     //   362: f2d
/*     */     //   363: ldc2_w 0.5
/*     */     //   366: dmul
/*     */     //   367: dadd
/*     */     //   368: dstore #20
/*     */     //   370: aload_1
/*     */     //   371: instanceof net/minecraft/world/entity/Mob
/*     */     //   374: ifeq -> 391
/*     */     //   377: aload_1
/*     */     //   378: checkcast net/minecraft/world/entity/Mob
/*     */     //   381: astore #30
/*     */     //   383: aload #30
/*     */     //   385: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   388: goto -> 392
/*     */     //   391: aconst_null
/*     */     //   392: invokevirtual m_20189_ : ()D
/*     */     //   395: dstore #10
/*     */     //   397: dload #8
/*     */     //   399: dload #20
/*     */     //   401: dload #10
/*     */     //   403: aload_1
/*     */     //   404: invokestatic execute : (DDDLnet/minecraft/world/entity/Entity;)V
/*     */     //   407: aload_1
/*     */     //   408: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   411: ldc 'cnt1'
/*     */     //   413: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   416: iload #26
/*     */     //   418: ifeq -> 426
/*     */     //   421: bipush #8
/*     */     //   423: goto -> 427
/*     */     //   426: iconst_2
/*     */     //   427: i2d
/*     */     //   428: dcmpg
/*     */     //   429: ifge -> 479
/*     */     //   432: aload_1
/*     */     //   433: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   436: ifeq -> 476
/*     */     //   439: aload_1
/*     */     //   440: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   443: astore #29
/*     */     //   445: aload #29
/*     */     //   447: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   450: invokevirtual m_5776_ : ()Z
/*     */     //   453: ifne -> 476
/*     */     //   456: aload #29
/*     */     //   458: new net/minecraft/world/effect/MobEffectInstance
/*     */     //   461: dup
/*     */     //   462: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   465: iconst_2
/*     */     //   466: iconst_3
/*     */     //   467: iconst_0
/*     */     //   468: iconst_0
/*     */     //   469: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*     */     //   472: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*     */     //   475: pop
/*     */     //   476: goto -> 2063
/*     */     //   479: aload_1
/*     */     //   480: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   483: ifeq -> 523
/*     */     //   486: aload_1
/*     */     //   487: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   490: astore #29
/*     */     //   492: aload #29
/*     */     //   494: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   497: invokevirtual m_5776_ : ()Z
/*     */     //   500: ifne -> 523
/*     */     //   503: aload #29
/*     */     //   505: new net/minecraft/world/effect/MobEffectInstance
/*     */     //   508: dup
/*     */     //   509: getstatic net/minecraft/world/effect/MobEffects.f_19597_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   512: iconst_2
/*     */     //   513: iconst_2
/*     */     //   514: iconst_0
/*     */     //   515: iconst_0
/*     */     //   516: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*     */     //   519: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*     */     //   522: pop
/*     */     //   523: aload_1
/*     */     //   524: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   527: ldc 'cnt2'
/*     */     //   529: aload_1
/*     */     //   530: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   533: ldc 'cnt2'
/*     */     //   535: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   538: dconst_1
/*     */     //   539: dadd
/*     */     //   540: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   543: dconst_1
/*     */     //   544: aload_1
/*     */     //   545: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   548: ldc 'cnt6'
/*     */     //   550: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   553: ldc2_w 0.2
/*     */     //   556: dmul
/*     */     //   557: dadd
/*     */     //   558: dstore #16
/*     */     //   560: aload_1
/*     */     //   561: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   564: ifeq -> 598
/*     */     //   567: aload_1
/*     */     //   568: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   571: astore #29
/*     */     //   573: aload #29
/*     */     //   575: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   578: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   581: ifeq -> 598
/*     */     //   584: aload #29
/*     */     //   586: getstatic net/minecraft/world/effect/MobEffects.f_19600_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   589: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*     */     //   592: invokevirtual m_19564_ : ()I
/*     */     //   595: goto -> 599
/*     */     //   598: iconst_0
/*     */     //   599: bipush #50
/*     */     //   601: invokestatic min : (II)I
/*     */     //   604: i2d
/*     */     //   605: dload #16
/*     */     //   607: dmul
/*     */     //   608: dstore_2
/*     */     //   609: aload_1
/*     */     //   610: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
/*     */     //   613: dstore #18
/*     */     //   615: aload_1
/*     */     //   616: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
/*     */     //   619: dstore #22
/*     */     //   621: aload_1
/*     */     //   622: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
/*     */     //   625: dstore #4
/*     */     //   627: dload #4
/*     */     //   629: dload #4
/*     */     //   631: dmul
/*     */     //   632: dload #18
/*     */     //   634: dload #22
/*     */     //   636: dmul
/*     */     //   637: invokestatic sqrt : (D)D
/*     */     //   640: dmul
/*     */     //   641: dstore #4
/*     */     //   643: aload_1
/*     */     //   644: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   647: ldc 'cnt2'
/*     */     //   649: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   652: dconst_1
/*     */     //   653: dcmpl
/*     */     //   654: ifne -> 2025
/*     */     //   657: aload_1
/*     */     //   658: invokevirtual m_146908_ : ()F
/*     */     //   661: ldc 90.0
/*     */     //   663: fadd
/*     */     //   664: f2d
/*     */     //   665: invokestatic toRadians : (D)D
/*     */     //   668: dstore #12
/*     */     //   670: aload_1
/*     */     //   671: invokevirtual m_146909_ : ()F
/*     */     //   674: f2d
/*     */     //   675: invokestatic toRadians : (D)D
/*     */     //   678: dstore #24
/*     */     //   680: dconst_1
/*     */     //   681: aload_1
/*     */     //   682: invokevirtual m_20205_ : ()F
/*     */     //   685: f2d
/*     */     //   686: ldc2_w 0.5
/*     */     //   689: dmul
/*     */     //   690: dadd
/*     */     //   691: dstore #14
/*     */     //   693: aload_1
/*     */     //   694: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   697: ldc 'x_pos'
/*     */     //   699: aload_1
/*     */     //   700: invokevirtual m_20185_ : ()D
/*     */     //   703: dload #12
/*     */     //   705: invokestatic cos : (D)D
/*     */     //   708: dload #24
/*     */     //   710: invokestatic cos : (D)D
/*     */     //   713: dmul
/*     */     //   714: dload #14
/*     */     //   716: dmul
/*     */     //   717: dadd
/*     */     //   718: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   721: aload_1
/*     */     //   722: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   725: ldc 'y_pos'
/*     */     //   727: aload_1
/*     */     //   728: invokevirtual m_20186_ : ()D
/*     */     //   731: aload_1
/*     */     //   732: invokevirtual m_20206_ : ()F
/*     */     //   735: f2d
/*     */     //   736: ldc2_w 0.75
/*     */     //   739: dmul
/*     */     //   740: dadd
/*     */     //   741: dload #24
/*     */     //   743: invokestatic sin : (D)D
/*     */     //   746: ldc2_w -1.0
/*     */     //   749: dmul
/*     */     //   750: dload #14
/*     */     //   752: dmul
/*     */     //   753: dadd
/*     */     //   754: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   757: aload_1
/*     */     //   758: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   761: ldc 'z_pos'
/*     */     //   763: aload_1
/*     */     //   764: invokevirtual m_20189_ : ()D
/*     */     //   767: dload #12
/*     */     //   769: invokestatic sin : (D)D
/*     */     //   772: dload #24
/*     */     //   774: invokestatic cos : (D)D
/*     */     //   777: dmul
/*     */     //   778: dload #14
/*     */     //   780: dmul
/*     */     //   781: dadd
/*     */     //   782: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   785: aload_1
/*     */     //   786: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   789: ldc 'x_pos'
/*     */     //   791: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   794: dstore #8
/*     */     //   796: aload_1
/*     */     //   797: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   800: ldc 'y_pos'
/*     */     //   802: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   805: dstore #20
/*     */     //   807: aload_1
/*     */     //   808: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   811: ldc 'z_pos'
/*     */     //   813: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   816: dstore #10
/*     */     //   818: aload_0
/*     */     //   819: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   822: ifeq -> 872
/*     */     //   825: aload_0
/*     */     //   826: checkcast net/minecraft/server/level/ServerLevel
/*     */     //   829: astore #29
/*     */     //   831: aload #29
/*     */     //   833: getstatic net/minecraft/core/particles/ParticleTypes.f_123797_ : Lnet/minecraft/core/particles/SimpleParticleType;
/*     */     //   836: dload #8
/*     */     //   838: dload #20
/*     */     //   840: dload #10
/*     */     //   842: dload #4
/*     */     //   844: ldc2_w 8.0
/*     */     //   847: dmul
/*     */     //   848: d2i
/*     */     //   849: dload #4
/*     */     //   851: ldc2_w 0.05
/*     */     //   854: dmul
/*     */     //   855: dload #4
/*     */     //   857: ldc2_w 0.05
/*     */     //   860: dmul
/*     */     //   861: dload #4
/*     */     //   863: ldc2_w 0.05
/*     */     //   866: dmul
/*     */     //   867: dconst_1
/*     */     //   868: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
/*     */     //   871: pop
/*     */     //   872: aload #28
/*     */     //   874: new net/minecraft/resources/ResourceLocation
/*     */     //   877: dup
/*     */     //   878: ldc 'forge:rifle'
/*     */     //   880: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   883: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*     */     //   886: invokevirtual m_204117_ : (Lnet/minecraft/tags/TagKey;)Z
/*     */     //   889: ifeq -> 1173
/*     */     //   892: aload_1
/*     */     //   893: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   896: ifeq -> 914
/*     */     //   899: aload_1
/*     */     //   900: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   903: astore #29
/*     */     //   905: aload #29
/*     */     //   907: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
/*     */     //   910: iconst_1
/*     */     //   911: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
/*     */     //   914: aload_0
/*     */     //   915: instanceof net/minecraft/world/level/Level
/*     */     //   918: ifeq -> 1025
/*     */     //   921: aload_0
/*     */     //   922: checkcast net/minecraft/world/level/Level
/*     */     //   925: astore #29
/*     */     //   927: aload #29
/*     */     //   929: invokevirtual m_5776_ : ()Z
/*     */     //   932: ifne -> 983
/*     */     //   935: aload #29
/*     */     //   937: aconst_null
/*     */     //   938: dload #8
/*     */     //   940: dload #20
/*     */     //   942: dload #10
/*     */     //   944: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   947: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   950: new net/minecraft/resources/ResourceLocation
/*     */     //   953: dup
/*     */     //   954: ldc_w 'entity.generic.explode'
/*     */     //   957: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   960: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   965: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   968: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   971: dload #4
/*     */     //   973: dconst_1
/*     */     //   974: dmul
/*     */     //   975: d2f
/*     */     //   976: fconst_1
/*     */     //   977: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
/*     */     //   980: goto -> 1025
/*     */     //   983: aload #29
/*     */     //   985: dload #8
/*     */     //   987: dload #20
/*     */     //   989: dload #10
/*     */     //   991: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   994: new net/minecraft/resources/ResourceLocation
/*     */     //   997: dup
/*     */     //   998: ldc_w 'entity.generic.explode'
/*     */     //   1001: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   1004: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   1009: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   1012: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   1015: dload #4
/*     */     //   1017: dconst_1
/*     */     //   1018: dmul
/*     */     //   1019: d2f
/*     */     //   1020: fconst_1
/*     */     //   1021: iconst_0
/*     */     //   1022: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
/*     */     //   1025: iload #26
/*     */     //   1027: ifeq -> 1327
/*     */     //   1030: aload_0
/*     */     //   1031: instanceof net/minecraft/world/level/Level
/*     */     //   1034: ifeq -> 1068
/*     */     //   1037: aload_0
/*     */     //   1038: checkcast net/minecraft/world/level/Level
/*     */     //   1041: astore #29
/*     */     //   1043: aload #29
/*     */     //   1045: invokevirtual m_5776_ : ()Z
/*     */     //   1048: ifne -> 1068
/*     */     //   1051: aload #29
/*     */     //   1053: aconst_null
/*     */     //   1054: dload #8
/*     */     //   1056: dload #20
/*     */     //   1058: dload #10
/*     */     //   1060: fconst_0
/*     */     //   1061: getstatic net/minecraft/world/level/Level$ExplosionInteraction.NONE : Lnet/minecraft/world/level/Level$ExplosionInteraction;
/*     */     //   1064: invokevirtual m_254849_ : (Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;
/*     */     //   1067: pop
/*     */     //   1068: aload_0
/*     */     //   1069: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   1072: ifeq -> 1116
/*     */     //   1075: aload_0
/*     */     //   1076: checkcast net/minecraft/server/level/ServerLevel
/*     */     //   1079: astore #29
/*     */     //   1081: aload #29
/*     */     //   1083: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_SHOCK_HIT : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1086: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1089: checkcast net/minecraft/core/particles/SimpleParticleType
/*     */     //   1092: dload #8
/*     */     //   1094: dload #20
/*     */     //   1096: dload #10
/*     */     //   1098: iconst_1
/*     */     //   1099: dload #4
/*     */     //   1101: dconst_0
/*     */     //   1102: dmul
/*     */     //   1103: dload #4
/*     */     //   1105: dconst_0
/*     */     //   1106: dmul
/*     */     //   1107: dload #4
/*     */     //   1109: dconst_0
/*     */     //   1110: dmul
/*     */     //   1111: dconst_0
/*     */     //   1112: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
/*     */     //   1115: pop
/*     */     //   1116: aload_0
/*     */     //   1117: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   1120: ifeq -> 1170
/*     */     //   1123: aload_0
/*     */     //   1124: checkcast net/minecraft/server/level/ServerLevel
/*     */     //   1127: astore #29
/*     */     //   1129: aload #29
/*     */     //   1131: getstatic net/minecraft/core/particles/ParticleTypes.f_123796_ : Lnet/minecraft/core/particles/SimpleParticleType;
/*     */     //   1134: dload #8
/*     */     //   1136: dload #20
/*     */     //   1138: dload #10
/*     */     //   1140: dload #4
/*     */     //   1142: ldc2_w 4.0
/*     */     //   1145: dmul
/*     */     //   1146: d2i
/*     */     //   1147: dload #4
/*     */     //   1149: ldc2_w 0.05
/*     */     //   1152: dmul
/*     */     //   1153: dload #4
/*     */     //   1155: ldc2_w 0.05
/*     */     //   1158: dmul
/*     */     //   1159: dload #4
/*     */     //   1161: ldc2_w 0.05
/*     */     //   1164: dmul
/*     */     //   1165: dconst_1
/*     */     //   1166: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
/*     */     //   1169: pop
/*     */     //   1170: goto -> 1327
/*     */     //   1173: aload #28
/*     */     //   1175: new net/minecraft/resources/ResourceLocation
/*     */     //   1178: dup
/*     */     //   1179: ldc_w 'forge:bow'
/*     */     //   1182: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   1185: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*     */     //   1188: invokevirtual m_204117_ : (Lnet/minecraft/tags/TagKey;)Z
/*     */     //   1191: ifeq -> 1327
/*     */     //   1194: aload_1
/*     */     //   1195: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1198: ifeq -> 1216
/*     */     //   1201: aload_1
/*     */     //   1202: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1205: astore #29
/*     */     //   1207: aload #29
/*     */     //   1209: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
/*     */     //   1212: iconst_1
/*     */     //   1213: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
/*     */     //   1216: aload_0
/*     */     //   1217: instanceof net/minecraft/world/level/Level
/*     */     //   1220: ifeq -> 1327
/*     */     //   1223: aload_0
/*     */     //   1224: checkcast net/minecraft/world/level/Level
/*     */     //   1227: astore #29
/*     */     //   1229: aload #29
/*     */     //   1231: invokevirtual m_5776_ : ()Z
/*     */     //   1234: ifne -> 1285
/*     */     //   1237: aload #29
/*     */     //   1239: aconst_null
/*     */     //   1240: dload #8
/*     */     //   1242: dload #20
/*     */     //   1244: dload #10
/*     */     //   1246: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   1249: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   1252: new net/minecraft/resources/ResourceLocation
/*     */     //   1255: dup
/*     */     //   1256: ldc_w 'entity.arrow.shoot'
/*     */     //   1259: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   1262: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   1267: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   1270: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   1273: dload #4
/*     */     //   1275: dconst_1
/*     */     //   1276: dmul
/*     */     //   1277: d2f
/*     */     //   1278: fconst_1
/*     */     //   1279: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
/*     */     //   1282: goto -> 1327
/*     */     //   1285: aload #29
/*     */     //   1287: dload #8
/*     */     //   1289: dload #20
/*     */     //   1291: dload #10
/*     */     //   1293: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   1296: new net/minecraft/resources/ResourceLocation
/*     */     //   1299: dup
/*     */     //   1300: ldc_w 'entity.arrow.shoot'
/*     */     //   1303: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   1306: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   1311: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   1314: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   1317: dload #4
/*     */     //   1319: dconst_1
/*     */     //   1320: dmul
/*     */     //   1321: d2f
/*     */     //   1322: fconst_1
/*     */     //   1323: iconst_0
/*     */     //   1324: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
/*     */     //   1327: aload_1
/*     */     //   1328: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1331: ldc_w 'cnt5'
/*     */     //   1334: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1337: dconst_0
/*     */     //   1338: dcmpl
/*     */     //   1339: ifeq -> 1359
/*     */     //   1342: aload_1
/*     */     //   1343: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1346: ldc_w 'cnt5'
/*     */     //   1349: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1352: ldc2_w 100.0
/*     */     //   1355: dcmpl
/*     */     //   1356: iflt -> 1363
/*     */     //   1359: iconst_1
/*     */     //   1360: goto -> 1364
/*     */     //   1363: iconst_0
/*     */     //   1364: istore #27
/*     */     //   1366: iload #26
/*     */     //   1368: ifeq -> 1387
/*     */     //   1371: aload_1
/*     */     //   1372: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1375: ldc_w 'Damage'
/*     */     //   1378: ldc2_w 3.3
/*     */     //   1381: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1384: goto -> 1421
/*     */     //   1387: iload #27
/*     */     //   1389: ifeq -> 1408
/*     */     //   1392: aload_1
/*     */     //   1393: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1396: ldc_w 'Damage'
/*     */     //   1399: ldc2_w 2.7
/*     */     //   1402: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1405: goto -> 1421
/*     */     //   1408: aload_1
/*     */     //   1409: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1412: ldc_w 'Damage'
/*     */     //   1415: ldc2_w 2.25
/*     */     //   1418: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1421: aload_1
/*     */     //   1422: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)V
/*     */     //   1425: aload_1
/*     */     //   1426: instanceof net/minecraft/world/entity/player/Player
/*     */     //   1429: ifeq -> 1449
/*     */     //   1432: iload #27
/*     */     //   1434: ifeq -> 1441
/*     */     //   1437: dconst_0
/*     */     //   1438: goto -> 1444
/*     */     //   1441: ldc2_w 5.0
/*     */     //   1444: dstore #6
/*     */     //   1446: goto -> 1454
/*     */     //   1449: ldc2_w 5.0
/*     */     //   1452: dstore #6
/*     */     //   1454: aload #28
/*     */     //   1456: new net/minecraft/resources/ResourceLocation
/*     */     //   1459: dup
/*     */     //   1460: ldc 'forge:rifle'
/*     */     //   1462: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   1465: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*     */     //   1468: invokevirtual m_204117_ : (Lnet/minecraft/tags/TagKey;)Z
/*     */     //   1471: ifeq -> 1676
/*     */     //   1474: aload_1
/*     */     //   1475: astore #29
/*     */     //   1477: aload #29
/*     */     //   1479: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   1482: astore #30
/*     */     //   1484: aload #30
/*     */     //   1486: invokevirtual m_5776_ : ()Z
/*     */     //   1489: ifne -> 1606
/*     */     //   1492: new net/mcreator/jujutsucraft/procedures/AttackRifleProcedure$1
/*     */     //   1495: dup
/*     */     //   1496: invokespecial <init> : ()V
/*     */     //   1499: aload #30
/*     */     //   1501: aload_1
/*     */     //   1502: aload_1
/*     */     //   1503: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1506: ldc_w 'Damage'
/*     */     //   1509: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1512: d2f
/*     */     //   1513: iconst_0
/*     */     //   1514: ldc2_w 50.0
/*     */     //   1517: dload #16
/*     */     //   1519: dmul
/*     */     //   1520: d2i
/*     */     //   1521: i2b
/*     */     //   1522: invokevirtual getArrow : (Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/Entity;FIB)Lnet/minecraft/world/entity/projectile/Projectile;
/*     */     //   1525: astore #31
/*     */     //   1527: aload #31
/*     */     //   1529: aload #29
/*     */     //   1531: invokevirtual m_20185_ : ()D
/*     */     //   1534: aload #29
/*     */     //   1536: invokevirtual m_20188_ : ()D
/*     */     //   1539: ldc2_w 0.1
/*     */     //   1542: dsub
/*     */     //   1543: aload #29
/*     */     //   1545: invokevirtual m_20189_ : ()D
/*     */     //   1548: invokevirtual m_6034_ : (DDD)V
/*     */     //   1551: aload #31
/*     */     //   1553: aload #29
/*     */     //   1555: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1558: getfield f_82479_ : D
/*     */     //   1561: aload #29
/*     */     //   1563: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1566: getfield f_82480_ : D
/*     */     //   1569: aload #29
/*     */     //   1571: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1574: getfield f_82481_ : D
/*     */     //   1577: iload #26
/*     */     //   1579: ifeq -> 1586
/*     */     //   1582: iconst_5
/*     */     //   1583: goto -> 1587
/*     */     //   1586: iconst_4
/*     */     //   1587: i2d
/*     */     //   1588: dload #16
/*     */     //   1590: dmul
/*     */     //   1591: d2f
/*     */     //   1592: dload #6
/*     */     //   1594: d2f
/*     */     //   1595: invokevirtual m_6686_ : (DDDFF)V
/*     */     //   1598: aload #30
/*     */     //   1600: aload #31
/*     */     //   1602: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
/*     */     //   1605: pop
/*     */     //   1606: getstatic net/minecraft/world/item/enchantment/Enchantments.f_44952_ : Lnet/minecraft/world/item/enchantment/Enchantment;
/*     */     //   1609: aload #28
/*     */     //   1611: invokestatic m_44843_ : (Lnet/minecraft/world/item/enchantment/Enchantment;Lnet/minecraft/world/item/ItemStack;)I
/*     */     //   1614: ifne -> 2025
/*     */     //   1617: aload_1
/*     */     //   1618: instanceof net/minecraft/world/entity/player/Player
/*     */     //   1621: ifeq -> 1673
/*     */     //   1624: aload_1
/*     */     //   1625: checkcast net/minecraft/world/entity/player/Player
/*     */     //   1628: astore #29
/*     */     //   1630: new net/minecraft/world/item/ItemStack
/*     */     //   1633: dup
/*     */     //   1634: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModItems.ITEM_BULLET : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1637: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1640: checkcast net/minecraft/world/level/ItemLike
/*     */     //   1643: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
/*     */     //   1646: astore #30
/*     */     //   1648: aload #29
/*     */     //   1650: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   1653: aload #30
/*     */     //   1655: <illegal opcode> test : (Lnet/minecraft/world/item/ItemStack;)Ljava/util/function/Predicate;
/*     */     //   1660: iconst_1
/*     */     //   1661: aload #29
/*     */     //   1663: getfield f_36095_ : Lnet/minecraft/world/inventory/InventoryMenu;
/*     */     //   1666: invokevirtual m_39730_ : ()Lnet/minecraft/world/inventory/CraftingContainer;
/*     */     //   1669: invokevirtual m_36022_ : (Ljava/util/function/Predicate;ILnet/minecraft/world/Container;)I
/*     */     //   1672: pop
/*     */     //   1673: goto -> 2025
/*     */     //   1676: aload #28
/*     */     //   1678: new net/minecraft/resources/ResourceLocation
/*     */     //   1681: dup
/*     */     //   1682: ldc_w 'forge:bow'
/*     */     //   1685: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   1688: invokestatic create : (Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*     */     //   1691: invokevirtual m_204117_ : (Lnet/minecraft/tags/TagKey;)Z
/*     */     //   1694: ifeq -> 1893
/*     */     //   1697: aload_1
/*     */     //   1698: astore #29
/*     */     //   1700: aload #29
/*     */     //   1702: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   1705: astore #30
/*     */     //   1707: aload #30
/*     */     //   1709: invokevirtual m_5776_ : ()Z
/*     */     //   1712: ifne -> 1829
/*     */     //   1715: new net/mcreator/jujutsucraft/procedures/AttackRifleProcedure$2
/*     */     //   1718: dup
/*     */     //   1719: invokespecial <init> : ()V
/*     */     //   1722: aload #30
/*     */     //   1724: aload_1
/*     */     //   1725: aload_1
/*     */     //   1726: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1729: ldc_w 'Damage'
/*     */     //   1732: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1735: d2f
/*     */     //   1736: iconst_0
/*     */     //   1737: ldc2_w 50.0
/*     */     //   1740: dload #16
/*     */     //   1742: dmul
/*     */     //   1743: d2i
/*     */     //   1744: i2b
/*     */     //   1745: invokevirtual getArrow : (Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/Entity;FIB)Lnet/minecraft/world/entity/projectile/Projectile;
/*     */     //   1748: astore #31
/*     */     //   1750: aload #31
/*     */     //   1752: aload #29
/*     */     //   1754: invokevirtual m_20185_ : ()D
/*     */     //   1757: aload #29
/*     */     //   1759: invokevirtual m_20188_ : ()D
/*     */     //   1762: ldc2_w 0.1
/*     */     //   1765: dsub
/*     */     //   1766: aload #29
/*     */     //   1768: invokevirtual m_20189_ : ()D
/*     */     //   1771: invokevirtual m_6034_ : (DDD)V
/*     */     //   1774: aload #31
/*     */     //   1776: aload #29
/*     */     //   1778: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1781: getfield f_82479_ : D
/*     */     //   1784: aload #29
/*     */     //   1786: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1789: getfield f_82480_ : D
/*     */     //   1792: aload #29
/*     */     //   1794: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1797: getfield f_82481_ : D
/*     */     //   1800: iload #26
/*     */     //   1802: ifeq -> 1809
/*     */     //   1805: iconst_5
/*     */     //   1806: goto -> 1810
/*     */     //   1809: iconst_4
/*     */     //   1810: i2d
/*     */     //   1811: dload #16
/*     */     //   1813: dmul
/*     */     //   1814: d2f
/*     */     //   1815: dload #6
/*     */     //   1817: d2f
/*     */     //   1818: invokevirtual m_6686_ : (DDDFF)V
/*     */     //   1821: aload #30
/*     */     //   1823: aload #31
/*     */     //   1825: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
/*     */     //   1828: pop
/*     */     //   1829: getstatic net/minecraft/world/item/enchantment/Enchantments.f_44952_ : Lnet/minecraft/world/item/enchantment/Enchantment;
/*     */     //   1832: aload #28
/*     */     //   1834: invokestatic m_44843_ : (Lnet/minecraft/world/item/enchantment/Enchantment;Lnet/minecraft/world/item/ItemStack;)I
/*     */     //   1837: ifne -> 2025
/*     */     //   1840: aload_1
/*     */     //   1841: instanceof net/minecraft/world/entity/player/Player
/*     */     //   1844: ifeq -> 1890
/*     */     //   1847: aload_1
/*     */     //   1848: checkcast net/minecraft/world/entity/player/Player
/*     */     //   1851: astore #29
/*     */     //   1853: new net/minecraft/world/item/ItemStack
/*     */     //   1856: dup
/*     */     //   1857: getstatic net/minecraft/world/item/Items.f_42412_ : Lnet/minecraft/world/item/Item;
/*     */     //   1860: invokespecial <init> : (Lnet/minecraft/world/level/ItemLike;)V
/*     */     //   1863: astore #30
/*     */     //   1865: aload #29
/*     */     //   1867: invokevirtual m_150109_ : ()Lnet/minecraft/world/entity/player/Inventory;
/*     */     //   1870: aload #30
/*     */     //   1872: <illegal opcode> test : (Lnet/minecraft/world/item/ItemStack;)Ljava/util/function/Predicate;
/*     */     //   1877: iconst_1
/*     */     //   1878: aload #29
/*     */     //   1880: getfield f_36095_ : Lnet/minecraft/world/inventory/InventoryMenu;
/*     */     //   1883: invokevirtual m_39730_ : ()Lnet/minecraft/world/inventory/CraftingContainer;
/*     */     //   1886: invokevirtual m_36022_ : (Ljava/util/function/Predicate;ILnet/minecraft/world/Container;)I
/*     */     //   1889: pop
/*     */     //   1890: goto -> 2025
/*     */     //   1893: aload_1
/*     */     //   1894: astore #29
/*     */     //   1896: aload #29
/*     */     //   1898: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   1901: astore #30
/*     */     //   1903: aload #30
/*     */     //   1905: invokevirtual m_5776_ : ()Z
/*     */     //   1908: ifne -> 2025
/*     */     //   1911: new net/mcreator/jujutsucraft/procedures/AttackRifleProcedure$3
/*     */     //   1914: dup
/*     */     //   1915: invokespecial <init> : ()V
/*     */     //   1918: aload #30
/*     */     //   1920: aload_1
/*     */     //   1921: aload_1
/*     */     //   1922: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1925: ldc_w 'Damage'
/*     */     //   1928: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   1931: d2f
/*     */     //   1932: iconst_0
/*     */     //   1933: ldc2_w 50.0
/*     */     //   1936: dload #16
/*     */     //   1938: dmul
/*     */     //   1939: d2i
/*     */     //   1940: i2b
/*     */     //   1941: invokevirtual getArrow : (Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/Entity;FIB)Lnet/minecraft/world/entity/projectile/Projectile;
/*     */     //   1944: astore #31
/*     */     //   1946: aload #31
/*     */     //   1948: aload #29
/*     */     //   1950: invokevirtual m_20185_ : ()D
/*     */     //   1953: aload #29
/*     */     //   1955: invokevirtual m_20188_ : ()D
/*     */     //   1958: ldc2_w 0.1
/*     */     //   1961: dsub
/*     */     //   1962: aload #29
/*     */     //   1964: invokevirtual m_20189_ : ()D
/*     */     //   1967: invokevirtual m_6034_ : (DDD)V
/*     */     //   1970: aload #31
/*     */     //   1972: aload #29
/*     */     //   1974: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1977: getfield f_82479_ : D
/*     */     //   1980: aload #29
/*     */     //   1982: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1985: getfield f_82480_ : D
/*     */     //   1988: aload #29
/*     */     //   1990: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   1993: getfield f_82481_ : D
/*     */     //   1996: iload #26
/*     */     //   1998: ifeq -> 2005
/*     */     //   2001: iconst_5
/*     */     //   2002: goto -> 2006
/*     */     //   2005: iconst_4
/*     */     //   2006: i2d
/*     */     //   2007: dload #16
/*     */     //   2009: dmul
/*     */     //   2010: d2f
/*     */     //   2011: dload #6
/*     */     //   2013: d2f
/*     */     //   2014: invokevirtual m_6686_ : (DDDFF)V
/*     */     //   2017: aload #30
/*     */     //   2019: aload #31
/*     */     //   2021: invokevirtual m_7967_ : (Lnet/minecraft/world/entity/Entity;)Z
/*     */     //   2024: pop
/*     */     //   2025: aload_1
/*     */     //   2026: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2029: ldc 'cnt1'
/*     */     //   2031: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   2034: bipush #9
/*     */     //   2036: iload #26
/*     */     //   2038: ifeq -> 2046
/*     */     //   2041: bipush #8
/*     */     //   2043: goto -> 2047
/*     */     //   2046: iconst_2
/*     */     //   2047: iadd
/*     */     //   2048: i2d
/*     */     //   2049: dcmpl
/*     */     //   2050: iflt -> 2063
/*     */     //   2053: aload_1
/*     */     //   2054: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2057: ldc 'skill'
/*     */     //   2059: dconst_0
/*     */     //   2060: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   2063: aload_1
/*     */     //   2064: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2067: ldc_w 'attack'
/*     */     //   2070: iconst_1
/*     */     //   2071: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   2074: return
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #39	-> 0
/*     */     //   #40	-> 4
/*     */     //   #41	-> 5
/*     */     //   #42	-> 7
/*     */     //   #43	-> 10
/*     */     //   #44	-> 13
/*     */     //   #45	-> 16
/*     */     //   #46	-> 19
/*     */     //   #47	-> 22
/*     */     //   #48	-> 25
/*     */     //   #49	-> 28
/*     */     //   #50	-> 31
/*     */     //   #51	-> 34
/*     */     //   #52	-> 37
/*     */     //   #53	-> 40
/*     */     //   #54	-> 43
/*     */     //   #55	-> 46
/*     */     //   #56	-> 51
/*     */     //   #57	-> 71
/*     */     //   #58	-> 96
/*     */     //   #59	-> 125
/*     */     //   #60	-> 153
/*     */     //   #61	-> 177
/*     */     //   #63	-> 199
/*     */     //   #64	-> 232
/*     */     //   #65	-> 252
/*     */     //   #66	-> 257
/*     */     //   #67	-> 285
/*     */     //   #68	-> 312
/*     */     //   #69	-> 370
/*     */     //   #70	-> 397
/*     */     //   #72	-> 407
/*     */     //   #73	-> 432
/*     */     //   #74	-> 456
/*     */     //   #76	-> 479
/*     */     //   #77	-> 503
/*     */     //   #78	-> 523
/*     */     //   #79	-> 543
/*     */     //   #80	-> 560
/*     */     //   #81	-> 609
/*     */     //   #82	-> 615
/*     */     //   #83	-> 621
/*     */     //   #84	-> 627
/*     */     //   #85	-> 643
/*     */     //   #86	-> 657
/*     */     //   #87	-> 670
/*     */     //   #88	-> 680
/*     */     //   #89	-> 693
/*     */     //   #90	-> 721
/*     */     //   #91	-> 757
/*     */     //   #92	-> 785
/*     */     //   #93	-> 796
/*     */     //   #94	-> 807
/*     */     //   #95	-> 818
/*     */     //   #96	-> 831
/*     */     //   #97	-> 872
/*     */     //   #98	-> 892
/*     */     //   #99	-> 905
/*     */     //   #100	-> 914
/*     */     //   #101	-> 927
/*     */     //   #102	-> 935
/*     */     //   #104	-> 983
/*     */     //   #107	-> 1025
/*     */     //   #108	-> 1030
/*     */     //   #109	-> 1051
/*     */     //   #110	-> 1068
/*     */     //   #111	-> 1081
/*     */     //   #112	-> 1116
/*     */     //   #113	-> 1129
/*     */     //   #115	-> 1173
/*     */     //   #116	-> 1194
/*     */     //   #117	-> 1207
/*     */     //   #118	-> 1216
/*     */     //   #119	-> 1229
/*     */     //   #120	-> 1237
/*     */     //   #122	-> 1285
/*     */     //   #126	-> 1327
/*     */     //   #127	-> 1366
/*     */     //   #128	-> 1371
/*     */     //   #129	-> 1387
/*     */     //   #130	-> 1392
/*     */     //   #132	-> 1408
/*     */     //   #134	-> 1421
/*     */     //   #135	-> 1425
/*     */     //   #136	-> 1432
/*     */     //   #138	-> 1449
/*     */     //   #140	-> 1454
/*     */     //   #142	-> 1474
/*     */     //   #143	-> 1477
/*     */     //   #144	-> 1484
/*     */     //   #145	-> 1492
/*     */     //   #156	-> 1503
/*     */     //   #157	-> 1527
/*     */     //   #158	-> 1551
/*     */     //   #159	-> 1598
/*     */     //   #162	-> 1606
/*     */     //   #163	-> 1617
/*     */     //   #164	-> 1630
/*     */     //   #165	-> 1648
/*     */     //   #166	-> 1673
/*     */     //   #168	-> 1676
/*     */     //   #170	-> 1697
/*     */     //   #171	-> 1700
/*     */     //   #172	-> 1707
/*     */     //   #173	-> 1715
/*     */     //   #183	-> 1726
/*     */     //   #184	-> 1750
/*     */     //   #185	-> 1774
/*     */     //   #186	-> 1821
/*     */     //   #189	-> 1829
/*     */     //   #190	-> 1840
/*     */     //   #191	-> 1853
/*     */     //   #192	-> 1865
/*     */     //   #193	-> 1890
/*     */     //   #197	-> 1893
/*     */     //   #198	-> 1896
/*     */     //   #199	-> 1903
/*     */     //   #200	-> 1911
/*     */     //   #211	-> 1922
/*     */     //   #212	-> 1946
/*     */     //   #213	-> 1970
/*     */     //   #214	-> 2017
/*     */     //   #219	-> 2025
/*     */     //   #220	-> 2053
/*     */     //   #223	-> 2063
/*     */     //   #224	-> 2074
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   109	8	29	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   138	8	29	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   166	33	30	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   212	40	29	_livingEntity7	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   270	8	29	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   298	8	30	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   325	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   350	8	30	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   383	8	30	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   445	31	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   492	31	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   573	25	29	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   831	41	29	_level	Lnet/minecraft/server/level/ServerLevel;
/*     */     //   905	9	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   927	98	29	_level	Lnet/minecraft/world/level/Level;
/*     */     //   1043	25	29	_level	Lnet/minecraft/world/level/Level;
/*     */     //   1081	35	29	_level	Lnet/minecraft/server/level/ServerLevel;
/*     */     //   1129	41	29	_level	Lnet/minecraft/server/level/ServerLevel;
/*     */     //   1207	9	29	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1229	98	29	_level	Lnet/minecraft/world/level/Level;
/*     */     //   1527	79	31	_entityToSpawn	Lnet/minecraft/world/entity/projectile/Projectile;
/*     */     //   1477	129	29	_shootFrom	Lnet/minecraft/world/entity/Entity;
/*     */     //   1484	122	30	projectileLevel	Lnet/minecraft/world/level/Level;
/*     */     //   1648	25	30	_stktoremove	Lnet/minecraft/world/item/ItemStack;
/*     */     //   1630	43	29	_player	Lnet/minecraft/world/entity/player/Player;
/*     */     //   1750	79	31	_entityToSpawn	Lnet/minecraft/world/entity/projectile/Projectile;
/*     */     //   1700	129	29	_shootFrom	Lnet/minecraft/world/entity/Entity;
/*     */     //   1707	122	30	projectileLevel	Lnet/minecraft/world/level/Level;
/*     */     //   1865	25	30	_stktoremove	Lnet/minecraft/world/item/ItemStack;
/*     */     //   1853	37	29	_player	Lnet/minecraft/world/entity/player/Player;
/*     */     //   1946	79	31	_entityToSpawn	Lnet/minecraft/world/entity/projectile/Projectile;
/*     */     //   1896	129	29	_shootFrom	Lnet/minecraft/world/entity/Entity;
/*     */     //   1903	122	30	projectileLevel	Lnet/minecraft/world/level/Level;
/*     */     //   0	2075	0	world	Lnet/minecraft/world/level/LevelAccessor;
/*     */     //   0	2075	1	entity	Lnet/minecraft/world/entity/Entity;
/*     */     //   7	2068	2	strength	D
/*     */     //   10	2065	4	range	D
/*     */     //   13	2062	6	inaccuracy	D
/*     */     //   16	2059	8	x_pos	D
/*     */     //   19	2056	10	z_pos	D
/*     */     //   22	2053	12	yaw	D
/*     */     //   25	2050	14	dis	D
/*     */     //   28	2047	16	CNT6	D
/*     */     //   31	2044	18	weapon_size	D
/*     */     //   34	2041	20	y_pos	D
/*     */     //   37	2038	22	attack_reach	D
/*     */     //   40	2035	24	pitch	D
/*     */     //   43	2032	26	logic_strong	Z
/*     */     //   46	2029	27	logic_final	Z
/*     */     //   51	2024	28	item_mainHand	Lnet/minecraft/world/item/ItemStack;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\AttackRifleProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */