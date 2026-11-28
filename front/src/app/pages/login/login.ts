import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { AuthService } from '../../service/auth.service';

@Component({
  selector: 'app-login',
  imports: [FormsModule],
  templateUrl: './login.html'
})
export class Login {
  auth = inject(AuthService);
  router = inject(Router);
  route = inject(ActivatedRoute);

  // /login?mode=inscription → ykhabbi l onglet Inscription direct
  mode = this.route.snapshot.queryParams['mode'] === 'inscription' ? 'inscription' : 'connexion';

  nom = '';
  email = '';
  salaire: number | null = null;
  password = '';
  confirmation = '';
  erreur = '';

  changer(m: string) {
    this.mode = m;
    this.erreur = '';
  }

  seConnecter() {
    this.auth.login(this.email, this.password).subscribe({
      next: () => this.router.navigate(['/dashboard']),       // token déjà sauvegardé par le service
      error: (e) => this.erreur = e.error?.message || 'Serveur inaccessible'
    });
  }

  creerCompte() {
    // vérifications simples avant d'envoyer
    if (!this.nom || !this.email || !this.salaire) {
      this.erreur = 'Remplissez tous les champs'; return;
    }
    if (this.password.length < 8) {
      this.erreur = 'Mot de passe : 8 caractères minimum'; return;
    }
    if (this.password !== this.confirmation) {
      this.erreur = 'Les mots de passe ne sont pas identiques'; return;
    }
    this.auth.register({
      nom: this.nom, email: this.email, password: this.password, salaire: this.salaire
    }).subscribe({
      next: () => this.router.navigate(['/dashboard']),
      error: (e) => this.erreur = e.error?.message || 'Serveur inaccessible'
    });
  }
}
