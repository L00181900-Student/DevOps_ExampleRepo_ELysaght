# StudySync

**Repository:** DevOps_ExampleRepo_ELysaght  
**Student ID:** L00181900

**Author:** Emily Lysaght

## Project Overview

StudySync is a hypothetical productivity application designed to help students organise their academic workload, track assignments and manage deadlines.

The application aims to provide students with a centralised platform through which they can manage their academic responsibilities, prioritise tasks and monitor their progress.

## Project Objectives

- Simplify the management of academic workloads.
- Allow students to create, edit and delete academic tasks.
- Enable students to track assignment deadlines.
- Provide task prioritisation and completion tracking.
- Demonstrate the application of Agile software development and DevOps practices.

## Proposed Core Features

- Student dashboard.
- Assignment and task management.
- Deadline tracking.
- Task prioritisation.
- Module categorisation.
- Task completion and progress tracking.
- Upcoming deadline reminders.
- Persistent storage of task data.

## Proposed Technology Stack

| Technology | Purpose |
|---|---|
| Java | Application development |
| Maven | Build and dependency management |
| JUnit | Automated unit testing |
| Git | Version control |
| GitHub | Source code hosting and collaboration |
| GitHub Actions | Continuous integration |
| GitHub Projects | Agile project management |

## Project Management

The project follows an Agile development approach, utilising:

- A prioritised product backlog.
- GitHub Issues and labels.
- Sprint-based development.
- Project milestones.
- Acceptance criteria and Definitions of Done.
- Pull requests and code reviews.

## Branching Strategy – GitFlow

StudySync utilises the GitFlow branching strategy to facilitate structured development, feature integration, release management and software maintenance.

GitFlow was selected due to the project's sprint-based development methodology, planned software releases and requirement for isolated feature development and testing.

### Benefits:
- **Structured Workflow:** Git Flow provides a clear and systematic approach to software development. With designated branches for specific purposes, there’s less confusion, making the development process smoother. Overall, the process is very organized. 
- **Stable Releases:** With dedicated release branches, there’s an extra layer of refinement before the code reaches the main branch, ensuring that only well-tested and stable code makes it to production.
- **Clear Release History:** The master branch, acting as the keeper of production code, offers a clean and concise history of official releases.

### Permanent Branches

- `main`: Contains stable, production-ready versions of the application. Official software releases are identified using Git version tags.
- `develop`: Serves as the primary integration branch for completed features intended for the next software release.

### Temporary Supporting Branches

- `feature/*`: Created from `develop` to facilitate the isolated development of individual features. Upon completion and validation, feature branches are merged back into `develop`.
- `release/*`: Created from `develop` when preparing a new software release. These branches facilitate final testing, minor bug fixes and release documentation. Completed release branches are merged into both `main` and `develop`, with the corresponding release commit tagged.
- `hotfix/*`: Created from `main` to address critical defects identified within a released version of the application. Completed hotfix branches are merged into both `main` and `develop`, and a corresponding patch version is tagged.

Temporary supporting branches are removed following successful integration.

### Branch Naming Conventions

- `feature/task-creation`
- `feature/deadline-tracking`
- `release/v1.0.0`
- `hotfix/v1.0.1`

## Commit Message Convention

StudySync follows the Conventional Commits specification to maintain a consistent, descriptive and traceable commit history.

Commit messages follow the format:

`<type>(<optional scope>): <description>`

Supported commit types include:

- `feat`: Introduction of new functionality.
- `fix`: Resolution of software defects.
- `docs`: Documentation changes.
- `style`: Code formatting changes.
- `refactor`: Code restructuring without functional changes.
- `test`: Addition or modification of tests.
- `chore`: Repository maintenance and administrative tasks.
- `ci`: Continuous integration configuration.
- `build`: Build system and dependency changes.
- `perf`: Performance improvements.

## Automatic Documentation

StudySync uses Javadoc to automatically generate HTML API documentation from Java source code comments.

To generate the documentation, execute:

`mvn javadoc:javadoc`

The generated documentation is available at:

`target/reports/apidocs/index.html`

The documentation includes class descriptions, constructors, method summaries, parameters and return values.

## Continuous Integration

GitHub Actions is used to demonstrate automated build and testing processes through Maven.

## Project Status

StudySync is a hypothetical academic project created to demonstrate software development, project management and DevOps practices. Proposed functionality does not necessarily represent implemented functionality.

