package com.example.project.mappers;


import com.example.project.dto.MessageDto;
import com.example.project.entity.Message;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MessageMapper {

    Message toEntity(MessageDto dto);

    MessageDto toDto(Message message);
}
