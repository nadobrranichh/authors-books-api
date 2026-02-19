package org.nadobranich.auhtorsbooksapi.mappers.impl;

import org.modelmapper.ModelMapper;
import org.nadobranich.auhtorsbooksapi.domain.dto.AuthorDto;
import org.nadobranich.auhtorsbooksapi.domain.entities.AuthorEntity;
import org.nadobranich.auhtorsbooksapi.mappers.Mapper;
import org.springframework.stereotype.Component;

@Component
public class AuthorMapper implements Mapper<AuthorEntity, AuthorDto> {

    private ModelMapper modelMapper;

    public AuthorMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public AuthorDto mapTo(AuthorEntity authorEntity) {
        return modelMapper.map(authorEntity, AuthorDto.class);
    }

    @Override
    public AuthorEntity mapFrom(AuthorDto authorDto) {
        return modelMapper.map(authorDto, AuthorEntity.class);
    }

}
