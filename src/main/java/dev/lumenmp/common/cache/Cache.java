package dev.lumenmp.common.cache;

import dev.lumenmp.common.duration.Durable;
import dev.lumenmp.common.identifier.Identifiable;

import java.time.Duration;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import static java.util.Objects.requireNonNull;

public class Cache<K, V extends Identifiable<K>> implements Durable<Duration> {

    private static final String KEY_NULLABILITY = "Key must not be null";

    private final Map<K, Entry<V>> cache;

    private final Duration duration;
    private final long nanos;

    public Cache(final Duration duration) {
        requireNonNull(duration, "Duration must not be null");
        assert duration.isPositive() : "Cache duration must be positive";

        this.cache = new ConcurrentHashMap<>();

        this.duration = duration;
        this.nanos = duration.toNanos();
    }

    @Override
    public Duration duration() {
        return this.duration;
    }

    public void insert(final V value) {
        requireNonNull(value, "Value must not be null");
        this.cache.put(requireNonNull(value.id(), KEY_NULLABILITY), new Entry<>(value, System.nanoTime()));
    }

    public boolean remove(final K key) {
        final Entry<V> entry = this.cache.remove(requireNonNull(key, KEY_NULLABILITY));
        return entry != null && !this.expired(entry);
    }

    public V find(final K key) {
        final Entry<V> entry = this.cache.get(requireNonNull(key, KEY_NULLABILITY));
        if (entry == null) {
            return null;
        }

        if (this.expired(entry)) {
            this.cache.remove(key, entry);
            return null;
        }

        return entry.value();
    }

    public boolean has(final K key) {
        return this.find(requireNonNull(key, KEY_NULLABILITY)) != null;
    }

    public void purge() {
        this.cache.values().removeIf(this::expired);
    }

    private boolean expired(final Entry<V> entry) {
        return System.nanoTime() - entry.insertedAt() >= this.nanos;
    }

    private record Entry<V>(V value, long insertedAt) {

        Entry {
            requireNonNull(value, "Value must not be null");
            assert insertedAt > 0 : "Insertion time must be greater than 0";
        }
    }
}
