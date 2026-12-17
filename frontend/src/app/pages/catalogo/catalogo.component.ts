import { Component, OnInit, inject, signal } from '@angular/core';
import { CurrencyPipe } from '@angular/common';
import { Router } from '@angular/router';
import { RentaApiService } from '../../services/renta-api.service';
import { VehiculoCatalogo } from '../../models/renta.models';

@Component({
  selector: 'app-catalogo',
  standalone: true,
  imports: [CurrencyPipe],
  template: `
    <section class="hero">
      <div>
        <h1>Sistema de Renta Vehiculos</h1>
        <p>Elige un vehículo disponible.</p>
      </div>
      <div class="finalizar-box">
        <label for="rentaId">¿Devolución? Finalizar renta por ID</label>
        <div class="row">
          <input #rentaInput id="rentaId" type="number" min="1" placeholder="Ej. 4" />
          <button class="btn-secondary" (click)="finalizar(rentaInput.value)">Finalizar</button>
        </div>
        @if (mensaje()) {
          <small class="status">{{ mensaje() }}</small>
        }
      </div>
    </section>

    <h2 class="section-title">Vehículos disponibles</h2>

    @if (cargando()) {
      <p>Cargando flota disponible...</p>
    } @else if (error()) {
      <p class="error">{{ error() }}</p>
    } @else if (vehiculos().length === 0) {
      <p>No hay vehículos disponibles en este momento.</p>
    } @else {
      <div class="grid">
        @for (v of vehiculos(); track v.id) {
          <article class="card">
            <div class="card-top">
              <span class="badge">{{ v.categoria }}</span>
              <span class="plate">{{ v.placa }}</span>
            </div>
            <h3>{{ v.marca }} {{ v.modelo }}</h3>
            <p class="meta">{{ v.anio }} · {{ v.pasajeros }} pasajeros</p>
            <div class="card-bottom">
              <div class="price">
                <strong>{{ v.tarifaDiaria | currency:'MXN':'symbol-narrow':'1.0-0' }}</strong>
                <span>/ día</span>
              </div>
              <button class="btn-primary" (click)="irARentar(v)">Rentar</button>
            </div>
          </article>
        }
      </div>
    }
  `,
  styles: [`
    .hero {
      display: grid;
      grid-template-columns: 1.5fr 1fr;
      gap: 2rem;
      align-items: center;
      margin-bottom: 2.5rem;
      padding: 2rem;
      border-radius: 16px;
      background: #f3f3f3;
    }
    .hero h1 { font-size: 2.2rem; margin: 0 0 0.5rem; letter-spacing: -0.8px; }
    .hero p { margin: 0; color: #545454; font-size: 1.05rem; }
    .finalizar-box {
      background: #fff;
      padding: 1.1rem;
      border-radius: 12px;
      border: 1px solid #e2e2e2;
    }
    .finalizar-box label { display: block; font-size: 0.85rem; font-weight: 600; margin-bottom: 0.5rem; }
    .row { display: flex; gap: 0.5rem; }
    .row input {
      flex: 1;
      padding: 0.6rem 0.75rem;
      border: 1px solid #ccc;
      border-radius: 8px;
      font-size: 0.95rem;
    }
    .section-title { font-size: 1.4rem; margin-bottom: 1rem; }
    .grid {
      display: grid;
      grid-template-columns: repeat(auto-fill, minmax(260px, 1fr));
      gap: 1.25rem;
    }
    .card {
      background: #fff;
      border: 1px solid #e5e5e5;
      border-radius: 14px;
      padding: 1.25rem;
      display: flex;
      flex-direction: column;
      gap: 0.5rem;
      transition: transform 0.15s ease, box-shadow 0.15s ease;
    }
    .card:hover { transform: translateY(-2px); box-shadow: 0 8px 24px rgba(0,0,0,0.08); }
    .card-top { display: flex; justify-content: space-between; align-items: center; }
    .badge {
      background: #000;
      color: #fff;
      font-size: 0.75rem;
      padding: 0.25rem 0.65rem;
      border-radius: 999px;
      font-weight: 600;
    }
    .plate { font-family: monospace; font-size: 0.85rem; color: #666; }
    .card h3 { margin: 0.25rem 0 0; font-size: 1.2rem; }
    .meta { margin: 0; color: #666; font-size: 0.9rem; }
    .card-bottom {
      margin-top: auto;
      padding-top: 1rem;
      display: flex;
      justify-content: space-between;
      align-items: center;
    }
    .price strong { font-size: 1.25rem; }
    .price span { color: #666; font-size: 0.85rem; }
    .btn-primary, .btn-secondary {
      border: none;
      border-radius: 8px;
      padding: 0.65rem 1.15rem;
      font-weight: 600;
      cursor: pointer;
    }
    .btn-primary { background: #000; color: #fff; }
    .btn-primary:hover { background: #292929; }
    .btn-secondary { background: #e8e8e8; color: #000; }
    .status { display: block; margin-top: 0.5rem; color: #0b6b2f; font-weight: 600; }
    .error { color: #b00020; font-weight: 600; }
    @media (max-width: 768px) {
      .hero { grid-template-columns: 1fr; }
    }
  `]
})
export class CatalogoComponent implements OnInit {
  private readonly api = inject(RentaApiService);
  private readonly router = inject(Router);

  vehiculos = signal<VehiculoCatalogo[]>([]);
  cargando = signal(true);
  error = signal('');
  mensaje = signal('');

  ngOnInit(): void {
    this.cargarCatalogo();
  }

  cargarCatalogo(): void {
    this.cargando.set(true);
    this.error.set('');
    this.api.obtenerDisponibles().subscribe({
      next: (data) => {
        this.vehiculos.set(data);
        this.cargando.set(false);
      },
      error: () => {
        this.error.set('No se pudo conectar con el backend en /api/vehiculos/disponibles.');
        this.cargando.set(false);
      }
    });
  }

  irARentar(v: VehiculoCatalogo): void {
    this.router.navigate(['/rentas/nueva'], {
      queryParams: {
        vehiculoId: v.id,
        titulo: `${v.marca} ${v.modelo} (${v.placa})`
      }
    });
  }

  finalizar(rawId: string): void {
    const id = Number(rawId);
    if (!id) return;
    this.mensaje.set('');
    this.api.finalizarRenta(id).subscribe({
      next: (res) => {
        this.mensaje.set(`Renta #${res.rentaId} finalizada. ${res.placa} ahora está DISPONIBLE.`);
        this.cargarCatalogo();
      },
      error: () => {
        this.mensaje.set(`No se pudo finalizar la renta #${id}. Verifica que esté ACTIVA.`);
      }
    });
  }
}