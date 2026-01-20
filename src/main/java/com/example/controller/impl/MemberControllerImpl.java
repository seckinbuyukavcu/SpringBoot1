package com.example.controller.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.controller.IMemberController;
import com.example.entites.Member;
import com.example.services.IMemberServices;
import com.example.services.impl.MemberServiceImpl;


@RestController
@RequestMapping("/member")
public class MemberControllerImpl implements IMemberController{

	@Autowired
	private IMemberServices memberService ;
	
	@PostMapping(path = "/SaveMember")
	@Override
	public Member saveMember(@RequestBody Member member) {
		return memberService.saveMember(member);
	}

	@GetMapping(path = "/GetMembers")
	@Override
	public List<Member> getMembers() {
		return memberService.getMembers();
	}
	
	
}
