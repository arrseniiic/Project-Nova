# Upstream research snapshot

Research date: 2026-12-12

This is an initial architecture review, not a security audit or endorsement of any third-party project.

## Findings

### ReVanced Patcher

The official ReVanced Patcher repository describes Patcher as a library for modifying Android applications, including Dalvik bytecode, APK resources, and arbitrary APK files. Its README says it powers ReVanced Manager, ReVanced CLI, and ReVanced Library, and identifies GPL-3.0 as its licence.

Source: https://github.com/ReVanced/revanced-patcher

### ReVanced CLI

The official ReVanced CLI repository describes a command-line application built on ReVanced Patcher. It supports applying patch bundles and inspecting patch compatibility metadata. Its README identifies GPL-3.0 as its licence.

Source: https://github.com/ReVanced/revanced-cli

### ReVanced Extended (RVX)

The original inotia00/ReVanced_Extended repository was archived on 2026-01-02, and its discontinuation announcement states that maintenance ended on 2025-12-31. Do not select that archived repository as Nova's foundation.

Source: https://github.com/inotia00/ReVanced_Extended/issues/3334

### Current community ecosystem

The community ecosystem has continued to evolve after RVX's discontinuation, including projects that describe themselves as successors or maintained forks. Their maintenance status, provenance, licences, release signing, compatibility, and security posture must be checked directly before any dependency is selected.

Example sources:
- https://github.com/anddea/revanced-patches
- https://github.com/MorpheApp

## Preliminary recommendation

Do not copy an entire modified application or blindly fork an abandoned RVX repository.

Keep Nova's Manager, branding, configuration, diagnostics, and feature catalogue independently maintained. Evaluate a modular patching engine as a replaceable integration behind an adapter. Before adopting any engine or patch bundle:

1. Read the exact licence and comply with attribution/source-distribution obligations.
2. Confirm that the repository is active and that releases are traceable to maintainers.
3. Review build scripts and dependencies.
4. Confirm the supported YouTube and YouTube Music versions.
5. Test compatibility and rollback behaviour.
6. Exclude patches that bypass DRM, paid subscription entitlements, account restrictions, or access controls.

## Decision status

**Provisional:** investigate the official ReVanced Patcher/CLI ecosystem as a technical integration candidate, but do not make it a hard dependency until the licence, API stability, app compatibility, and security review are complete.
