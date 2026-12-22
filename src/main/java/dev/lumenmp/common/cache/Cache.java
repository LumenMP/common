package dev.lumenmp.common.cache;

import dev.lumenmp.common.duration.Durable;
import dev.lumenmp.common.identifier.Identifiable;

import java.time.Duration;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Cache<K, V extends Identifiable<K>> implements Durable<Duration> {

    private final Map<K, Entry<V>> cache;

    private final Duration duration;
    private final long nanos;

    public Cache(final Duration duration) {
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
        this.cache.put(value.id(), new Entry<>(value, System.nanoTime()));
    }

    public boolean remove(final K key) {
        final Entry<V> entry = this.cache.remove(key);
        return entry != null && !this.expired(entry);
    }

    public V find(final K key) {
        final Entry<V> entry = this.cache.get(key);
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
        return this.find(key) != null;
    }

    public void purge() {
        this.cache.values().removeIf(this::expired);
    }

    private boolean expired(final Entry<V> entry) {
        return System.nanoTime() - entry.insertedAt() >= this.nanos;
    }

    private record Entry<V>(V value, long insertedAt) {}
}
