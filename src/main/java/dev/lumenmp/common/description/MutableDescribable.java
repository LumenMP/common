package dev.lumenmp.common.description;

public interface MutableDescribable<D> extends Describable<D> {

    void description(final D description);
}
