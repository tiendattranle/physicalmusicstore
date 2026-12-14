import { Component, EventEmitter, Input, Output } from '@angular/core';

@Component({
  selector: 'quantity-selector',
  standalone: false,
  templateUrl: './quantity-selector.html',
  styleUrl: './quantity-selector.css',
})
export class QuantitySelector {
  quantity: number = 1;

  @Input() cartButton: boolean = false;
  @Output() sendQuantity = new EventEmitter<number>();

  quantityUpdate(q: number) {
    if (q > 4 || q < 1) return;
    this.quantity = q;
  }

  emitQuantity() {
    this.sendQuantity.emit(this.quantity);
  }
}
