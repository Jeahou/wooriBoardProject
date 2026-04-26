package woo.edu.c.service;

import java.util.List;

import woo.edu.c.vo.ScheduleVo;

public interface ScheduleService {
	
	public List<ScheduleVo> monthlyScheduleList(String dataQuery) throws Exception;
	
	public void register(ScheduleVo vo) throws Exception;
	
	public void fakeDelete(Long calNo) throws Exception;
}
