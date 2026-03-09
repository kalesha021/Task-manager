package com.minijira.taskmanager.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.minijira.taskmanager.entity.Department;
import com.minijira.taskmanager.entity.Task;
import com.minijira.taskmanager.entity.TaskStatus;
import com.minijira.taskmanager.entity.User;
import com.minijira.taskmanager.repository.DepartmentRepository;
import com.minijira.taskmanager.repository.TaskRepository;
import com.minijira.taskmanager.repository.UserRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final DepartmentRepository departmentRepository;

    // ── CREATE TASK WITH DEPARTMENT-BASED KEY ──
    public Task createTask(String email, Long departmentId, String title, String description) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Department not found"));

        // ✅ FIX: Find the highest existing key number for this department
        //         instead of using count (count breaks after deletions)
        String deptCode = department.getName().toUpperCase().replaceAll("\\s+", "");

        List<Task> existingTasks = taskRepository.findByDepartmentId(departmentId);

        int maxNum = existingTasks.stream()
                .map(t -> {
                    try {
                        String[] parts = t.getTaskKey().split("-");
                        return Integer.parseInt(parts[parts.length - 1]);
                    } catch (Exception e) {
                        return 0;
                    }
                })
                .max(Integer::compareTo)
                .orElse(0);

        String generatedKey = deptCode + "-" + (maxNum + 1);

        Task task = new Task();
        task.setTaskKey(generatedKey);
        task.setTitle(title);
        task.setDescription(description);
        task.setStatus(TaskStatus.TODO);
        task.setUser(user);
        task.setDepartment(department);

        return taskRepository.save(task);
    }

    // ── GET TASKS FOR LOGGED IN USER ──
    public List<Task> getMyTasks(String email) {
        return taskRepository.findByUserEmail(email);
    }

    // ── UPDATE STATUS (ONLY OWNER CAN UPDATE) ──
    public Task updateStatus(Long taskId, TaskStatus status, String email) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        if (!task.getUser().getEmail().equals(email)) {
            throw new RuntimeException("You cannot modify this task");
        }

        task.setStatus(status);
        return taskRepository.save(task);
    }

    // ── DELETE TASK (ONLY OWNER CAN DELETE) ──
    public void deleteTask(Long taskId, String email) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        if (!task.getUser().getEmail().equals(email)) {
            throw new RuntimeException("You cannot delete this task");
        }

        taskRepository.delete(task);
    }
}