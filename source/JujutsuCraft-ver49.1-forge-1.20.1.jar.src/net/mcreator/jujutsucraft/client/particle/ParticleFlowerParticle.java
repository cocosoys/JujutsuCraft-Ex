/*    */ package net.mcreator.jujutsucraft.client.particle;
/*    */ 
/*    */ import net.minecraft.client.multiplayer.ClientLevel;
/*    */ import net.minecraft.client.particle.Particle;
/*    */ import net.minecraft.client.particle.ParticleProvider;
/*    */ import net.minecraft.client.particle.ParticleRenderType;
/*    */ import net.minecraft.client.particle.SpriteSet;
/*    */ import net.minecraft.client.particle.TextureSheetParticle;
/*    */ import net.minecraft.core.particles.ParticleOptions;
/*    */ import net.minecraft.core.particles.SimpleParticleType;
/*    */ import net.minecraftforge.api.distmarker.Dist;
/*    */ import net.minecraftforge.api.distmarker.OnlyIn;
/*    */ 
/*    */ @OnlyIn(Dist.CLIENT)
/*    */ public class ParticleFlowerParticle
/*    */   extends TextureSheetParticle {
/*    */   public static ParticleFlowerParticleProvider provider(SpriteSet spriteSet) {
/* 18 */     return new ParticleFlowerParticleProvider(spriteSet);
/*    */   }
/*    */   private final SpriteSet spriteSet;
/*    */   
/*    */   public static class ParticleFlowerParticleProvider implements ParticleProvider<SimpleParticleType> { private final SpriteSet spriteSet;
/*    */     
/*    */     public ParticleFlowerParticleProvider(SpriteSet spriteSet) {
/* 25 */       this.spriteSet = spriteSet;
/*    */     }
/*    */     
/*    */     public Particle createParticle(SimpleParticleType typeIn, ClientLevel worldIn, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
/* 29 */       return (Particle)new ParticleFlowerParticle(worldIn, x, y, z, xSpeed, ySpeed, zSpeed, this.spriteSet);
/*    */     } }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected ParticleFlowerParticle(ClientLevel world, double x, double y, double z, double vx, double vy, double vz, SpriteSet spriteSet) {
/* 36 */     super(world, x, y, z);
/* 37 */     this.spriteSet = spriteSet;
/* 38 */     m_107250_(1.0F, 1.0F);
/* 39 */     this.f_107225_ = Math.max(1, 60 + this.f_107223_.m_188503_(40) - 20);
/* 40 */     this.f_107226_ = 0.01F;
/* 41 */     this.f_107219_ = false;
/* 42 */     this.f_107215_ = vx * 1.0D;
/* 43 */     this.f_107216_ = vy * 1.0D;
/* 44 */     this.f_107217_ = vz * 1.0D;
/* 45 */     m_108335_(spriteSet);
/*    */   }
/*    */ 
/*    */   
/*    */   public ParticleRenderType m_7556_() {
/* 50 */     return ParticleRenderType.f_107430_;
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_5989_() {
/* 55 */     super.m_5989_();
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\particle\ParticleFlowerParticle.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */