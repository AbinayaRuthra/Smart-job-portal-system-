package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Controller
public class JobPortalController {
	private final JobCatalog jobCatalog;

	public JobPortalController(JobCatalog jobCatalog) {
		this.jobCatalog = jobCatalog;
	}

	@GetMapping("/")
	public String home(@RequestParam(defaultValue = "") String query, Model model) {
		model.addAttribute("query", query);
		model.addAttribute("jobs", jobCatalog.search(query));
		return "index";
	}

	@GetMapping("/jobs/{id}")
	public String jobDetails(@PathVariable long id, Model model) {
		model.addAttribute("job", jobCatalog.findById(id)
				.orElseThrow(() -> new ResponseStatusException(NOT_FOUND)));
		return "job-details";
	}

	@PostMapping("/jobs/{id}/apply")
	public String apply(
			@PathVariable long id,
			@RequestParam String name,
			@RequestParam String email,
			RedirectAttributes redirectAttributes) {
		jobCatalog.findById(id).orElseThrow(() -> new ResponseStatusException(NOT_FOUND));
		if (name.isBlank() || email.isBlank() || !email.contains("@")) {
			redirectAttributes.addFlashAttribute("applicationError", "Enter your name and a valid email address.");
			return "redirect:/jobs/" + id;
		}
		redirectAttributes.addFlashAttribute("applicationSubmitted", true);
		return "redirect:/jobs/" + id;
	}
}