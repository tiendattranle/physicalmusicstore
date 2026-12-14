import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';

import { ProductsRoutingModule } from './products-routing.module';
import { ProductCard } from './components/product-card/product-card';
import { ProductPage } from './components/product-page/product-page';
import { CardModule } from 'primeng/card';
import { ProductBox } from './components/product-box/product-box';
import { LucideDynamicIcon } from '@lucide/angular'
import { CommonComponentsModule } from '../../shared/common-components/common-components.module';
import { RestylePricePipe } from '../../shared/pipes/restyle-price.pipe';
import { InputNumberModule } from 'primeng/inputnumber';
import { ProductViewer } from './components/product-viewer/product-viewer';
import { SlugPipe } from '../../shared/pipes/slug.pipe';

@NgModule({
  declarations: [
    ProductCard,
    ProductPage,
    ProductBox,
    ProductViewer
  ],
  imports: [
    CommonModule,
    CommonComponentsModule,
    ProductsRoutingModule,
    CardModule,
    LucideDynamicIcon,
    RestylePricePipe,
    InputNumberModule,
  ],
  providers: [
    SlugPipe,
  ],
  exports: [
    ProductCard,
    ProductBox
  ]
})
export class ProductsModule {
  
}
