# Non-Functional Requirements: Accessibility

## Government Enterprise Multi-Tenant Platform

**Document ID:** NFR-003
**Version:** 1.0
**Date:** 2026-02-03
**Status:** Approved
**Standard:** WCAG 2.1 Level AA

---

## 1. Overview

### 1.1 Purpose
This document defines the accessibility requirements for the Government Enterprise Multi-Tenant Platform, ensuring compliance with Web Content Accessibility Guidelines (WCAG) 2.1 Level AA and government accessibility mandates.

### 1.2 Scope
All user-facing interfaces including:
- Web applications (Angular)
- Mobile applications (iOS, Android)
- Public-facing portals
- Administrative interfaces
- Documentation and help systems

### 1.3 Compliance Standard
**WCAG 2.1 Level AA** - All success criteria must be met.

---

## 2. WCAG 2.1 Principles

### 2.1 Perceivable

Users must be able to perceive the information being presented.

| ID | Requirement | Priority | Acceptance Criteria |
|----|-------------|----------|---------------------|
| ACC-P01 | Text alternatives for non-text content | Critical | All images have `alt` text; decorative images have `alt=""` |
| ACC-P02 | Captions for audio/video content | Critical | All video content has synchronized captions |
| ACC-P03 | Audio descriptions for video | High | Complex videos have audio descriptions |
| ACC-P04 | Content adaptable without loss | Critical | Content readable in single column, 400% zoom |
| ACC-P05 | Color not sole means of conveying info | Critical | No information conveyed by color alone |
| ACC-P06 | Color contrast ratio minimum 4.5:1 | Critical | Text contrast meets WCAG AA (4.5:1 normal, 3:1 large) |
| ACC-P07 | Text resizable up to 200% | Critical | Text scales without loss of functionality |
| ACC-P08 | Images of text avoided | High | Real text used instead of images of text |

### 2.2 Operable

Users must be able to operate the interface.

| ID | Requirement | Priority | Acceptance Criteria |
|----|-------------|----------|---------------------|
| ACC-O01 | All functionality keyboard accessible | Critical | Tab navigation works for all interactive elements |
| ACC-O02 | No keyboard traps | Critical | Focus can be moved away from any component |
| ACC-O03 | Skip navigation links | Critical | "Skip to main content" link available |
| ACC-O04 | Page titles descriptive | Critical | Each page has unique, descriptive `<title>` |
| ACC-O05 | Focus order logical | Critical | Tab order follows visual/logical flow |
| ACC-O06 | Link purpose clear | Critical | Link text describes destination |
| ACC-O07 | Multiple navigation methods | High | Search, sitemap, breadcrumbs available |
| ACC-O08 | Focus visible | Critical | Keyboard focus indicator visible (2px minimum) |
| ACC-O09 | No timing requirements | High | Users can extend or disable time limits |
| ACC-O10 | No content causes seizures | Critical | No flashing content >3 times/second |

### 2.3 Understandable

Users must be able to understand the information and operation.

| ID | Requirement | Priority | Acceptance Criteria |
|----|-------------|----------|---------------------|
| ACC-U01 | Language of page defined | Critical | `<html lang="en">` or appropriate language code |
| ACC-U02 | Language of parts identified | High | `lang` attribute on foreign language sections |
| ACC-U03 | Consistent navigation | Critical | Navigation consistent across pages |
| ACC-U04 | Consistent identification | Critical | Same functionality labeled consistently |
| ACC-U05 | Error identification | Critical | Errors clearly identified and described |
| ACC-U06 | Labels or instructions | Critical | Form inputs have visible labels |
| ACC-U07 | Error suggestions | High | Suggestions provided for error correction |
| ACC-U08 | Error prevention for important actions | Critical | Confirmation for irreversible actions |

### 2.4 Robust

Content must be robust enough to be interpreted by assistive technologies.

| ID | Requirement | Priority | Acceptance Criteria |
|----|-------------|----------|---------------------|
| ACC-R01 | Valid HTML | Critical | No parsing errors in HTML validation |
| ACC-R02 | Name, role, value accessible | Critical | All UI components expose proper ARIA |
| ACC-R03 | Status messages programmatic | High | Screen readers announce status changes |

---

## 3. Technical Requirements

### 3.1 Semantic HTML

