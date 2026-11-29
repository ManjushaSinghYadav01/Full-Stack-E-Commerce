import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { ApiService } from '../../core/services/api.service';

@Component({
  standalone: true,
  imports: [FormsModule, CommonModule],
  templateUrl: './auth.component.html',
  styleUrl: './auth.component.css'
})
export class AuthComponent {
  name = '';
  email = '';
  password = '';
  message = '';
  success = false;

  constructor(private api: ApiService) {}

  register(): void {
    this.api.post('/api/auth/register', {
      name: this.name,
      email: this.email,
      password: this.password
    }).subscribe({
      next: response => this.setMessage((response as { message: string }).message, true),
      error: error => this.setMessage(error.error?.message || 'Registration failed', false)
    });
  }

  login(): void {
    this.api.post('/api/auth/login', {
      email: this.email,
      password: this.password
    }).subscribe({
      next: response => this.setMessage((response as { message: string }).message, true),
      error: error => this.setMessage(error.error?.message || 'Login failed', false)
    });
  }

  private setMessage(message: string, success: boolean): void {
    this.message = message;
    this.success = success;
  }
}
