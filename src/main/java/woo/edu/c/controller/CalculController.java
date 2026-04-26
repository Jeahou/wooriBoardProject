package woo.edu.c.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
public class CalculController {
	
	private static final Logger logger = LoggerFactory.getLogger(HomeController.class);

	// calcul
	@RequestMapping(value = "/board/calcul", method = RequestMethod.GET)
	public String cal(Model model) throws Exception {
		logger.info("/calcul/calcul");
		return "/calcul/calcul";
	}

}
