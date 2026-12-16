# NOVA Client

A fresh Fabric client-side mod project for Minecraft 1.21.11.

## Current starter features
- NOVA client mod identity and metadata
- Right Shift opens a custom NOVA screen
- Dark panel with purple accent
- Basic Modules, Settings, and Close buttons
- GitHub Actions workflow to build a JAR using Java 21

## Important
This is a clean starter project, not yet the complete feature-rich client. The Modules and Settings buttons are placeholders. The custom OneClient-inspired title screen, music player, working HUD editor, and additional modules still need to be implemented and tested.

## Build
Run `gradle build` with Java 21 and Gradle installed, or upload this project to GitHub and run the **Build NOVA Client** workflow under Actions.

The JAR will be created in `build/libs/`. Put the JAR in your Minecraft `mods` folder in a Fabric 1.21.11 profile with Fabric API installed.

## Controls
- Right Shift: Open NOVA menu
