import { Injectable } from '@angular/core';

export interface AppUser {
  email: string;
  username: string;
  password: string;
}

export interface AuthResult {
  success: boolean;
  message: string;
  username?: string;
}

@Injectable({ providedIn: 'root' })
export class AuthService {
  private readonly storageKey = 'gamebox-users';
  private users: AppUser[] = [];

  constructor() {
    this.users = this.loadUsers();
  }

  login(email: string, password: string): AuthResult {
    const user = this.users.find((entry) => entry.email.toLowerCase() === email.toLowerCase());
    if (!user || user.password !== password) {
      return { success: false, message: 'Invalid email or password.' };
    }

    return {
      success: true,
      message: `Welcome back, ${user.username}!`,
      username: user.username,
    };
  }

  signup(user: AppUser): AuthResult {
    const existing = this.users.find((entry) => entry.email.toLowerCase() === user.email.toLowerCase());
    if (existing) {
      return { success: false, message: 'An account with that email already exists.' };
    }

    this.users.push(user);
    this.saveUsers();

    return {
      success: true,
      message: 'Your account was created successfully. You can now sign in.',
      username: user.username,
    };
  }

  private loadUsers(): AppUser[] {
    try {
      const raw = localStorage.getItem(this.storageKey);
      return raw ? JSON.parse(raw) : [];
    } catch {
      return [];
    }
  }

  private saveUsers(): void {
    localStorage.setItem(this.storageKey, JSON.stringify(this.users));
  }
}
