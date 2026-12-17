import { Routes } from '@angular/router';
import { CatalogoComponent } from './pages/catalogo/catalogo.component';
import { NuevaRentaComponent } from './pages/nueva-renta/nueva-renta.component';

export const routes: Routes = [
  { path: '', component: CatalogoComponent },
  { path: 'rentas/nueva', component: NuevaRentaComponent },
  { path: '**', redirectTo: '' }
];
