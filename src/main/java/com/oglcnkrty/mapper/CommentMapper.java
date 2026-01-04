package com.oglcnkrty.mapper;

import com.oglcnkrty.dto.DtoComment;
import com.oglcnkrty.dto.DtoIUComment;
import com.oglcnkrty.entity.Comment;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CommentMapper {

    Comment toComment(DtoComment dtoComment);

    DtoComment toDtoComment(Comment comment);

    Comment toDtoIuComment(DtoIUComment dtoIUComment);

    List<DtoComment> toDtoComments(List<Comment> comments);
}
