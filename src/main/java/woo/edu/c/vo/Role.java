package woo.edu.c.vo;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Role {
	
	USER("ROLE_USER", "일반사용자"),
	ADMIN("ROLE_ADMIN", "관리자"),
	GEUSR("ROLE_GUEST", "게시판읽기권한");
	
	//이게 뭐인지 정리
	private final String key;
	private final String title;
}
