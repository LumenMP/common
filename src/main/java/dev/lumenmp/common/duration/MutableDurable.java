package dev.lumenmp.common.duration;

public interface MutableDurable<D> extends Durable<D> {

    void duration(final D duration);
}
