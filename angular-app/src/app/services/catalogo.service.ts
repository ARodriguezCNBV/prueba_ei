import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';

export interface LoginRequest {
  login: string;
  password: string;
}

export interface LoginResponse {
  exitoso: boolean;
  mensaje: string;
}

@Injectable({
  providedIn: 'root'
})
export class CatalogoService {

  private apiUrl = environment.apiUrl;

  constructor(private http: HttpClient) {}

  login(credentials: LoginRequest): Observable<LoginResponse> {
    return this.http.post<LoginResponse>(`${this.apiUrl}/login`, credentials);
  }

  getEstadosCambio(q?: string): Observable<string[]> {
    const params = q ? `?q=${encodeURIComponent(q)}` : '';
    return this.http.get<string[]>(`${this.apiUrl}/estadoCambios${params}`);
  }

  getPeriodos(q?: string): Observable<string[]> {
    const params = q ? `?q=${encodeURIComponent(q)}` : '';
    return this.http.get<string[]>(`${this.apiUrl}/periodos${params}`);
  }
}
