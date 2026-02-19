package org.nadobranich.auhtorsbooksapi.mappers.impl;

import org.modelmapper.ModelMapper;
import org.nadobranich.auhtorsbooksapi.domain.dto.BookDto;
import org.nadobranich.auhtorsbooksapi.domain.entities.BookEntity;
import org.nadobranich.auhtorsbooksapi.mappers.Mapper;
import org.springframework.stereotype.Component;

@Component
public class BookMapper implements Mapper<BookEntity, BookDto> {
    private ModelMapper modelMapper;

    public BookMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public BookDto mapTo(BookEntity bookEntity) {
        return modelMapper.map(bookEntity, BookDto.class);
    }

    @Override
    public BookEntity mapFrom(BookDto bookDto) {
        return modelMapper.map(bookDto, BookEntity.class);
    }
}
