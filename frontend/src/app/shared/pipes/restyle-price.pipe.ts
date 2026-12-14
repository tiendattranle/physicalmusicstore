import { Pipe, PipeTransform } from '@angular/core';

@Pipe({
  name: 'restylePrice',
})
export class RestylePricePipe implements PipeTransform {

  transform(price: number | string | undefined): string {
    return `₫${(price ?? 0).toLocaleString('de-DE')}`;
  }

}
