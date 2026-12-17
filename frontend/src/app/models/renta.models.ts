export interface VehiculoCatalogo {
  id: number;
  placa: string;
  marca: string;
  modelo: string;
  anio: number;
  pasajeros: number;
  categoria: string;
  tarifaDiaria: number;
  estadoActual: 'DISPONIBLE' | 'RENTADO' | 'MANTENIMIENTO';
}

export interface NuevoClienteRequest {
  nombreCompleto: string;
  direccion: string;
  fechaNacimiento: string; 
  telefono: string;
}

export interface CrearRentaRequest {
  vehiculoId: number;
  clienteId?: number | null;
  nuevoCliente?: NuevoClienteRequest | null;
  fechaInicio: string; 
  fechaFin: string;    
}

export interface RentaResponse {
  id: number;
  vehiculoId: number;
  placa: string;
  clienteId: number;
  clienteNombre: string;
  fechaCreacion: string;
  fechaInicio: string;
  fechaFin: string;
  tarifaDiaria: number;
  total: number;
  estado: 'ACTIVA' | 'FINALIZADA' | 'CANCELADA';
}

export interface FinalizarRentaResponse {
  rentaId: number;
  estadoRenta: string;
  vehiculoId: number;
  placa: string;
  estadoVehiculo: string;
}

export interface ClienteResponse {
  id: number;
  nombreCompleto: string;
  direccion: string;
  fechaNacimiento: string;
  telefono: string;
}