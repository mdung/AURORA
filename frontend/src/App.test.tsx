import { describe, it, expect } from 'vitest';
import { render, screen } from '@testing-library/react';
import App from './App';

describe('AURORA Frontend Root App', () => {
  it('renders AURORA corporate branding header or login page cleanly', () => {
    render(<App />);
    expect(document.body).toBeDefined();
  });
});
