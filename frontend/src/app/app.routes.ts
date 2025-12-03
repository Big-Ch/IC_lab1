import { Routes } from '@angular/router';
import { PageNotFoundComponent } from './component/page-not-found/page-not-found.component';
import { HomeComponent } from './component/home/home.component';
import { OrganizationTableComponent } from './component/organization-table/organization-table.component';
import { OrganizationFormComponent } from './component/organization-form/organization-form.component';
import { OrganizationViewComponent } from './component/organization-view/organization-view.component';
import { OrganizationOperationsComponent } from './component/organization-operations/organization-operations.component';

export const routes: Routes = [
    { path: '', component: HomeComponent},
    
    { path: 'organizations', component: OrganizationTableComponent },
    { path: 'organization/create', component: OrganizationFormComponent },
    { path: 'organization/edit/:id', component: OrganizationFormComponent },
    { path: 'organization/:id', component: OrganizationViewComponent },
    { path: 'operations', component: OrganizationOperationsComponent },

    { path: '**', component: PageNotFoundComponent }
];
