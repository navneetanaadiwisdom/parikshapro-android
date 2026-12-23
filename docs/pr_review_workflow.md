# Pull Request Review & Fix Workflow

This guide describes how to check out a GitHub Pull Request (PR) locally, view all its changes in your IDE's **Changes / Source Control** panel as uncommitted edits, and optionally apply fixes back to the PR.

> **Placeholders used in this guide:**
> - `<PR_NUMBER>`: The pull request number on GitHub (e.g., `42`).
> - `<TARGET_BRANCH>`: The base branch the PR is targeting (e.g., `main`, `develop`, `staging`, `release/v1.0`).
> - `<PR_BRANCH>`: The actual source branch name of the PR (used when committing/pushing fixes).

---

## 1. Set Up the Local Review View

Fetch the target branch and the PR, create a temporary review branch from the target branch, and squash-merge the PR without committing:

```bash
git fetch origin <TARGET_BRANCH>
git fetch origin pull/<PR_NUMBER>/head:pr-<PR_NUMBER>
git switch -c review-pr-<PR_NUMBER> origin/<TARGET_BRANCH>
git merge --squash pr-<PR_NUMBER>
```

### How to read the IDE Changes panel
> [!IMPORTANT]
> **Do NOT run `git reset`** during this step. Keeping the PR changes staged separates them from any edits you make.

- **Staged Changes:** All changes introduced by the PR (use this to inspect every modified, added, or deleted file).
- **Unstaged Changes:** Only the new edits/fixes you make during your review.

---

## 2A. If Everything Looks Good (No Fixes Needed)

Discard the temporary uncommitted review state, switch back to your branch, and delete the temporary local branches:

```bash
git reset --hard
git clean -fd
git switch <TARGET_BRANCH>
git branch -D review-pr-<PR_NUMBER> pr-<PR_NUMBER>
```

*(Deleting `pr-<PR_NUMBER>` and `review-pr-<PR_NUMBER>` locally does not affect the PR or remote branches on GitHub.)*

---

## 2B. If You Made Fixes During the Review

Because `review-pr-<PR_NUMBER>` is a temporary squashed branch, **do not commit directly on it**. Instead, export only your unstaged fixes as a patch and apply them to the real PR branch:

1. **Save only your unstaged fixes and clean up the review branch:**
   ```bash
   git diff > my-fix.patch
   git reset --hard
   git clean -fd
   ```

2. **Check out the real PR branch:**
   - Using GitHub CLI (recommended, also handles fork permissions if enabled):
     ```bash
     gh pr checkout <PR_NUMBER>
     ```
   - Or using standard Git (if the PR is from a branch in the same repository):
     ```bash
     git fetch origin <PR_BRANCH>
     git switch <PR_BRANCH>
     ```

3. **Apply your fix, commit, and push:**
   ```bash
   git apply my-fix.patch
   git add -A
   git commit -m "Review fixes"
   git push
   ```

4. **Clean up local temporary files and branches:**
   ```bash
   rm my-fix.patch
   git switch <TARGET_BRANCH>
   git branch -D review-pr-<PR_NUMBER>
   git branch -D pr-<PR_NUMBER>
   ```
   *(If you used `gh pr checkout <PR_NUMBER>`, GitHub CLI names the local branch `<PR_BRANCH>` rather than `pr-<PR_NUMBER>`. Run `git branch` to see the exact name and delete it with `git branch -D <PR_BRANCH>`.)*

> [!NOTE]
> **Forked PRs:** Fetching `pull/<PR_NUMBER>/head` with plain `git` is read-only and cannot be pushed back to GitHub. Use `gh pr checkout <PR_NUMBER>` to push fixes to a forked PR (this requires the PR author to have enabled *"Allow edits by maintainers"*).

---

## Why Each Step Is Used

| Command / Concept | Purpose |
| --- | --- |
| `git merge --squash` | Combines all commits from the PR into staged changes **without committing**, so the IDE displays the full diff in the Source Control panel. |
| `review-pr-<PR_NUMBER>` | A throwaway branch off `origin/<TARGET_BRANCH>` that keeps `<TARGET_BRANCH>` and the real PR branch untouched. |
| `git reset --hard` & `git clean -fd` | Clears the temporary uncommitted review changes so Git allows switching branches cleanly. |
| `git diff > my-fix.patch` | Captures only your **unstaged** review edits (ignoring the staged PR changes) so they can be cleanly committed to the real PR branch. |
