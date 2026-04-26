package woo.edu.c.controller;

import java.util.List;

import javax.inject.Inject;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import woo.edu.c.service.ScheduleService;
import woo.edu.c.vo.ScheduleVo;

@Controller
public class CalendarController {
	
	@Inject
	private ScheduleService schedulService;
	
	@RequestMapping(value = "/board/calendar", method = RequestMethod.GET)
	public String calendar() {
		return "calendar/calendar";
	}
	
	
	@PostMapping("/schedule/api/register")
	@ResponseBody
	public String registerSchedule(@RequestBody ScheduleVo vo) throws Exception {
		schedulService.register(vo);
		return "success";
	}
	
	@GetMapping("/schedule/api/register")
	@ResponseBody
	public List<ScheduleVo> getScheduleList(@RequestParam String year, @RequestParam String month) throws Exception {
		String dataQuery = year + "-" + (month.length() == 1 ? "0" + month : month);
		//System.out.println(dataQuery);
		return schedulService.monthlyScheduleList(dataQuery);
	}
	
	@PostMapping("schedule/api/fakeDelete")
	@ResponseBody
	public String fakeDeleteSchedule(@RequestParam("calNo") Long calNo) throws Exception {
		schedulService.fakeDelete(calNo);
		return "success";
	}
	

}
