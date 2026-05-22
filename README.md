# Pariksha Pro Library

Pariksha Pro Library is a comprehensive management system for libraries, built with modern Android development practices.

## Project Overview
This project is currently focused on the **Owner Space**, providing tools for library owners to manage offices, shifts, students, and payments. A **Student Space** and a **Global Navigation** layer are planned for future development.

## Getting Started
- **[Agent Guide (Agents.md)](Agents.md)**: **Mandatory reading for AI agents.** Contains architectural standards and project-specific rules.
- **[Project Walkthrough (docs/walkthrough.md)](docs/walkthrough.md)**: A guided tour of the codebase and project structure.

## Documentation Index

1. **[Project Architecture & Structure](docs/architecture.md)**
   - High-level overview of Clean Architecture + MVVM.
   - Folder structure and common patterns.

2. **[Owner Space: Library Owner Module](docs/owner_space.md)**
   - Specifics of the library owner management tools.
   - Theming, navigation, and core administrative features.

3. **[Common Resources & Shared Elements](docs/common_elements.md)**
   - Shared UI widgets and boilerplate patterns.
   - Boilerplate patterns for events and state management.

4. **[UI Resources & Theming](docs/ui_resources.md)**
   - Detailed breakdown of common values, drawables, and themes.
   - Separation of Owner-specific styles from common foundations.

5. **[API & Data Documentation](docs/api_documentation.md)**
   - Overview of Retrofit API interfaces and data flow.
   - Paging, DTO vs RM models, and authentication.

## Implementation Boilerplates
- **[Pagination Boilerplate](docs/boilerplates/pagination.md)**: Standard pattern for Paging 3 integration.
- **[Filter Popup Boilerplate](docs/boilerplates/filter_popup.md)**: Standard pattern for selection modals/bottom sheets.

---

## Future Roadmap
As we expand into the Student Space, the system will introduce:
- A new student-oriented theme and visual style.
- Dedicated navigation flows for students to manage profiles and view allocations.
- Student-specific API integrations.
- A global navigation entry point to switch between Owner and Student perspectives.
