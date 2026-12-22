package dev.lumenmp.common.repository;

import dev.lumenmp.common.identifier.Identifiable;

import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentRepository<K, V extends Identifiable<K>> extends Repository<K, V> {

    public ConcurrentRepository() {
        super(new ConcurrentHashMap<>());
    }
}
