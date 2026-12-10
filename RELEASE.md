# Guidelines for Releases

## Code Ownership and Automated Release Management

Releases within our project are exclusively overseen by designated code owners, as outlined in the [/ .github / CODEOWNERS](/.github/CODEOWNERS) file. Our release process is automated using the Release Please GitHub action, which is configured in [/ .github / workflows / release-please.yml](/.github/workflows/release-please.yml).

## Overview of the Workflow:

1. For the initial release, the Release Please GitHub action generates a pull request entitled "chore(main): release 1.0.0", marking the commencement of version 1.0.0. This pull request necessitates approval as required.

2. Following the triumphant launch of the initial version, the action automatically generates another pull request to advance the version to 1.0.1-SNAPSHOT. Prompt approval of this pull request is encouraged post the inaugural release.

3. Whenever alterations are introduced to the main branch, the Release Please GitHub action dynamically creates or updates the existing pull request, titled "chore(main): release X.Y.Z", where X.Y.Z denotes the version calculated based on Git message history.

4. Subsequent to each release, the process iterates to update the version to X.Y.Z-SNAPSHOT, thereby preparing a new pull request for the forthcoming X.Y.Z version release.


### Branch Protection

The [`release-please-guard`](/.github/workflows/release-please-guard.yml) workflow prevents PRs from merging while a release-please snapshot PR is pending. This ensures the snapshot version bump lands immediately after the release, avoiding misordered commits on the target branch. To enforce this, add `release-please-guard` as a required status check in your branch protection rules for `main` and any `release-v*` branches, and enable "Require branches to be up to date before merging". This ensures PRs that previously passed the guard are rechecked when a release-please PR is opened.

For comprehensive information, please consult the [Release Please documentation](https://github.com/googleapis/release-please).

## LTS (Long-Term Support) Releases

LTS branches allow releasing bug fixes and security patches for older major versions while development continues on `main`.

### Branch Naming Convention

LTS branches must follow the pattern `release-v{major}`, for example:
- `release-v6` - LTS branch for v6.x releases
- `release-v7` - LTS branch for v7.x releases

### Creating an LTS Branch

Create the branch from the last tag of the major version:
```bash
git checkout v6.4.2
git checkout -b release-v6
git push origin release-v6
```

The `release-v*` pattern in the workflow automatically recognizes new LTS branches.

SonarCloud fails the quality gate on the first analysis of a new long-lived branch, so the build of the push that creates a `release-v*` branch runs the analysis without waiting for the quality gate. Every later push to the branch waits for it as usual.

### LTS Release Workflow

1. Cherry-pick or commit fixes to the LTS branch (e.g., `release-v6`)
2. Push changes - Release Please automatically creates a release PR
3. Merge the release PR - this triggers:
   - Tag creation (e.g., `v6.4.3`)
   - GitHub Release with artifacts
   - Deployment to JFrog Artifactory

### Deployment Matrix

| Branch | Version Type | JFrog Artifactory | GitHub Release |
|--------|--------------|-------------------|----------------|
| `main` | SNAPSHOT | - | - |
| `main` | Release | ✓ | ✓ |
| `release-v*` | SNAPSHOT | - | - |
| `release-v*` | Release | ✓ | ✓ |

### Notes

- Releases go to the public JFrog Artifactory repository `https://sbb.jfrog.io/artifactory/polarion-opensource-mvn`, GPG-signed and readable without authentication. They are no longer published to Maven Central; versions published there earlier remain available.
- SNAPSHOTs are not published anywhere, and this repo does NOT publish to GitHub Packages. (Diverges from `open-source-polarion-java-repo-template`, which also publishes SNAPSHOTs; documented in CLAUDE.md.)
- Only release versions (from `main` and `release-v*` branches) are deployed
- Every extension that uses generic as its parent must have the public repository configured (in `.mvn/settings.xml` from `open-source-polarion-java-repo-template`) before it updates to a generic version released there; otherwise Maven cannot resolve the parent POM.
- Each LTS branch operates independently with its own release PR
