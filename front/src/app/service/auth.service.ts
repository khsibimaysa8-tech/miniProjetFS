import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Router } from '@angular/router';
import { Observable, tap } from 'rxjs';
import { RegisterRequest, User } from '../model/user';

@Injectable({ providedIn: 'root' })
export class AuthService {
  private http = inject(HttpClient);
  private router = inject(Router);
  private url = 'http://localhost:8080/api/auth';

  // Inscription : ken nجحet, n5azznou l user + token
  register(data: RegisterRequest): Observable<User> {
    return this.http.post<User>(`${this.url}/register`, data)
      .pipe(tap(u => this.sauver(u)));
  }

  // Connexion
  login(email: string, password: string): Observable<User> {
    return this.http.post<User>(`${this.url}/login`, { email, password })
      .pipe(tap(u => this.sauver(u)));
  }

  private sauver(u: User) {
    localStorage.setItem('user', JSON.stringify(u));
  }

  // Récupérer l'utilisateur stocké
  user(): User | null {
    const s = localStorage.getItem('user');
    return s ? JSON.parse(s) : null;
  }

  getToken(): string | null {
    return this.user()?.token ?? null;
  }

  // Token expiré ? (le JWT contient la date d'expiration "exp")
  private estExpire(token: string): boolean {
    try {
      const payload = JSON.parse(atob(token.split('.')[1]));
      return payload.exp * 1000 < Date.now();
    } catch {
      return true;
    }
  }

  // Connecté = il y a un token ET il n'est pas expiré
  isConnecte(): boolean {
    const token = this.getToken();
    if (!token) return false;
    if (this.estExpire(token)) {
      localStorage.removeItem('user');
      return false;
    }
    return true;
  }

  // Déconnexion
  logout() {
    localStorage.removeItem('user');
    this.router.navigate(['/login']);
  }
}
