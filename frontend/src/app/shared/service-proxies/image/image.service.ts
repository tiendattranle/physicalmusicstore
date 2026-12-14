import { inject, Injectable } from '@angular/core';
import { BASE_PATH } from '..';

@Injectable({
  providedIn: 'root',
})
export class ImageService {
  private appApi = inject(BASE_PATH);

  getApiPath(path?: string) {
    return `${this.appApi}${path ?? ''}`;
  }
}