```html
<!-- Required semantic structure -->
<header role="banner">
  <nav role="navigation" aria-label="Main navigation">
    <!-- Navigation items -->
  </nav>
</header>

<main role="main" id="main-content">
  <article>
    <h1>Page Title</h1>
    <!-- Content with proper heading hierarchy -->
  </article>
</main>

<aside role="complementary">
  <!-- Sidebar content -->
</aside>

<footer role="contentinfo">
  <!-- Footer content -->
</footer>
```

### 3.2 ARIA Requirements

| Pattern | ARIA Attributes | Purpose |
|---------|-----------------|---------|
| Navigation | `role="navigation"`, `aria-label` | Identify navigation regions |
| Buttons | `aria-pressed`, `aria-expanded` | State communication |
| Forms | `aria-required`, `aria-invalid`, `aria-describedby` | Form accessibility |
| Modals | `role="dialog"`, `aria-modal="true"`, `aria-labelledby` | Modal accessibility |
| Tables | `scope`, `headers`, `aria-sort` | Data table accessibility |
| Live regions | `aria-live`, `aria-atomic` | Dynamic content updates |
| Tree views | `role="tree"`, `role="treeitem"`, `aria-expanded` | Hierarchical navigation |

### 3.3 Keyboard Navigation

| Action | Key | Behavior |
|--------|-----|----------|
| Navigate forward | Tab | Move to next focusable element |
| Navigate backward | Shift+Tab | Move to previous focusable element |
| Activate | Enter/Space | Activate buttons, links, controls |
| Close | Escape | Close modals, dropdowns, tooltips |
| Navigate list | Arrow keys | Move within lists, menus, trees |
| Select | Space | Select/deselect checkboxes, options |

### 3.4 Focus Management

```typescript
// Focus management for Angular components
@Component({...})
export class ModalComponent implements AfterViewInit {
  @ViewChild('closeButton') closeButton: ElementRef;

  private previousFocus: HTMLElement;

  ngAfterViewInit() {
    // Store previous focus
    this.previousFocus = document.activeElement as HTMLElement;
    // Move focus to modal
    this.closeButton.nativeElement.focus();
  }

  close() {
    // Restore focus
    this.previousFocus?.focus();
  }
}
```

### 3.5 Color and Contrast

| Element | Minimum Contrast | WCAG Level |
|---------|------------------|------------|
| Normal text (<18px) | 4.5:1 | AA |
| Large text (≥18px or ≥14px bold) | 3:1 | AA |
| UI components | 3:1 | AA |
| Focus indicators | 3:1 | AA |
| Disabled elements | Not required | - |

**BitX Color Palette - Accessible Combinations:**

| Foreground | Background | Contrast | Pass |
|------------|------------|----------|------|
| #333333 | #ffffff | 12.6:1 | ✓ AA |
| #058192 | #ffffff | 4.6:1 | ✓ AA |
| #ffffff | #058192 | 4.6:1 | ✓ AA |
| #ffffff | #046d7a | 5.7:1 | ✓ AA |
| #333333 | #f5f5f5 | 10.3:1 | ✓ AA |

---

## 4. Component Accessibility Specifications

### 4.1 Forms

```html
<form>
  <!-- Label association -->
  <label for="email">Email address <span aria-hidden="true">*</span></label>
  <input
    type="email"
    id="email"
    name="email"
    aria-required="true"
    aria-describedby="email-hint email-error"
  >
  <span id="email-hint" class="hint">Enter your work email</span>
  <span id="email-error" class="error" role="alert" aria-live="polite">
    <!-- Error message injected here -->
  </span>
</form>
```

### 4.2 Data Tables

```html
<table>
  <caption>User List - Page 1 of 5</caption>
  <thead>
    <tr>
      <th scope="col" aria-sort="ascending">Name</th>
      <th scope="col">Email</th>
      <th scope="col">Role</th>
      <th scope="col">Actions</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td>Ahmed Hassan</td>
      <td>ahmed@example.com</td>
      <td>Admin</td>
      <td>
        <button aria-label="Edit Ahmed Hassan">Edit</button>
        <button aria-label="Delete Ahmed Hassan">Delete</button>
      </td>
    </tr>
  </tbody>
</table>
```

### 4.3 Tree View Navigation

```html
<nav aria-label="Documentation navigation">
  <ul role="tree" aria-label="Wiki sections">
    <li role="treeitem" aria-expanded="true">
      <span>Phase 1 - Requirements</span>
      <ul role="group">
        <li role="treeitem">
          <a href="/requirements/overview">Overview</a>
        </li>
        <li role="treeitem" aria-expanded="false">
          <span>Business Requirements</span>
          <ul role="group">
            <li role="treeitem">
              <a href="/requirements/brd-001">BRD-001</a>
            </li>
          </ul>
        </li>
      </ul>
    </li>
  </ul>
</nav>
```

