import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Navbar } from './navbar/navbar';
import { ToolbarModule } from 'primeng/toolbar';
import { ButtonModule } from 'primeng/button';
import { Pagination } from './pagination/pagination';
import { SelectModule } from 'primeng/select';
import { FormsModule } from '@angular/forms';
import { LucideDynamicIcon } from '@lucide/angular';
import { QuantitySelector } from './quantity-selector/quantity-selector';
import { InputNumberModule } from 'primeng/inputnumber';
import { BackButton } from './back-button/back-button';
import { TieredMenu } from 'primeng/tieredmenu';
import { RouterModule } from '@angular/router';


@NgModule({
  declarations: [
    Navbar,
    Pagination,
    QuantitySelector,
    BackButton
  ],
  imports: [
    CommonModule,
    ButtonModule,
    ToolbarModule,
    ButtonModule,
    FormsModule,
    SelectModule,
    LucideDynamicIcon,
    InputNumberModule,
    TieredMenu,
    RouterModule
],
  exports: [
    Navbar,
    Pagination,
    QuantitySelector,
    BackButton
  ]
})
export class CommonComponentsModule { }
