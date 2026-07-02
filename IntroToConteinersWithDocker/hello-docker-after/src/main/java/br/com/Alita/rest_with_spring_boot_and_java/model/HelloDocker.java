package br.com.Alita.rest_with_spring_boot_and_java.model;

public class HelloDocker {
	
	private final String content;
	private final String environment;
	
	public HelloDocker(String content, String environment) {
		this.content = content;
		this.environment = environment;
	}

	public String getContent() {
		return content;
	}

	public String getEnvironment() {
		return environment;
	}
}
