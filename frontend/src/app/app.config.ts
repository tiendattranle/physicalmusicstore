import { ApplicationConfig, provideBrowserGlobalErrorListeners } from '@angular/core';
import { provideRouter, withInMemoryScrolling } from '@angular/router';
import { routes } from './app.routes';
import { providePrimeNG } from 'primeng/config';
import { provideAnimationsAsync } from '@angular/platform-browser/animations/async';
import KPTheme from './shared/theme/KP';
import { provideLucideIcons } from '@lucide/angular';
import { APP_ICONS } from './shared/icons/lucide-icons';
import { BASE_PATH } from './shared/service-proxies';

export const appConfig: ApplicationConfig = {
  providers: [
    provideBrowserGlobalErrorListeners(),
    provideRouter(routes, withInMemoryScrolling({
      scrollPositionRestoration: 'enabled',
    })),
    provideAnimationsAsync(),
    provideBrowserGlobalErrorListeners(),
    provideLucideIcons(...APP_ICONS),
    providePrimeNG({
      theme: {
        preset: KPTheme
      }
    }),
    {
      provide: BASE_PATH,
      useValue: 'http://localhost:8080'
    }
  ]
};
