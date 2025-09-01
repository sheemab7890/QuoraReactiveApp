package com.sheemab.QuoraReactiveApp.service;

import com.sheemab.QuoraReactiveApp.dto.LikeRequestDto;
import com.sheemab.QuoraReactiveApp.dto.LikeResponseDto;
import reactor.core.publisher.Mono;

public interface ILikesService {

    Mono<LikeResponseDto> createLike(LikeRequestDto likeRequestDto);

    Mono<LikeResponseDto> countLikesByTargetIdAndTargetType(String targetId, String targetType);

    Mono<LikeResponseDto> countDislikesByTargetIdAndTargetType(String targetId, String targetType);

    Mono<LikeResponseDto> toggleLike(String targetId, String targetType, boolean isLike);
}
