import { Location } from '@angular/common';
import { Component } from '@angular/core';
import { Router } from '@angular/router';

@Component({
  selector: 'back-button',
  standalone: false,
  templateUrl: './back-button.html',
  styleUrl: './back-button.css',
})
export class BackButton {
  
  constructor(
      private router: Router,
      private location: Location
    ) {}

  goBack() {
    if (this.router.getCurrentNavigation()?.previousNavigation) {
      this.location.back();
    }
    else {
      this.router.navigate(['/home'])
    }
  }
}
