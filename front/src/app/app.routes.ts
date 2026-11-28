import { Routes } from '@angular/router';
import { Home } from './pages/home/home';
import { Login } from './pages/login/login';
import { Dashboard } from './pages/dashboard/dashboard';
import { Depenses } from './pages/depenses/depenses';
import { Rapport } from './pages/rapport/rapport';
import { authGuard } from './guard/auth.guard';

export const routes: Routes = [
  { path: '', component: Home },
  { path: 'login', component: Login },
  // canActivate = le guard protège ces 3 pages
  { path: 'dashboard', component: Dashboard, canActivate: [authGuard] },
  { path: 'depenses', component: Depenses, canActivate: [authGuard] },
  { path: 'rapport', component: Rapport, canActivate: [authGuard] },
  { path: '**', redirectTo: '' }
];
