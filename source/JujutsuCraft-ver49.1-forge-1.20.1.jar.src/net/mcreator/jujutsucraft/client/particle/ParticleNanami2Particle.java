/*    */ package net.mcreator.jujutsucraft.client.particle;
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
/*    */ public class ParticleNanami2Particle extends TextureSheetParticle {
/*    */   private final SpriteSet spriteSet;
/*    */   
/*    */   public static ParticleNanami2ParticleProvider provider(SpriteSet spriteSet) {
/* 18 */     return new ParticleNanami2ParticleProvider(spriteSet);
/*    */   }
/*    */   private float angularVelocity; private float angularAcceleration;
/*    */   
/*    */   public static class ParticleNanami2ParticleProvider implements ParticleProvider<SimpleParticleType> { private final SpriteSet spriteSet;
/*    */     
/*    */     public ParticleNanami2ParticleProvider(SpriteSet spriteSet) {
/* 25 */       this.spriteSet = spriteSet;
/*    */     }
/*    */     
/*    */     public Particle createParticle(SimpleParticleType typeIn, ClientLevel worldIn, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
/* 29 */       return (Particle)new ParticleNanami2Particle(worldIn, x, y, z, xSpeed, ySpeed, zSpeed, this.spriteSet);
/*    */     } }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected ParticleNanami2Particle(ClientLevel world, double x, double y, double z, double vx, double vy, double vz, SpriteSet spriteSet) {
/* 38 */     super(world, x, y, z);
/* 39 */     this.spriteSet = spriteSet;
/* 40 */     m_107250_(12.0F, 12.0F);
/* 41 */     this.f_107663_ *= 12.0F;
/* 42 */     this.f_107225_ = 11;
/* 43 */     this.f_107226_ = 0.0F;
/* 44 */     this.f_107219_ = false;
/* 45 */     this.f_107215_ = vx * 0.0D;
/* 46 */     this.f_107216_ = vy * 0.0D;
/* 47 */     this.f_107217_ = vz * 0.0D;
/* 48 */     this.angularVelocity = 0.7F;
/* 49 */     this.angularAcceleration = -0.05F;
/* 50 */     m_108339_(spriteSet);
/*    */   }
/*    */ 
/*    */   
/*    */   public ParticleRenderType m_7556_() {
/* 55 */     return ParticleRenderType.f_107431_;
/*    */   }
/*    */ 
/*    */   
/*    */   public void m_5989_() {
/* 60 */     super.m_5989_();
/* 61 */     this.f_107204_ = this.f_107231_;
/* 62 */     this.f_107231_ += this.angularVelocity;
/* 63 */     this.angularVelocity += this.angularAcceleration;
/* 64 */     if (!this.f_107220_)
/* 65 */       m_108337_(this.spriteSet.m_5819_(this.f_107224_ / 6 % 2 + 1, 2)); 
/*    */   }
/*    */ }


/* Location:              D:\LifeTools\Google\Chrome\下载\JujutsuCraft-ver49.1-forge-1.20.1.jar!\net\mcreator\jujutsucraft\client\particle\ParticleNanami2Particle.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */