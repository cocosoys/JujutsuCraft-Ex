/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.google.common.collect.UnmodifiableIterator;
/*     */ import com.mojang.blaze3d.platform.GlStateManager;
/*     */ import com.mojang.blaze3d.systems.RenderSystem;
/*     */ import com.mojang.blaze3d.vertex.BufferBuilder;
/*     */ import com.mojang.blaze3d.vertex.BufferUploader;
/*     */ import com.mojang.blaze3d.vertex.DefaultVertexFormat;
/*     */ import com.mojang.blaze3d.vertex.PoseStack;
/*     */ import com.mojang.blaze3d.vertex.Tesselator;
/*     */ import com.mojang.blaze3d.vertex.VertexBuffer;
/*     */ import com.mojang.blaze3d.vertex.VertexFormat;
/*     */ import com.mojang.math.Axis;
/*     */ import java.lang.reflect.Field;
/*     */ import java.util.Set;
/*     */ import java.util.function.Predicate;
/*     */ import javax.annotation.Nullable;
/*     */ import net.minecraft.client.Minecraft;
/*     */ import net.minecraft.client.multiplayer.ClientLevel;
/*     */ import net.minecraft.client.renderer.DimensionSpecialEffects;
/*     */ import net.minecraft.client.renderer.FogRenderer;
/*     */ import net.minecraft.client.renderer.GameRenderer;
/*     */ import net.minecraft.resources.ResourceLocation;
/*     */ import net.minecraft.util.Mth;
/*     */ import net.minecraft.util.RandomSource;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.level.LevelHeightAccessor;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.api.distmarker.Dist;
/*     */ import net.minecraftforge.client.DimensionSpecialEffectsManager;
/*     */ import net.minecraftforge.eventbus.api.Event;
/*     */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*     */ import net.minecraftforge.fml.common.Mod;
/*     */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*     */ import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
/*     */ import org.joml.Matrix4f;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @EventBusSubscriber(value = {Dist.CLIENT}, bus = Mod.EventBusSubscriber.Bus.MOD)
/*     */ public class RenderSkyProcedure
/*     */ {
/*  45 */   private static int ticks = 0;
/*  46 */   private static float partialTick = 0.0F;
/*  47 */   private static PoseStack poseStack = null;
/*  48 */   private static Matrix4f projectionMatrix = null;
/*  49 */   private static Runnable setupFog = null;
/*  50 */   private static VertexBuffer abyssBuffer = null;
/*  51 */   private static VertexBuffer deepSkyBuffer = null;
/*  52 */   private static VertexBuffer skyboxBuffer = null;
/*  53 */   private static VertexBuffer starBuffer = null;
/*  54 */   private static int amount = 0; private static final Predicate<Object[]> PREDICATE;
/*  55 */   private static int seed = 0; static {
/*  56 */     PREDICATE = (params -> {
/*     */         ticks = ((Integer)params[1]).intValue();
/*     */         partialTick = ((Float)params[2]).floatValue();
/*     */         poseStack = (PoseStack)params[3];
/*     */         projectionMatrix = (Matrix4f)params[5];
/*     */         setupFog = (Runnable)params[7];
/*     */         FogRenderer.m_109036_();
/*     */         setupFog.run();
/*     */         Minecraft minecraft = Minecraft.m_91087_();
/*     */         Entity entity = minecraft.f_91063_.m_109153_().m_90592_();
/*     */         if (entity != null) {
/*     */           ClientLevel level = minecraft.f_91073_;
/*     */           Vec3 pos = entity.m_20318_(partialTick);
/*     */           return execute(null, entity);
/*     */         } 
/*     */         return false;
/*     */       });
/*     */   }
/*     */   public static void renderAbyss(int color, boolean constant) {
/*  75 */     Minecraft minecraft = Minecraft.m_91087_();
/*  76 */     boolean visible = (minecraft.f_91074_.m_20299_(partialTick).m_7098_() - minecraft.f_91073_.m_6106_().m_171687_((LevelHeightAccessor)minecraft.f_91073_) < 0.0D);
/*  77 */     if (visible || constant) {
/*  78 */       if (abyssBuffer == null) {
/*  79 */         RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
/*  80 */         RenderSystem.setShader(GameRenderer::m_172808_);
/*  81 */         BufferBuilder bufferBuilder = Tesselator.m_85913_().m_85915_();
/*  82 */         bufferBuilder.m_166779_(VertexFormat.Mode.TRIANGLE_FAN, DefaultVertexFormat.f_85814_);
/*  83 */         bufferBuilder.m_5483_(0.0D, -16.0D, 0.0D).m_5752_();
/*  84 */         for (int i = 0; i <= 8; i++) {
/*  85 */           bufferBuilder.m_5483_((-512.0F * Mth.m_14089_(i * 45.0F * 0.017453292F)), -16.0D, (512.0F * Mth.m_14031_(i * 45.0F * 0.017453292F))).m_5752_();
/*     */         }
/*  87 */         abyssBuffer = new VertexBuffer(VertexBuffer.Usage.STATIC);
/*  88 */         abyssBuffer.m_85921_();
/*  89 */         abyssBuffer.m_231221_(bufferBuilder.m_231175_());
/*     */       } else {
/*  91 */         abyssBuffer.m_85921_();
/*     */       } 
/*  93 */       poseStack.m_85836_();
/*  94 */       poseStack.m_252880_(0.0F, 12.0F, 0.0F);
/*  95 */       RenderSystem.setShaderColor((color >> 16 & 0xFF) / 255.0F, (color >> 8 & 0xFF) / 255.0F, (color & 0xFF) / 255.0F, (color >>> 24) / 255.0F);
/*  96 */       abyssBuffer.m_253207_(poseStack.m_85850_().m_252922_(), projectionMatrix, GameRenderer.m_172808_());
/*  97 */       VertexBuffer.m_85931_();
/*  98 */       RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
/*  99 */       poseStack.m_85849_();
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void renderDeepSky(int color) {
/* 104 */     if (deepSkyBuffer == null) {
/* 105 */       RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
/* 106 */       RenderSystem.setShader(GameRenderer::m_172808_);
/* 107 */       BufferBuilder bufferBuilder = Tesselator.m_85913_().m_85915_();
/* 108 */       bufferBuilder.m_166779_(VertexFormat.Mode.TRIANGLE_FAN, DefaultVertexFormat.f_85814_);
/* 109 */       bufferBuilder.m_5483_(0.0D, 16.0D, 0.0D).m_5752_();
/* 110 */       for (int i = 0; i <= 8; i++) {
/* 111 */         bufferBuilder.m_5483_((512.0F * Mth.m_14089_(45.0F * i * 0.017453292F)), 16.0D, (512.0F * Mth.m_14031_(45.0F * i * 0.017453292F))).m_5752_();
/*     */       }
/* 113 */       deepSkyBuffer = new VertexBuffer(VertexBuffer.Usage.STATIC);
/* 114 */       deepSkyBuffer.m_85921_();
/* 115 */       deepSkyBuffer.m_231221_(bufferBuilder.m_231175_());
/*     */     } else {
/* 117 */       deepSkyBuffer.m_85921_();
/*     */     } 
/* 119 */     RenderSystem.setShaderColor((color >> 16 & 0xFF) / 255.0F, (color >> 8 & 0xFF) / 255.0F, (color & 0xFF) / 255.0F, (color >>> 24) / 255.0F);
/* 120 */     deepSkyBuffer.m_253207_(poseStack.m_85850_().m_252922_(), projectionMatrix, GameRenderer.m_172808_());
/* 121 */     VertexBuffer.m_85931_();
/* 122 */     RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
/*     */   }
/*     */   
/*     */   public static void renderEndSky(float yaw, float pitch, float roll, int color, boolean constant) {
/* 126 */     Minecraft minecraft = Minecraft.m_91087_();
/* 127 */     Vec3 pos = minecraft.f_91063_.m_109153_().m_90583_();
/* 128 */     boolean invisible = (minecraft.f_91073_.m_104583_().m_5781_(Mth.m_14107_(pos.m_7096_()), Mth.m_14107_(pos.m_7098_())) || minecraft.f_91065_.m_93090_().m_93715_());
/* 129 */     if (!invisible || constant) {
/* 130 */       poseStack.m_85836_();
/* 131 */       poseStack.m_252781_(Axis.f_252392_.m_252977_(yaw));
/* 132 */       poseStack.m_252781_(Axis.f_252529_.m_252977_(pitch));
/* 133 */       poseStack.m_252781_(Axis.f_252393_.m_252977_(roll));
/* 134 */       Matrix4f matrix4f = poseStack.m_85850_().m_252922_();
/* 135 */       RenderSystem.setShaderColor((color >> 16 & 0xFF) / 255.0F, (color >> 8 & 0xFF) / 255.0F, (color & 0xFF) / 255.0F, (color >>> 24) / 255.0F);
/* 136 */       RenderSystem.setShader(GameRenderer::m_172817_);
/* 137 */       BufferBuilder bufferBuilder = Tesselator.m_85913_().m_85915_();
/* 138 */       bufferBuilder.m_166779_(VertexFormat.Mode.QUADS, DefaultVertexFormat.f_85817_);
/* 139 */       for (int i = 0; i < 6; i++) {
/* 140 */         switch (i) {
/*     */           case 0:
/* 142 */             bufferBuilder.m_252986_(matrix4f, -100.0F, -100.0F, -100.0F).m_7421_(0.0F, 0.0F).m_5752_();
/* 143 */             bufferBuilder.m_252986_(matrix4f, -100.0F, -100.0F, 100.0F).m_7421_(0.0F, 16.0F).m_5752_();
/* 144 */             bufferBuilder.m_252986_(matrix4f, 100.0F, -100.0F, 100.0F).m_7421_(16.0F, 16.0F).m_5752_();
/* 145 */             bufferBuilder.m_252986_(matrix4f, 100.0F, -100.0F, -100.0F).m_7421_(16.0F, 0.0F).m_5752_();
/*     */             break;
/*     */           case 1:
/* 148 */             bufferBuilder.m_252986_(matrix4f, -100.0F, -100.0F, 100.0F).m_7421_(0.0F, 0.0F).m_5752_();
/* 149 */             bufferBuilder.m_252986_(matrix4f, -100.0F, 100.0F, 100.0F).m_7421_(0.0F, 16.0F).m_5752_();
/* 150 */             bufferBuilder.m_252986_(matrix4f, 100.0F, 100.0F, 100.0F).m_7421_(16.0F, 16.0F).m_5752_();
/* 151 */             bufferBuilder.m_252986_(matrix4f, 100.0F, -100.0F, 100.0F).m_7421_(16.0F, 0.0F).m_5752_();
/*     */             break;
/*     */           case 2:
/* 154 */             bufferBuilder.m_252986_(matrix4f, -100.0F, 100.0F, -100.0F).m_7421_(0.0F, 0.0F).m_5752_();
/* 155 */             bufferBuilder.m_252986_(matrix4f, -100.0F, -100.0F, -100.0F).m_7421_(0.0F, 16.0F).m_5752_();
/* 156 */             bufferBuilder.m_252986_(matrix4f, 100.0F, -100.0F, -100.0F).m_7421_(16.0F, 16.0F).m_5752_();
/* 157 */             bufferBuilder.m_252986_(matrix4f, 100.0F, 100.0F, -100.0F).m_7421_(16.0F, 0.0F).m_5752_();
/*     */             break;
/*     */           case 3:
/* 160 */             bufferBuilder.m_252986_(matrix4f, -100.0F, 100.0F, 100.0F).m_7421_(0.0F, 0.0F).m_5752_();
/* 161 */             bufferBuilder.m_252986_(matrix4f, -100.0F, 100.0F, -100.0F).m_7421_(0.0F, 16.0F).m_5752_();
/* 162 */             bufferBuilder.m_252986_(matrix4f, 100.0F, 100.0F, -100.0F).m_7421_(16.0F, 16.0F).m_5752_();
/* 163 */             bufferBuilder.m_252986_(matrix4f, 100.0F, 100.0F, 100.0F).m_7421_(16.0F, 0.0F).m_5752_();
/*     */             break;
/*     */           case 4:
/* 166 */             bufferBuilder.m_252986_(matrix4f, -100.0F, 100.0F, -100.0F).m_7421_(0.0F, 0.0F).m_5752_();
/* 167 */             bufferBuilder.m_252986_(matrix4f, -100.0F, 100.0F, 100.0F).m_7421_(0.0F, 16.0F).m_5752_();
/* 168 */             bufferBuilder.m_252986_(matrix4f, -100.0F, -100.0F, 100.0F).m_7421_(16.0F, 16.0F).m_5752_();
/* 169 */             bufferBuilder.m_252986_(matrix4f, -100.0F, -100.0F, -100.0F).m_7421_(16.0F, 0.0F).m_5752_();
/*     */             break;
/*     */           case 5:
/* 172 */             bufferBuilder.m_252986_(matrix4f, 100.0F, -100.0F, -100.0F).m_7421_(0.0F, 0.0F).m_5752_();
/* 173 */             bufferBuilder.m_252986_(matrix4f, 100.0F, -100.0F, 100.0F).m_7421_(0.0F, 16.0F).m_5752_();
/* 174 */             bufferBuilder.m_252986_(matrix4f, 100.0F, 100.0F, 100.0F).m_7421_(16.0F, 16.0F).m_5752_();
/* 175 */             bufferBuilder.m_252986_(matrix4f, 100.0F, 100.0F, -100.0F).m_7421_(16.0F, 0.0F).m_5752_();
/*     */             break;
/*     */         } 
/*     */       } 
/* 179 */       BufferUploader.m_231202_(bufferBuilder.m_231175_());
/* 180 */       RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
/* 181 */       poseStack.m_85849_();
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void renderMoon(float size, int color, boolean phase, boolean constant) {
/* 186 */     ClientLevel level = (Minecraft.m_91087_()).f_91073_;
/* 187 */     float r = size / 2.0F;
/* 188 */     float u0 = 0.0F;
/* 189 */     float v0 = 0.0F;
/* 190 */     float u1 = 1.0F;
/* 191 */     float v1 = 1.0F;
/* 192 */     if (phase) {
/* 193 */       int i0 = level.m_46941_();
/* 194 */       int i1 = i0 & 0x3;
/* 195 */       int i2 = i0 >> 2 & 0x1;
/* 196 */       u0 = i1 / 4.0F;
/* 197 */       v0 = i2 / 2.0F;
/* 198 */       u1 = (i1 + 1) / 4.0F;
/* 199 */       v1 = (i2 + 1) / 2.0F;
/*     */     } 
/* 201 */     float alpha = (color >>> 24) / 255.0F;
/* 202 */     if (!constant)
/* 203 */       alpha *= 1.0F - level.m_46722_(partialTick); 
/* 204 */     poseStack.m_85836_();
/* 205 */     poseStack.m_252781_(Axis.f_252403_.m_252977_(level.m_46942_(partialTick) * 360.0F));
/* 206 */     Matrix4f matrix4f = poseStack.m_85850_().m_252922_();
/* 207 */     RenderSystem.setShaderColor((color >> 16 & 0xFF) / 255.0F, (color >> 8 & 0xFF) / 255.0F, (color & 0xFF) / 255.0F, alpha);
/* 208 */     RenderSystem.setShader(GameRenderer::m_172817_);
/* 209 */     BufferBuilder bufferBuilder = Tesselator.m_85913_().m_85915_();
/* 210 */     bufferBuilder.m_166779_(VertexFormat.Mode.QUADS, DefaultVertexFormat.f_85817_);
/* 211 */     bufferBuilder.m_252986_(matrix4f, -r, -100.0F, -r).m_7421_(u1, v1).m_5752_();
/* 212 */     bufferBuilder.m_252986_(matrix4f, -r, -100.0F, r).m_7421_(u0, v1).m_5752_();
/* 213 */     bufferBuilder.m_252986_(matrix4f, r, -100.0F, r).m_7421_(u0, v0).m_5752_();
/* 214 */     bufferBuilder.m_252986_(matrix4f, r, -100.0F, -r).m_7421_(u1, v0).m_5752_();
/* 215 */     BufferUploader.m_231202_(bufferBuilder.m_231175_());
/* 216 */     RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
/* 217 */     poseStack.m_85849_();
/*     */   }
/*     */   
/*     */   public static void renderSky(boolean deepSky, boolean sunlights, boolean sun, boolean moon, boolean stars, boolean abyss) {
/* 221 */     Minecraft minecraft = Minecraft.m_91087_();
/* 222 */     ClientLevel level = minecraft.f_91073_;
/* 223 */     if (deepSky) {
/* 224 */       Vec3 color = level.m_171660_(minecraft.f_91063_.m_109153_().m_90583_(), partialTick);
/* 225 */       RenderSystem.defaultBlendFunc();
/* 226 */       renderDeepSky(0xFF000000 | (int)(color.m_7096_() * 255.0D) << 16 | (int)(color.m_7098_() * 255.0D) << 8 | (int)(color.m_7094_() * 255.0D));
/*     */     } 
/* 228 */     if (sunlights) {
/* 229 */       float[] color = level.m_104583_().m_7518_(level.m_46942_(partialTick), partialTick);
/* 230 */       if (color != null) {
/* 231 */         RenderSystem.defaultBlendFunc();
/* 232 */         renderSunlights((int)(color[3] * 255.0F) << 24 | (int)(color[0] * 255.0F) << 16 | (int)(color[1] * 255.0F) << 8 | (int)(color[2] * 255.0F));
/*     */       } 
/*     */     } 
/* 235 */     if (sun) {
/* 236 */       RenderSystem.setShaderTexture(0, new ResourceLocation("minecraft:textures/environment/sun.png"));
/* 237 */       RenderSystem.blendFuncSeparate(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
/* 238 */       renderSun(60.0F, -1, false);
/*     */     } 
/* 240 */     if (moon) {
/* 241 */       RenderSystem.setShaderTexture(0, new ResourceLocation("minecraft:textures/environment/moon_phases.png"));
/* 242 */       RenderSystem.blendFuncSeparate(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
/* 243 */       renderMoon(40.0F, -1, true, false);
/*     */     } 
/* 245 */     if (stars) {
/* 246 */       int color = (int)(level.m_104811_(partialTick) * 255.0F);
/* 247 */       RenderSystem.blendFuncSeparate(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
/* 248 */       renderStars(1500, 10842, 90.0F, level.m_46942_(partialTick) * 360.0F, 0.0F, color << 24 | color << 16 | color << 8 | color, false);
/*     */     } 
/* 250 */     if (abyss) {
/* 251 */       RenderSystem.defaultBlendFunc();
/* 252 */       renderAbyss(-16777216, false);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void renderSkybox(float yaw, float pitch, float roll, int color, boolean constant) {
/* 257 */     Minecraft minecraft = Minecraft.m_91087_();
/* 258 */     Vec3 pos = minecraft.f_91063_.m_109153_().m_90583_();
/* 259 */     boolean invisible = (minecraft.f_91073_.m_104583_().m_5781_(Mth.m_14107_(pos.m_7096_()), Mth.m_14107_(pos.m_7098_())) || minecraft.f_91065_.m_93090_().m_93715_());
/* 260 */     if (!invisible || constant) {
/* 261 */       if (skyboxBuffer == null) {
/* 262 */         RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
/* 263 */         RenderSystem.setShader(GameRenderer::m_172817_);
/* 264 */         BufferBuilder bufferBuilder = Tesselator.m_85913_().m_85915_();
/* 265 */         bufferBuilder.m_166779_(VertexFormat.Mode.QUADS, DefaultVertexFormat.f_85817_);
/* 266 */         for (int i = 0; i < 6; i++) {
/* 267 */           switch (i) {
/*     */             case 0:
/* 269 */               bufferBuilder.m_5483_(-0.5D, -0.5D, -0.5D).m_7421_(0.0F, 0.0F).m_5752_();
/* 270 */               bufferBuilder.m_5483_(-0.5D, -0.5D, 0.5D).m_7421_(0.0F, 0.5F).m_5752_();
/* 271 */               bufferBuilder.m_5483_(0.5D, -0.5D, 0.5D).m_7421_(0.33333334F, 0.5F).m_5752_();
/* 272 */               bufferBuilder.m_5483_(0.5D, -0.5D, -0.5D).m_7421_(0.33333334F, 0.0F).m_5752_();
/*     */               break;
/*     */             case 1:
/* 275 */               bufferBuilder.m_5483_(-0.5D, 0.5D, 0.5D).m_7421_(0.33333334F, 0.0F).m_5752_();
/* 276 */               bufferBuilder.m_5483_(-0.5D, 0.5D, -0.5D).m_7421_(0.33333334F, 0.5F).m_5752_();
/* 277 */               bufferBuilder.m_5483_(0.5D, 0.5D, -0.5D).m_7421_(0.6666667F, 0.5F).m_5752_();
/* 278 */               bufferBuilder.m_5483_(0.5D, 0.5D, 0.5D).m_7421_(0.6666667F, 0.0F).m_5752_();
/*     */               break;
/*     */             case 2:
/* 281 */               bufferBuilder.m_5483_(0.5D, 0.5D, 0.5D).m_7421_(0.6666667F, 0.0F).m_5752_();
/* 282 */               bufferBuilder.m_5483_(0.5D, -0.5D, 0.5D).m_7421_(0.6666667F, 0.5F).m_5752_();
/* 283 */               bufferBuilder.m_5483_(-0.5D, -0.5D, 0.5D).m_7421_(1.0F, 0.5F).m_5752_();
/* 284 */               bufferBuilder.m_5483_(-0.5D, 0.5D, 0.5D).m_7421_(1.0F, 0.0F).m_5752_();
/*     */               break;
/*     */             case 3:
/* 287 */               bufferBuilder.m_5483_(-0.5D, 0.5D, 0.5D).m_7421_(0.0F, 0.5F).m_5752_();
/* 288 */               bufferBuilder.m_5483_(-0.5D, -0.5D, 0.5D).m_7421_(0.0F, 1.0F).m_5752_();
/* 289 */               bufferBuilder.m_5483_(-0.5D, -0.5D, -0.5D).m_7421_(0.33333334F, 1.0F).m_5752_();
/* 290 */               bufferBuilder.m_5483_(-0.5D, 0.5D, -0.5D).m_7421_(0.33333334F, 0.5F).m_5752_();
/*     */               break;
/*     */             case 4:
/* 293 */               bufferBuilder.m_5483_(-0.5D, 0.5D, -0.5D).m_7421_(0.33333334F, 0.5F).m_5752_();
/* 294 */               bufferBuilder.m_5483_(-0.5D, -0.5D, -0.5D).m_7421_(0.33333334F, 1.0F).m_5752_();
/* 295 */               bufferBuilder.m_5483_(0.5D, -0.5D, -0.5D).m_7421_(0.6666667F, 1.0F).m_5752_();
/* 296 */               bufferBuilder.m_5483_(0.5D, 0.5D, -0.5D).m_7421_(0.6666667F, 0.5F).m_5752_();
/*     */               break;
/*     */             case 5:
/* 299 */               bufferBuilder.m_5483_(0.5D, 0.5D, -0.5D).m_7421_(0.6666667F, 0.5F).m_5752_();
/* 300 */               bufferBuilder.m_5483_(0.5D, -0.5D, -0.5D).m_7421_(0.6666667F, 1.0F).m_5752_();
/* 301 */               bufferBuilder.m_5483_(0.5D, -0.5D, 0.5D).m_7421_(1.0F, 1.0F).m_5752_();
/* 302 */               bufferBuilder.m_5483_(0.5D, 0.5D, 0.5D).m_7421_(1.0F, 0.5F).m_5752_();
/*     */               break;
/*     */           } 
/*     */         } 
/* 306 */         skyboxBuffer = new VertexBuffer(VertexBuffer.Usage.STATIC);
/* 307 */         skyboxBuffer.m_85921_();
/* 308 */         skyboxBuffer.m_231221_(bufferBuilder.m_231175_());
/*     */       } else {
/* 310 */         skyboxBuffer.m_85921_();
/*     */       } 
/* 312 */       float size = (minecraft.f_91066_.m_193772_() << 6);
/* 313 */       poseStack.m_85836_();
/* 314 */       poseStack.m_252781_(Axis.f_252392_.m_252977_(yaw));
/* 315 */       poseStack.m_252781_(Axis.f_252529_.m_252977_(pitch));
/* 316 */       poseStack.m_252781_(Axis.f_252393_.m_252977_(roll));
/* 317 */       poseStack.m_85841_(size, size, size);
/* 318 */       RenderSystem.setShaderColor((color >> 16 & 0xFF) / 255.0F, (color >> 8 & 0xFF) / 255.0F, (color & 0xFF) / 255.0F, (color >>> 24) / 255.0F);
/* 319 */       skyboxBuffer.m_253207_(poseStack.m_85850_().m_252922_(), projectionMatrix, GameRenderer.m_172817_());
/* 320 */       VertexBuffer.m_85931_();
/* 321 */       RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
/* 322 */       poseStack.m_85849_();
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void renderStars(int amount, int seed, float yaw, float pitch, float roll, int color, boolean constant) {
/* 327 */     if (starBuffer == null || amount != RenderSkyProcedure.amount || seed != RenderSkyProcedure.seed) {
/* 328 */       RenderSkyProcedure.amount = amount;
/* 329 */       RenderSkyProcedure.seed = seed;
/* 330 */       RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
/* 331 */       RenderSystem.setShader(GameRenderer::m_172808_);
/* 332 */       BufferBuilder bufferBuilder = Tesselator.m_85913_().m_85915_();
/* 333 */       bufferBuilder.m_166779_(VertexFormat.Mode.QUADS, DefaultVertexFormat.f_85814_);
/* 334 */       RandomSource randomsource = RandomSource.m_216335_(seed);
/* 335 */       for (int i = 0; i < amount; i++) {
/* 336 */         float f0 = randomsource.m_188501_() * 2.0F - 1.0F;
/* 337 */         float f1 = randomsource.m_188501_() * 2.0F - 1.0F;
/* 338 */         float f2 = randomsource.m_188501_() * 2.0F - 1.0F;
/* 339 */         float f3 = 0.15F + 0.1F * randomsource.m_188501_();
/* 340 */         float f4 = f0 * f0 + f1 * f1 + f2 * f2;
/* 341 */         if (f4 < 1.0F && f4 > 0.01F) {
/* 342 */           f4 = 1.0F / Mth.m_14116_(f4);
/* 343 */           f0 *= f4;
/* 344 */           f1 *= f4;
/* 345 */           f2 *= f4;
/* 346 */           float f5 = f0 * 100.0F;
/* 347 */           float f6 = f1 * 100.0F;
/* 348 */           float f7 = f2 * 100.0F;
/* 349 */           float f8 = (float)Math.atan2(f0, f2);
/* 350 */           float f9 = Mth.m_14031_(f8);
/* 351 */           float f10 = Mth.m_14089_(f8);
/* 352 */           float f11 = (float)Math.atan2(Mth.m_14116_(f0 * f0 + f2 * f2), f1);
/* 353 */           float f12 = Mth.m_14031_(f11);
/* 354 */           float f13 = Mth.m_14089_(f11);
/* 355 */           float f14 = (float)randomsource.m_188500_() * 3.1415927F * 2.0F;
/* 356 */           float f15 = Mth.m_14031_(f14);
/* 357 */           float f16 = Mth.m_14089_(f14);
/* 358 */           for (int j = 0; j < 4; j++) {
/* 359 */             float f17 = ((j & 0x2) - 1) * f3;
/* 360 */             float f18 = ((j + 1 & 0x2) - 1) * f3;
/* 361 */             float f20 = f17 * f16 - f18 * f15;
/* 362 */             float f21 = f18 * f16 + f17 * f15;
/* 363 */             float f22 = -f20 * f13;
/* 364 */             float f23 = f22 * f9 - f21 * f10;
/* 365 */             float f24 = f20 * f12;
/* 366 */             float f25 = f21 * f9 + f22 * f10;
/* 367 */             bufferBuilder.m_5483_((f5 + f23), (f6 + f24), (f7 + f25)).m_5752_();
/*     */           } 
/*     */         } 
/*     */       } 
/* 371 */       if (starBuffer != null)
/* 372 */         starBuffer.close(); 
/* 373 */       starBuffer = new VertexBuffer(VertexBuffer.Usage.STATIC);
/* 374 */       starBuffer.m_85921_();
/* 375 */       starBuffer.m_231221_(bufferBuilder.m_231175_());
/*     */     } else {
/* 377 */       starBuffer.m_85921_();
/*     */     } 
/* 379 */     float alpha = (color >>> 24) / 255.0F;
/* 380 */     if (!constant)
/* 381 */       alpha *= 1.0F - (Minecraft.m_91087_()).f_91073_.m_46722_(partialTick); 
/* 382 */     poseStack.m_85836_();
/* 383 */     poseStack.m_252781_(Axis.f_252392_.m_252977_(yaw));
/* 384 */     poseStack.m_252781_(Axis.f_252529_.m_252977_(pitch));
/* 385 */     poseStack.m_252781_(Axis.f_252393_.m_252977_(roll));
/* 386 */     FogRenderer.m_109017_();
/* 387 */     RenderSystem.setShaderColor((color >> 16 & 0xFF) / 255.0F, (color >> 8 & 0xFF) / 255.0F, (color & 0xFF) / 255.0F, alpha);
/* 388 */     starBuffer.m_253207_(poseStack.m_85850_().m_252922_(), projectionMatrix, GameRenderer.m_172808_());
/* 389 */     VertexBuffer.m_85931_();
/* 390 */     RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
/* 391 */     setupFog.run();
/* 392 */     poseStack.m_85849_();
/*     */   }
/*     */   
/*     */   public static void renderSun(float size, int color, boolean constant) {
/* 396 */     ClientLevel level = (Minecraft.m_91087_()).f_91073_;
/* 397 */     float r = size / 2.0F;
/* 398 */     float alpha = (color >>> 24) / 255.0F;
/* 399 */     if (!constant)
/* 400 */       alpha *= 1.0F - level.m_46722_(partialTick); 
/* 401 */     poseStack.m_85836_();
/* 402 */     poseStack.m_252781_(Axis.f_252403_.m_252977_(level.m_46942_(partialTick) * 360.0F));
/* 403 */     Matrix4f matrix4f = poseStack.m_85850_().m_252922_();
/* 404 */     RenderSystem.setShaderColor((color >> 16 & 0xFF) / 255.0F, (color >> 8 & 0xFF) / 255.0F, (color & 0xFF) / 255.0F, alpha);
/* 405 */     RenderSystem.setShader(GameRenderer::m_172817_);
/* 406 */     BufferBuilder bufferBuilder = Tesselator.m_85913_().m_85915_();
/* 407 */     bufferBuilder.m_166779_(VertexFormat.Mode.QUADS, DefaultVertexFormat.f_85817_);
/* 408 */     bufferBuilder.m_252986_(matrix4f, r, 100.0F, -r).m_7421_(0.0F, 0.0F).m_5752_();
/* 409 */     bufferBuilder.m_252986_(matrix4f, r, 100.0F, r).m_7421_(1.0F, 0.0F).m_5752_();
/* 410 */     bufferBuilder.m_252986_(matrix4f, -r, 100.0F, r).m_7421_(1.0F, 1.0F).m_5752_();
/* 411 */     bufferBuilder.m_252986_(matrix4f, -r, 100.0F, -r).m_7421_(0.0F, 1.0F).m_5752_();
/* 412 */     BufferUploader.m_231202_(bufferBuilder.m_231175_());
/* 413 */     RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
/* 414 */     poseStack.m_85849_();
/*     */   }
/*     */   
/*     */   public static void renderSunlights(int color) {
/* 418 */     ClientLevel level = (Minecraft.m_91087_()).f_91073_;
/* 419 */     float[] rawColor = level.m_104583_().m_7518_(level.m_46942_(partialTick), partialTick);
/* 420 */     if (rawColor != null) {
/* 421 */       int red = color >> 16 & 0xFF;
/* 422 */       int green = color >> 8 & 0xFF;
/* 423 */       int blue = color & 0xFF;
/* 424 */       int alpha = (int)((color >>> 24) * rawColor[3]);
/* 425 */       Matrix4f matrix4f = poseStack.m_85850_().m_252922_();
/* 426 */       RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
/* 427 */       RenderSystem.setShader(GameRenderer::m_172811_);
/* 428 */       BufferBuilder bufferBuilder = Tesselator.m_85913_().m_85915_();
/* 429 */       bufferBuilder.m_166779_(VertexFormat.Mode.TRIANGLE_FAN, DefaultVertexFormat.f_85815_);
/* 430 */       boolean flag = (Mth.m_14031_(level.m_46490_(partialTick)) < 0.0F);
/* 431 */       if (flag) {
/* 432 */         bufferBuilder.m_252986_(matrix4f, 100.0F, 0.0F, 0.0F).m_6122_(red, green, blue, alpha).m_5752_();
/*     */       } else {
/* 434 */         bufferBuilder.m_252986_(matrix4f, -100.0F, 0.0F, 0.0F).m_6122_(red, green, blue, alpha).m_5752_();
/*     */       } 
/* 436 */       for (int i = 0; i <= 16; i++) {
/* 437 */         float deg = i * 6.2831855F / 16.0F;
/* 438 */         float sin = Mth.m_14031_(deg);
/* 439 */         float cos = Mth.m_14089_(deg);
/* 440 */         if (flag) {
/* 441 */           bufferBuilder.m_252986_(matrix4f, cos * 120.0F, cos * 40.0F * rawColor[3], -sin * 120.0F).m_6122_(red, green, blue, 0).m_5752_();
/*     */         } else {
/* 443 */           bufferBuilder.m_252986_(matrix4f, -cos * 120.0F, cos * 40.0F * rawColor[3], sin * 120.0F).m_6122_(red, green, blue, 0).m_5752_();
/*     */         } 
/*     */       } 
/* 446 */       BufferUploader.m_231202_(bufferBuilder.m_231175_());
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void renderTexture(float size, float yaw, float pitch, float roll, int color, boolean constant) {
/* 451 */     float r = size / 2.0F;
/* 452 */     float alpha = (color >>> 24) / 255.0F;
/* 453 */     if (!constant)
/* 454 */       alpha *= 1.0F - (Minecraft.m_91087_()).f_91073_.m_46722_(partialTick); 
/* 455 */     poseStack.m_85836_();
/* 456 */     poseStack.m_252781_(Axis.f_252392_.m_252977_(yaw));
/* 457 */     poseStack.m_252781_(Axis.f_252529_.m_252977_(pitch));
/* 458 */     poseStack.m_252781_(Axis.f_252393_.m_252977_(roll));
/* 459 */     Matrix4f matrix4f = poseStack.m_85850_().m_252922_();
/* 460 */     RenderSystem.setShaderColor((color >> 16 & 0xFF) / 255.0F, (color >> 8 & 0xFF) / 255.0F, (color & 0xFF) / 255.0F, alpha);
/* 461 */     RenderSystem.setShader(GameRenderer::m_172817_);
/* 462 */     BufferBuilder bufferBuilder = Tesselator.m_85913_().m_85915_();
/* 463 */     bufferBuilder.m_166779_(VertexFormat.Mode.QUADS, DefaultVertexFormat.f_85817_);
/* 464 */     bufferBuilder.m_252986_(matrix4f, r, r, 100.0F).m_7421_(0.0F, 0.0F).m_5752_();
/* 465 */     bufferBuilder.m_252986_(matrix4f, r, -r, 100.0F).m_7421_(0.0F, 1.0F).m_5752_();
/* 466 */     bufferBuilder.m_252986_(matrix4f, -r, -r, 100.0F).m_7421_(1.0F, 1.0F).m_5752_();
/* 467 */     bufferBuilder.m_252986_(matrix4f, -r, r, 100.0F).m_7421_(1.0F, 0.0F).m_5752_();
/* 468 */     BufferUploader.m_231202_(bufferBuilder.m_231175_());
/* 469 */     RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
/* 470 */     poseStack.m_85849_();
/*     */   }
/*     */   
/*     */   @SubscribeEvent
/*     */   public static void skySetup(FMLClientSetupEvent event) {
/*     */     try {
/* 476 */       Field field = DimensionSpecialEffectsManager.class.getDeclaredField("EFFECTS");
/* 477 */       field.setAccessible(true);
/* 478 */       for (UnmodifiableIterator<DimensionSpecialEffects> unmodifiableIterator = ((ImmutableMap)field.get(null)).values().iterator(); unmodifiableIterator.hasNext(); ) { DimensionSpecialEffects dimensionSpecialEffects = unmodifiableIterator.next();
/* 479 */         Class<?> effects = dimensionSpecialEffects.getClass();
/* 480 */         ((Set<Predicate<Object[]>>)effects.getField("CUSTOM_SKY").get(null)).add(PREDICATE); }
/*     */     
/* 482 */     } catch (Exception exception) {}
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean execute(Entity entity) {
/* 487 */     return execute(null, entity);
/*     */   }
/*     */   
/*     */   private static boolean execute(@Nullable Event event, Entity entity) {
/*     */     // Byte code:
/*     */     //   0: aload_1
/*     */     //   1: ifnonnull -> 6
/*     */     //   4: iconst_0
/*     */     //   5: ireturn
/*     */     //   6: dconst_0
/*     */     //   7: dstore_2
/*     */     //   8: dconst_0
/*     */     //   9: dstore #4
/*     */     //   11: aload_1
/*     */     //   12: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   15: ifeq -> 58
/*     */     //   18: aload_1
/*     */     //   19: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   22: astore #7
/*     */     //   24: aload #7
/*     */     //   26: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.DOMAIN_EXPANSION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   29: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   32: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   35: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   38: ifeq -> 58
/*     */     //   41: aload_1
/*     */     //   42: invokevirtual getPersistentData : ()Lnet/minecraft/nbt/CompoundTag;
/*     */     //   45: ldc_w 'skill_domain'
/*     */     //   48: invokevirtual m_128459_ : (Ljava/lang/String;)D
/*     */     //   51: ldc2_w 10.0
/*     */     //   54: dadd
/*     */     //   55: goto -> 110
/*     */     //   58: aload_1
/*     */     //   59: instanceof net/minecraft/world/entity/LivingEntity
/*     */     //   62: ifeq -> 109
/*     */     //   65: aload_1
/*     */     //   66: checkcast net/minecraft/world/entity/LivingEntity
/*     */     //   69: astore #6
/*     */     //   71: aload #6
/*     */     //   73: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   76: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   79: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   82: invokevirtual m_21023_ : (Lnet/minecraft/world/effect/MobEffect;)Z
/*     */     //   85: ifeq -> 109
/*     */     //   88: aload #6
/*     */     //   90: getstatic net/mcreator/jujutsucraft/init/JujutsucraftModMobEffects.NEUTRALIZATION : Lnet/minecraftforge/registries/RegistryObject;
/*     */     //   93: invokevirtual get : ()Ljava/lang/Object;
/*     */     //   96: checkcast net/minecraft/world/effect/MobEffect
/*     */     //   99: invokevirtual m_21124_ : (Lnet/minecraft/world/effect/MobEffect;)Lnet/minecraft/world/effect/MobEffectInstance;
/*     */     //   102: invokevirtual m_19564_ : ()I
/*     */     //   105: i2d
/*     */     //   106: goto -> 110
/*     */     //   109: dconst_0
/*     */     //   110: dstore_2
/*     */     //   111: dload_2
/*     */     //   112: ldc2_w 10.0
/*     */     //   115: dcmpl
/*     */     //   116: ifle -> 180
/*     */     //   119: dload_2
/*     */     //   120: ldc2_w 10.0
/*     */     //   123: dsub
/*     */     //   124: dstore_2
/*     */     //   125: dload_2
/*     */     //   126: dconst_1
/*     */     //   127: dcmpl
/*     */     //   128: ifeq -> 139
/*     */     //   131: dload_2
/*     */     //   132: ldc2_w 18.0
/*     */     //   135: dcmpl
/*     */     //   136: ifne -> 180
/*     */     //   139: iconst_0
/*     */     //   140: new net/minecraft/resources/ResourceLocation
/*     */     //   143: dup
/*     */     //   144: ldc_w 'jujutsucraft:textures/tex_black.png'
/*     */     //   147: invokespecial <init> : (Ljava/lang/String;)V
/*     */     //   150: invokestatic setShaderTexture : (ILnet/minecraft/resources/ResourceLocation;)V
/*     */     //   153: ldc_w -65536
/*     */     //   156: invokestatic renderSunlights : (I)V
/*     */     //   159: iconst_1
/*     */     //   160: iconst_1
/*     */     //   161: iconst_0
/*     */     //   162: iconst_0
/*     */     //   163: iconst_0
/*     */     //   164: iconst_1
/*     */     //   165: invokestatic renderSky : (ZZZZZZ)V
/*     */     //   168: fconst_0
/*     */     //   169: fconst_0
/*     */     //   170: fconst_0
/*     */     //   171: ldc_w -65536
/*     */     //   174: iconst_1
/*     */     //   175: invokestatic renderSkybox : (FFFIZ)V
/*     */     //   178: iconst_1
/*     */     //   179: ireturn
/*     */     //   180: iconst_0
/*     */     //   181: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #491	-> 0
/*     */     //   #492	-> 4
/*     */     //   #493	-> 6
/*     */     //   #494	-> 8
/*     */     //   #495	-> 11
/*     */     //   #496	-> 41
/*     */     //   #497	-> 58
/*     */     //   #498	-> 111
/*     */     //   #499	-> 119
/*     */     //   #500	-> 125
/*     */     //   #501	-> 139
/*     */     //   #502	-> 153
/*     */     //   #503	-> 159
/*     */     //   #504	-> 168
/*     */     //   #505	-> 178
/*     */     //   #508	-> 180
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   24	34	7	_livEnt0	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   71	38	6	_livEnt	Lnet/minecraft/world/entity/LivingEntity;
/*     */     //   0	182	0	event	Lnet/minecraftforge/eventbus/api/Event;
/*     */     //   0	182	1	entity	Lnet/minecraft/world/entity/Entity;
/*     */     //   8	174	2	color	D
/*     */     //   11	171	4	distance	D
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\RenderSkyProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */