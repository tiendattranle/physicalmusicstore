import { ChangeDetectionStrategy, ChangeDetectorRef, Component } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { ImageService } from '../../../../shared/service-proxies/image/image.service';
import { Product, ProductControllerService, ProductResponse } from '../../../../shared/service-proxies';


@Component({
  selector: 'app-product-viewer',
  standalone: false,
  templateUrl: './product-viewer.html',
  styleUrl: './product-viewer.css',
  changeDetection: ChangeDetectionStrategy.OnPush,
})
export class ProductViewer {
  product!: Product;

  constructor(
    protected imageService: ImageService,
    private productService: ProductControllerService,
    private route: ActivatedRoute,
    private cdf: ChangeDetectorRef
  ) {
    // console.log(history.state.product, " history")
    if (history.state.product !== undefined) {
      this.product = history.state.product;
    }
    else {
      const id = this.route.snapshot.paramMap.get('id');
      if (id) {
        this.productService.getProductById(Number(id)).subscribe(res => {
          this.product = res;
          this.cdf.detectChanges();
        })
      }
    }
  }

  // productResponseToProduct(response: ProductResponse) {
  //   return {
  //     id: response.id,
  //     name: response.name,
  //     artist: response.artist,
  //     price: response.price,
  //     description: response.description,
  //     stock: response.stock,
  //     category: response.category,
  //     imageUrl: response.imageUrl,
  //     active: undefined,
  //   } as Product
  // }

  submitQuantity() {
    
  }
}
