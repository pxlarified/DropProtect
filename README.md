<h1 align="center">DropProtect</h1>

<h4 align="center">Prevent accidental hotbar drops in Minecraft Java Edition.</h4>
<p align="center">
  <img alt="Fabric" src="https://img.shields.io/badge/Loader-Fabric-9A7546?style=flat-square">
  <img alt="Java 21 or 25" src="https://img.shields.io/badge/Java-21%20%7C%2025-ED7624?style=flat-square">
</p>

## Hotbar protection

Choose which items to protect across all hotbar slots. Pressing **Q** drops a golden apple in this example, but the protected diamond pickaxe stays in hand.

<p align="center">
  <img src="docs/images/hotbar-drop-comparison.gif" alt="Q drops a golden apple from a stack of eight. The protected diamond pickaxe stays in the first slot after two presses of Q." width="800">
</p>

DropProtect blocks both **Q** and **Ctrl+Q** for protected items. To drop one on purpose, open your inventory.

## Installation

Install Fabric Loader 0.20.1 or newer. Put [Fabric API](https://modrinth.com/mod/fabric-api) and one [DropProtect JAR](https://github.com/pxlarified/DropProtect/releases/latest) for your Minecraft version in your client's `mods` folder.

| Minecraft | DropProtect file name starts with | Java |
| --- | --- | --- |
| 1.21.11 | `dropprotect-mc1.21.11-` | 21 |
| 26.1.2 | `dropprotect-mc26.1.2-` | 25 |
| 26.2 | `dropprotect-mc26.2-` | 25 |
| 26.3 | `dropprotect-mc26.3-` | 25 |
| 26.4 and 26.4.1 | `dropprotect-mc26.4-` | 25 |

## Usage

Press **K** to open the menu. Search by name or item ID, then click an item to toggle protection.

<p align="center">
  <img src="docs/images/protect-and-filter.gif" alt="Searching for diamond, protecting four items, and filtering the catalog to show those items" width="600">
</p>

Green slots mark protected items. Click **All items** to switch to the **Protected** view and review your list.

<p align="center">
  <img src="docs/images/item-selection.png" alt="Diamond search results with the axe, pickaxe, shovel, and sword highlighted in green" width="49%">
  <img src="docs/images/protected-items.png" alt="The Protected view with the four selected diamond items" width="49%">
</p>

## Development
### Building
With JDK 25, run `./gradlew build` or `gradlew.bat build` on Windows. The default build targets 26.4 and 26.4.1. For another version, pass its Minecraft version, for example `./gradlew build -Pmc=1.21.11`. The JAR goes to `build/libs/`.

### Releasing
1. Increase `version` in [gradle.properties](gradle.properties) and push to `main`. GitHub publishes the JAR with a changelog generated from commits.
2. Edit the latest GitHub release description for players and save it. Keep the **Publish latest to Modrinth** button. The workflow removes it from the Modrinth changelog.
3. Click the button to open [Publish to Modrinth](https://github.com/pxlarified/DropProtect/actions/workflows/modrinth.yml). Click **Run workflow** on `main` to publish the latest GitHub release. Only the repository owner can publish. Empty or unchanged descriptions fail the check.

Before the first upload, create the `dropprotect` project on Modrinth and add a [token](https://modrinth.com/settings/pats) with project read, version read and version create permissions as the GitHub Actions secret `MODRINTH_TOKEN`.
