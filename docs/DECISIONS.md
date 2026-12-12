# Architecture decision log

## ADR-0001: Independent Nova product identity

**Status:** Accepted

Nova uses its own name, visual identity, manager, configuration, and documentation. Product names are Nova Video and Nova Music under Project Nova.

## ADR-0002: Separate Video and Music feature domains

**Status:** Accepted

Video and Music remain separate modules because the upstream apps, feature sets, and compatibility cycles differ. Shared models and UI components belong in Nova Core.

## ADR-0003: Do not build on the archived original RVX repository

**Status:** Accepted

The original inotia00/ReVanced_Extended repository is archived. Nova will not treat it as its maintained upstream foundation.

## ADR-0004: Patching engine must be replaceable

**Status:** Proposed

Keep any third-party patching engine behind an adapter. This prevents Nova's product code from becoming tightly coupled to one patcher and permits future migration.

## ADR-0005: Respect access controls and upstream licences

**Status:** Accepted

Nova will not implement DRM, paid-entitlement, account-restriction, or access-control bypasses. Every third-party component must receive a licence and provenance review before adoption.
