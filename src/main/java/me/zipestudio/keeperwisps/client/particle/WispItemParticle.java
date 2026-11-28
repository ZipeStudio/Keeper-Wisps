package me.zipestudio.keeperwisps.client.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.ItemParticleOption;
//? if >=1.21.11 {
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.RandomSource;
//?}
//? if >=26.1 {
import net.minecraft.client.renderer.texture.TextureAtlas;
//?} elif <1.21.11 {
/*import net.minecraft.world.item.ItemStack;
*///?}

public class WispItemParticle extends BreakingItemParticle {

	private static final int LIFETIME = 7;
	private static final float SIZE = 0.22F;
	private static final double ARC = 0.25D;
	private static final float FADE_START = 0.35F;

	private final double startX;
	private final double startY;
	private final double startZ;
	private final double deltaX;
	private final double deltaY;
	private final double deltaZ;
	private final double arc;

	//? if >=1.21.11 {
	protected WispItemParticle(ClientLevel level, double x, double y, double z, double deltaX, double deltaY, double deltaZ, TextureAtlasSprite sprite) {
		super(level, x, y, z, sprite);
	//?} else {
	/*protected WispItemParticle(ClientLevel level, double x, double y, double z, double deltaX, double deltaY, double deltaZ, ItemStack stack) {
		super(level, x, y, z, stack);
	*///?}
		this.startX = x;
		this.startY = y;
		this.startZ = z;
		this.deltaX = deltaX;
		this.deltaY = deltaY;
		this.deltaZ = deltaZ;
		this.arc = ARC * (0.6D + this.random.nextDouble() * 0.8D);
		this.xd = 0.0D;
		this.yd = 0.0D;
		this.zd = 0.0D;
		this.gravity = 0.0F;
		this.hasPhysics = false;
		this.lifetime = LIFETIME + this.random.nextInt(3);
		this.quadSize = SIZE;
	}

	@Override
	public void tick() {
		this.xo = this.x;
		this.yo = this.y;
		this.zo = this.z;
		if (this.age++ >= this.lifetime) {
			this.remove();
			return;
		}
		float progress = (float) this.age / this.lifetime;
		float eased = progress * progress * (3.0F - 2.0F * progress);
		double lift = Math.sin(progress * Math.PI) * this.arc;
		this.setPos(this.startX + this.deltaX * eased, this.startY + this.deltaY * eased + lift, this.startZ + this.deltaZ * eased);
		this.quadSize = SIZE * (1.0F - 0.6F * progress);
		this.alpha = 1.0F - Math.max(0.0F, (progress - FADE_START) / (1.0F - FADE_START));
	}

	//? if >=26.1 {
	@Override
	public SingleQuadParticle.Layer getLayer() {
		return this.sprite.atlasLocation().equals(TextureAtlas.LOCATION_BLOCKS) ? SingleQuadParticle.Layer.TRANSLUCENT_TERRAIN : SingleQuadParticle.Layer.TRANSLUCENT_ITEMS;
	}
	//?}

	@Override
	protected float getU0() {
		return this.sprite.getU0();
	}

	@Override
	protected float getU1() {
		return this.sprite.getU1();
	}

	@Override
	protected float getV0() {
		return this.sprite.getV0();
	}

	@Override
	protected float getV1() {
		return this.sprite.getV1();
	}

	//? if >=1.21.11 {
	public static class Provider extends BreakingItemParticle.ItemParticleProvider<ItemParticleOption> {

		@Override
		public Particle createParticle(ItemParticleOption options, ClientLevel level, double x, double y, double z, double xAux, double yAux, double zAux, RandomSource random) {
			return new WispItemParticle(level, x, y, z, xAux, yAux, zAux, this.getSprite(options.getItem(), level, random));
		}

	}
	//?} else {
	/*public static class Provider implements ParticleProvider<ItemParticleOption> {

		@Override
		public Particle createParticle(ItemParticleOption options, ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
			return new WispItemParticle(level, x, y, z, xSpeed, ySpeed, zSpeed, options.getItem());
		}

	}
	*///?}

}
