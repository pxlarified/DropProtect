<h1 align="center">DropProtect</h1>

<h4 align="center">Prevent accidental hotbar drops in Minecraft Java Edition.</h4>
<p align="center">
  <img alt="Fabric 26.4 and 26.4.1" src="https://img.shields.io/badge/Fabric-26.4%20%7C%2026.4.1-9A7546?style=flat-square">
  <img alt="Java 25" src="https://img.shields.io/badge/Java-25-ED7624?style=flat-square">
</p>

## Features
- Configure protected items in a menu.
- Protects configured items from being dropped (unless the item is dropped from the inventory).

<p align="center">
  <img src="https://github.com/pxlarified/DropProtect/blob/main/docs/images/item-selection.png?raw=true" alt="Protection screen" width="49%">
  <img src="https://github.com/pxlarified/DropProtect/blob/main/docs/images/protected-items.png?raw=true" alt="Protected items" width="49%">
</p>

## Installation

Install Fabric Loader 0.20.1 or newer for Minecraft 26.4 or 26.4.1. Put [DropProtect](https://github.com/pxlarified/DropProtect/releases/latest) and [Fabric API](https://modrinth.com/mod/fabric-api) for your Minecraft version in your client's `mods` folder.

For Minecraft 26.3, use [DropProtect v1.0.1](https://github.com/pxlarified/DropProtect/releases/tag/v1.0.1).

## Usage
Press **K** to search by name or item ID. Click an item to toggle protection. Green marks protected items. Select **Protected** to review your list.
**Q** and **Ctrl+Q** now skip protected item types in every hotbar slot. To drop one on purpose, open your inventory.

## Development
### Building
With JDK 25, run `./gradlew build` or `gradlew.bat build` on Windows. The JAR goes to `build/libs/`.

### Releasing
1. Increase `version` in [gradle.properties](gradle.properties) and push to `main`. GitHub publishes the JAR with a changelog generated from commits.
2. Edit the latest GitHub release description for players and save it. Keep the **Publish latest to Modrinth** button. The workflow removes it from the Modrinth changelog.
3. Click the button to open [Publish to Modrinth](https://github.com/pxlarified/DropProtect/actions/workflows/modrinth.yml). Select **Run workflow** on `main`, check the approval box and run the workflow. It selects the latest published GitHub release automatically. Only the repository owner can publish. Empty or unchanged descriptions fail the check.

Before the first upload, create the `dropprotect` project on Modrinth and add a [token](https://modrinth.com/settings/pats) with project read, version read and version create permissions as the GitHub Actions secret `MODRINTH_TOKEN`.
