import { Routes } from '@angular/router'; import { DashboardComponent } from './pages/dashboard.component'; import { EntityPageComponent } from './pages/entity-page.component';
export const routes:Routes=[{path:'',component:DashboardComponent},{path:':entity',component:EntityPageComponent},{path:'**',redirectTo:''}];
