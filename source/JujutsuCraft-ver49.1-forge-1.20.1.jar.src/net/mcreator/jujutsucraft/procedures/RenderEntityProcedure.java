/*     */ package net.mcreator.jujutsucraft.procedures;
/*     */ 
/*     */ import com.mojang.blaze3d.systems.RenderSystem;
/*     */ import com.mojang.blaze3d.vertex.PoseStack;
/*     */ import com.mojang.blaze3d.vertex.VertexConsumer;
/*     */ import com.mojang.math.Axis;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import javax.annotation.Nullable;
/*     */ import net.mcreator.jujutsucraft.init.JujutsucraftModEntities;
/*     */ import net.minecraft.client.Minecraft;
/*     */ import net.minecraft.client.gui.Font;
/*     */ import net.minecraft.client.multiplayer.ClientLevel;
/*     */ import net.minecraft.client.renderer.LevelRenderer;
/*     */ import net.minecraft.client.renderer.MultiBufferSource;
/*     */ import net.minecraft.client.renderer.RenderType;
/*     */ import net.minecraft.client.renderer.Sheets;
/*     */ import net.minecraft.client.renderer.block.BlockRenderDispatcher;
/*     */ import net.minecraft.client.renderer.block.ModelBlockRenderer;
/*     */ import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
/*     */ import net.minecraft.client.renderer.entity.EntityRenderer;
/*     */ import net.minecraft.client.renderer.entity.ItemRenderer;
/*     */ import net.minecraft.client.renderer.texture.OverlayTexture;
/*     */ import net.minecraft.client.resources.model.BakedModel;
/*     */ import net.minecraft.core.BlockPos;
/*     */ import net.minecraft.util.RandomSource;
/*     */ import net.minecraft.world.entity.Entity;
/*     */ import net.minecraft.world.entity.EntityType;
/*     */ import net.minecraft.world.item.ItemDisplayContext;
/*     */ import net.minecraft.world.item.ItemStack;
/*     */ import net.minecraft.world.level.BlockAndTintGetter;
/*     */ import net.minecraft.world.level.Level;
/*     */ import net.minecraft.world.level.LevelAccessor;
/*     */ import net.minecraft.world.level.block.Block;
/*     */ import net.minecraft.world.level.block.EntityBlock;
/*     */ import net.minecraft.world.level.block.RenderShape;
/*     */ import net.minecraft.world.level.block.entity.BlockEntity;
/*     */ import net.minecraft.world.level.block.state.BlockState;
/*     */ import net.minecraft.world.phys.Vec3;
/*     */ import net.minecraftforge.api.distmarker.Dist;
/*     */ import net.minecraftforge.client.event.RenderLevelStageEvent;
/*     */ import net.minecraftforge.client.model.data.ModelData;
/*     */ import net.minecraftforge.eventbus.api.Event;
/*     */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*     */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*     */ import org.joml.Matrix4f;
/*     */ import org.joml.Vector3f;
/*     */ 
/*     */ 
/*     */ 
/*     */ @EventBusSubscriber({Dist.CLIENT})
/*     */ public class RenderEntityProcedure
/*     */ {
/*  55 */   private static RenderLevelStageEvent provider = null;
/*  56 */   private static Map<EntityType, Entity> data = new HashMap<>();
/*     */   
/*     */   public static void renderBackground(String texts, double x, double y, double z, float yaw, float pitch, float roll, float scale, int color) {
/*  59 */     Minecraft minecraft = Minecraft.m_91087_();
/*  60 */     Font font = minecraft.f_91062_;
/*  61 */     MultiBufferSource.BufferSource bufferSource = minecraft.m_91269_().m_110104_();
/*  62 */     Vec3 pos = provider.getCamera().m_90583_();
/*  63 */     PoseStack poseStack = provider.getPoseStack();
/*  64 */     poseStack.m_85836_();
/*  65 */     poseStack.m_85837_(x - pos.m_7096_(), y - pos.m_7098_(), z - pos.m_7094_());
/*  66 */     poseStack.m_252781_(Axis.f_252392_.m_252977_(yaw));
/*  67 */     poseStack.m_252781_(Axis.f_252529_.m_252977_(pitch));
/*  68 */     poseStack.m_252781_(Axis.f_252393_.m_252977_(roll));
/*  69 */     poseStack.m_85841_(scale, -scale, 1.0F);
/*  70 */     Objects.requireNonNull(font); poseStack.m_252880_((font.m_92895_(texts) - 1) * -0.5F, (9 - 1) * -0.5F, 0.0F);
/*  71 */     Matrix4f matrix4f = poseStack.m_85850_().m_252922_();
/*  72 */     RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
/*  73 */     font.m_271703_(texts, 0.0F, 0.0F, 0, false, matrix4f, (MultiBufferSource)bufferSource, Font.DisplayMode.SEE_THROUGH, color, 15728880);
/*  74 */     RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
/*  75 */     poseStack.m_85849_();
/*     */   }
/*     */   
/*     */   public static void renderBlock(BlockState blockState, double x, double y, double z, float yaw, float pitch, float roll, float scale, boolean glowing) {
/*  79 */     BlockPos blockPos = BlockPos.m_274561_(x, y, z);
/*  80 */     Vec3 pos = provider.getCamera().m_90583_();
/*  81 */     int packedLight = glowing ? 15728880 : LevelRenderer.m_109541_((BlockAndTintGetter)(Minecraft.m_91087_()).f_91073_, blockPos);
/*  82 */     PoseStack poseStack = provider.getPoseStack();
/*  83 */     poseStack.m_85836_();
/*  84 */     poseStack.m_85837_(x - pos.m_7096_(), y - pos.m_7098_(), z - pos.m_7094_());
/*  85 */     poseStack.m_252781_(Axis.f_252392_.m_252977_(yaw));
/*  86 */     poseStack.m_252781_(Axis.f_252529_.m_252977_(pitch));
/*  87 */     poseStack.m_252781_(Axis.f_252393_.m_252977_(roll));
/*  88 */     poseStack.m_85841_(scale, scale, scale);
/*  89 */     poseStack.m_252880_(-0.5F, -0.5F, -0.5F);
/*  90 */     RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
/*  91 */     renderBlockModel(blockState, blockPos, poseStack, packedLight);
/*  92 */     renderBlockEntity(blockState, blockPos, poseStack, packedLight);
/*  93 */     RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
/*  94 */     poseStack.m_85849_();
/*     */   }
/*     */   
/*     */   private static void renderBlockEntity(BlockState blockState, BlockPos blockPos, PoseStack poseStack, int packedLight) {
/*  98 */     Block block = blockState.m_60734_(); if (block instanceof EntityBlock) { EntityBlock entityBlock = (EntityBlock)block;
/*  99 */       Minecraft minecraft = Minecraft.m_91087_();
/* 100 */       ClientLevel level = minecraft.f_91073_;
/* 101 */       BlockEntity blockEntity = entityBlock.m_142194_(blockPos, blockState);
/* 102 */       if (blockEntity != null) {
/* 103 */         BlockEntityRenderer blockEntityRenderer = minecraft.m_167982_().m_112265_(blockEntity);
/* 104 */         if (blockEntityRenderer != null) {
/* 105 */           MultiBufferSource.BufferSource bufferSource = minecraft.m_91269_().m_110104_();
/* 106 */           blockEntity.m_142339_((Level)level);
/* 107 */           blockEntityRenderer.m_6922_(blockEntity, 0.0F, poseStack, (MultiBufferSource)bufferSource, packedLight, OverlayTexture.f_118083_);
/*     */         } 
/*     */       }  }
/*     */   
/*     */   }
/*     */   
/*     */   private static void renderBlockModel(BlockState blockState, BlockPos blockPos, PoseStack poseStack, int packedLight) {
/* 114 */     if (blockState.m_60799_() == RenderShape.MODEL) {
/* 115 */       Minecraft minecraft = Minecraft.m_91087_();
/* 116 */       ClientLevel level = minecraft.f_91073_;
/* 117 */       MultiBufferSource.BufferSource bufferSource = minecraft.m_91269_().m_110104_();
/* 118 */       BlockRenderDispatcher dispatcher = minecraft.m_91289_();
/* 119 */       ModelBlockRenderer renderer = dispatcher.m_110937_();
/* 120 */       BakedModel bakedModel = dispatcher.m_110910_(blockState);
/* 121 */       ModelData modelData = bakedModel.getModelData((BlockAndTintGetter)level, blockPos, blockState, ModelData.builder().build());
/* 122 */       PoseStack.Pose pose = poseStack.m_85850_();
/* 123 */       int color = minecraft.m_91298_().m_92582_(blockState, (Level)level, blockPos);
/* 124 */       float red = (color >> 16 & 0xFF) / 255.0F;
/* 125 */       float green = (color >> 8 & 0xFF) / 255.0F;
/* 126 */       float blue = (color & 0xFF) / 255.0F;
/* 127 */       for (RenderType renderType : bakedModel.getRenderTypes(blockState, RandomSource.m_216335_(42L), modelData))
/* 128 */         renderer.renderModel(pose, bufferSource.m_6299_(Sheets.m_110792_()), blockState, bakedModel, red, green, blue, packedLight, OverlayTexture.f_118083_, modelData, renderType); 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void renderEntity(EntityType type, double x, double y, double z, float yaw, float pitch, float roll, float scale, boolean glowing) {
/*     */     Entity entity;
/* 134 */     if (type == null) {
/*     */       return;
/*     */     }
/* 137 */     ClientLevel level = (Minecraft.m_91087_()).f_91073_;
/* 138 */     if (data.containsKey(type)) {
/* 139 */       entity = data.get(type);
/* 140 */       if (entity.m_9236_() != level) {
/* 141 */         entity = type.m_20615_((Level)level);
/* 142 */         data.put(type, entity);
/*     */       } 
/*     */     } else {
/* 145 */       entity = type.m_20615_((Level)level);
/* 146 */       data.put(type, entity);
/*     */     } 
/* 148 */     renderEntity(entity, 0.0F, x, y, z, yaw, pitch, roll, scale, glowing ? 15728880 : LevelRenderer.m_109541_((BlockAndTintGetter)level, BlockPos.m_274561_(x, y, z)));
/*     */   }
/*     */   
/*     */   public static void renderEntity(Entity entity, double x, double y, double z, float yaw, float pitch, float roll, float scale, boolean glowing) {
/* 152 */     float partialTick = provider.getPartialTick();
/* 153 */     int packedLight = glowing ? 15728880 : Minecraft.m_91087_().m_91290_().m_114394_(entity, partialTick);
/* 154 */     renderEntity(entity, partialTick, x, y, z, yaw, pitch, roll, scale, packedLight);
/*     */   }
/*     */   
/*     */   private static void renderEntity(Entity entity, float partialTick, double x, double y, double z, float yaw, float pitch, float roll, float scale, int packedLight) {
/* 158 */     if (entity == null)
/*     */       return; 
/* 160 */     Minecraft minecraft = Minecraft.m_91087_();
/* 161 */     MultiBufferSource.BufferSource bufferSource = minecraft.m_91269_().m_110104_();
/* 162 */     EntityRenderer renderer = minecraft.m_91290_().m_114382_(entity);
/* 163 */     Vec3 pos = provider.getCamera().m_90583_();
/* 164 */     float offset = entity.m_20206_() / 2.0F * scale;
/* 165 */     PoseStack poseStack = provider.getPoseStack();
/* 166 */     poseStack.m_85836_();
/* 167 */     poseStack.m_85837_(x - pos.m_7096_(), y + offset - pos.m_7098_(), z - pos.m_7094_());
/* 168 */     poseStack.m_252781_(Axis.f_252392_.m_252977_(yaw));
/* 169 */     poseStack.m_252781_(Axis.f_252529_.m_252977_(pitch));
/* 170 */     poseStack.m_252781_(Axis.f_252393_.m_252977_(roll));
/* 171 */     poseStack.m_252880_(0.0F, -offset, 0.0F);
/* 172 */     poseStack.m_85841_(scale, scale, scale);
/* 173 */     RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
/* 174 */     renderer.m_7392_(entity, entity.m_5675_(partialTick), partialTick, poseStack, (MultiBufferSource)bufferSource, packedLight);
/* 175 */     RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
/* 176 */     poseStack.m_85849_();
/*     */   }
/*     */   
/*     */   public static void renderItem(ItemStack itemStack, double x, double y, double z, float yaw, float pitch, float roll, float scale, boolean flipping, boolean glowing) {
/* 180 */     Minecraft minecraft = Minecraft.m_91087_();
/* 181 */     MultiBufferSource.BufferSource bufferSource = minecraft.m_91269_().m_110104_();
/* 182 */     ItemRenderer renderer = minecraft.m_91291_();
/* 183 */     Vec3 pos = provider.getCamera().m_90583_();
/* 184 */     int packedLight = glowing ? 15728880 : LevelRenderer.m_109541_((BlockAndTintGetter)minecraft.f_91073_, BlockPos.m_274561_(x, y, z));
/* 185 */     PoseStack poseStack = provider.getPoseStack();
/* 186 */     poseStack.m_85836_();
/* 187 */     poseStack.m_85837_(x - pos.m_7096_(), y - pos.m_7098_(), z - pos.m_7094_());
/* 188 */     poseStack.m_252781_(Axis.f_252392_.m_252977_(yaw));
/* 189 */     poseStack.m_252781_(Axis.f_252529_.m_252977_(pitch));
/* 190 */     poseStack.m_252781_(Axis.f_252393_.m_252977_(roll));
/* 191 */     poseStack.m_85841_(scale, scale, scale);
/* 192 */     RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
/* 193 */     renderer.m_269491_(null, itemStack, ItemDisplayContext.FIXED, flipping, poseStack, (MultiBufferSource)bufferSource, (Level)minecraft.f_91073_, packedLight, OverlayTexture.f_118083_, 0);
/* 194 */     RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
/* 195 */     poseStack.m_85849_();
/*     */   }
/*     */   
/*     */   public static void renderLine(double x1, double y1, double z1, double x2, double y2, double z2, int color) {
/* 199 */     MultiBufferSource.BufferSource bufferSource = Minecraft.m_91087_().m_91269_().m_110104_();
/* 200 */     Vec3 pos = provider.getCamera().m_90583_();
/* 201 */     Vector3f normal = (new Vec3(x2 - x1, y2 - y1, z2 - z1)).m_82541_().m_252839_();
/* 202 */     Matrix4f matrix4f = provider.getPoseStack().m_85850_().m_252922_();
/* 203 */     VertexConsumer vertexConsumer = bufferSource.m_6299_(RenderType.m_110504_());
/* 204 */     vertexConsumer.m_252986_(matrix4f, (float)(x1 - pos.m_7096_()), (float)(y1 - pos.m_7098_()), (float)(z1 - pos.m_7094_())).m_193479_(color).m_5601_(normal.x(), normal.y(), normal.z()).m_5752_();
/* 205 */     vertexConsumer.m_252986_(matrix4f, (float)(x2 - pos.m_7096_()), (float)(y2 - pos.m_7098_()), (float)(z2 - pos.m_7094_())).m_193479_(color).m_5601_(normal.x(), normal.y(), normal.z()).m_5752_();
/*     */   }
/*     */   
/*     */   public static void renderTexts(String texts, double x, double y, double z, float yaw, float pitch, float roll, float scale, int color, boolean glowing) {
/* 209 */     Minecraft minecraft = Minecraft.m_91087_();
/* 210 */     Font font = minecraft.f_91062_;
/* 211 */     MultiBufferSource.BufferSource bufferSource = minecraft.m_91269_().m_110104_();
/* 212 */     Vec3 pos = provider.getCamera().m_90583_();
/* 213 */     int packedLight = glowing ? 15728880 : LevelRenderer.m_109541_((BlockAndTintGetter)minecraft.f_91073_, BlockPos.m_274561_(x, y, z));
/* 214 */     PoseStack poseStack = provider.getPoseStack();
/* 215 */     poseStack.m_85836_();
/* 216 */     poseStack.m_85837_(x - pos.m_7096_(), y - pos.m_7098_(), z - pos.m_7094_());
/* 217 */     poseStack.m_252781_(Axis.f_252392_.m_252977_(yaw));
/* 218 */     poseStack.m_252781_(Axis.f_252529_.m_252977_(pitch));
/* 219 */     poseStack.m_252781_(Axis.f_252393_.m_252977_(roll));
/* 220 */     poseStack.m_85841_(scale, -scale, 1.0F);
/* 221 */     Objects.requireNonNull(font); poseStack.m_252880_((font.m_92895_(texts) - 1) * -0.5F, (9 - 1) * -0.5F, 0.0F);
/* 222 */     Matrix4f matrix4f = poseStack.m_85850_().m_252922_();
/* 223 */     RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
/* 224 */     font.m_271703_(texts, 0.0F, 0.0F, color, false, matrix4f, (MultiBufferSource)bufferSource, Font.DisplayMode.NORMAL, 0, packedLight);
/* 225 */     RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
/* 226 */     poseStack.m_85849_();
/*     */   }
/*     */   
/*     */   @SubscribeEvent
/*     */   public static void renderModels(RenderLevelStageEvent event) {
/* 231 */     provider = event;
/* 232 */     if (provider.getStage() == RenderLevelStageEvent.Stage.AFTER_ENTITIES) {
/* 233 */       ClientLevel level = (Minecraft.m_91087_()).f_91073_;
/* 234 */       Entity entity = provider.getCamera().m_90592_();
/* 235 */       Vec3 pos = entity.m_20318_(provider.getPartialTick());
/* 236 */       execute((Event)provider, (LevelAccessor)level, provider.getPartialTick());
/* 237 */       RenderSystem.defaultBlendFunc();
/* 238 */       RenderSystem.disableBlend();
/* 239 */       RenderSystem.enableCull();
/* 240 */       RenderSystem.enableDepthTest();
/* 241 */       RenderSystem.depthMask(true);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void execute(LevelAccessor world, double partialTick) {
/* 246 */     execute(null, world, partialTick);
/*     */   }
/*     */   
/*     */   private static void execute(@Nullable Event event, LevelAccessor world, double partialTick) {
/* 250 */     double size_width = 0.0D;
/* 251 */     double size_height = 0.0D;
/* 252 */     Entity entity_a = null;
/* 253 */     if (world instanceof ClientLevel)
/* 254 */       for (Entity entityiterator : ((ClientLevel)world).m_104735_()) {
/* 255 */         if (entityiterator instanceof net.minecraft.world.entity.LivingEntity && 
/* 256 */           entityiterator.m_146889_() * 100.0F >= 5.0F) {
/* 257 */           size_width = 0.25D * entityiterator.m_20205_() / 0.6D;
/* 258 */           size_height = 0.25D * entityiterator.m_20206_() / 1.8D;
/* 259 */           renderEntity((EntityType)JujutsucraftModEntities.ICE_SPEAR_2.get(), entityiterator.m_20185_(), entityiterator.m_20186_() + entityiterator.m_20206_() * 0.5D - size_height * 0.625D, entityiterator.m_20189_(), entityiterator
/* 260 */               .m_5675_((float)partialTick), 0.0F, 0.0F, (float)(0.4D * (size_width + size_height)), false);
/*     */         } 
/*     */       }  
/*     */   }
/*     */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\procedures\RenderEntityProcedure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */