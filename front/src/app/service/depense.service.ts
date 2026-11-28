import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Depense } from '../model/depense';

@Injectable({ providedIn: 'root' })
export class DepenseService {
  private http = inject(HttpClient);
  private url = 'http://localhost:8080/api/depenses';

  categories = ['Alimentation', 'Transport', 'Café', 'Logement', 'Factures', 'Loisirs', 'Autres'];

  // Le backend sait qui est l'user grâce au token → pas besoin d'envoyer l'id
  getDepenses(): Observable<Depense[]> {
    return this.http.get<Depense[]>(this.url);
  }
  addDepense(d: Depense): Observable<Depense> {
    return this.http.post<Depense>(this.url, d);
  }
  updateDepense(d: Depense): Observable<Depense> {
    return this.http.put<Depense>(`${this.url}/${d.id}`, d);
  }
  deleteDepense(id: number): Observable<void> {
    return this.http.delete<void>(`${this.url}/${id}`);
  }

  // Utilitaires dates : Date → "YYYY-MM-DD"
  formatDate(d: Date): string {
    const m = String(d.getMonth() + 1).padStart(2, '0');
    const j = String(d.getDate()).padStart(2, '0');
    return `${d.getFullYear()}-${m}-${j}`;
  }
  aujourdhui(): string {
    return this.formatDate(new Date());
  }
}
