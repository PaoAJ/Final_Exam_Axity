import { Routes } from '@angular/router';
import { CatalogoComponent } from './pages/catalogo/catalogo.component';
import { NuevaRentaComponent } from './pages/nueva-renta/nueva-renta.component';
import { LoginComponent } from './pages/login/login.component';
import { authGuard } from './guards/auth.guard';

export const routes: Routes = [
  { path: '', component: CatalogoComponent },
  { path: 'login', component: LoginComponent },
  { path: 'rentas/nueva', component: NuevaRentaComponent, canActivate: [authGuard]},
  { path: '**', redirectTo: '' }
];
