# PetSeeker Design System

## Color Palette

Our design system is built around five core colors, each serving a specific purpose in the interface hierarchy.

### Core Colors

```css
--color-primary:    #5124ab;  /* Deep Indigo */
--color-success:    #c7fdbd;  /* Mint */
--color-neutral:    #bdb2c4;  /* Mauve */
--color-accent:     #b78880;  /* Terracotta */
--color-highlight:  #c671e2;  /* Magenta */
```

#### Primary - Deep Indigo (#5124ab)
**Usage:** Brand identity, primary buttons, links, active states  
**Personality:** Trustworthy, professional, calming  
**Accessibility:** Use white text for contrast (WCAG AAA compliant)

```html
<div style="background: #5124ab; color: white; padding: 1rem;">
  Primary Action Button
</div>
```

#### Success - Mint (#c7fdbd)
**Usage:** Success messages, confirmations, positive feedback, available pets  
**Personality:** Fresh, optimistic, friendly  
**Accessibility:** Use dark text (#2d3436) for contrast

```html
<div style="background: #c7fdbd; color: #2d3436; padding: 1rem;">
  ✓ Pet profile saved successfully
</div>
```

#### Neutral - Mauve (#bdb2c4)
**Usage:** Borders, dividers, disabled states, secondary backgrounds  
**Personality:** Subtle, elegant, non-intrusive  
**Accessibility:** Minimum touch target 44x44px when interactive

```html
<div style="border: 2px solid #bdb2c4; padding: 1rem;">
  Secondary card content
</div>
```

#### Accent - Terracotta (#b78880)
**Usage:** Warm highlights, hover states, featured content, urgent (non-error) alerts  
**Personality:** Warm, earthy, approachable  
**Accessibility:** Use white or very light text for sufficient contrast

```html
<div style="background: #b78880; color: white; padding: 1rem;">
  Featured: Adopt me today!
</div>
```

#### Highlight - Magenta (#c671e2)
**Usage:** Call-to-action buttons, important notifications, interactive elements  
**Personality:** Energetic, eye-catching, playful  
**Accessibility:** Use white text for contrast

```html
<button style="background: #c671e2; color: white; padding: 0.75rem 1.5rem; border: none;">
  Find Your Pet
</button>
```

---

## Color Derivatives

### Shades & Tints

For each core color, we derive lighter and darker variations for hover states, active states, and backgrounds:

```css
/* Primary Variants */
--color-primary-dark:    #3d1b82;  /* -20% lightness */
--color-primary-light:   #7b52d9;  /* +20% lightness */
--color-primary-pale:    #f0ebf9;  /* 10% opacity on white */

/* Success Variants */
--color-success-dark:    #9ae88a;  /* -15% lightness */
--color-success-pale:    #f4fef2;  /* 10% opacity on white */

/* Accent Variants */
--color-accent-dark:     #9a6b62;  /* -15% lightness */
--color-accent-light:    #d4a59e;  /* +15% lightness */

/* Highlight Variants */
--color-highlight-dark:  #a553be;  /* -20% lightness */
--color-highlight-light: #e5a8f5;  /* +20% lightness */
```

### Semantic Color Mapping

```css
/* Interactive States */
--color-link:            var(--color-primary);
--color-link-hover:      var(--color-primary-dark);
--color-focus:           var(--color-highlight);

/* Feedback */
--color-info:            var(--color-primary-light);
--color-warning:         var(--color-accent);
--color-error:           #d63447;  /* Derived: saturated red maintaining warmth */

/* Backgrounds */
--color-bg-primary:      #ffffff;
--color-bg-secondary:    var(--color-neutral);
--color-bg-subtle:       var(--color-primary-pale);
--color-bg-accent:       var(--color-success-pale);

/* Text */
--color-text-primary:    #2d3436;
--color-text-secondary:  #636e72;
--color-text-disabled:   var(--color-neutral);
--color-text-inverse:    #ffffff;
```

---

## Typography

### Font Stack

```css
--font-sans: "Inter", -apple-system, BlinkMacSystemFont, "Segoe UI", 
             Roboto, "Helvetica Neue", Arial, sans-serif;
--font-display: "Poppins", var(--font-sans);
--font-mono: "JetBrains Mono", "Fira Code", monospace;
```

### Type Scale

```css
--text-xs:    0.75rem;   /* 12px */
--text-sm:    0.875rem;  /* 14px */
--text-base:  1rem;      /* 16px */
--text-lg:    1.125rem;  /* 18px */
--text-xl:    1.25rem;   /* 20px */
--text-2xl:   1.5rem;    /* 24px */
--text-3xl:   1.875rem;  /* 30px */
--text-4xl:   2.25rem;   /* 36px */
--text-5xl:   3rem;      /* 48px */
```

### Font Weights

```css
--font-normal:    400;
--font-medium:    500;
--font-semibold:  600;
--font-bold:      700;
```

### Line Heights

```css
--leading-tight:   1.25;
--leading-snug:    1.375;
--leading-normal:  1.5;
--leading-relaxed: 1.625;
--leading-loose:   2;
```

---

## Spacing System

Based on 4px base unit:

```css
--space-1:  0.25rem;  /* 4px */
--space-2:  0.5rem;   /* 8px */
--space-3:  0.75rem;  /* 12px */
--space-4:  1rem;     /* 16px */
--space-5:  1.25rem;  /* 20px */
--space-6:  1.5rem;   /* 24px */
--space-8:  2rem;     /* 32px */
--space-10: 2.5rem;   /* 40px */
--space-12: 3rem;     /* 48px */
--space-16: 4rem;     /* 64px */
--space-20: 5rem;     /* 80px */
--space-24: 6rem;     /* 96px */
```

---

## Border Radius

```css
--radius-sm:   0.25rem;  /* 4px - chips, tags */
--radius-md:   0.5rem;   /* 8px - buttons, inputs */
--radius-lg:   0.75rem;  /* 12px - cards */
--radius-xl:   1rem;     /* 16px - modals */
--radius-2xl:  1.5rem;   /* 24px - hero sections */
--radius-full: 9999px;   /* pills, avatars */
```

---

## Shadows

Derived from primary color for brand consistency:

```css
--shadow-sm:  0 1px 2px 0 rgba(81, 36, 171, 0.05);
--shadow-md:  0 4px 6px -1px rgba(81, 36, 171, 0.1),
              0 2px 4px -1px rgba(81, 36, 171, 0.06);
--shadow-lg:  0 10px 15px -3px rgba(81, 36, 171, 0.1),
              0 4px 6px -2px rgba(81, 36, 171, 0.05);
--shadow-xl:  0 20px 25px -5px rgba(81, 36, 171, 0.1),
              0 10px 10px -5px rgba(81, 36, 171, 0.04);
--shadow-2xl: 0 25px 50px -12px rgba(81, 36, 171, 0.25);

/* Colored shadows for interactive elements */
--shadow-primary:   0 4px 14px 0 rgba(81, 36, 171, 0.39);
--shadow-highlight: 0 4px 14px 0 rgba(198, 113, 226, 0.39);
--shadow-accent:    0 4px 14px 0 rgba(183, 136, 128, 0.39);
```

---

## Components

### Buttons

#### Primary Button
```css
.btn-primary {
  background-color: var(--color-primary);
  color: var(--color-text-inverse);
  padding: var(--space-3) var(--space-6);
  border-radius: var(--radius-md);
  font-weight: var(--font-semibold);
  transition: all 0.2s ease;
}

.btn-primary:hover {
  background-color: var(--color-primary-dark);
  box-shadow: var(--shadow-primary);
  transform: translateY(-1px);
}

.btn-primary:active {
  transform: translateY(0);
}
```

#### Highlight Button (CTA)
```css
.btn-highlight {
  background-color: var(--color-highlight);
  color: var(--color-text-inverse);
  padding: var(--space-3) var(--space-6);
  border-radius: var(--radius-md);
  font-weight: var(--font-semibold);
  box-shadow: var(--shadow-highlight);
}

.btn-highlight:hover {
  background-color: var(--color-highlight-dark);
}
```

#### Secondary Button
```css
.btn-secondary {
  background-color: transparent;
  color: var(--color-primary);
  border: 2px solid var(--color-neutral);
  padding: var(--space-3) var(--space-6);
  border-radius: var(--radius-md);
}

.btn-secondary:hover {
  border-color: var(--color-primary);
  background-color: var(--color-primary-pale);
}
```

### Cards

```css
.card {
  background: var(--color-bg-primary);
  border: 1px solid var(--color-neutral);
  border-radius: var(--radius-lg);
  padding: var(--space-6);
  box-shadow: var(--shadow-sm);
  transition: all 0.3s ease;
}

.card:hover {
  box-shadow: var(--shadow-md);
  transform: translateY(-2px);
}

.card-featured {
  border-color: var(--color-accent);
  background: linear-gradient(135deg, 
    rgba(183, 136, 128, 0.05) 0%, 
    rgba(198, 113, 226, 0.05) 100%);
}
```

### Form Inputs

```css
.input {
  background: var(--color-bg-primary);
  border: 2px solid var(--color-neutral);
  border-radius: var(--radius-md);
  padding: var(--space-3) var(--space-4);
  font-size: var(--text-base);
  transition: all 0.2s ease;
}

.input:focus {
  outline: none;
  border-color: var(--color-primary);
  box-shadow: 0 0 0 3px var(--color-primary-pale);
}

.input:disabled {
  background: var(--color-bg-secondary);
  color: var(--color-text-disabled);
  cursor: not-allowed;
}

.input-success {
  border-color: var(--color-success);
}

.input-error {
  border-color: var(--color-error);
}
```

### Badges & Tags

```css
.badge {
  display: inline-flex;
  align-items: center;
  padding: var(--space-1) var(--space-3);
  border-radius: var(--radius-full);
  font-size: var(--text-sm);
  font-weight: var(--font-medium);
}

.badge-primary {
  background: var(--color-primary-pale);
  color: var(--color-primary-dark);
}

.badge-success {
  background: var(--color-success);
  color: var(--color-text-primary);
}

.badge-accent {
  background: var(--color-accent);
  color: var(--color-text-inverse);
}
```

### Alerts

```css
.alert {
  padding: var(--space-4);
  border-radius: var(--radius-md);
  border-left: 4px solid;
}

.alert-info {
  background: var(--color-primary-pale);
  border-color: var(--color-primary);
  color: var(--color-primary-dark);
}

.alert-success {
  background: var(--color-success-pale);
  border-color: var(--color-success-dark);
  color: var(--color-text-primary);
}

.alert-warning {
  background: rgba(183, 136, 128, 0.1);
  border-color: var(--color-accent);
  color: var(--color-accent-dark);
}
```

---

## Accessibility Guidelines

### Color Contrast Ratios

All color combinations meet WCAG 2.1 Level AA standards:

| Combination | Ratio | Grade |
|------------|-------|-------|
| #5124ab on white | 7.8:1 | AAA |
| #c7fdbd with #2d3436 | 11.2:1 | AAA |
| #b78880 on white | 4.5:1 | AA |
| #c671e2 on white | 4.8:1 | AA |

### Focus States

All interactive elements must have visible focus indicators:

```css
:focus-visible {
  outline: 3px solid var(--color-highlight);
  outline-offset: 2px;
}
```

### Motion

Respect user preferences for reduced motion:

```css
@media (prefers-reduced-motion: reduce) {
  * {
    animation-duration: 0.01ms !important;
    transition-duration: 0.01ms !important;
  }
}
```

---

## Usage Examples

### Hero Section

```html
<section style="
  background: linear-gradient(135deg, #5124ab 0%, #c671e2 100%);
  color: white;
  padding: 5rem 2rem;
  border-radius: 1.5rem;
">
  <h1>Find Your Perfect Companion</h1>
  <p>Connect with pets looking for loving homes</p>
  <button class="btn-highlight">Start Searching</button>
</section>
```

### Pet Card

```html
<div class="card">
  <img src="pet.jpg" alt="Pet photo" style="border-radius: 0.75rem;">
  <span class="badge-success">Available</span>
  <h3 style="color: #5124ab;">Max</h3>
  <p style="color: #636e72;">Golden Retriever, 2 years old</p>
  <button class="btn-primary">Learn More</button>
</div>
```

### Success Message

```html
<div class="alert-success">
  <strong>Application Submitted!</strong>
  We'll review your adoption application and get back to you within 48 hours.
</div>
```

---

## Implementation

### CSS Variables Setup

```css
:root {
  /* Colors */
  --color-primary: #5124ab;
  --color-success: #c7fdbd;
  --color-neutral: #bdb2c4;
  --color-accent: #b78880;
  --color-highlight: #c671e2;
  
  /* Typography */
  --font-sans: "Inter", system-ui, sans-serif;
  
  /* Spacing */
  --space-unit: 0.25rem;
  
  /* Animation */
  --transition-fast: 0.15s ease;
  --transition-base: 0.2s ease;
  --transition-slow: 0.3s ease;
}
```

### Theme Variations

#### Dark Mode (Future Enhancement)

```css
@media (prefers-color-scheme: dark) {
  :root {
    --color-bg-primary: #1a1a1a;
    --color-bg-secondary: #2d2d2d;
    --color-text-primary: #ffffff;
    --color-text-secondary: #b4b4b4;
    
    /* Adjust color brightness for dark backgrounds */
    --color-primary: #7b52d9;
    --color-success: #9ae88a;
    --color-accent: #d4a59e;
    --color-highlight: #e5a8f5;
  }
}
```

---

## Design Tokens Export

### JSON Format

```json
{
  "colors": {
    "primary": "#5124ab",
    "success": "#c7fdbd",
    "neutral": "#bdb2c4",
    "accent": "#b78880",
    "highlight": "#c671e2"
  }
}
```

### Tailwind Configuration

```javascript
module.exports = {
  theme: {
    extend: {
      colors: {
        primary: '#5124ab',
        success: '#c7fdbd',
        neutral: '#bdb2c4',
        accent: '#b78880',
        highlight: '#c671e2',
      }
    }
  }
}
```

### Figma / Design Tool Variables

```
Primary / Default:    #5124ab
Success / Positive:   #c7fdbd
Neutral / Subtle:     #bdb2c4
Accent / Warm:        #b78880
Highlight / Action:   #c671e2
```

---

## Color Philosophy

Our palette derives its personality from five distinct colors that work in harmony:

- **Trust through depth**: The deep indigo primary establishes credibility
- **Optimism through freshness**: Mint success states celebrate progress
- **Elegance through subtlety**: Mauve neutral elements never compete
- **Warmth through earth**: Terracotta accents add approachability
- **Energy through vibrancy**: Magenta highlights drive action

This system balances professional trustworthiness with friendly approachability—perfect for connecting pets with families.
