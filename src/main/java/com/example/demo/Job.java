package com.example.demo;

import java.util.List;

public record Job(
		long id,
		String title,
		String company,
		String location,
		String workMode,
		String salary,
		String description,
		List<String> skills) {
}