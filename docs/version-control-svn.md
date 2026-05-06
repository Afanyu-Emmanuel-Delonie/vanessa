# SVN Setup Notes

## Purpose

This project can be captured in SVN so the backend, frontend, Docker configuration, and documentation are all versioned together.

## Suggested Repository Structure

```text
project/
  trunk/
    backend/
    frontend/
    docs/
    docker-compose.yml
    README.md
```

## What to Track

- backend source files
- frontend source files
- Dockerfiles
- compose files
- documentation
- configuration files

## What to Ignore

- `frontend/node_modules/`
- `backend/target/`
- logs
- temporary editor files

## Example Commands

```bash
svn checkout <repo-url> project
cd project/trunk
svn add backend frontend docs docker-compose.yml README.md
svn commit -m "Capture prototype source and documentation"
```

## Notes

In the context of this report, SVN is used to ensure the full application source and supporting documents are preserved in a reproducible way.
