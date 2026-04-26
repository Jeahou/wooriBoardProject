package woo.edu.c.vo;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class boardVo {
	
	private Long boardNumber;
	
	private String title;
	
	private String author;
	
	private String content;
	
	// date나 localdatetime이 mybatis와 꼬여서 jsp에서 안보임 xml에서 받아올때 char로 변환해서 받아옴
	private String regdate;

}
