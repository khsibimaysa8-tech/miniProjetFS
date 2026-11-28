// L'utilisateur connecté (le backend yرجّa3ou m3a l token)
export interface User {
  id: number;
  nom: string;
  email: string;
  salaire: number;
  role: string;
  token: string;
}

// Les données de l'inscription
export interface RegisterRequest {
  nom: string;
  email: string;
  salaire: number;
  password: string;
}
