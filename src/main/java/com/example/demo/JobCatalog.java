package com.example.demo;

import java.util.List;
import java.util.Locale;
import java.util.Optional;

import org.springframework.stereotype.Service;

@Service
public class JobCatalog {
	private final List<Job> jobs = List.of(
			new Job(1, "Java Software Engineer", "Northstar Labs", "Bengaluru, India", "Hybrid", "₹12–18 LPA",
					"Build reliable services for products used by millions. Work closely with a small engineering team from design through delivery.",
					List.of("Java", "Spring Boot", "REST APIs")),
			new Job(2, "Frontend Developer", "Fieldwork Studio", "Remote · India", "Remote", "₹9–14 LPA",
					"Shape clear, accessible experiences for a growing suite of digital tools. You will partner with design and product every day.",
					List.of("JavaScript", "React", "CSS")),
			new Job(3, "Data Analyst", "Goodwell Finance", "Chennai, India", "On-site", "₹7–11 LPA",
					"Turn product and customer data into useful decisions. Help teams define metrics, build dashboards, and share what the numbers mean.",
					List.of("SQL", "Python", "Power BI")),
			new Job(4, "Associate Product Manager", "Common Thread", "Pune, India", "Hybrid", "₹8–13 LPA",
					"Help a cross-functional team discover customer needs and deliver thoughtful improvements to a rapidly growing platform.",
					List.of("Product strategy", "Research", "Analytics")));

	public List<Job> search(String query) {
		String term = query == null ? "" : query.trim().toLowerCase(Locale.ROOT);
		if (term.isEmpty()) {
			return jobs;
		}
		return jobs.stream()
				.filter(job -> (job.title() + " " + job.company() + " " + job.location() + " "
						+ String.join(" ", job.skills())).toLowerCase(Locale.ROOT).contains(term))
				.toList();
	}

	public Optional<Job> findById(long id) {
		return jobs.stream().filter(job -> job.id() == id).findFirst();
	}
}