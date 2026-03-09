package com.example.exam.controller;

import com.example.exam.dto.CreateMemberRequest;
import com.example.exam.dto.MemberResponse;
import com.example.exam.dto.UpdateMemberRequest;
import com.example.exam.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class MemberController {
    private final MemberService memberService;

    @PostMapping("/members")
    public Long create(@RequestBody CreateMemberRequest request) {
        return memberService.join(request.name(), request.email());
    }

    @GetMapping("/members")
    public List<MemberResponse> list() {
        return memberService.findAll()
                .stream()
                .map(m -> new MemberResponse(
                        m.getId(),
                        m.getName(),
                        m.getEmail(),
                        m.getCreatedAt()
                ))
                .toList();
    }

    @PatchMapping("/members/{id}")
    public MemberResponse update(@PathVariable Long id,
                                 @RequestBody UpdateMemberRequest request){
        var updated =memberService.update(id, request.name(),request.email());

        return new MemberResponse(
                updated.getId(),
                updated.getName(),
                updated.getEmail(),
                updated.getCreatedAt()
        );
    }


    @DeleteMapping("/members/{id}")
    public void delete(@PathVariable Long id){
        memberService.delete(id);
    }


}
