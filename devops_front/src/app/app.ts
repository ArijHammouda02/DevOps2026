import { Component, OnInit, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterOutlet } from '@angular/router';
import { TaskService } from './services/task.service';
import { Task } from './models/task.model';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet, CommonModule, FormsModule],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App implements OnInit {
  tasks = signal<Task[]>([]);
  newTaskTitle = signal('');

  constructor(private taskService: TaskService) { }

  ngOnInit() {
    this.loadTasks();
  }

  loadTasks() {
    this.taskService.getTasks().subscribe({
      next: (tasks) => {
        this.tasks.set(tasks);
      },
      error: (error) => {
        console.error('Failed to load tasks from backend:', error);
        console.log('Backend may not be running. App will still work for adding tasks once backend starts.');
        // Set empty array so UI still renders
        this.tasks.set([]);
      }
    });
  }

  addTask() {
    if (this.newTaskTitle().trim()) {
      const newTask: Task = {
        title: this.newTaskTitle(),
        completed: false
      };
      this.taskService.createTask(newTask).subscribe(task => {
        this.tasks.update(ts => [...ts, task]);
        this.newTaskTitle.set('');
      });
    }
  }

  deleteTask(id: number | undefined) {
    if (id !== undefined) {
      this.taskService.deleteTask(id).subscribe(() => {
        this.tasks.update(ts => ts.filter(t => t.id !== id));
      });
    }
  }
}
