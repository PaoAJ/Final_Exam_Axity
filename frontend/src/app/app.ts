import { Component,inject } from '@angular/core';
import { RouterLink, RouterOutlet,Router } from '@angular/router';
import { AuthService } from './services/auth.service';


@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet, RouterLink],
  template: `
  <header class="topbar">
      <div class="topbar-inner">
        <a routerLink="/" class="brand">Renta<span>Go</span></a>
        <nav>
          <a routerLink="/">Vehículos disponibles</a>
          @if (auth.isAuthenticated()) {
            <button class="nav-btn" (click)="salir()">Cerrar sesión</button>
          } @else {
            <a routerLink="/login">Iniciar sesión</a>
          }
        </nav>
      </div>
    </header>
    <main class="container">
      <router-outlet />
    </main>
  `,
  styles: [`
    .topbar { background: #000; color: #fff; padding: 1rem 1.5rem; position: sticky; top: 0; z-index: 10; }
    .topbar-inner { max-width: 1120px; margin: 0 auto; display: flex; justify-content: space-between; align-items: center; }
    .brand { color: #fff; text-decoration: none; font-size: 1.35rem; font-weight: 700; letter-spacing: -0.5px; }
    .brand span { font-weight: 400; color: #b5b5b5; }
    nav { display: flex; gap: 0.75rem; align-items: center; }
    nav a, .nav-btn {
      color: #fff; text-decoration: none; font-size: 0.95rem;
      padding: 0.45rem 0.9rem; border-radius: 999px; background: #1f1f1f;
      border: none; cursor: pointer;
    }
    .container { max-width: 1120px; margin: 0 auto; padding: 2rem 1.5rem; }
  `]
})
export class App {
  readonly auth = inject(AuthService);
  private readonly router = inject(Router);

  salir(): void {
    this.auth.logout();
    this.router.navigate(['/login']);
}
}