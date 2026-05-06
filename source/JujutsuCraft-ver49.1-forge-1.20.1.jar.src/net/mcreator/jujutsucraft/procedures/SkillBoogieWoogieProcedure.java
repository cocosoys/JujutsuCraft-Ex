/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import net.minecraft.client.Minecraft;
/*     */ import net.minecraft.server.level.ServerPlayer;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.player.Player;
/*     */ import net.minecraft.world.level.GameType;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ 
/*     */ public class SkillBoogieWoogieProcedure {
/*     */   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
/*     */     // Byte code:
/*     */     //   0: aload #7
/*     */     //   2: ifnonnull -> 6
/*     */     //   5: return
/*     */     //   6: ldc ''
/*     */     //   8: astore #8
/*     */     //   10: dconst_0
/*     */     //   11: dstore #9
/*     */     //   13: dconst_0
/*     */     //   14: dstore #11
/*     */     //   16: dconst_0
/*     */     //   17: dstore #13
/*     */     //   19: dconst_0
/*     */     //   20: dstore #15
/*     */     //   22: dconst_0
/*     */     //   23: dstore #17
/*     */     //   25: dconst_0
/*     */     //   26: dstore #19
/*     */     //   28: dconst_0
/*     */     //   29: dstore #21
/*     */     //   31: iconst_0
/*     */     //   32: istore #23
/*     */     //   34: iconst_0
/*     */     //   35: istore #24
/*     */     //   37: iconst_0
/*     */     //   38: istore #25
/*     */     //   40: iconst_0
/*     */     //   41: istore #26
/*     */     //   43: aconst_null
/*     */     //   44: astore #27
/*     */     //   46: aload #7
/*     */     //   48: instanceof net/minecraft/world/entity/player/Player
/*     */     //   51: istore #25
/*     */     //   53: iconst_0
/*     */     //   54: istore #24
/*     */     //   56: iload #25
/*     */     //   58: ifne -> 249
/*     */     //   61: aload #7
/*     */     //   63: instanceof net/minecraft/world/entity/Mob
/*     */     //   66: ifeq -> 84
/*     */     //   69: aload #7
/*     */     //   71: checkcast net/minecraft/world/entity/Mob
/*     */     //   74: astore #28
/*     */     //   76: aload #28
/*     */     //   78: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   81: goto -> 85
/*     */     //   84: aconst_null
/*     */     //   85: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   88: ifeq -> 249
/*     */     //   91: aload #7
/*     */     //   93: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   96: ldc 'cnt_target'
/*     */     //   98: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   101: ldc2_w 6.0
/*     */     //   104: dcmpl
/*     */     //   105: ifle -> 249
/*     */     //   108: aload #7
/*     */     //   110: instanceof net/minecraft/world/entity/Mob
/*     */     //   113: ifeq -> 131
/*     */     //   116: aload #7
/*     */     //   118: checkcast net/minecraft/world/entity/Mob
/*     */     //   121: astore #29
/*     */     //   123: aload #29
/*     */     //   125: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   128: goto -> 132
/*     */     //   131: aconst_null
/*     */     //   132: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   135: ldc 'skill'
/*     */     //   137: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   140: dconst_0
/*     */     //   141: dcmpl
/*     */     //   142: ifeq -> 249
/*     */     //   145: aload #7
/*     */     //   147: instanceof net/minecraft/world/entity/Mob
/*     */     //   150: ifeq -> 168
/*     */     //   153: aload #7
/*     */     //   155: checkcast net/minecraft/world/entity/Mob
/*     */     //   158: astore #30
/*     */     //   160: aload #30
/*     */     //   162: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   165: goto -> 169
/*     */     //   168: aconst_null
/*     */     //   169: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   172: ldc 'Damage'
/*     */     //   174: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   177: dconst_0
/*     */     //   178: dcmpl
/*     */     //   179: ifle -> 249
/*     */     //   182: aload #7
/*     */     //   184: instanceof net/minecraft/world/entity/Mob
/*     */     //   187: ifeq -> 205
/*     */     //   190: aload #7
/*     */     //   192: checkcast net/minecraft/world/entity/Mob
/*     */     //   195: astore #31
/*     */     //   197: aload #31
/*     */     //   199: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   202: goto -> 206
/*     */     //   205: aconst_null
/*     */     //   206: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   209: ldc 'attack'
/*     */     //   211: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   214: ifne -> 249
/*     */     //   217: iconst_1
/*     */     //   218: istore #24
/*     */     //   220: aload #7
/*     */     //   222: instanceof net/minecraft/world/entity/Mob
/*     */     //   225: ifeq -> 243
/*     */     //   228: aload #7
/*     */     //   230: checkcast net/minecraft/world/entity/Mob
/*     */     //   233: astore #32
/*     */     //   235: aload #32
/*     */     //   237: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   240: goto -> 244
/*     */     //   243: aconst_null
/*     */     //   244: invokevirtual m_20149_ : ()Ljava/lang/String;
/*     */     //   247: astore #8
/*     */     //   249: new net/minecraft/world/phys/Vec3
/*     */     //   252: dup
/*     */     //   253: dload_1
/*     */     //   254: dload_3
/*     */     //   255: dload #5
/*     */     //   257: invokespecial <init> : (DDD)V
/*     */     //   260: astore #28
/*     */     //   262: aload_0
/*     */     //   263: ldc net/minecraft/world/entity/Entity
/*     */     //   265: new net/minecraft/world/phys/AABB
/*     */     //   268: dup
/*     */     //   269: aload #28
/*     */     //   271: aload #28
/*     */     //   273: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
/*     */     //   276: ldc2_w 16.0
/*     */     //   279: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
/*     */     //   282: <illegal opcode> test : ()Ljava/util/function/Predicate;
/*     */     //   287: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
/*     */     //   292: astore #29
/*     */     //   294: aload #29
/*     */     //   296: invokeinterface iterator : ()Ljava/util/Iterator;
/*     */     //   301: astore #30
/*     */     //   303: aload #30
/*     */     //   305: invokeinterface hasNext : ()Z
/*     */     //   310: ifeq -> 739
/*     */     //   313: aload #30
/*     */     //   315: invokeinterface next : ()Ljava/lang/Object;
/*     */     //   320: checkcast net/minecraft/world/entity/Entity
/*     */     //   323: astore #31
/*     */     //   325: aload #7
/*     */     //   327: aload #31
/*     */     //   329: if_acmpeq -> 736
/*     */     //   332: aload_0
/*     */     //   333: aload #7
/*     */     //   335: aload #31
/*     */     //   337: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
/*     */     //   340: istore #26
/*     */     //   342: iload #26
/*     */     //   344: ifeq -> 421
/*     */     //   347: aload #31
/*     */     //   349: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   352: ldc 'skill'
/*     */     //   354: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   357: dconst_0
/*     */     //   358: dcmpl
/*     */     //   359: ifeq -> 421
/*     */     //   362: aload #31
/*     */     //   364: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   367: ldc 'Damage'
/*     */     //   369: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   372: dconst_0
/*     */     //   373: dcmpl
/*     */     //   374: ifle -> 421
/*     */     //   377: aload #31
/*     */     //   379: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   382: ldc 'betrayal'
/*     */     //   384: iconst_1
/*     */     //   385: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   388: iload #25
/*     */     //   390: ifne -> 421
/*     */     //   393: iload #24
/*     */     //   395: ifne -> 421
/*     */     //   398: aload #31
/*     */     //   400: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   403: ldc 'attack'
/*     */     //   405: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   408: ifne -> 421
/*     */     //   411: iconst_1
/*     */     //   412: istore #24
/*     */     //   414: aload #31
/*     */     //   416: invokevirtual m_20149_ : ()Ljava/lang/String;
/*     */     //   419: astore #8
/*     */     //   421: aload #31
/*     */     //   423: instanceof net/minecraft/world/entity/projectile/Projectile
/*     */     //   426: ifeq -> 447
/*     */     //   429: aload #31
/*     */     //   431: checkcast net/minecraft/world/entity/projectile/Projectile
/*     */     //   434: astore #32
/*     */     //   436: aload #32
/*     */     //   438: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   441: invokevirtual m_82553_ : ()D
/*     */     //   444: goto -> 448
/*     */     //   447: dconst_0
/*     */     //   448: dconst_0
/*     */     //   449: dcmpl
/*     */     //   450: ifeq -> 486
/*     */     //   453: aload #31
/*     */     //   455: instanceof net/minecraft/world/entity/projectile/Projectile
/*     */     //   458: ifeq -> 486
/*     */     //   461: aload #31
/*     */     //   463: checkcast net/minecraft/world/entity/projectile/Projectile
/*     */     //   466: astore #33
/*     */     //   468: aload #7
/*     */     //   470: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   473: ifeq -> 486
/*     */     //   476: aload #33
/*     */     //   478: aload #7
/*     */     //   480: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   483: invokevirtual m_5602_ : (Lnet/minecraft/world/entity/Entity;)V
/*     */     //   486: aload #31
/*     */     //   488: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
/*     */     //   491: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
/*     */     //   494: new net/minecraft/resources/ResourceLocation
/*     */     //   497: dup
/*     */     //   498: ldc 'forge:ranged_ammo'
/*     */     //   500: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   503: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*     */     //   506: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
/*     */     //   509: ifeq -> 517
/*     */     //   512: iload #26
/*     */     //   514: ifne -> 549
/*     */     //   517: aload #31
/*     */     //   519: instanceof net/minecraft/world/entity/projectile/Projectile
/*     */     //   522: ifeq -> 543
/*     */     //   525: aload #31
/*     */     //   527: checkcast net/minecraft/world/entity/projectile/Projectile
/*     */     //   530: astore #32
/*     */     //   532: aload #32
/*     */     //   534: invokevirtual m_20184_ : ()Lnet/minecraft/world/phys/Vec3;
/*     */     //   537: invokevirtual m_82553_ : ()D
/*     */     //   540: goto -> 544
/*     */     //   543: dconst_0
/*     */     //   544: dconst_0
/*     */     //   545: dcmpl
/*     */     //   546: ifle -> 736
/*     */     //   549: aload #31
/*     */     //   551: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   554: ldc 'OWNER_UUID'
/*     */     //   556: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   559: aload #7
/*     */     //   561: invokevirtual m_20149_ : ()Ljava/lang/String;
/*     */     //   564: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */     //   567: ifne -> 736
/*     */     //   570: aload #31
/*     */     //   572: invokevirtual m_20149_ : ()Ljava/lang/String;
/*     */     //   575: astore #8
/*     */     //   577: aload_0
/*     */     //   578: aload #31
/*     */     //   580: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   583: ldc 'OWNER_UUID'
/*     */     //   585: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   588: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
/*     */     //   591: astore #27
/*     */     //   593: aload #27
/*     */     //   595: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   598: ifeq -> 713
/*     */     //   601: aload #27
/*     */     //   603: instanceof net/minecraft/world/entity/player/Player
/*     */     //   606: ifeq -> 672
/*     */     //   609: aload #27
/*     */     //   611: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*     */     //   614: aconst_null
/*     */     //   615: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*     */     //   618: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   621: dup
/*     */     //   622: invokespecial <init> : ()V
/*     */     //   625: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   628: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   631: getfield PlayerCursePower : D
/*     */     //   634: dconst_0
/*     */     //   635: dcmpl
/*     */     //   636: ifeq -> 713
/*     */     //   639: new net/mcreator/jujutsucraft/procedures/SkillBoogieWoogieProcedure$1
/*     */     //   642: dup
/*     */     //   643: invokespecial <init> : ()V
/*     */     //   646: aload #27
/*     */     //   648: invokevirtual checkGamemode : (Lnet/minecraft/world/entity/Entity;)Z
/*     */     //   651: ifne -> 713
/*     */     //   654: new net/mcreator/jujutsucraft/procedures/SkillBoogieWoogieProcedure$2
/*     */     //   657: dup
/*     */     //   658: invokespecial <init> : ()V
/*     */     //   661: aload #27
/*     */     //   663: invokevirtual checkGamemode : (Lnet/minecraft/world/entity/Entity;)Z
/*     */     //   666: ifeq -> 698
/*     */     //   669: goto -> 713
/*     */     //   672: aload #27
/*     */     //   674: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
/*     */     //   677: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
/*     */     //   680: new net/minecraft/resources/ResourceLocation
/*     */     //   683: dup
/*     */     //   684: ldc 'forge:no_curse_power'
/*     */     //   686: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   689: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*     */     //   692: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
/*     */     //   695: ifne -> 713
/*     */     //   698: iconst_1
/*     */     //   699: istore #24
/*     */     //   701: aload #31
/*     */     //   703: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   706: ldc 'OWNER_UUID'
/*     */     //   708: invokevirtual m_128461_ : (Ljava/lang/String;)Ljava/lang/String;
/*     */     //   711: astore #8
/*     */     //   713: aload #31
/*     */     //   715: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   718: ldc 'OWNER_UUID'
/*     */     //   720: ldc ''
/*     */     //   722: invokevirtual m_128359_ : (Ljava/lang/String;Ljava/lang/String;)V
/*     */     //   725: aload #31
/*     */     //   727: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   730: ldc 'betrayal'
/*     */     //   732: iconst_1
/*     */     //   733: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   736: goto -> 303
/*     */     //   739: iload #24
/*     */     //   741: ifne -> 1030
/*     */     //   744: new net/minecraft/world/phys/Vec3
/*     */     //   747: dup
/*     */     //   748: dload_1
/*     */     //   749: dload_3
/*     */     //   750: dload #5
/*     */     //   752: invokespecial <init> : (DDD)V
/*     */     //   755: astore #28
/*     */     //   757: aload_0
/*     */     //   758: ldc net/minecraft/world/entity/Entity
/*     */     //   760: new net/minecraft/world/phys/AABB
/*     */     //   763: dup
/*     */     //   764: aload #28
/*     */     //   766: aload #28
/*     */     //   768: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
/*     */     //   771: ldc2_w 4.0
/*     */     //   774: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
/*     */     //   777: <illegal opcode> test : ()Ljava/util/function/Predicate;
/*     */     //   782: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
/*     */     //   787: astore #29
/*     */     //   789: aload #29
/*     */     //   791: invokeinterface iterator : ()Ljava/util/Iterator;
/*     */     //   796: astore #30
/*     */     //   798: aload #30
/*     */     //   800: invokeinterface hasNext : ()Z
/*     */     //   805: ifeq -> 1030
/*     */     //   808: aload #30
/*     */     //   810: invokeinterface next : ()Ljava/lang/Object;
/*     */     //   815: checkcast net/minecraft/world/entity/Entity
/*     */     //   818: astore #31
/*     */     //   820: aload #7
/*     */     //   822: aload #31
/*     */     //   824: if_acmpeq -> 1027
/*     */     //   827: aload #31
/*     */     //   829: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   832: ldc 'skill'
/*     */     //   834: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   837: dconst_0
/*     */     //   838: dcmpl
/*     */     //   839: ifeq -> 1027
/*     */     //   842: aload #31
/*     */     //   844: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   847: ldc 'attack'
/*     */     //   849: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   852: ifeq -> 1027
/*     */     //   855: aload #31
/*     */     //   857: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   860: ldc 'PRESS_Z'
/*     */     //   862: invokevirtual m_128471_ : (Ljava/lang/String;)Z
/*     */     //   865: ifeq -> 1027
/*     */     //   868: aload #31
/*     */     //   870: instanceof net/minecraft/world/entity/player/Player
/*     */     //   873: ifeq -> 939
/*     */     //   876: aload #31
/*     */     //   878: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*     */     //   881: aconst_null
/*     */     //   882: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*     */     //   885: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   888: dup
/*     */     //   889: invokespecial <init> : ()V
/*     */     //   892: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   895: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   898: getfield PlayerCursePower : D
/*     */     //   901: dconst_0
/*     */     //   902: dcmpl
/*     */     //   903: ifeq -> 1027
/*     */     //   906: new net/mcreator/jujutsucraft/procedures/SkillBoogieWoogieProcedure$3
/*     */     //   909: dup
/*     */     //   910: invokespecial <init> : ()V
/*     */     //   913: aload #31
/*     */     //   915: invokevirtual checkGamemode : (Lnet/minecraft/world/entity/Entity;)Z
/*     */     //   918: ifne -> 1027
/*     */     //   921: new net/mcreator/jujutsucraft/procedures/SkillBoogieWoogieProcedure$4
/*     */     //   924: dup
/*     */     //   925: invokespecial <init> : ()V
/*     */     //   928: aload #31
/*     */     //   930: invokevirtual checkGamemode : (Lnet/minecraft/world/entity/Entity;)Z
/*     */     //   933: ifeq -> 965
/*     */     //   936: goto -> 1027
/*     */     //   939: aload #31
/*     */     //   941: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
/*     */     //   944: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
/*     */     //   947: new net/minecraft/resources/ResourceLocation
/*     */     //   950: dup
/*     */     //   951: ldc 'forge:no_curse_power'
/*     */     //   953: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   956: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*     */     //   959: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
/*     */     //   962: ifne -> 1027
/*     */     //   965: aload_0
/*     */     //   966: aload #7
/*     */     //   968: aload #31
/*     */     //   970: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
/*     */     //   973: ifeq -> 1027
/*     */     //   976: aload #31
/*     */     //   978: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
/*     */     //   981: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
/*     */     //   984: new net/minecraft/resources/ResourceLocation
/*     */     //   987: dup
/*     */     //   988: ldc 'forge:ranged_ammo'
/*     */     //   990: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   993: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*     */     //   996: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
/*     */     //   999: ifne -> 1014
/*     */     //   1002: aload #31
/*     */     //   1004: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1007: ldc_w 'cnt6'
/*     */     //   1010: dconst_0
/*     */     //   1011: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1014: iconst_1
/*     */     //   1015: istore #24
/*     */     //   1017: aload #31
/*     */     //   1019: invokevirtual m_20149_ : ()Ljava/lang/String;
/*     */     //   1022: astore #8
/*     */     //   1024: goto -> 1030
/*     */     //   1027: goto -> 798
/*     */     //   1030: iload #25
/*     */     //   1032: ifeq -> 1449
/*     */     //   1035: iload #24
/*     */     //   1037: ifne -> 1449
/*     */     //   1040: ldc2_w 32.0
/*     */     //   1043: dstore #21
/*     */     //   1045: iconst_0
/*     */     //   1046: istore #28
/*     */     //   1048: iload #28
/*     */     //   1050: bipush #6
/*     */     //   1052: if_icmpge -> 1449
/*     */     //   1055: aload #7
/*     */     //   1057: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   1060: new net/minecraft/world/level/ClipContext
/*     */     //   1063: dup
/*     */     //   1064: aload #7
/*     */     //   1066: fconst_1
/*     */     //   1067: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1070: aload #7
/*     */     //   1072: fconst_1
/*     */     //   1073: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1076: aload #7
/*     */     //   1078: fconst_1
/*     */     //   1079: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1082: dload #21
/*     */     //   1084: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1087: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1090: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
/*     */     //   1093: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
/*     */     //   1096: aload #7
/*     */     //   1098: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   1101: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
/*     */     //   1104: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
/*     */     //   1107: invokevirtual m_123341_ : ()I
/*     */     //   1110: i2d
/*     */     //   1111: dstore #15
/*     */     //   1113: aload #7
/*     */     //   1115: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   1118: new net/minecraft/world/level/ClipContext
/*     */     //   1121: dup
/*     */     //   1122: aload #7
/*     */     //   1124: fconst_1
/*     */     //   1125: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1128: aload #7
/*     */     //   1130: fconst_1
/*     */     //   1131: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1134: aload #7
/*     */     //   1136: fconst_1
/*     */     //   1137: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1140: dload #21
/*     */     //   1142: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1145: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1148: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
/*     */     //   1151: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
/*     */     //   1154: aload #7
/*     */     //   1156: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   1159: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
/*     */     //   1162: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
/*     */     //   1165: invokevirtual m_123342_ : ()I
/*     */     //   1168: i2d
/*     */     //   1169: dstore #17
/*     */     //   1171: aload #7
/*     */     //   1173: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   1176: new net/minecraft/world/level/ClipContext
/*     */     //   1179: dup
/*     */     //   1180: aload #7
/*     */     //   1182: fconst_1
/*     */     //   1183: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1186: aload #7
/*     */     //   1188: fconst_1
/*     */     //   1189: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1192: aload #7
/*     */     //   1194: fconst_1
/*     */     //   1195: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1198: dload #21
/*     */     //   1200: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1203: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1206: getstatic net/minecraft/world/level/ClipContext$Block.VISUAL : Lnet/minecraft/world/level/ClipContext$Block;
/*     */     //   1209: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
/*     */     //   1212: aload #7
/*     */     //   1214: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   1217: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
/*     */     //   1220: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
/*     */     //   1223: invokevirtual m_123343_ : ()I
/*     */     //   1226: i2d
/*     */     //   1227: dstore #19
/*     */     //   1229: new net/minecraft/world/phys/Vec3
/*     */     //   1232: dup
/*     */     //   1233: dload #15
/*     */     //   1235: dload #17
/*     */     //   1237: dload #19
/*     */     //   1239: invokespecial <init> : (DDD)V
/*     */     //   1242: astore #29
/*     */     //   1244: aload_0
/*     */     //   1245: ldc net/minecraft/world/entity/Entity
/*     */     //   1247: new net/minecraft/world/phys/AABB
/*     */     //   1250: dup
/*     */     //   1251: aload #29
/*     */     //   1253: aload #29
/*     */     //   1255: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
/*     */     //   1258: ldc2_w 6.0
/*     */     //   1261: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
/*     */     //   1264: <illegal opcode> test : ()Ljava/util/function/Predicate;
/*     */     //   1269: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
/*     */     //   1274: astore #30
/*     */     //   1276: aload #30
/*     */     //   1278: invokeinterface iterator : ()Ljava/util/Iterator;
/*     */     //   1283: astore #31
/*     */     //   1285: aload #31
/*     */     //   1287: invokeinterface hasNext : ()Z
/*     */     //   1292: ifeq -> 1427
/*     */     //   1295: aload #31
/*     */     //   1297: invokeinterface next : ()Ljava/lang/Object;
/*     */     //   1302: checkcast net/minecraft/world/entity/Entity
/*     */     //   1305: astore #32
/*     */     //   1307: aload #7
/*     */     //   1309: aload #32
/*     */     //   1311: if_acmpeq -> 1424
/*     */     //   1314: aload #32
/*     */     //   1316: instanceof net/minecraft/world/entity/player/Player
/*     */     //   1319: ifeq -> 1385
/*     */     //   1322: aload #32
/*     */     //   1324: getstatic net/mcreator/jujutsucraft/network/JujutsucraftModVariables.PLAYER_VARIABLES_CAPABILITY : Lnet/minecraftforge/common/capabilities/Capability;
/*     */     //   1327: aconst_null
/*     */     //   1328: invokevirtual getCapability : (Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/core/Direction;)Lnet/minecraftforge/common/util/LazyOptional;
/*     */     //   1331: new net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   1334: dup
/*     */     //   1335: invokespecial <init> : ()V
/*     */     //   1338: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */     //   1341: checkcast net/mcreator/jujutsucraft/network/JujutsucraftModVariables$PlayerVariables
/*     */     //   1344: getfield PlayerCursePower : D
/*     */     //   1347: dconst_0
/*     */     //   1348: dcmpl
/*     */     //   1349: ifeq -> 1424
/*     */     //   1352: new net/mcreator/jujutsucraft/procedures/SkillBoogieWoogieProcedure$5
/*     */     //   1355: dup
/*     */     //   1356: invokespecial <init> : ()V
/*     */     //   1359: aload #32
/*     */     //   1361: invokevirtual checkGamemode : (Lnet/minecraft/world/entity/Entity;)Z
/*     */     //   1364: ifne -> 1424
/*     */     //   1367: new net/mcreator/jujutsucraft/procedures/SkillBoogieWoogieProcedure$6
/*     */     //   1370: dup
/*     */     //   1371: invokespecial <init> : ()V
/*     */     //   1374: aload #32
/*     */     //   1376: invokevirtual checkGamemode : (Lnet/minecraft/world/entity/Entity;)Z
/*     */     //   1379: ifeq -> 1411
/*     */     //   1382: goto -> 1424
/*     */     //   1385: aload #32
/*     */     //   1387: invokevirtual m_6095_ : ()Lnet/minecraft/world/entity/EntityType;
/*     */     //   1390: getstatic net/minecraft/core/registries/Registries.f_256939_ : Lnet/minecraft/resources/ResourceKey;
/*     */     //   1393: new net/minecraft/resources/ResourceLocation
/*     */     //   1396: dup
/*     */     //   1397: ldc 'forge:no_curse_power'
/*     */     //   1399: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   1402: invokestatic m_203882_ : (Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/tags/TagKey;
/*     */     //   1405: invokevirtual m_204039_ : (Lnet/minecraft/tags/TagKey;)Z
/*     */     //   1408: ifne -> 1424
/*     */     //   1411: iconst_1
/*     */     //   1412: istore #24
/*     */     //   1414: aload #32
/*     */     //   1416: invokevirtual m_20149_ : ()Ljava/lang/String;
/*     */     //   1419: astore #8
/*     */     //   1421: goto -> 1427
/*     */     //   1424: goto -> 1285
/*     */     //   1427: dload #21
/*     */     //   1429: ldc2_w 4.0
/*     */     //   1432: dsub
/*     */     //   1433: dstore #21
/*     */     //   1435: iload #24
/*     */     //   1437: ifeq -> 1443
/*     */     //   1440: goto -> 1449
/*     */     //   1443: iinc #28, 1
/*     */     //   1446: goto -> 1048
/*     */     //   1449: iload #25
/*     */     //   1451: ifne -> 1459
/*     */     //   1454: iload #24
/*     */     //   1456: ifeq -> 2010
/*     */     //   1459: aload #7
/*     */     //   1461: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1464: ifeq -> 1483
/*     */     //   1467: aload #7
/*     */     //   1469: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1472: astore #28
/*     */     //   1474: aload #28
/*     */     //   1476: getstatic net/minecraft/world/InteractionHand.MAIN_HAND : Lnet/minecraft/world/InteractionHand;
/*     */     //   1479: iconst_1
/*     */     //   1480: invokevirtual m_21011_ : (Lnet/minecraft/world/InteractionHand;Z)V
/*     */     //   1483: aload #7
/*     */     //   1485: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1488: ifeq -> 1538
/*     */     //   1491: aload #7
/*     */     //   1493: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1496: astore #28
/*     */     //   1498: aload #28
/*     */     //   1500: invokevirtual m_21204_ : ()Lnet/minecraft/world/entity/ai/attributes/AttributeMap;
/*     */     //   1503: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1506: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1509: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   1512: invokevirtual m_22171_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Z
/*     */     //   1515: ifeq -> 1538
/*     */     //   1518: aload #28
/*     */     //   1520: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModAttributes.ANIMATION_1 : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1523: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1526: checkcast net/minecraft/world/entity/ai/attributes/Attribute
/*     */     //   1529: invokevirtual m_21051_ : (Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;
/*     */     //   1532: ldc2_w -17.0
/*     */     //   1535: invokevirtual m_22100_ : (D)V
/*     */     //   1538: aload_0
/*     */     //   1539: aload #7
/*     */     //   1541: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   1544: aload_0
/*     */     //   1545: instanceof net/minecraft/world/level/Level
/*     */     //   1548: ifeq -> 1643
/*     */     //   1551: aload_0
/*     */     //   1552: checkcast net/minecraft/world/level/Level
/*     */     //   1555: astore #28
/*     */     //   1557: aload #28
/*     */     //   1559: invokevirtual m_5776_ : ()Z
/*     */     //   1562: ifne -> 1607
/*     */     //   1565: aload #28
/*     */     //   1567: aconst_null
/*     */     //   1568: dload_1
/*     */     //   1569: dload_3
/*     */     //   1570: dload #5
/*     */     //   1572: invokestatic m_274561_ : (DDD)Lnet/minecraft/core/BlockPos;
/*     */     //   1575: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   1578: new net/minecraft/resources/ResourceLocation
/*     */     //   1581: dup
/*     */     //   1582: ldc_w 'jujutsucraft:clap'
/*     */     //   1585: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   1588: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   1593: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   1596: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   1599: fconst_1
/*     */     //   1600: fconst_1
/*     */     //   1601: invokevirtual m_5594_ : (Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V
/*     */     //   1604: goto -> 1643
/*     */     //   1607: aload #28
/*     */     //   1609: dload_1
/*     */     //   1610: dload_3
/*     */     //   1611: dload #5
/*     */     //   1613: getstatic net/minecraftforge/registries/ForgeRegistries.SOUND_EVENTS : Lnet/minecraftforge/registries/IForgeRegistry;
/*     */     //   1616: new net/minecraft/resources/ResourceLocation
/*     */     //   1619: dup
/*     */     //   1620: ldc_w 'jujutsucraft:clap'
/*     */     //   1623: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   1626: invokeinterface getValue : (Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;
/*     */     //   1631: checkcast net/minecraft/sounds/SoundEvent
/*     */     //   1634: getstatic net/minecraft/sounds/SoundSource.NEUTRAL : Lnet/minecraft/sounds/SoundSource;
/*     */     //   1637: fconst_1
/*     */     //   1638: fconst_1
/*     */     //   1639: iconst_0
/*     */     //   1640: invokevirtual m_7785_ : (DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V
/*     */     //   1643: aload_0
/*     */     //   1644: instanceof net/minecraft/server/level/ServerLevel
/*     */     //   1647: ifeq -> 1870
/*     */     //   1650: aload_0
/*     */     //   1651: checkcast net/minecraft/server/level/ServerLevel
/*     */     //   1654: astore #28
/*     */     //   1656: aload #28
/*     */     //   1658: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModParticleTypes.PARTICLE_CURSE_POWER_BLUE : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1661: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   1664: checkcast net/minecraft/core/particles/SimpleParticleType
/*     */     //   1667: aload #7
/*     */     //   1669: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   1672: new net/minecraft/world/level/ClipContext
/*     */     //   1675: dup
/*     */     //   1676: aload #7
/*     */     //   1678: fconst_1
/*     */     //   1679: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1682: aload #7
/*     */     //   1684: fconst_1
/*     */     //   1685: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1688: aload #7
/*     */     //   1690: fconst_1
/*     */     //   1691: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1694: fconst_1
/*     */     //   1695: aload #7
/*     */     //   1697: invokevirtual m_20205_ : ()F
/*     */     //   1700: fadd
/*     */     //   1701: f2d
/*     */     //   1702: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1705: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1708: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
/*     */     //   1711: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
/*     */     //   1714: aload #7
/*     */     //   1716: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   1719: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
/*     */     //   1722: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
/*     */     //   1725: invokevirtual m_123341_ : ()I
/*     */     //   1728: i2d
/*     */     //   1729: aload #7
/*     */     //   1731: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   1734: new net/minecraft/world/level/ClipContext
/*     */     //   1737: dup
/*     */     //   1738: aload #7
/*     */     //   1740: fconst_1
/*     */     //   1741: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1744: aload #7
/*     */     //   1746: fconst_1
/*     */     //   1747: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1750: aload #7
/*     */     //   1752: fconst_1
/*     */     //   1753: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1756: fconst_1
/*     */     //   1757: aload #7
/*     */     //   1759: invokevirtual m_20205_ : ()F
/*     */     //   1762: fadd
/*     */     //   1763: f2d
/*     */     //   1764: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1767: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1770: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
/*     */     //   1773: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
/*     */     //   1776: aload #7
/*     */     //   1778: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   1781: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
/*     */     //   1784: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
/*     */     //   1787: invokevirtual m_123342_ : ()I
/*     */     //   1790: i2d
/*     */     //   1791: aload #7
/*     */     //   1793: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   1796: new net/minecraft/world/level/ClipContext
/*     */     //   1799: dup
/*     */     //   1800: aload #7
/*     */     //   1802: fconst_1
/*     */     //   1803: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1806: aload #7
/*     */     //   1808: fconst_1
/*     */     //   1809: invokevirtual m_20299_ : (F)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1812: aload #7
/*     */     //   1814: fconst_1
/*     */     //   1815: invokevirtual m_20252_ : (F)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1818: fconst_1
/*     */     //   1819: aload #7
/*     */     //   1821: invokevirtual m_20205_ : ()F
/*     */     //   1824: fadd
/*     */     //   1825: f2d
/*     */     //   1826: invokevirtual m_82490_ : (D)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1829: invokevirtual m_82549_ : (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
/*     */     //   1832: getstatic net/minecraft/world/level/ClipContext$Block.OUTLINE : Lnet/minecraft/world/level/ClipContext$Block;
/*     */     //   1835: getstatic net/minecraft/world/level/ClipContext$Fluid.NONE : Lnet/minecraft/world/level/ClipContext$Fluid;
/*     */     //   1838: aload #7
/*     */     //   1840: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)V
/*     */     //   1843: invokevirtual m_45547_ : (Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;
/*     */     //   1846: invokevirtual m_82425_ : ()Lnet/minecraft/core/BlockPos;
/*     */     //   1849: invokevirtual m_123343_ : ()I
/*     */     //   1852: i2d
/*     */     //   1853: iconst_1
/*     */     //   1854: ldc2_w 0.1
/*     */     //   1857: ldc2_w 0.1
/*     */     //   1860: ldc2_w 0.1
/*     */     //   1863: ldc2_w 0.2
/*     */     //   1866: invokevirtual m_8767_ : (Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I
/*     */     //   1869: pop
/*     */     //   1870: new net/minecraft/world/phys/Vec3
/*     */     //   1873: dup
/*     */     //   1874: dload_1
/*     */     //   1875: dload_3
/*     */     //   1876: dload #5
/*     */     //   1878: invokespecial <init> : (DDD)V
/*     */     //   1881: astore #28
/*     */     //   1883: aload_0
/*     */     //   1884: ldc net/minecraft/world/entity/Entity
/*     */     //   1886: new net/minecraft/world/phys/AABB
/*     */     //   1889: dup
/*     */     //   1890: aload #28
/*     */     //   1892: aload #28
/*     */     //   1894: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
/*     */     //   1897: ldc2_w 12.0
/*     */     //   1900: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
/*     */     //   1903: <illegal opcode> test : ()Ljava/util/function/Predicate;
/*     */     //   1908: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
/*     */     //   1913: astore #29
/*     */     //   1915: aload #29
/*     */     //   1917: invokeinterface iterator : ()Ljava/util/Iterator;
/*     */     //   1922: astore #30
/*     */     //   1924: aload #30
/*     */     //   1926: invokeinterface hasNext : ()Z
/*     */     //   1931: ifeq -> 2010
/*     */     //   1934: aload #30
/*     */     //   1936: invokeinterface next : ()Ljava/lang/Object;
/*     */     //   1941: checkcast net/minecraft/world/entity/Entity
/*     */     //   1944: astore #31
/*     */     //   1946: aload #7
/*     */     //   1948: aload #31
/*     */     //   1950: if_acmpeq -> 2007
/*     */     //   1953: aload_0
/*     */     //   1954: aload #7
/*     */     //   1956: aload #31
/*     */     //   1958: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
/*     */     //   1961: ifeq -> 2007
/*     */     //   1964: aload #31
/*     */     //   1966: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   1969: ldc 'cnt_target'
/*     */     //   1971: ldc2_w -5.0
/*     */     //   1974: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   1977: aload #31
/*     */     //   1979: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   1982: ifeq -> 2007
/*     */     //   1985: aload #31
/*     */     //   1987: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   1990: astore #32
/*     */     //   1992: aload #32
/*     */     //   1994: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   1997: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   2000: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   2003: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   2006: pop
/*     */     //   2007: goto -> 1924
/*     */     //   2010: iload #24
/*     */     //   2012: ifeq -> 2600
/*     */     //   2015: aload_0
/*     */     //   2016: aload #8
/*     */     //   2018: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;)Lnet/minecraft/world/entity/Entity;
/*     */     //   2021: astore #27
/*     */     //   2023: aload #27
/*     */     //   2025: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2028: ifeq -> 2600
/*     */     //   2031: aload #7
/*     */     //   2033: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2036: ifeq -> 2151
/*     */     //   2039: aload #7
/*     */     //   2041: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2044: astore #28
/*     */     //   2046: aload #28
/*     */     //   2048: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   2051: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   2054: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   2057: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   2060: ifeq -> 2151
/*     */     //   2063: aload #27
/*     */     //   2065: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2068: ifeq -> 2095
/*     */     //   2071: aload #27
/*     */     //   2073: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2076: astore #29
/*     */     //   2078: aload #29
/*     */     //   2080: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   2083: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   2086: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   2089: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   2092: ifne -> 2215
/*     */     //   2095: aload #27
/*     */     //   2097: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2100: ifeq -> 2147
/*     */     //   2103: aload #27
/*     */     //   2105: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2108: astore #30
/*     */     //   2110: aload #30
/*     */     //   2112: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   2115: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   2118: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   2121: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   2124: ifeq -> 2147
/*     */     //   2127: aload #30
/*     */     //   2129: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   2132: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   2135: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   2138: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*     */     //   2141: invokevirtual m_19564_ : ()I
/*     */     //   2144: goto -> 2148
/*     */     //   2147: iconst_0
/*     */     //   2148: ifgt -> 2215
/*     */     //   2151: aload #7
/*     */     //   2153: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2156: ifeq -> 2183
/*     */     //   2159: aload #7
/*     */     //   2161: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2164: astore #31
/*     */     //   2166: aload #31
/*     */     //   2168: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   2171: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   2174: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   2177: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   2180: ifne -> 2600
/*     */     //   2183: aload #27
/*     */     //   2185: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2188: ifeq -> 2215
/*     */     //   2191: aload #27
/*     */     //   2193: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2196: astore #32
/*     */     //   2198: aload #32
/*     */     //   2200: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   2203: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   2206: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   2209: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   2212: ifne -> 2600
/*     */     //   2215: aload #7
/*     */     //   2217: invokevirtual m_8127_ : ()V
/*     */     //   2220: aload #27
/*     */     //   2222: invokevirtual m_8127_ : ()V
/*     */     //   2225: aload #27
/*     */     //   2227: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2230: ldc 'betrayal'
/*     */     //   2232: iconst_1
/*     */     //   2233: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*     */     //   2236: aload #27
/*     */     //   2238: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2241: ifeq -> 2266
/*     */     //   2244: aload #27
/*     */     //   2246: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2249: astore #33
/*     */     //   2251: aload #33
/*     */     //   2253: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.GUARD : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   2256: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   2259: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   2262: invokevirtual m_21195_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   2265: pop
/*     */     //   2266: aload #27
/*     */     //   2268: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2271: ldc 'cnt_target'
/*     */     //   2273: ldc2_w -5.0
/*     */     //   2276: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   2279: aload #27
/*     */     //   2281: invokevirtual m_20185_ : ()D
/*     */     //   2284: dstore #15
/*     */     //   2286: aload #27
/*     */     //   2288: invokevirtual m_20186_ : ()D
/*     */     //   2291: dstore #17
/*     */     //   2293: aload #27
/*     */     //   2295: invokevirtual m_20189_ : ()D
/*     */     //   2298: dstore #19
/*     */     //   2300: aload #27
/*     */     //   2302: astore #33
/*     */     //   2304: aload #33
/*     */     //   2306: aload #7
/*     */     //   2308: invokevirtual m_20185_ : ()D
/*     */     //   2311: aload #7
/*     */     //   2313: invokevirtual m_20186_ : ()D
/*     */     //   2316: aload #7
/*     */     //   2318: invokevirtual m_20189_ : ()D
/*     */     //   2321: invokevirtual m_6021_ : (DDD)V
/*     */     //   2324: aload #33
/*     */     //   2326: instanceof net/minecraft/server/level/ServerPlayer
/*     */     //   2329: ifeq -> 2372
/*     */     //   2332: aload #33
/*     */     //   2334: checkcast net/minecraft/server/level/ServerPlayer
/*     */     //   2337: astore #34
/*     */     //   2339: aload #34
/*     */     //   2341: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
/*     */     //   2344: aload #7
/*     */     //   2346: invokevirtual m_20185_ : ()D
/*     */     //   2349: aload #7
/*     */     //   2351: invokevirtual m_20186_ : ()D
/*     */     //   2354: aload #7
/*     */     //   2356: invokevirtual m_20189_ : ()D
/*     */     //   2359: aload #33
/*     */     //   2361: invokevirtual m_146908_ : ()F
/*     */     //   2364: aload #33
/*     */     //   2366: invokevirtual m_146909_ : ()F
/*     */     //   2369: invokevirtual m_9774_ : (DDDFF)V
/*     */     //   2372: aload #7
/*     */     //   2374: astore #33
/*     */     //   2376: aload #33
/*     */     //   2378: dload #15
/*     */     //   2380: dload #17
/*     */     //   2382: dload #19
/*     */     //   2384: invokevirtual m_6021_ : (DDD)V
/*     */     //   2387: aload #33
/*     */     //   2389: instanceof net/minecraft/server/level/ServerPlayer
/*     */     //   2392: ifeq -> 2426
/*     */     //   2395: aload #33
/*     */     //   2397: checkcast net/minecraft/server/level/ServerPlayer
/*     */     //   2400: astore #34
/*     */     //   2402: aload #34
/*     */     //   2404: getfield f_8906_ : Lnet/minecraft/server/network/ServerGamePacketListenerImpl;
/*     */     //   2407: dload #15
/*     */     //   2409: dload #17
/*     */     //   2411: dload #19
/*     */     //   2413: aload #33
/*     */     //   2415: invokevirtual m_146908_ : ()F
/*     */     //   2418: aload #33
/*     */     //   2420: invokevirtual m_146909_ : ()F
/*     */     //   2423: invokevirtual m_9774_ : (DDDFF)V
/*     */     //   2426: aload #7
/*     */     //   2428: astore #33
/*     */     //   2430: aload #33
/*     */     //   2432: aload #7
/*     */     //   2434: invokevirtual m_146908_ : ()F
/*     */     //   2437: ldc_w 180.0
/*     */     //   2440: fadd
/*     */     //   2441: invokevirtual m_146922_ : (F)V
/*     */     //   2444: aload #33
/*     */     //   2446: aload #7
/*     */     //   2448: invokevirtual m_146909_ : ()F
/*     */     //   2451: ldc_w -1.0
/*     */     //   2454: fmul
/*     */     //   2455: invokevirtual m_146926_ : (F)V
/*     */     //   2458: aload #33
/*     */     //   2460: aload #33
/*     */     //   2462: invokevirtual m_146908_ : ()F
/*     */     //   2465: invokevirtual m_5618_ : (F)V
/*     */     //   2468: aload #33
/*     */     //   2470: aload #33
/*     */     //   2472: invokevirtual m_146908_ : ()F
/*     */     //   2475: invokevirtual m_5616_ : (F)V
/*     */     //   2478: aload #33
/*     */     //   2480: aload #33
/*     */     //   2482: invokevirtual m_146908_ : ()F
/*     */     //   2485: putfield f_19859_ : F
/*     */     //   2488: aload #33
/*     */     //   2490: aload #33
/*     */     //   2492: invokevirtual m_146909_ : ()F
/*     */     //   2495: putfield f_19860_ : F
/*     */     //   2498: aload #33
/*     */     //   2500: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2503: ifeq -> 2533
/*     */     //   2506: aload #33
/*     */     //   2508: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2511: astore #34
/*     */     //   2513: aload #34
/*     */     //   2515: aload #34
/*     */     //   2517: invokevirtual m_146908_ : ()F
/*     */     //   2520: putfield f_20884_ : F
/*     */     //   2523: aload #34
/*     */     //   2525: aload #34
/*     */     //   2527: invokevirtual m_146908_ : ()F
/*     */     //   2530: putfield f_20886_ : F
/*     */     //   2533: aload #7
/*     */     //   2535: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   2538: ifeq -> 2581
/*     */     //   2541: aload #7
/*     */     //   2543: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   2546: astore #33
/*     */     //   2548: aload #33
/*     */     //   2550: invokevirtual m_9236_ : ()Lnet/minecraft/world/level/Level;
/*     */     //   2553: invokevirtual m_5776_ : ()Z
/*     */     //   2556: ifne -> 2581
/*     */     //   2559: aload #33
/*     */     //   2561: new net/minecraft/world/effect/MobEffectInstance
/*     */     //   2564: dup
/*     */     //   2565: getstatic net/minecraft/world/effect/MobEffects.f_19606_ : Lnet/minecraft/world/effect/MobEffect;
/*     */     //   2568: bipush #15
/*     */     //   2570: bipush #9
/*     */     //   2572: iconst_0
/*     */     //   2573: iconst_0
/*     */     //   2574: invokespecial <init> : (Lnet/minecraft/world/effect/MobEffect;IIZZ)V
/*     */     //   2577: invokevirtual m_7292_ : (Lnet/minecraft/world/effect/MobEffectInstance;)Z
/*     */     //   2580: pop
/*     */     //   2581: iload #25
/*     */     //   2583: ifne -> 2600
/*     */     //   2586: aload #7
/*     */     //   2588: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   2591: ldc_w 'cnt_boogie_woogie'
/*     */     //   2594: ldc2_w -40.0
/*     */     //   2597: invokevirtual m_128347_ : (Ljava/lang/String;D)V
/*     */     //   2600: return
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #38	-> 0
/*     */     //   #39	-> 5
/*     */     //   #40	-> 6
/*     */     //   #41	-> 10
/*     */     //   #42	-> 13
/*     */     //   #43	-> 16
/*     */     //   #44	-> 19
/*     */     //   #45	-> 22
/*     */     //   #46	-> 25
/*     */     //   #47	-> 28
/*     */     //   #48	-> 31
/*     */     //   #49	-> 34
/*     */     //   #50	-> 37
/*     */     //   #51	-> 40
/*     */     //   #52	-> 43
/*     */     //   #53	-> 46
/*     */     //   #54	-> 53
/*     */     //   #55	-> 56
/*     */     //   #56	-> 61
/*     */     //   #57	-> 108
/*     */     //   #58	-> 145
/*     */     //   #59	-> 182
/*     */     //   #60	-> 217
/*     */     //   #61	-> 220
/*     */     //   #67	-> 249
/*     */     //   #68	-> 262
/*     */     //   #69	-> 294
/*     */     //   #70	-> 325
/*     */     //   #71	-> 332
/*     */     //   #72	-> 342
/*     */     //   #73	-> 377
/*     */     //   #74	-> 388
/*     */     //   #75	-> 398
/*     */     //   #76	-> 411
/*     */     //   #77	-> 414
/*     */     //   #81	-> 421
/*     */     //   #82	-> 453
/*     */     //   #83	-> 461
/*     */     //   #84	-> 468
/*     */     //   #85	-> 476
/*     */     //   #89	-> 486
/*     */     //   #90	-> 549
/*     */     //   #91	-> 570
/*     */     //   #92	-> 577
/*     */     //   #93	-> 593
/*     */     //   #94	-> 601
/*     */     //   #104	-> 648
/*     */     //   #114	-> 663
/*     */     //   #115	-> 698
/*     */     //   #116	-> 701
/*     */     //   #119	-> 713
/*     */     //   #120	-> 725
/*     */     //   #124	-> 736
/*     */     //   #126	-> 739
/*     */     //   #128	-> 744
/*     */     //   #129	-> 757
/*     */     //   #130	-> 789
/*     */     //   #131	-> 820
/*     */     //   #132	-> 827
/*     */     //   #133	-> 842
/*     */     //   #134	-> 868
/*     */     //   #135	-> 882
/*     */     //   #145	-> 915
/*     */     //   #155	-> 930
/*     */     //   #156	-> 941
/*     */     //   #157	-> 965
/*     */     //   #158	-> 976
/*     */     //   #159	-> 1002
/*     */     //   #161	-> 1014
/*     */     //   #162	-> 1017
/*     */     //   #163	-> 1024
/*     */     //   #169	-> 1027
/*     */     //   #172	-> 1030
/*     */     //   #173	-> 1040
/*     */     //   #174	-> 1045
/*     */     //   #175	-> 1055
/*     */     //   #176	-> 1113
/*     */     //   #177	-> 1171
/*     */     //   #179	-> 1229
/*     */     //   #180	-> 1244
/*     */     //   #181	-> 1276
/*     */     //   #182	-> 1307
/*     */     //   #183	-> 1314
/*     */     //   #184	-> 1328
/*     */     //   #194	-> 1361
/*     */     //   #204	-> 1376
/*     */     //   #205	-> 1387
/*     */     //   #206	-> 1411
/*     */     //   #207	-> 1414
/*     */     //   #208	-> 1421
/*     */     //   #211	-> 1424
/*     */     //   #213	-> 1427
/*     */     //   #214	-> 1435
/*     */     //   #215	-> 1440
/*     */     //   #174	-> 1443
/*     */     //   #219	-> 1449
/*     */     //   #220	-> 1459
/*     */     //   #221	-> 1474
/*     */     //   #222	-> 1483
/*     */     //   #223	-> 1518
/*     */     //   #224	-> 1538
/*     */     //   #225	-> 1544
/*     */     //   #226	-> 1557
/*     */     //   #227	-> 1565
/*     */     //   #229	-> 1607
/*     */     //   #232	-> 1643
/*     */     //   #233	-> 1656
/*     */     //   #234	-> 1669
/*     */     //   #235	-> 1722
/*     */     //   #236	-> 1731
/*     */     //   #237	-> 1784
/*     */     //   #238	-> 1793
/*     */     //   #239	-> 1846
/*     */     //   #233	-> 1866
/*     */     //   #242	-> 1870
/*     */     //   #243	-> 1883
/*     */     //   #244	-> 1915
/*     */     //   #245	-> 1946
/*     */     //   #246	-> 1953
/*     */     //   #247	-> 1964
/*     */     //   #248	-> 1977
/*     */     //   #249	-> 1992
/*     */     //   #252	-> 2007
/*     */     //   #255	-> 2010
/*     */     //   #256	-> 2015
/*     */     //   #257	-> 2023
/*     */     //   #258	-> 2031
/*     */     //   #259	-> 2071
/*     */     //   #260	-> 2095
/*     */     //   #261	-> 2159
/*     */     //   #262	-> 2191
/*     */     //   #263	-> 2215
/*     */     //   #264	-> 2220
/*     */     //   #265	-> 2225
/*     */     //   #266	-> 2236
/*     */     //   #267	-> 2251
/*     */     //   #268	-> 2266
/*     */     //   #269	-> 2279
/*     */     //   #270	-> 2286
/*     */     //   #271	-> 2293
/*     */     //   #273	-> 2300
/*     */     //   #274	-> 2304
/*     */     //   #275	-> 2324
/*     */     //   #276	-> 2339
/*     */     //   #279	-> 2372
/*     */     //   #280	-> 2376
/*     */     //   #281	-> 2387
/*     */     //   #282	-> 2402
/*     */     //   #285	-> 2426
/*     */     //   #286	-> 2430
/*     */     //   #287	-> 2444
/*     */     //   #288	-> 2458
/*     */     //   #289	-> 2468
/*     */     //   #290	-> 2478
/*     */     //   #291	-> 2488
/*     */     //   #292	-> 2498
/*     */     //   #293	-> 2513
/*     */     //   #294	-> 2523
/*     */     //   #297	-> 2533
/*     */     //   #298	-> 2559
/*     */     //   #299	-> 2581
/*     */     //   #300	-> 2586
/*     */     //   #305	-> 2600
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   76	8	28	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   123	8	29	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   160	8	30	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   197	8	31	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   235	8	32	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*     */     //   436	11	32	_projEnt	Lnet/minecraft/world/entity/projectile/Projectile;
/*     */     //   468	18	33	_projEnt	Lnet/minecraft/world/entity/projectile/Projectile;
/*     */     //   532	11	32	_projEnt	Lnet/minecraft/world/entity/projectile/Projectile;
/*     */     //   325	411	31	entityiterator	Lnet/minecraft/world/entity/Entity;
/*     */     //   262	477	28	_center	Lnet/minecraft/world/phys/Vec3;
/*     */     //   294	445	29	_entfound	Ljava/util/List;
/*     */     //   820	207	31	entityiterator	Lnet/minecraft/world/entity/Entity;
/*     */     //   757	273	28	_center	Lnet/minecraft/world/phys/Vec3;
/*     */     //   789	241	29	_entfound	Ljava/util/List;
/*     */     //   1307	117	32	entityiterator	Lnet/minecraft/world/entity/Entity;
/*     */     //   1244	183	29	_center	Lnet/minecraft/world/phys/Vec3;
/*     */     //   1276	151	30	_entfound	Ljava/util/List;
/*     */     //   1048	401	28	index0	I
/*     */     //   1474	9	28	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1498	40	28	_livingEntity58	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1557	86	28	_level	Lnet/minecraft/world/level/Level;
/*     */     //   1656	214	28	_level	Lnet/minecraft/server/level/ServerLevel;
/*     */     //   1992	15	32	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   1946	61	31	entityiterator	Lnet/minecraft/world/entity/Entity;
/*     */     //   1883	127	28	_center	Lnet/minecraft/world/phys/Vec3;
/*     */     //   1915	95	29	_entfound	Ljava/util/List;
/*     */     //   2078	17	29	_livEnt74	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2110	37	30	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2046	105	28	_livEnt73	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2166	17	31	_livEnt76	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2198	17	32	_livEnt77	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2251	15	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2339	33	34	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
/*     */     //   2304	68	33	_ent	Lnet/minecraft/world/entity/Entity;
/*     */     //   2402	24	34	_serverPlayer	Lnet/minecraft/server/level/ServerPlayer;
/*     */     //   2376	50	33	_ent	Lnet/minecraft/world/entity/Entity;
/*     */     //   2513	20	34	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   2430	103	33	_ent	Lnet/minecraft/world/entity/Entity;
/*     */     //   2548	33	33	_entity	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   0	2601	0	world	Lnet/minecraft/world/level/LevelAccessor;
/*     */     //   0	2601	1	x	D
/*     */     //   0	2601	3	y	D
/*     */     //   0	2601	5	z	D
/*     */     //   0	2601	7	entity	Lnet/minecraft/world/entity/Entity;
/*     */     //   10	2591	8	targetUUID	Ljava/lang/String;
/*     */     //   13	2588	9	x_power	D
/*     */     //   16	2585	11	y_power	D
/*     */     //   19	2582	13	z_power	D
/*     */     //   22	2579	15	x_pos	D
/*     */     //   25	2576	17	y_pos	D
/*     */     //   28	2573	19	z_pos	D
/*     */     //   31	2570	21	dis	D
/*     */     //   34	2567	23	hasCursePower	Z
/*     */     //   37	2564	24	SUCCESS	Z
/*     */     //   40	2561	25	player	Z
/*     */     //   43	2558	26	logic_	Z
/*     */     //   46	2555	27	entity_a	Lnet/minecraft/world/entity/Entity;
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   294	445	29	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
/*     */     //   789	241	29	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
/*     */     //   1276	151	30	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
/*     */     //   1915	95	29	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SkillBoogieWoogieProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */