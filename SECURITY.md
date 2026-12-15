# Security Policy

## Supported Versions

StudySync is currently an academic prototype under active development. Security fixes are applied to the latest maintained version of the project.

## Reporting a Vulnerability

If a security vulnerability is discovered, please report it privately to the repository maintainer using GitHub's private vulnerability reporting feature, where available.

Please include:

- A description of the vulnerability.
- The affected component or dependency.
- Steps required to reproduce the issue.
- Potential security implications.
- Suggested remediation, if known.

Do not publicly disclose sensitive information, credentials or exploitable vulnerabilities.

## Security Practices

StudySync aims to maintain repository security through:

- Dependency vulnerability monitoring using Dependabot.
- Secure management of credentials and repository secrets.
- Exclusion of sensitive files through `.gitignore`.
- Branch protection and pull request review practices.
- Automated testing and continuous integration.
- Consideration of OWASP secure coding practices.

## Vulnerability Management

Reported vulnerabilities will be reviewed and prioritised according to their severity. Where appropriate, fixes will be implemented on a dedicated branch, tested and integrated through the project's GitFlow workflow.
