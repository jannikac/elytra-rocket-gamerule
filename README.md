# Elytra Rocket Gamerule

A server-side Fabric mod that adds a gamerule to disable boosting elytra flight with firework rockets.
Clients don't need the mod installed.

## Usage

```
/gamerule elytra-rocket-gamerule:allow_elytra_rocket_boosting false
```

Defaults to `true` (vanilla behaviour). While it's `false`, players trying to boost with a rocket while gliding
get a message in their action bar telling them it's disabled, and the rocket is not used.

## Installation

1. Install Fabric Loader and the Fabric API on the server.
2. Put the mod jar into the server's `mods` folder.

## Development

Dev dependencies (JDK 25) come from `shell.nix`:

```bash
nix-shell
./gradlew build
```

### Versions

Each Minecraft version lives on its own branch:

| Branch   | Minecraft |
|----------|-----------|
| `main`   | 26.4      |
| `mc26.3` | 26.3      |

`main` always targets the newest Minecraft version. When a new one comes out, freeze the current version on its own
branch first (e.g. `git branch mc26.4`), then update `main` to the new version.

### Releasing

Run `release.sh` on the branch of the Minecraft version you want to release:

```bash
./release.sh v1.0.0
```

This bumps `mod_version` to `1.0.0+mc<minecraft_version>`, commits, tags `v1.0.0+mc<minecraft_version>` and pushes.
Pushing the tag triggers `build-and-release.yml`, which builds the jar, attaches it to a GitHub release, and
publishes it to Modrinth.
