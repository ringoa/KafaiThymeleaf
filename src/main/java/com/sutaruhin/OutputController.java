package com.sutaruhin;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class OutputController {

	@PostMapping("/submit")
	public String postOutput(@RequestParam("inputText") String inputText, Model model) {
		model.addAttribute("input", inputText);
		return "output";
	}

}
