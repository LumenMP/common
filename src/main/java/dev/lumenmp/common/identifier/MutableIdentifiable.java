package dev.lumenmp.common.identifier;

public interface MutableIdentifiable<I> extends Identifiable<I> {

    void identifiable(final I id);
}
