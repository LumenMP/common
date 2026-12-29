package dev.lumenmp.common.repository;

import dev.lumenmp.common.identifier.Identifiable;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static java.util.Objects.requireNonNull;

public class Repository<K, V extends Identifiable<K>> {

    private static final String KEY_NULLABILITY = "Key must not be null";

    private final Map<K, V> repository;

    public Repository() {
        this(new HashMap<>());
    }

    public Repository(final Map<K, V> repository) {
        this.repository = requireNonNull(repository, "Repository must not be null");
    }

    public Collection<V> values() {
        return List.copyOf(this.repository.values());
    }

    public void insert(final V value) {
        requireNonNull(value, "Value must not be null");
        this.repository.put(requireNonNull(value.id(), KEY_NULLABILITY), value);
    }

    public boolean remove(final K key) {
        return this.repository.remove(requireNonNull(key, KEY_NULLABILITY)) != null;
    }

    public V find(final K key) {
        return this.repository.get(requireNonNull(key, KEY_NULLABILITY));
    }

    public boolean has(final K key) {
        return this.repository.containsKey(requireNonNull(key, KEY_NULLABILITY));
    }
}
