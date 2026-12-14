import { Pipe, PipeTransform } from '@angular/core';

@Pipe({
  name: 'slugPipe',
})
export class SlugPipe implements PipeTransform {

  transform(name: string | undefined): string {
    if (!name) return '';
    return name
          .normalize('NFD')
          .replace(/[\u0300-\u036f]/g, '')
          .toLowerCase()
          .trim()
          .replace(/[^a-z0-9\s-]/g, '')
          .replace(/\s+/g, '-');
  }

}
