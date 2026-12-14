import { definePreset } from '@primeuix/themes';
import Lara from '@primeuix/themes/lara';

const KPTheme = definePreset(Lara, {
  semantic: {
    primary: {
      50: '#f5f5f5',
      100: '#e5e5e5',
      200: '#cccccc',
      300: '#a3a3a3',
      400: '#666666',
      500: '#2c2c2c',
      600: '#252525',
      700: '#1f1f1f',
      800: '#191919',
      900: '#141414',
      950: '#0a0a0a'
    }
  },
//   primitive: {
//     secondary: {
//       50: '#F9F0EC',
//       100: '#F1DED4',
//       200: '#E4BDAA',
//       300: '#D69B80',
//       400: '#C57D5D',
//       500: '#AF613B',
//       600: '#96502F',
//       700: '#783F27',
//       800: '#5B3020',
//       900: '#3D2017',
//     },
//   }
});

export default KPTheme;