<h1 align="center">DropProtect</h1>

<h4 align="center">Prevent accidental hotbar drops in Minecraft Java Edition.</h4>

<p align="center">
  <img alt="Fabric 26.3" src="https://img.shields.io/badge/Fabric-26.3-9A7546?style=flat-square">
  <img alt="Java 25" src="https://img.shields.io/badge/Java-25-ED7624?style=flat-square">
</p>

## Getting started

Install Fabric Loader 0.20.1 or newer for Minecraft 26.3. Put [DropProtect](https://github.com/pxlarified/DropProtect/releases/latest) and [Fabric API](https://modrinth.com/mod/fabric-api) in your client's `mods` folder.

Press **K** to search by name or item ID. Click an item to toggle protection. Green marks protected items. Select **Protected** to review your list.

<p align="center">
  <img src="docs/images/item-selection.png" width="49%" alt="Item protection menu with a search box and a grid of items">
  <img src="docs/images/protected-items.png" width="49%" alt="Protected diamond tools and armor highlighted in green">
</p>

**Q** and **Ctrl+Q** now skip protected item types in every hotbar slot. To drop one on purpose, open your inventory. DropProtect saves your choices across worlds and servers in `config/dropprotect.txt` and imports existing mizius (old name) selections on first launch.

## Building and releasing

### Building
With JDK 25, run `./gradlew build` or `gradlew.bat build` on Windows. The JAR goes to `build/libs/`.

### Releasing
1. Increase `version` in [gradle.properties](gradle.properties) and push to `main`. GitHub publishes the JAR with a changelog generated from commits.
2. Edit the GitHub release description for players and save it.
3. Open [Publish to Modrinth](https://github.com/pxlarified/DropProtect/actions/workflows/modrinth.yml) on `main`, enter the tag (e.g. `v1.0.1`), check the approval box and run the workflow. Only the repository owner can publish. Empty or unchanged descriptions fail the check.

Before the first upload, create the `dropprotect` project on Modrinth and add a [token](https://modrinth.com/settings/pats) with project read, version read and version create permissions as the GitHub Actions secret `MODRINTH_TOKEN`.
