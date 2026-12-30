package io.github.mintynoura.soulgems.item.component;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.github.mintynoura.soulgems.registry.SoulgemsParticleTypes;
import io.github.mintynoura.soulgems.registry.SoulgemsSoundEvents;
import net.minecraft.advancements.triggers.CriteriaTriggers;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.stats.Stats;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.consume_effects.ConsumeEffect;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.AABB;

import java.util.ArrayList;
import java.util.List;

public record UseSoulgemComponent(int duration, List<ConsumeEffect> consumeEffects, Holder<SoundEvent> sound, boolean ranged, float radius, ParticleOptions particle) {
	public static final Codec<UseSoulgemComponent> CODEC = RecordCodecBuilder.create(builder -> builder.group(
		ExtraCodecs.NON_NEGATIVE_INT.optionalFieldOf("duration", 40).forGetter(UseSoulgemComponent::duration),
		ConsumeEffect.CODEC.listOf().optionalFieldOf("consume_effects", List.of()).forGetter(UseSoulgemComponent::consumeEffects),
		SoundEvent.CODEC.optionalFieldOf("sound", Holder.direct(SoulgemsSoundEvents.SOULGEM_USE)).forGetter(UseSoulgemComponent::sound),
		Codec.BOOL.optionalFieldOf("ranged", false).forGetter(UseSoulgemComponent::ranged),
		ExtraCodecs.NON_NEGATIVE_FLOAT.optionalFieldOf("radius", 5.0f).forGetter(UseSoulgemComponent::radius),
		ParticleTypes.CODEC.optionalFieldOf("particle", SoulgemsParticleTypes.SOULGEM_SHINE).forGetter(UseSoulgemComponent::particle)
		).apply(builder, UseSoulgemComponent::new));
	public static final StreamCodec<RegistryFriendlyByteBuf, UseSoulgemComponent> STREAM_CODEC = StreamCodec.composite(
		ByteBufCodecs.INT,
		UseSoulgemComponent::duration,
		ConsumeEffect.STREAM_CODEC.apply(ByteBufCodecs.list()),
		UseSoulgemComponent::consumeEffects,
		SoundEvent.STREAM_CODEC,
		UseSoulgemComponent::sound,
		ByteBufCodecs.BOOL,
		UseSoulgemComponent::ranged,
		ByteBufCodecs.FLOAT,
		UseSoulgemComponent::radius,
		ParticleTypes.STREAM_CODEC,
		UseSoulgemComponent::particle,
		UseSoulgemComponent::new
	);

	public InteractionResult startUsing(LivingEntity user, ItemStack itemStack, InteractionHand hand) {
		if (duration() > 0) {
			user.startUsingItem(hand);
			return InteractionResult.CONSUME;
		} else {
			ItemStack result = this.onUse(user.level(), user, itemStack);
			return InteractionResult.CONSUME.heldItemTransformedTo(result);
		}
	}

	public ItemStack onUse(final Level level, final LivingEntity user, final ItemStack itemStack) {
		if (user instanceof ServerPlayer serverPlayer) {
			serverPlayer.awardStat(Stats.ITEM_USED.get(itemStack.getItem()));
			CriteriaTriggers.CONSUME_ITEM.trigger(serverPlayer, itemStack);
		}
		if (level instanceof ServerLevel serverLevel) {
			if (this.ranged) {
				float diameter = 2 * this.radius();
				// could add predicates for party mod compat here
				List<LivingEntity> entitiesList = level.getEntitiesOfClass(LivingEntity.class, AABB.ofSize(user.position(), diameter, diameter, diameter), livingEntity -> livingEntity.isAlive() && livingEntity.is(EntityTypes.PLAYER));
				for (LivingEntity targetEntity : entitiesList) {
					this.consumeEffects.forEach(action -> action.apply(level, itemStack, targetEntity));
				}
			} else this.consumeEffects.forEach(action -> action.apply(level, itemStack, user));

			serverLevel.sendParticles(particle, user.getX(), user.getY(0.5), user.getZ(), 8, 0.375, 0.25, 0.375, 0);
		}
		user.playSound(this.sound);
		user.spawnItemParticles(itemStack, 8);
		user.gameEvent(GameEvent.ITEM_INTERACT_FINISH);
		itemStack.consume(1, user);
		return itemStack;
	}

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private int duration = 40;
		private final List<ConsumeEffect> consumeEffects = new ArrayList<>();
		private Holder<SoundEvent> sound = Holder.direct(SoulgemsSoundEvents.SOULGEM_USE);
		private boolean ranged = false;
		private float radius = 5f;
		private ParticleOptions particle = SoulgemsParticleTypes.SOULGEM_SHINE;

		private Builder() {}

		public Builder duration(final int duration) {
			this.duration = duration;
			return this;
		}

		public Builder consumeEffect(final ConsumeEffect consumeEffect) {
			this.consumeEffects.add(consumeEffect);
			return this;
		}

		public Builder sound(final Holder<SoundEvent> sound) {
			this.sound = sound;
			return this;
		}

		public Builder ranged() {
			this.ranged = true;
			return this;
		}

		public Builder radius(float radius) {
			this.radius = radius;
			return this;
		}

		public Builder particle(ParticleOptions particle) {
			this.particle = particle;
			return this;
		}

		public UseSoulgemComponent build() {
			return new UseSoulgemComponent(this.duration, this.consumeEffects, this.sound, this.ranged, this.radius, this.particle);
		}
	}
}
