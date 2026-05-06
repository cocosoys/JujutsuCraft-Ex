/*    */ package net.mcreator.jujutsucraft.procedures;
/*    */ 
/*    */ import java.util.Comparator;
/*    */ import net.mcreator.jujutsucraft.entity.DomainExpansionEntityEntity;
/*    */ import net.minecraft.world.entity.Entity;
/*    */ import net.minecraft.world.level.LevelAccessor;
/*    */ 
/*    */ public class BreakDomainProcedure {
/*    */   public static void execute(LevelAccessor world, Entity entity) {
/*    */     // Byte code:
/*    */     //   0: aload_1
/*    */     //   1: ifnonnull -> 5
/*    */     //   4: return
/*    */     //   5: dconst_0
/*    */     //   6: dstore_2
/*    */     //   7: dconst_0
/*    */     //   8: dstore #4
/*    */     //   10: dconst_0
/*    */     //   11: dstore #6
/*    */     //   13: dconst_0
/*    */     //   14: dstore #8
/*    */     //   16: dconst_0
/*    */     //   17: dstore #10
/*    */     //   19: dconst_0
/*    */     //   20: dstore #12
/*    */     //   22: dconst_0
/*    */     //   23: dstore #14
/*    */     //   25: dconst_0
/*    */     //   26: dstore #16
/*    */     //   28: dconst_0
/*    */     //   29: dstore #18
/*    */     //   31: aload_1
/*    */     //   32: instanceof net/minecraft/world/entity/LivingEntity
/*    */     //   35: ifeq -> 81
/*    */     //   38: aload_1
/*    */     //   39: checkcast net/minecraft/world/entity/LivingEntity
/*    */     //   42: astore #20
/*    */     //   44: aload #20
/*    */     //   46: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   49: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   52: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   55: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*    */     //   58: ifeq -> 81
/*    */     //   61: aload #20
/*    */     //   63: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*    */     //   66: invokevirtual get : ()Ljava/lang/Object;
/*    */     //   69: checkcast net/minecraft/world/effect/MobEffect
/*    */     //   72: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*    */     //   75: invokevirtual m_19564_ : ()I
/*    */     //   78: goto -> 82
/*    */     //   81: iconst_0
/*    */     //   82: ifgt -> 245
/*    */     //   85: aload_1
/*    */     //   86: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   89: ldc 'x_pos_doma'
/*    */     //   91: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   94: dstore_2
/*    */     //   95: aload_1
/*    */     //   96: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   99: ldc 'y_pos_doma'
/*    */     //   101: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   104: dstore #4
/*    */     //   106: aload_1
/*    */     //   107: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   110: ldc 'z_pos_doma'
/*    */     //   112: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*    */     //   115: dstore #6
/*    */     //   117: aload_0
/*    */     //   118: ldc net/mcreator/jujutsucraft/entity/DomainExpansionEntityEntity
/*    */     //   120: new net/minecraft/world/phys/Vec3
/*    */     //   123: dup
/*    */     //   124: dload_2
/*    */     //   125: dload #4
/*    */     //   127: dload #6
/*    */     //   129: invokespecial <init> : (DDD)V
/*    */     //   132: ldc2_w 0.1
/*    */     //   135: ldc2_w 0.1
/*    */     //   138: ldc2_w 0.1
/*    */     //   141: invokestatic m_165882_ : (Lnet/minecraft/world/phys/Vec3;DDD)Lnet/minecraft/world/phys/AABB;
/*    */     //   144: <illegal opcode> test : ()Ljava/util/function/Predicate;
/*    */     //   149: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
/*    */     //   154: invokeinterface isEmpty : ()Z
/*    */     //   159: ifne -> 245
/*    */     //   162: aload_0
/*    */     //   163: ldc net/mcreator/jujutsucraft/entity/DomainExpansionEntityEntity
/*    */     //   165: new net/minecraft/world/phys/Vec3
/*    */     //   168: dup
/*    */     //   169: dload_2
/*    */     //   170: dload #4
/*    */     //   172: dload #6
/*    */     //   174: invokespecial <init> : (DDD)V
/*    */     //   177: ldc2_w 0.1
/*    */     //   180: ldc2_w 0.1
/*    */     //   183: ldc2_w 0.1
/*    */     //   186: invokestatic m_165882_ : (Lnet/minecraft/world/phys/Vec3;DDD)Lnet/minecraft/world/phys/AABB;
/*    */     //   189: <illegal opcode> test : ()Ljava/util/function/Predicate;
/*    */     //   194: invokeinterface m_6443_ : (Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
/*    */     //   199: invokeinterface stream : ()Ljava/util/stream/Stream;
/*    */     //   204: new net/mcreator/jujutsucraft/procedures/BreakDomainProcedure$1
/*    */     //   207: dup
/*    */     //   208: invokespecial <init> : ()V
/*    */     //   211: dload_2
/*    */     //   212: dload #4
/*    */     //   214: dload #6
/*    */     //   216: invokevirtual compareDistOf : (DDD)Ljava/util/Comparator;
/*    */     //   219: invokeinterface sorted : (Ljava/util/Comparator;)Ljava/util/stream/Stream;
/*    */     //   224: invokeinterface findFirst : ()Ljava/util/Optional;
/*    */     //   229: aconst_null
/*    */     //   230: invokevirtual orElse : (Ljava/lang/Object;)Ljava/lang/Object;
/*    */     //   233: checkcast net/minecraft/world/entity/Entity
/*    */     //   236: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*    */     //   239: ldc 'Break'
/*    */     //   241: iconst_1
/*    */     //   242: invokevirtual m_128379_ : (Ljava/lang/String;Z)V
/*    */     //   245: return
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #16	-> 0
/*    */     //   #17	-> 4
/*    */     //   #18	-> 5
/*    */     //   #19	-> 7
/*    */     //   #20	-> 10
/*    */     //   #21	-> 13
/*    */     //   #22	-> 16
/*    */     //   #23	-> 19
/*    */     //   #24	-> 22
/*    */     //   #25	-> 25
/*    */     //   #26	-> 28
/*    */     //   #27	-> 31
/*    */     //   #28	-> 85
/*    */     //   #29	-> 95
/*    */     //   #30	-> 106
/*    */     //   #31	-> 117
/*    */     //   #32	-> 162
/*    */     //   #36	-> 216
/*    */     //   #32	-> 219
/*    */     //   #36	-> 224
/*    */     //   #39	-> 245
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   44	37	20	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*    */     //   0	246	0	world	Lnet/minecraft/world/level/LevelAccessor;
/*    */     //   0	246	1	entity	Lnet/minecraft/world/entity/Entity;
/*    */     //   7	239	2	x_pos	D
/*    */     //   10	236	4	y_pos	D
/*    */     //   13	233	6	z_pos	D
/*    */     //   16	230	8	range	D
/*    */     //   19	227	10	dis	D
/*    */     //   22	224	12	x_dis	D
/*    */     //   25	221	14	y_dis	D
/*    */     //   28	218	16	z_dis	D
/*    */     //   31	215	18	loop_num	D
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\BreakDomainProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */