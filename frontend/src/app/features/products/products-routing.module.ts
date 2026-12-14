import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { ProductPage } from './components/product-page/product-page';
import { ProductViewer } from './components/product-viewer/product-viewer';
import { productIdGuard } from '../../shared/guards/product-id.guard';

const routes: Routes = [
  {
    path: 'category/:category',
    component: ProductPage
  },
  {
    path: 'category/all',
    component: ProductPage
  },
  {
    path: 'category',
    redirectTo: 'category/all',
    pathMatch: 'full'
  },
  {
    path: ':id',
    component: ProductViewer,
    canMatch: [productIdGuard]
  },
  {
    path: '**',
    redirectTo: '/home'
  }
];

@NgModule({
  imports: [RouterModule.forChild(routes)],
  exports: [RouterModule]
})
export class ProductsRoutingModule { }
