# Payback 2X — Minecraft Java 26.3 (Fabric)

This is the **source project**, not a precompiled Modrinth-ready JAR. The build workflow in `.github/workflows/build.yml` compiles it with Java 25 and uploads the resulting JAR as a GitHub Actions artifact.

## Build it

1. Create a GitHub repository and upload the contents of this folder.
2. Open the repository's **Actions** tab.
3. Run **Build mod** (or push to `main`).
4. Open the completed workflow run and download the `payback-2x-minecraft-26.3` artifact.
5. Inside the downloaded artifact is `payback-2x-1.1.0.jar` (the exact filename may include the project version).
6. Put that JAR in your Modrinth profile's `mods` folder. Install Fabric Loader for Minecraft 26.3 and Fabric API 0.166.0+26.3 as well.

## Important compatibility note

This build targets **Minecraft Java 26.3 only**. It will not load on a Donut SMP profile running 1.21.x or another 26.x release. Confirm the exact version shown in your Modrinth profile and the server's supported version before using it.

## Existing behaviour retained

The original source calculated a payback of 98% of the amount received. That behaviour is retained. Despite the mod's name, it does **not** double the payment.
