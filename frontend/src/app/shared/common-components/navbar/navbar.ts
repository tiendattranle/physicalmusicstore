import { Component } from '@angular/core';
import { MenuItem } from 'primeng/api';

@Component({
  selector: 'navbar',
  standalone: false,
  templateUrl: './navbar.html',
  styleUrl: './navbar.css',
})
export class Navbar {
  
  items?: MenuItem[];

  constructor() {
    this.items = [
      {
        label: 'All',
        routerLink: ['/product/category'],
        icon: 'pi pi-th-large'
      },
      {
        label: 'CDs',
        routerLink: ['/product/category/cd'],
        icon: 'pi pi-compact-disc'
      },
      {
        label: 'Vinyls',
        routerLink: ['/product/category/vinyl'],
        icon: 'pi pi-circle'
      },
      {
        label: 'Cassettes',
        routerLink: ['/product/category/cassette'],
        icon: 'pi pi-volume-up'
      },
      {
        label: 'Digital Download',
        routerLink: ['/product/category/digital'],
        icon: 'pi pi-download'
      },
      {
        label: 'Merchandise',
        routerLink: ['/product/category/merchandise'],
        icon: 'pi pi-shopping-bag'
      }
    ]
  }
}
