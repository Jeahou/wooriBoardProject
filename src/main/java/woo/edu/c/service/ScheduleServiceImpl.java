package woo.edu.c.service;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import woo.edu.c.dao.ScheduleDao;
import woo.edu.c.vo.ScheduleVo;

@Service
public class ScheduleServiceImpl implements ScheduleService {
	
	@Resource
	private ScheduleDao schedulDao;
	
	@Override
	public void register(ScheduleVo vo) throws Exception {
		// TODO Auto-generated method stub
		schedulDao.register(vo);
	}

	@Override
	public List<ScheduleVo> monthlyScheduleList(String dataQuery) throws Exception {
		// TODO Auto-generated method stub
		return schedulDao.monthlyScheduleList(dataQuery);
	}

	@Override
	public void fakeDelete(Long calNo) throws Exception {
		// TODO Auto-generated method stub
		schedulDao.fakeDelete(calNo);
	}
	
}
