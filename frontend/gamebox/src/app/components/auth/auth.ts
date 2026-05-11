import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterLink } from '@angular/router';
import { AuthService } from '../../services/auth.service';

@Component({
  selector: 'app-auth',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './auth.html',
  styleUrl: './auth.css',
})
export class AuthComponent {
  mode: 'login' | 'signup' = 'login';

  loginEmail = '';
  loginPassword = '';

  signupEmail = '';
  signupUsername = '';
  signupPassword = '';

  message = '';
  isSuccess = false;

  constructor(private authService: AuthService) {}

  setMode(mode: 'login' | 'signup'): void {
    this.mode = mode;
    this.message = '';
    this.isSuccess = false;
  }

  submit(): void {
    if (this.mode === 'login') {
      const result = this.authService.login(this.loginEmail.trim(), this.loginPassword);
      this.message = result.message;
      this.isSuccess = result.success;
      return;
    }

    const result = this.authService.signup({
      email: this.signupEmail.trim(),
      username: this.signupUsername.trim(),
      password: this.signupPassword,
    });

    this.message = result.message;
    this.isSuccess = result.success;

    if (result.success) {
      this.mode = 'login';
      this.loginEmail = this.signupEmail;
      this.signupEmail = '';
      this.signupUsername = '';
      this.signupPassword = '';
    }
  }
}
