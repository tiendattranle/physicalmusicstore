import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { CommonComponentsModule } from './shared/common-components/common-components.module';


@Component({
  selector: 'app-root',
  standalone: true,
  imports: [
    RouterOutlet,
    CommonComponentsModule,
  ],
  template: `
    <div class="min-h-screen w-screen flex-col custom-bg">
      <navbar />
      <main class="pt-20 flow-root">
        <router-outlet />
      </main>
    <div>
  `,
  styleUrl: './app.css'
})
export class App {
  protected readonly title = signal('physical-music-store');
}
