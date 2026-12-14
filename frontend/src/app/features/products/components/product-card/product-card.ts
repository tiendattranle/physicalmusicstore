import { ChangeDetectionStrategy, Component, EventEmitter, Input, Output } from '@angular/core';
import { Product } from '../../../../shared/service-proxies/model/product';
import { ImageService } from '../../../../shared/service-proxies/image/image.service';
import { Router } from '@angular/router';

@Component({
  selector: 'product-card',
  standalone: false,
  templateUrl: './product-card.html',
  styleUrl: './product-card.css',
  changeDetection: ChangeDetectionStrategy.OnPush,
})
export class ProductCard {
  @Input() product!: Product;
  @Output() click = new EventEmitter<void>();

  constructor(
    protected imageService: ImageService,
    private router: Router
  ) {}

  navigate() {
    this.router.navigate(
      ['/product', this.product.id],
      {
        state: {
          product: this.product
        }
      }
    );
  }
}
