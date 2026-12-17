import { Component, inject, signal } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from '../../services/auth.service';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [ReactiveFormsModule],
  template: `
    <div class="panel">
      <h1>Iniciar sesión</h1>
      <p class="subtitle">Accede con tu cuenta de empleado para gestionar rentas.</p>

      <form [formGroup]="form" (ngSubmit)="entrar()">
        <div class="field">
          <label for="username">Usuario</label>
          <input id="username" type="text" formControlName="username" placeholder="paola" />
        </div>

        <div class="field">
          <label for="password">Contraseña</label>
          <input id="password" type="password" formControlName="password" />
        </div>

        @if (errorMsg()) {
          <p class="error">{{ errorMsg() }}</p>
        }

        <button type="submit" class="btn-primary full" [disabled]="form.invalid || cargando()">
          {{ cargando() ? 'Validando...' : 'Entrar' }}
        </button>
      </form>
    </div>
  `,
  styles: [`
    .panel {
      max-width: 420px;
      margin: 2rem auto;
      padding: 2rem;
      border-radius: 16px;
      border: 1px solid #e5e5e5;
      background: #fff;
    }
    h1 { margin: 0 0 0.25rem; font-size: 1.7rem; }
    .subtitle { margin: 0 0 1.5rem; color: #555; font-size: 0.95rem; }
    .field { display: flex; flex-direction: column; gap: 0.35rem; margin-bottom: 1rem; }
    .field label { font-size: 0.85rem; font-weight: 600; }
    .field input {
      padding: 0.7rem 0.85rem;
      border: 1px solid #ccc;
      border-radius: 8px;
      font-size: 0.95rem;
    }
    .btn-primary {
      background: #000;
      color: #fff;
      border: none;
      border-radius: 8px;
      padding: 0.8rem 1.2rem;
      font-weight: 600;
      font-size: 1rem;
      cursor: pointer;
    }
    .btn-primary.full { width: 100%; margin-top: 0.5rem; }
    .error { color: #b00020; font-weight: 600; font-size: 0.9rem; }
  `]
})
export class LoginComponent {
  private readonly fb = inject(FormBuilder);
  private readonly auth = inject(AuthService);
  private readonly router = inject(Router);

  cargando = signal(false);
  errorMsg = signal('');

  form = this.fb.group({
    username: ['', Validators.required],
    password: ['', Validators.required]
  });

  entrar(): void {
    if (this.form.invalid) return;
    this.errorMsg.set('');
    this.cargando.set(true);

    const { username, password } = this.form.getRawValue();
    this.auth.login({ username: username ?? '', password: password ?? '' }).subscribe({
      next: () => {
        this.cargando.set(false);
        this.router.navigate(['/']);
      },
      error: () => {
        this.cargando.set(false);
        this.errorMsg.set('Usuario o contraseña incorrectos.');
      }
    });
  }
}