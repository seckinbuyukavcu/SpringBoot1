package com.example.controller;

import java.util.List;

import com.example.entites.Member;

public interface IMemberController {
	public Member saveMember(Member member);

	public List<Member> getMembers();
}

