package com.example.services.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.entites.Member;
import com.example.repository.MemberRepository;
import com.example.services.IMemberServices;

@Service
public class MemberServiceImpl implements IMemberServices{

	@Autowired
	private MemberRepository memberRepository;
	
	@Override
	public Member saveMember(Member member) {
		return memberRepository.save(member);
	}

	@Override
	public List<Member> getMembers() {
		return memberRepository.findAll();
	}
	
	

}
