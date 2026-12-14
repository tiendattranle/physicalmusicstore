import { ChangeDetectionStrategy, ChangeDetectorRef, Component, EventEmitter, Input, Output, SimpleChanges } from '@angular/core';
import { Product, ProductControllerService, ProductsResponse } from '../../../../shared/service-proxies';
import { ProductCategories } from '../../../../shared/enum/product-categories';
import { Observable } from 'rxjs';

@Component({
  selector: 'product-box',
  standalone: false,
  templateUrl: './product-box.html',
  styleUrl: './product-box.css',
  changeDetection: ChangeDetectionStrategy.OnPush,
})
export class ProductBox {
  @Input() title!: string;
  @Input() category?: ProductCategories;
  @Input() maxLength?: number;
  @Input() size: number = 4;
  @Input() link?: string;
  @Input() productRetrieverFn?: (page: number, size: number) => Observable<ProductsResponse>;
  @Output() sizeChange = new EventEmitter<number>();

  products: Product[] = [];
  productMap: Record<number, Product[]> = {};
  totalRecords: number = 0;
  pageList: number[] = [];
  page: number = 1;

  getProductFn?: (page: number, size: number) => Observable<ProductsResponse>;

  constructor(
    private productService: ProductControllerService,
    private cdf: ChangeDetectorRef
  ) {};

  ngOnInit() {
    if (this.category) {
      if (this.category === ProductCategories.All) {
        this.getProductFn = (page, size) => this.productService.getAllProducts(page, size);
        this.getProduct();
      }
      else {
        const category: string = this.category;
        this.getProductFn = (page, size) => this.productService.getAllProductsInCategory(category, page, size);
        this.getProduct();
      }
    }
    else if (this.productRetrieverFn) {
      this.getProductFn = this.productRetrieverFn;
      this.getProduct();
    }
  }

  ngOnChanges(changes: SimpleChanges) {
    if (changes['page'] && this.getProductFn) {
      this.getProduct();
    }
    if (changes['productRetrieverFn']) {
      // console.log('productRetrieverFn ', this.productRetrieverFn)
      this.getProductFn = this.productRetrieverFn;
      this.getProduct();
    }
  }

  getProduct() {
    if (!this.getProductFn) return;
    if (this.pageList.includes(this.page)) {
      this.products = this.productMap[this.page];
      return;
    }
    this.getProductFn(this.page, this.size).subscribe(res => {
      this.totalRecords = res.totalRecords ?? 0;
      if (res.products && this.page) {
        this.products = res.products;
        this.productMap[this.page] = res.products;
        this.cdf.detectChanges();
        this.pageList = [...this.pageList, this.page];
      }
    });
  }
  
  jumpToPage(p: number) {
    if (p > 0 && (this.maxLength ?? this.totalRecords)) {
      this.page = p;
      this.getProduct();
    }
  }

  updateSize() {
    this.productMap = {};
  }
}
