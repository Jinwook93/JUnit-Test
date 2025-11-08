package com.tests.testPracticing.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class QuizController {


    @GetMapping("/quiz")
    public ResponseEntity<String> quiz(@RequestParam("code") int code) {
        switch (code) {
            case 1:
                return ResponseEntity.created(null).body("Created!");
            case 2:
                return ResponseEntity.badRequest().body("Bad Request!");
            default:
                return ResponseEntity.ok().body("OK!");
        }
    }


    @PostMapping("/quiz")
    public ResponseEntity<String> quiz2(@RequestBody Code code) {


        switch (code.value()) {
            case 1:
                return ResponseEntity.status(403).body("Forbidden!");
            default:
                return ResponseEntity.ok().body("OK!");
        }
    }
}


 record Code(int value) {}

	//데이터 전달을 목적으로 하는 객체를 더 빠르고 간편하게 만드는 기능
	//레코드를 사용하면 필드, 생성자, 게터, equals(),hashCode(), toString() 메서드 등을 자동으로 생성한다.
	//Code는 오직 하나의 필드 value만 갖는 불변 데이터 객체가 됩니다.