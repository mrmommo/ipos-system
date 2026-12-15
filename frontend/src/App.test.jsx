import '@testing-library/jest-dom/vitest'
import { render, screen } from '@testing-library/react'
import { describe, expect, it } from 'vitest'
import App from './App'

describe('Circle K chat interface', () => {
  it('renders the chat workspace', () => {
    render(<App />)
    expect(screen.getByRole('heading', { name: /circle k chat/i })).toBeInTheDocument()
  })
})
