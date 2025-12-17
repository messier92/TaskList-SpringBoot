package com.example.tasks;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TasksApplication {

	public static void main(String[] args) {
		SpringApplication.run(TasksApplication.class, args);
	}

}

// When application is not able to start due to postgres authentication error after the Docker container is running
// Press the Windows key + R to open the Run dialog.
// Type services.msc and press Enter.
// In the Services window, look for a service named postgresql-[version] (e.g., postgresql-x64-13).
// Check the Status column. If it says "Running", the service is active. If the column is blank or says "Stopped", it is not running. You can right-click the service and select Start or Restart if needed.