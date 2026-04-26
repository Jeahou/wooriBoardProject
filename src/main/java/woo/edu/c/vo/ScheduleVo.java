package woo.edu.c.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ScheduleVo {
	
	private Long calNo;
	
	private String calDate;
	
	private String calReq;
	
	private String calContents;
	
	private String regdate;
}
