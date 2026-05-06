/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import com.mojang.brigadier.arguments.DoubleArgumentType;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import net.mcreator.jujutsucraft.network.JujutsucraftModVariables;
/*     */ import net.minecraft.commands.CommandSource;
/*     */ import net.minecraft.commands.CommandSourceStack;
/*     */ import net.minecraft.commands.arguments.coordinates.BlockPosArgument;
/*     */ import net.minecraft.network.chat.Component;
/*     */ import net.minecraft.server.level.ServerLevel;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.phys.Vec2;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ 
/*     */ 
/*     */ public class SwitchBlastGameProcedure
/*     */ {
/*     */   public static void execute(LevelAccessor world, final CommandContext<CommandSourceStack> arguments) {
/*  20 */     (JujutsucraftModVariables.MapVariables.get(world)).BlastGameDistance = Math.round(DoubleArgumentType.getDouble(arguments, "distance"));
/*  21 */     JujutsucraftModVariables.MapVariables.get(world).syncData(world);
/*  22 */     (JujutsucraftModVariables.MapVariables.get(world))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  31 */       .BlastGameXCenter = (new Object() { public double getX() { try { return BlockPosArgument.m_118242_(arguments, "position").m_123341_(); } catch (CommandSyntaxException e) { e.printStackTrace(); return 0.0D; }  } }).getX();
/*  32 */     JujutsucraftModVariables.MapVariables.get(world).syncData(world);
/*  33 */     (JujutsucraftModVariables.MapVariables.get(world))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  42 */       .BlastGameYCenter = (new Object() { public double getY() { try { return BlockPosArgument.m_118242_(arguments, "position").m_123342_(); } catch (CommandSyntaxException e) { e.printStackTrace(); return 0.0D; }  } }).getY();
/*  43 */     JujutsucraftModVariables.MapVariables.get(world).syncData(world);
/*  44 */     (JujutsucraftModVariables.MapVariables.get(world))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  53 */       .BlastGameZCenter = (new Object() { public double getZ() { try { return BlockPosArgument.m_118242_(arguments, "position").m_123343_(); } catch (CommandSyntaxException e) { e.printStackTrace(); return 0.0D; }  } }).getZ();
/*  54 */     JujutsucraftModVariables.MapVariables.get(world).syncData(world);
/*  55 */     if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  56 */       _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3((new Object() {
/*     */                 public double getX() {
/*     */                   try {
/*  59 */                     return BlockPosArgument.m_118242_(arguments, "position").m_123341_();
/*  60 */                   } catch (CommandSyntaxException e) {
/*  61 */                     e.printStackTrace();
/*  62 */                     return 0.0D;
/*     */                   } 
/*     */                 }
/*  65 */               }).getX(), (new Object() {
/*     */                 public double getY() {
/*     */                   try {
/*  68 */                     return BlockPosArgument.m_118242_(arguments, "position").m_123342_();
/*  69 */                   } catch (CommandSyntaxException e) {
/*  70 */                     e.printStackTrace();
/*  71 */                     return 0.0D;
/*     */                   } 
/*     */                 }
/*  74 */               }).getY(), (new Object() {
/*     */                 public double getZ() {
/*     */                   try {
/*  77 */                     return BlockPosArgument.m_118242_(arguments, "position").m_123343_();
/*  78 */                   } catch (CommandSyntaxException e) {
/*  79 */                     e.printStackTrace();
/*  80 */                     return 0.0D;
/*     */                   } 
/*     */                 }
/*  83 */               }).getZ()), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "worldborder center ~ ~"); }
/*  84 */      if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/*  85 */       _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3((new Object() {
/*     */                 public double getX() {
/*     */                   try {
/*  88 */                     return BlockPosArgument.m_118242_(arguments, "position").m_123341_();
/*  89 */                   } catch (CommandSyntaxException e) {
/*  90 */                     e.printStackTrace();
/*  91 */                     return 0.0D;
/*     */                   } 
/*     */                 }
/*  94 */               }).getX(), (new Object() {
/*     */                 public double getY() {
/*     */                   try {
/*  97 */                     return BlockPosArgument.m_118242_(arguments, "position").m_123342_();
/*  98 */                   } catch (CommandSyntaxException e) {
/*  99 */                     e.printStackTrace();
/* 100 */                     return 0.0D;
/*     */                   } 
/*     */                 }
/* 103 */               }).getY(), (new Object() {
/*     */                 public double getZ() {
/*     */                   try {
/* 106 */                     return BlockPosArgument.m_118242_(arguments, "position").m_123343_();
/* 107 */                   } catch (CommandSyntaxException e) {
/* 108 */                     e.printStackTrace();
/* 109 */                     return 0.0D;
/*     */                   } 
/*     */                 }
/* 112 */               }).getZ()), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "worldborder set " + Math.round(DoubleArgumentType.getDouble(arguments, "distance"))); }
/* 113 */      if (world instanceof ServerLevel) { ServerLevel _level = (ServerLevel)world;
/* 114 */       _level.m_7654_().m_129892_().m_230957_((new CommandSourceStack(CommandSource.f_80164_, new Vec3((new Object() {
/*     */                 public double getX() {
/*     */                   try {
/* 117 */                     return BlockPosArgument.m_118242_(arguments, "position").m_123341_();
/* 118 */                   } catch (CommandSyntaxException e) {
/* 119 */                     e.printStackTrace();
/* 120 */                     return 0.0D;
/*     */                   } 
/*     */                 }
/* 123 */               }).getX(), (new Object() {
/*     */                 public double getY() {
/*     */                   try {
/* 126 */                     return BlockPosArgument.m_118242_(arguments, "position").m_123342_();
/* 127 */                   } catch (CommandSyntaxException e) {
/* 128 */                     e.printStackTrace();
/* 129 */                     return 0.0D;
/*     */                   } 
/*     */                 }
/* 132 */               }).getY(), (new Object() {
/*     */                 public double getZ() {
/*     */                   try {
/* 135 */                     return BlockPosArgument.m_118242_(arguments, "position").m_123343_();
/* 136 */                   } catch (CommandSyntaxException e) {
/* 137 */                     e.printStackTrace();
/* 138 */                     return 0.0D;
/*     */                   } 
/*     */                 }
/* 141 */               }).getZ()), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_(""), _level.m_7654_(), null)).m_81324_(), "worldborder add 5"); }
/* 142 */      (JujutsucraftModVariables.MapVariables.get(world)).BlastGame = true;
/* 143 */     JujutsucraftModVariables.MapVariables.get(world).syncData(world);
/* 144 */     if (!world.m_5776_() && world.m_7654_() != null)
/* 145 */       world.m_7654_().m_6846_().m_240416_((Component)Component.m_237113_("\"Blast Game\" has switched to " + (JujutsucraftModVariables.MapVariables.get(world)).BlastGame), false); 
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\SwitchBlastGameProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */