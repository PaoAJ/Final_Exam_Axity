import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import {
  CrearRentaRequest,
  FinalizarRentaResponse,
  RentaResponse,
  VehiculoCatalogo,
  ClienteResponse
} from '../models/renta.models';

@Injectable({ providedIn: 'root' })
export class RentaApiService {
  private readonly http = inject(HttpClient);
  private readonly baseUrl = '/api';

  obtenerDisponibles(): Observable<VehiculoCatalogo[]> {
    return this.http.get<VehiculoCatalogo[]>(`${this.baseUrl}/vehiculos/disponibles`);
  }

  crearRenta(payload: CrearRentaRequest): Observable<RentaResponse> {
    return this.http.post<RentaResponse>(`${this.baseUrl}/rentas`, payload);
  }

  finalizarRenta(rentaId: number): Observable<FinalizarRentaResponse> {
    return this.http.patch<FinalizarRentaResponse>(`${this.baseUrl}/rentas/${rentaId}/finalizar`, {});
  }

  obtenerClientes(): Observable<ClienteResponse[]> {
  return this.http.get<ClienteResponse[]>(`${this.baseUrl}/clientes`);
}
}