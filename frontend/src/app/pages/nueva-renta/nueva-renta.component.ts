import { Component, OnInit, inject, signal } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { ActivatedRoute, RouterLink } from '@angular/router';
import { CurrencyPipe } from '@angular/common';
import { RentaApiService } from '../../services/renta-api.service';
import { CrearRentaRequest, RentaResponse,ClienteResponse } from '../../models/renta.models';

@Component({
  selector: 'app-nueva-renta',
  standalone: true,
  imports: [ReactiveFormsModule, RouterLink, CurrencyPipe],
  template: `
    <a routerLink="/" class="back">← Volver al catálogo</a>

    <div class="panel">
      <h1>Confirmar renta</h1>
      <p class="subtitle">Vehículo seleccionado: <strong>{{ tituloVehiculo() }}</strong></p>

      @if (confirmacion()) {
        <div class="success">
          <h3>Renta #{{ confirmacion()!.id }} confirmada</h3>
          <p><strong>Cliente:</strong> {{ confirmacion()!.clienteNombre }}</p>
          <p><strong>Placa:</strong> {{ confirmacion()!.placa }}</p>
          <p><strong>Fechas:</strong> {{ confirmacion()!.fechaInicio }} al {{ confirmacion()!.fechaFin }}</p>
          <p><strong>Total:</strong> {{ confirmacion()!.total | currency:'MXN':'symbol-narrow' }}</p>
          <a routerLink="/" class="btn-primary inline">Regresar al catálogo</a>
        </div>
      } @else {
        <div class="toggle">
          <button type="button" [class.active]="modo() === 'existente'" (click)="modo.set('existente')">
            Cliente existente
          </button>
          <button type="button" [class.active]="modo() === 'nuevo'" (click)="modo.set('nuevo')">
            Nuevo cliente
          </button>
        </div>

        <form [formGroup]="form" (ngSubmit)="enviar()">
          @if (modo() === 'existente') {
            <div class="field">
              <label for="clienteId">ID del cliente</label>
              <select id="clienteId" formControlName="clienteId">
                @for (c of clientes(); track c.id) {
                  <option [value]="c.id">{{ c.id }} — {{ c.nombreCompleto }} ({{ c.telefono }})</option>
                }
              </select>
            </div>
          } @else {
            <div class="field">
              <label for="nombreCompleto">Nombre completo</label>
              <input id="nombreCompleto" type="text" formControlName="nombreCompleto" maxlength="100" />
            </div>
            <div class="field">
              <label for="direccion">Dirección</label>
              <input id="direccion" type="text" formControlName="direccion" maxlength="100" />
            </div>
            <div class="two-cols">
              <div class="field">
                <label for="fechaNacimiento">Fecha de nacimiento</label>
                <input id="fechaNacimiento" type="date" formControlName="fechaNacimiento" />
              </div>
              <div class="field">
                <label for="telefono">Teléfono</label>
                <input id="telefono" type="tel" formControlName="telefono" maxlength="15" />
              </div>
            </div>
          }

          <div class="two-cols">
            <div class="field">
              <label for="fechaInicio">Fecha de inicio</label>
              <input id="fechaInicio" type="date" formControlName="fechaInicio" />
            </div>
            <div class="field">
              <label for="fechaFin">Fecha de fin</label>
              <input id="fechaFin" type="date" formControlName="fechaFin" />
            </div>
          </div>

          @if (errorMsg()) {
            <p class="error">{{ errorMsg() }}</p>
          }

          <button type="submit" class="btn-primary full" [disabled]="enviando()">
            {{ enviando() ? 'Procesando...' : 'Confirmar renta' }}
          </button>
        </form>
      }
    </div>
  `,
  styles: [`
    .back { display: inline-block; margin-bottom: 1rem; color: #000; text-decoration: none; font-weight: 500; }
    .panel {
      max-width: 560px;
      margin: 0 auto;
      padding: 2rem;
      border-radius: 16px;
      border: 1px solid #e5e5e5;
      background: #fff;
    }
    h1 { margin: 0 0 0.25rem; font-size: 1.7rem; }
    .subtitle { margin: 0 0 1.5rem; color: #555; }
    .toggle {
      display: grid;
      grid-template-columns: 1fr 1fr;
      gap: 0.5rem;
      background: #f3f3f3;
      padding: 0.3rem;
      border-radius: 10px;
      margin-bottom: 1.25rem;
    }
    .toggle button {
      border: none;
      background: transparent;
      padding: 0.6rem;
      border-radius: 8px;
      font-weight: 600;
      cursor: pointer;
    }
    .toggle button.active { background: #000; color: #fff; }
    .field { display: flex; flex-direction: column; gap: 0.35rem; margin-bottom: 1rem; }
    .field label { font-size: 0.85rem; font-weight: 600; }
    .field select { padding: 0.7rem 0.85rem; border: 1px solid #ccc; border-radius: 8px; font-size: 0.95rem; }
    .field input {
      padding: 0.7rem 0.85rem;
      border: 1px solid #ccc;
      border-radius: 8px;
      font-size: 0.95rem;
    }
    .two-cols { display: grid; grid-template-columns: 1fr 1fr; gap: 1rem; }
    .btn-primary {
      background: #000;
      color: #fff;
      border: none;
      border-radius: 8px;
      padding: 0.8rem 1.2rem;
      font-weight: 600;
      font-size: 1rem;
      cursor: pointer;
      text-decoration: none;
    }
    .btn-primary.full { width: 100%; margin-top: 0.5rem; }
    .btn-primary.inline { display: inline-block; margin-top: 1rem; }
    .success { background: #eef7f1; padding: 1.25rem; border-radius: 12px; }
    .error { color: #b00020; font-weight: 600; margin: 0.5rem 0; }
  `]
})
export class NuevaRentaComponent implements OnInit {
  private readonly fb = inject(FormBuilder);
  private readonly route = inject(ActivatedRoute);
  private readonly api = inject(RentaApiService);

  vehiculoId = signal(0);
  tituloVehiculo = signal('');
  modo = signal<'existente' | 'nuevo'>('existente');
  enviando = signal(false);
  errorMsg = signal('');
  confirmacion = signal<RentaResponse | null>(null);
  clientes = signal<ClienteResponse[]>([]);

  form = this.fb.group({
    clienteId: [1],
    nombreCompleto: [''],
    direccion: [''],
    fechaNacimiento: [''],
    telefono: [''],
    fechaInicio: ['2026-12-17', Validators.required],
    fechaFin: ['2026-12-20', Validators.required]
  });

  ngOnInit(): void {
    const id = Number(this.route.snapshot.queryParamMap.get('vehiculoId'));
    const titulo = this.route.snapshot.queryParamMap.get('titulo') ?? `Vehículo #${id}`;
    this.vehiculoId.set(id);
    this.tituloVehiculo.set(titulo);
    this.api.obtenerClientes().subscribe({
      next: (data) => {
        this.clientes.set(data);
        if (data.length > 0) {
          this.form.patchValue({ clienteId: data[0].id });
        }
      }
    });
  }

  enviar(): void {
    this.errorMsg.set('');
    if (!this.vehiculoId()) {
      this.errorMsg.set('No se recibió un vehículo válido.');
      return;
    }

    const v = this.form.getRawValue();
    const payload: CrearRentaRequest = {
      vehiculoId: this.vehiculoId(),
      fechaInicio: v.fechaInicio ?? '',
      fechaFin: v.fechaFin ?? ''
    };

    if (this.modo() === 'existente') {
      payload.clienteId = Number(v.clienteId);
    } else {
      payload.nuevoCliente = {
        nombreCompleto: v.nombreCompleto ?? '',
        direccion: v.direccion ?? '',
        fechaNacimiento: v.fechaNacimiento ?? '',
        telefono: v.telefono ?? ''
      };
    }

    this.enviando.set(true);
    this.api.crearRenta(payload).subscribe({
      next: (res) => {
        this.confirmacion.set(res);
        this.enviando.set(false);
      },
      error: (err) => {
        this.errorMsg.set(err?.error?.message ?? 'Error al registrar la renta. Verifica los datos y fechas.');
        this.enviando.set(false);
      }
    });
  }
}