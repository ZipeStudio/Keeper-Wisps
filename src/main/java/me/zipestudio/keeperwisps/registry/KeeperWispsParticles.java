package me.zipestudio.keeperwisps.registry;

import java.util.*;
import net.minecraft.core.particles.*;
import net.minecraft.resources.Identifier;
//? if >=1.21 {
import com.mojang.serialization.MapCodec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
//?} else {
/*import com.mojang.serialization.Codec;
*///?}

import me.zipestudio.keeperwisps.KeeperWisps;
import me.zipestudio.keeperwisps.entity.WispVariant;

//? if fabric {
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
//?}

public final class KeeperWispsParticles {

	private static final Map<WispVariant, SimpleParticleType> GLINTS = new EnumMap<>(WispVariant.class);
	private static final Map<WispVariant, SimpleParticleType> SPARKS = new EnumMap<>(WispVariant.class);

	public static final Identifier ITEM_ID = KeeperWisps.id("item");
	//? if >=1.21 {
	public static final ParticleType<ItemParticleOption> ITEM = new ParticleType<ItemParticleOption>(false) {
		@Override
		public MapCodec<ItemParticleOption> codec() {
			return ItemParticleOption.codec(this);
		}

		@Override
		public StreamCodec<? super RegistryFriendlyByteBuf, ItemParticleOption> streamCodec() {
			return ItemParticleOption.streamCodec(this);
		}
	};
	//?} else {
	/*public static final ParticleType<ItemParticleOption> ITEM = new ParticleType<ItemParticleOption>(false, ItemParticleOption.DESERIALIZER) {
		@Override
		public Codec<ItemParticleOption> codec() {
			return ItemParticleOption.codec(this);
		}
	};
	*///?}

	static {
		for (WispVariant variant : WispVariant.values()) {
			//? if fabric {
			GLINTS.put(variant, FabricParticleTypes.simple());
			SPARKS.put(variant, FabricParticleTypes.simple());
			//?} else {
			/*GLINTS.put(variant, new SimpleParticleType(false));
			SPARKS.put(variant, new SimpleParticleType(false));
			*///?}
		}
	}

	private KeeperWispsParticles() {
	}

	public static SimpleParticleType glint(WispVariant variant) {
		return GLINTS.get(variant);
	}

	public static Identifier glintId(WispVariant variant) {
		return KeeperWisps.id("glint_" + variant.getSerializedName());
	}

	public static SimpleParticleType spark(WispVariant variant) {
		return SPARKS.get(variant);
	}

	public static Identifier sparkId(WispVariant variant) {
		return KeeperWisps.id("spark_" + variant.getSerializedName());
	}

}
