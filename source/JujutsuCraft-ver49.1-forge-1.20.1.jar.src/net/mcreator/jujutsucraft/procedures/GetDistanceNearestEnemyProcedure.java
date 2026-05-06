/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import net.minecraft.client.Minecraft;
/*    */ import net.minecraft.server.level.ServerPlayer;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.entity.player.Player;
/*    */ import net.minecraft.world.level.GameType;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class GetDistanceNearestEnemyProcedure {
/*    */   public static double execute(LevelAccessor world, Entity entity) {
/*    */     // Byte code:
/*    */     //   0: aload_1
/*    */     //   1: ifnonnull -> 6
/*    */     //   4: dconst_0
/*    */     //   5: dreturn
/*    */     //   6: dconst_0
/*    */     //   7: dstore_2
/*    */     //   8: aload_1
/*    */     //   9: instanceof net/minecraft/world/entity/Mob
/*    */     //   12: ifeq -> 29
/*    */     //   15: aload_1
/*    */     //   16: checkcast net/minecraft/world/entity/Mob
/*    */     //   19: astore #4
/*    */     //   21: aload #4
/*    */     //   23: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   26: goto -> 30
/*    */     //   29: aconst_null
/*    */     //   30: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   33: ifeq -> 43
/*    */     //   36: aload_1
/*    */     //   37: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)D
/*    */     //   40: goto -> 46
/*    */     //   43: ldc2_w 999.0
/*    */     //   46: dstore_2
/*    */     //   47: new net/minecraft/world/phys/Vec3
/*    */     //   50: dup
/*    */     //   51: aload_1
/*    */     //   52: invokevirtual m_20185_ : ()D
/*    */     //   55: aload_1
/*    */     //   56: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   59: getfield f_82479_ : D
/*    */     //   62: ldc2_w 16.0
/*    */     //   65: dmul
/*    */     //   66: dadd
/*    */     //   67: aload_1
/*    */     //   68: invokevirtual m_20186_ : ()D
/*    */     //   71: aload_1
/*    */     //   72: invokevirtual m_20206_ : ()F
/*    */     //   75: f2d
/*    */     //   76: ldc2_w 0.5
/*    */     //   79: dmul
/*    */     //   80: dadd
/*    */     //   81: aload_1
/*    */     //   82: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   85: getfield f_82480_ : D
/*    */     //   88: ldc2_w 16.0
/*    */     //   91: dmul
/*    */     //   92: dadd
/*    */     //   93: aload_1
/*    */     //   94: invokevirtual m_20189_ : ()D
/*    */     //   97: aload_1
/*    */     //   98: invokevirtual m_20154_ : ()Lnet/minecraft/world/phys/Vec3;
/*    */     //   101: getfield f_82481_ : D
/*    */     //   104: ldc2_w 16.0
/*    */     //   107: dmul
/*    */     //   108: dadd
/*    */     //   109: invokespecial <init> : (DDD)V
/*    */     //   112: astore #4
/*    */     //   114: aload_0
/*    */     //   115: ldc net/minecraft/world/entity/Entity
/*    */     //   117: new net/minecraft/world/phys/AABB
/*    */     //   120: dup
/*    */     //   121: aload #4
/*    */     //   123: aload #4
/*    */     //   125: invokespecial <init> : (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)V
/*    */     //   128: ldc2_w 16.0
/*    */     //   131: invokevirtual m_82400_ : (D)Lnet/minecraft/world/phys/AABB;
/*    */     //   134: <illegal opcode> test : ()Ljava/util/function/Predicate;
/*    */     //   139: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
/*    */     //   144: astore #5
/*    */     //   146: aload #5
/*    */     //   148: invokeinterface iterator : ()Ljava/util/Iterator;
/*    */     //   153: astore #6
/*    */     //   155: aload #6
/*    */     //   157: invokeinterface hasNext : ()Z
/*    */     //   162: ifeq -> 429
/*    */     //   165: aload #6
/*    */     //   167: invokeinterface next : ()Ljava/lang/Object;
/*    */     //   172: checkcast net/minecraft/world/entity/Entity
/*    */     //   175: astore #7
/*    */     //   177: aload_1
/*    */     //   178: aload #7
/*    */     //   180: if_acmpeq -> 426
/*    */     //   183: aload #7
/*    */     //   185: instanceof net/minecraft/world/entity/projectile/Projectile
/*    */     //   188: ifeq -> 194
/*    */     //   191: goto -> 155
/*    */     //   194: aload_1
/*    */     //   195: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   198: ifeq -> 265
/*    */     //   201: aload_1
/*    */     //   202: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   205: astore #8
/*    */     //   207: aload #8
/*    */     //   209: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.INFINITY_EFFECT : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   212: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   215: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   218: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   221: ifeq -> 265
/*    */     //   224: aload_1
/*    */     //   225: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   228: ifeq -> 254
/*    */     //   231: aload_1
/*    */     //   232: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   235: astore #9
/*    */     //   237: aload #9
/*    */     //   239: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   242: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   245: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   248: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   251: ifne -> 265
/*    */     //   254: aload #7
/*    */     //   256: invokestatic execute : (Lnet/minecraft/world/entity/Entity;)Z
/*    */     //   259: ifne -> 265
/*    */     //   262: goto -> 155
/*    */     //   265: aload #7
/*    */     //   267: instanceof net/minecraft/world/entity/player/Player
/*    */     //   270: ifeq -> 320
/*    */     //   273: aload #7
/*    */     //   275: instanceof net/minecraft/world/entity/player/Player
/*    */     //   278: ifeq -> 302
/*    */     //   281: aload #7
/*    */     //   283: checkcast net/minecraft/world/entity/player/Player
/*    */     //   286: astore #8
/*    */     //   288: aload #8
/*    */     //   290: invokevirtual m_150110_ : ()Lnet/minecraft/world/entity/player/Abilities;
/*    */     //   293: getfield f_35937_ : Z
/*    */     //   296: ifeq -> 302
/*    */     //   299: goto -> 426
/*    */     //   302: new net/mcreator/jujutsucraft/procedures/GetDistanceNearestEnemyProcedure$1
/*    */     //   305: dup
/*    */     //   306: invokespecial <init> : ()V
/*    */     //   309: aload #7
/*    */     //   311: invokevirtual checkGamemode : (Lnet/minecraft/world/entity/Entity;)Z
/*    */     //   314: ifne -> 426
/*    */     //   317: goto -> 397
/*    */     //   320: aload #7
/*    */     //   322: instanceof net/minecraft/world/entity/Mob
/*    */     //   325: ifeq -> 343
/*    */     //   328: aload #7
/*    */     //   330: checkcast net/minecraft/world/entity/Mob
/*    */     //   333: astore #9
/*    */     //   335: aload #9
/*    */     //   337: invokevirtual m_5448_ : ()Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   340: goto -> 344
/*    */     //   343: aconst_null
/*    */     //   344: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   347: ifeq -> 367
/*    */     //   350: aload #7
/*    */     //   352: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   355: ldc 'cnt_target'
/*    */     //   357: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   360: ldc2_w 6.0
/*    */     //   363: dcmpl
/*    */     //   364: ifgt -> 397
/*    */     //   367: aload #7
/*    */     //   369: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   372: ldc 'Damage'
/*    */     //   374: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   377: dconst_0
/*    */     //   378: dcmpl
/*    */     //   379: ifgt -> 397
/*    */     //   382: aload #7
/*    */     //   384: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   387: ldc 'skill'
/*    */     //   389: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   392: dconst_0
/*    */     //   393: dcmpl
/*    */     //   394: ifle -> 426
/*    */     //   397: aload_0
/*    */     //   398: aload_1
/*    */     //   399: aload #7
/*    */     //   401: invokestatic execute : (Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)Z
/*    */     //   404: ifeq -> 426
/*    */     //   407: aload #7
/*    */     //   409: invokevirtual m_6084_ : ()Z
/*    */     //   412: ifeq -> 426
/*    */     //   415: dload_2
/*    */     //   416: aload_1
/*    */     //   417: aload #7
/*    */     //   419: invokestatic execute : (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;)D
/*    */     //   422: invokestatic min : (DD)D
/*    */     //   425: dstore_2
/*    */     //   426: goto -> 155
/*    */     //   429: dload_2
/*    */     //   430: dreturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #21	-> 0
/*    */     //   #22	-> 4
/*    */     //   #23	-> 6
/*    */     //   #24	-> 8
/*    */     //   #26	-> 47
/*    */     //   #27	-> 114
/*    */     //   #28	-> 146
/*    */     //   #29	-> 177
/*    */     //   #30	-> 183
/*    */     //   #31	-> 191
/*    */     //   #33	-> 194
/*    */     //   #34	-> 231
/*    */     //   #35	-> 254
/*    */     //   #36	-> 262
/*    */     //   #39	-> 265
/*    */     //   #49	-> 311
/*    */     //   #50	-> 320
/*    */     //   #51	-> 369
/*    */     //   #52	-> 397
/*    */     //   #53	-> 415
/*    */     //   #57	-> 426
/*    */     //   #59	-> 429
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   21	8	4	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*    */     //   237	17	9	_livEnt12	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   207	58	8	_livEnt11	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   288	14	8	_plr	Lnet/minecraft/world/entity/player/Player;
/*    */     //   335	8	9	_mobEnt	Lnet/minecraft/world/entity/Mob;
/*    */     //   177	249	7	entityiterator	Lnet/minecraft/world/entity/Entity;
/*    */     //   114	315	4	_center	Lnet/minecraft/world/phys/Vec3;
/*    */     //   146	283	5	_entfound	Ljava/util/List;
/*    */     //   0	431	0	world	Lnet/minecraft/world/level/LevelAccessor;
/*    */     //   0	431	1	entity	Lnet/minecraft/world/entity/Entity;
/*    */     //   8	423	2	distance	D
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   146	283	5	_entfound	Ljava/util/List<Lnet/minecraft/world/entity/Entity;>;
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\GetDistanceNearestEnemyProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */