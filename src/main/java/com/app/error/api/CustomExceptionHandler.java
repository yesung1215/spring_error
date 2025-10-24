package com.app.error.api;

import com.app.error.domain.dto.ApiResponseDTO;
import com.app.error.exception.MemberException;
import com.app.error.exception.MemberJoinException;
import com.app.error.exception.MemberLoginException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

// 모두 화면에 각각에 뢱의 이유들을 반환한다.
@RestControllerAdvice
@Slf4j
public class CustomExceptionHandler {

    @ExceptionHandler(MemberException.class)
    // protected : 화면쪽에서 접근 x
    protected ResponseEntity<ApiResponseDTO<Object>> memberExceptionHandler(MemberException e){
        HttpStatus status = HttpStatus.NOT_FOUND;
        if(e instanceof MemberJoinException){
            status = HttpStatus.CONFLICT;
        }else if(e instanceof MemberLoginException){
            status = HttpStatus.UNAUTHORIZED;
        }
        return ResponseEntity.status(status).body(ApiResponseDTO.of(e.getMessage()));
    }

    @ExceptionHandler(Exception.class)
    protected ResponseEntity<ApiResponseDTO<Object>> ExceptionHandler(Exception e){
        log.info("Exception caught in CustomExceptionHandler");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponseDTO.of("잘못된 요청입니다."));
    }


}
