package com.example.services;

import java.util.List;

import com.example.entites.Member;

public interface IMemberServices {
	public Member saveMember(Member member);
	
	public List<Member> getMembers();
}
