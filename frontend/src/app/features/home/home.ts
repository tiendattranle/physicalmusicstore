import { Component } from '@angular/core';
import { ProductsModule } from '../products/products.module';
import { ProductsResponse } from '../../shared/service-proxies';
import { ProductCategories } from '../../shared/enum/product-categories';
import { SlugPipe } from '../../shared/pipes/slug.pipe';

@Component({
  selector: 'home',
  imports: [ProductsModule],
  templateUrl: './home.html',
  styleUrl: './home.css',
})
export class Home {
  ProductCategories = ProductCategories;

}
