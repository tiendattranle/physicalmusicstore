import { CanMatchFn } from '@angular/router';

export const productIdGuard: CanMatchFn = (route, segments) => {
  const id = segments[0]?.path;

  return !!id && /[1-9]\d*$/.test(id);
};
