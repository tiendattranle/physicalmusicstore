import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ProductBox } from './product-box';

describe('ProductBox', () => {
  let component: ProductBox;
  let fixture: ComponentFixture<ProductBox>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ProductBox]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ProductBox);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
