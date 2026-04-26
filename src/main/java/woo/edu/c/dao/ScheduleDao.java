package woo.edu.c.dao;

import java.util.List;

import woo.edu.c.vo.ScheduleVo;

public interface ScheduleDao {
	
	List<ScheduleVo> monthlyScheduleList(String dataQuery) throws Exception;
	
	List<ScheduleVo> dailyScheduleList(String dataQuery) throws Exception;
	
	void register(ScheduleVo vo) throws Exception;
	
	void fakeDelete(Long calNo) throws Exception;

}
