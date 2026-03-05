import { Routes } from '@angular/router';
import { BicicletasComponent } from './components/bicicletas/bicicletas.component';

export const routes: Routes = [
  { path: '',           redirectTo: 'bicicletas', pathMatch: 'full' },
  { path: 'bicicletas', component: BicicletasComponent },
];