### 4.4 Modals/Dialogs

```html
<div
  role="dialog"
  aria-modal="true"
  aria-labelledby="modal-title"
  aria-describedby="modal-desc"
>
  <h2 id="modal-title">Confirm Delete</h2>
  <p id="modal-desc">Are you sure you want to delete this item?</p>
  <button>Cancel</button>
  <button>Delete</button>
</div>
```

---

## 5. Testing Requirements

### 5.1 Automated Testing Tools

| Tool | Purpose | Integration |
|------|---------|-------------|
| axe-core | Automated accessibility testing | CI/CD pipeline |
| Pa11y | Command-line accessibility testing | Pre-commit hooks |
| Lighthouse | Performance + accessibility audit | CI/CD pipeline |
| WAVE | Browser extension testing | Manual QA |

### 5.2 Test Coverage Requirements

| Category | Coverage | Automated |
|----------|----------|-----------|
| WCAG 2.1 Level A | 100% | 80% |
| WCAG 2.1 Level AA | 100% | 70% |
| Keyboard navigation | 100% | 90% |
| Screen reader compatibility | 100% | 50% |
| Color contrast | 100% | 100% |

### 5.3 Manual Testing Checklist

- [ ] Navigate entire application using keyboard only
- [ ] Test with screen reader (NVDA, VoiceOver, JAWS)
- [ ] Test with 200% browser zoom
- [ ] Test with high contrast mode
- [ ] Test with reduced motion preference
- [ ] Verify focus management in modals
- [ ] Verify error handling and announcements
- [ ] Test in RTL mode (Arabic)

### 5.4 Assistive Technology Support Matrix

| Technology | Platform | Support Level |
|------------|----------|---------------|
| NVDA | Windows | Full |
| JAWS | Windows | Full |
| VoiceOver | macOS/iOS | Full |
| TalkBack | Android | Full |
| Dragon NaturallySpeaking | Windows | Standard |
| ZoomText | Windows | Standard |

---

## 6. RTL (Right-to-Left) Support

### 6.1 Arabic Language Requirements

| Requirement | Implementation |
|-------------|----------------|
| Text direction | `dir="rtl"` on `<html>` |
| Font family | Noto Sans Arabic, Noto Naskh Arabic |
| Mirrored layouts | CSS logical properties (`margin-inline-start`) |
| Bidirectional text | Proper `<bdi>` and `<bdo>` usage |
| Number formatting | Arabic-Indic numerals option |

### 6.2 CSS Logical Properties

```scss
// Use logical properties for RTL support
.card {
  margin-inline-start: 16px;  // Instead of margin-left
  padding-inline-end: 24px;   // Instead of padding-right
  border-inline-start: 3px solid $primary;  // Instead of border-left
}

// Icon positioning
.icon-action {
  inset-inline-end: 8px;  // Instead of right: 8px
}
```

---

## 7. Compliance Verification

### 7.1 Quality Gates

| Gate | Requirement | Blocking |
|------|-------------|----------|
| Development | No axe-core critical/serious issues | Yes |
| Code Review | Accessibility checklist completed | Yes |
| QA | Manual testing checklist passed | Yes |
| UAT | Assistive technology testing passed | Yes |
| Production | Lighthouse accessibility score ≥90 | Yes |

### 7.2 Reporting

- Weekly automated accessibility scan reports
- Monthly manual audit reports
- Quarterly third-party accessibility audit
- Issue tracking with accessibility label

---

## 8. Document Approval

| Role | Name | Signature | Date |
|------|------|-----------|------|
| Accessibility Lead | | | |
| UX Designer | | | |
| Development Lead | | | |
| QA Lead | | | |

---

## 9. References

- [WCAG 2.1 Guidelines](https://www.w3.org/WAI/WCAG21/quickref/)
- [WAI-ARIA Authoring Practices](https://www.w3.org/WAI/ARIA/apg/)
- [Angular A11y Guide](https://angular.io/guide/accessibility)
- [Government Accessibility Standards](https://www.section508.gov/)

---

## 10. Revision History

| Version | Date | Author | Changes |
|---------|------|--------|---------|
| 1.0 | 2026-02-03 | Claude | Initial document creation |
