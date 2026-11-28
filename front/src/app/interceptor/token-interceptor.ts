import { HttpErrorResponse, HttpInterceptorFn } from '@angular/common/http';
import { inject } from '@angular/core';
import { catchError, throwError } from 'rxjs';
import { AuthService } from '../service/auth.service';

// Cette fonction passe sur TOUTES les requêtes HTTP
export const tokenInterceptor: HttpInterceptorFn = (req, next) => {
  const auth = inject(AuthService);
  const token = auth.getToken();
  const estAuth = req.url.includes('/api/auth');   // login/register : pas de token

  // 1. Ajouter le header  Authorization: Bearer <token>
  const requete = (token && !estAuth)
    ? req.clone({ setHeaders: { Authorization: `Bearer ${token}` } })
    : req;

  // 2. Si le backend répond 401 (token invalide/expiré) → déconnexion automatique
  return next(requete).pipe(
    catchError((err: HttpErrorResponse) => {
      if (err.status === 401 && !estAuth) {
        auth.logout();
      }
      return throwError(() => err);   // on relance l'erreur pour l'afficher dans la page
    })
  );
};
