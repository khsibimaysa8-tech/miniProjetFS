import { Component, inject } from '@angular/core';
import { Router, RouterLink, RouterLinkActive, RouterOutlet } from '@angular/router';
import { AuthService } from './service/auth.service';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet, RouterLink, RouterLinkActive],
  templateUrl: './app.html'
})
export class App {
  auth = inject(AuthService);
  router = inject(Router);

  // Le menu à gauche apparaît seulement si connecté et pas sur home/login
  get avecMenu(): boolean {
    const url = this.router.url.split('?')[0];
    return this.auth.isConnecte() && url !== '/' && url !== '/login';
  }

  deconnecter() {
    this.auth.logout();
  }
}
