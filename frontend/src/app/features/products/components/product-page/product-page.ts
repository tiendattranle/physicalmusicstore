import { ChangeDetectionStrategy, Component } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { ProductCategories } from '../../../../shared/enum/product-categories';
import { categories } from '../../../../shared/records/categories';
import { Observable } from 'rxjs';
import { Product, ProductControllerService, ProductsResponse } from '../../../../shared/service-proxies';

@Component({
  selector: 'product-page',
  standalone: false,
  templateUrl: './product-page.html',
  styleUrl: './product-page.css',
  changeDetection: ChangeDetectionStrategy.OnPush,
})
export class ProductPage {
  categoryMap!: Record<string, ProductCategories>;
  products: Product[] = [];
  productMap: Record<number, Product[]> = {};
  totalRecords: number = 0;
  totalPages: number = 0;
  title!: string;
  category!: ProductCategories;

  page: number = 1;
  size: number = 8;

  productRetrieverFn!: (page: number, size: number) => Observable<ProductsResponse>;

  constructor(
    private route: ActivatedRoute,
    private productService: ProductControllerService
  ) {
    this.categoryMap = categories;
  }

  ngOnInit() {
    this.route.paramMap.subscribe(params => {
      const category = params.get('category');
      // console.log('category ', category)
      if (category && this.categoryMap[category]) {
        if (this.category === this.categoryMap[category]) return;
        this.productMap = {};
        this.products = [];
        this.category = this.categoryMap[category];
        this.title = `Shop all ${this.category}`;
        this.productRetrieverFn = (page: number, size: number) => 
          this.productService.getAllProductsInCategory(this.category, page, size);
      }
      else {
        if (this.category === ProductCategories.All) return;
        this.productMap = {};
        this.products = [];
        this.title = `Shop all products`;
        this.productRetrieverFn = (page: number, size: number) => 
          this.productService.getAllProducts(page, size);
      }
      // console.log('New category:', category);
    // console.log('New function:', this.productRetrieverFn);
    })
  }

  getProducts() {
    if (!this.productRetrieverFn) return;
    if (this.productMap[this.page]) {
      this.products = this.productMap[this.page];
      return;
    }
    this.productRetrieverFn(this.page, this.size).subscribe(res => {
      if (res.products) {
        this.products = res.products;
        this.productMap[this.page] = res.products;
      }
      if (res.totalRecords) {
        this.totalRecords = res.totalRecords;
      }
    })
  }
}
