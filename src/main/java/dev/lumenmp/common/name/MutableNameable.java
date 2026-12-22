package dev.lumenmp.common.name;

public interface MutableNameable<N> extends Nameable<N> {

    void name(final N name);
}
