/** @type {import('tailwindcss').Config} */
export default {
  content: ['./index.html', './src/**/*.{js,ts,jsx,tsx}'],
  theme: {
    extend: {
      colors: {
        base: '#eef0fa',
        surface: '#f4f5fd',
        'neu-light': '#ffffff',
        'neu-mid': '#e8eaf5',
        accent: { DEFAULT: '#4f7cff', 2: '#38cfff', 3: '#a78bfa' },
        ink: { DEFAULT: '#1a1f4e', 2: '#5a6080', 3: '#9aa0c0' },
      },
      fontFamily: { sans: ['Inter', 'system-ui', 'sans-serif'] },
      borderRadius: { '2xl': '16px', '3xl': '24px', '4xl': '32px' },
      boxShadow: {
        neu: '8px 8px 20px rgba(160,170,220,0.45), -6px -6px 16px rgba(255,255,255,0.85)',
        'neu-in': 'inset 4px 4px 10px rgba(160,170,220,0.4), inset -3px -3px 8px rgba(255,255,255,0.9)',
        glass: '0 8px 32px rgba(100,120,220,0.12)',
        blue: '0 6px 20px rgba(79,124,255,0.4)',
      },
    },
  },
  plugins: [],
};
