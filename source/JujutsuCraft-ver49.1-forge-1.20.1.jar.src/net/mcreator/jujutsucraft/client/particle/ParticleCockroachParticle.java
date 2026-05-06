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
/*    */ public class ParticleCockroachParticle
/*    */   extends TextureSheetParticle {
/*    */   public static ParticleCockroachParticleProvider provider(SpriteSet spriteSet) {
/* 18 */     return new ParticleCockroachParticleProvider(spriteSet);
/*    */   }
/*    */   private final SpriteSet spriteSet;
/*    */   
/*    */   public static class ParticleCockroachParticleProvider implements ParticleProvider<SimpleParticleType> { private final SpriteSet spriteSet;
/*    */     
/*    */     public ParticleCockroachParticleProvider(SpriteSet spriteSet) {
/* 25 */       this.spriteSet = spriteSet;
/*    */     }
/*    */     
/*    */     public Particle createParticle(SimpleParticleType typeIn, ClientLevel worldIn, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
/* 29 */       return (Particle)new ParticleCockroachParticle(worldIn, x, y, z, xSpeed, ySpeed, zSpeed, this.spriteSet);
/*    */     } }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected ParticleCockroachParticle(ClientLevel world, double x, double y, double z, double vx, double vy, double vz, SpriteSet spriteSet) {
/* 36 */     super(world, x, y, z);
/* 37 */     this.spriteSet = spriteSet;
/* 38 */     m_107250_(1.7F, 1.7F);
/* 39 */     this.f_107663_ *= 1.7F;
/* 40 */     this.f_107225_ = Math.max(1, 20 + this.f_107223_.m_188503_(20) - 10);
/* 41 */     this.f_107226_ = 0.2F;
/* 42 */     this.f_107219_ = false;
/* 43 */     this.f_107215_ = vx * 0.5D;
/* 44 */     this.f_107216_ = vy * 0.5D;
/* 45 */     this.f_107217_ = vz * 0.5D;
/* 46 */     m_108339_(spriteSet);
/*    */   }
/*    */ 
/*    */   
/*    */   public ParticleRenderType m_7556_() {
/* 51 */     return ParticleRenderType.f_107430_;
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_5989_() {
/* 56 */     super.m_5989_();
/* 57 */     if (!this.f_107220_)
/* 58 */       m_108337_(this.spriteSet.m_5819_(this.f_107224_ / 1 % 4 + 1, 4)); 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\particle\ParticleCockroachParticle.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */