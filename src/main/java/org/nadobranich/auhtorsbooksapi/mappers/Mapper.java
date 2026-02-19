package org.nadobranich.auhtorsbooksapi.mappers;

public interface Mapper <A,B> {
    B mapTo(A a);

    A mapFrom(B b);

}
