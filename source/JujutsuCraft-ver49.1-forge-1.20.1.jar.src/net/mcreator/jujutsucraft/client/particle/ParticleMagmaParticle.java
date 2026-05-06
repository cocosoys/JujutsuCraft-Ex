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
/*    */ public class ParticleMagmaParticle
/*    */   extends TextureSheetParticle {
/*    */   public static ParticleMagmaParticleProvider provider(SpriteSet spriteSet) {
/* 18 */     return new ParticleMagmaParticleProvider(spriteSet);
/*    */   }
/*    */   private final SpriteSet spriteSet;
/*    */   
/*    */   public static class ParticleMagmaParticleProvider implements ParticleProvider<SimpleParticleType> { private final SpriteSet spriteSet;
/*    */     
/*    */     public ParticleMagmaParticleProvider(SpriteSet spriteSet) {
/* 25 */       this.spriteSet = spriteSet;
/*    */     }
/*    */     
/*    */     public Particle createParticle(SimpleParticleType typeIn, ClientLevel worldIn, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
/* 29 */       return (Particle)new ParticleMagmaParticle(worldIn, x, y, z, xSpeed, ySpeed, zSpeed, this.spriteSet);
/*    */     } }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected ParticleMagmaParticle(ClientLevel world, double x, double y, double z, double vx, double vy, double vz, SpriteSet spriteSet) {
/* 36 */     super(world, x, y, z);
/* 37 */     this.spriteSet = spriteSet;
/* 38 */     m_107250_(4.0F, 4.0F);
/* 39 */     this.f_107663_ *= 8.0F;
/* 40 */     this.f_107225_ = Math.max(1, 48 + this.f_107223_.m_188503_(16) - 8);
/* 41 */     this.f_107226_ = 0.1F;
/* 42 */     this.f_107219_ = false;
/* 43 */     this.f_107215_ = vx * 0.1D;
/* 44 */     this.f_107216_ = vy * 0.1D;
/* 45 */     this.f_107217_ = vz * 0.1D;
/* 46 */     m_108339_(spriteSet);
/*    */   }
/*    */ 
/*    */   
/*    */   public int m_6355_(float partialTick) {
/* 51 */     return 15728880;
/*    */   }
/*    */ 
/*    */   
/*    */   public ParticleRenderType m_7556_() {
/* 56 */     return ParticleRenderType.f_107432_;
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_5989_() {
/* 61 */     super.m_5989_();
/* 62 */     if (!this.f_107220_)
/* 63 */       m_108337_(this.spriteSet.m_5819_(this.f_107224_ / 4 % 12 + 1, 12)); 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\particle\ParticleMagmaParticle.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */