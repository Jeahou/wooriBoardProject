package woo.edu.c.dao;

import java.util.List;

import javax.inject.Inject;

import org.apache.ibatis.session.SqlSession;
import org.springframework.stereotype.Repository;

import woo.edu.c.vo.ScheduleVo;

@Repository
public class ScheduleDaoImpl implements ScheduleDao {

	@Inject
	private SqlSession sql;
	
	private static String namespace = "scheduleMapper";
	
	@Override
	public void register(ScheduleVo vo) throws Exception {
		// TODO Auto-generated method stub
		sql.insert(namespace + ".insertSchedule", vo);
		
	}

	@Override
	public List<ScheduleVo> monthlyScheduleList(String dataQuery) throws Exception {
		// TODO Auto-generated method stub
		return sql.selectList(namespace +".getMonthlyList", dataQuery);
	}

	@Override
	public List<ScheduleVo> dailyScheduleList(String dataQuery) throws Exception {
		// TODO Auto-generated method stub
		return sql.selectList(namespace + ".getDailyList", dataQuery);
	}

	@Override
	public void fakeDelete(Long calNo) throws Exception {
		// TODO Auto-generated method stub
		sql.update(namespace + ".fakeDeleteSchedule", calNo);
	}

}
