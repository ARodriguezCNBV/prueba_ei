import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css']
})
export class LoginComponent {
  loginValue = '';
  password = '';
  errorMsg = '';
  loading = false;

  // Credenciales válidas requeridas por la prueba
  private readonly VALID_USER = 'user';
  private readonly VALID_PASS = 'password';

  constructor(private router: Router) {}

  onSubmit(): void {
    this.errorMsg = '';

    if (!this.loginValue || !this.password) {
      this.errorMsg = 'Por favor completa todos los campos.';
      return;
    }

    this.loading = true;

    // Validación local de credenciales (user / password)
    setTimeout(() => {
      if (this.loginValue === this.VALID_USER && this.password === this.VALID_PASS) {
        sessionStorage.setItem('isLoggedIn', 'true');
        this.router.navigate(['/catalogos']);
      } else {
        this.errorMsg = 'Credenciales incorrectas. Intenta de nuevo.';
      }
      this.loading = false;
    }, 400);
  }
}
