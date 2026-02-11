# symmetrical-spork

A demonstration project implementing media integration fixes based on androidx/media.

## Structure

- `libraries/exoplayer/` - Core ExoPlayer library module
- `docsamples/` - Documentation samples module with simplified dependencies

## Media Integration Fix

This project implements the fix from androidx/media commit [7cc1056f](https://github.com/androidx/media/commit/7cc1056f840ce226598d3b990d4a6f7cd17e2831):

### What Was Fixed

The `doc-samples` module's Gradle configuration was simplified by:

1. **Removed unused dependencies** from `docsamples/build.gradle`:
   - Removed unused library dependencies (dash, hls, ima, rtsp, smoothstreaming)
   - Removed transformer, effect, muxer, container modules
   - Removed session, ui, ui-compose modules
   - Removed third-party dependencies (Glide, Kotlin coroutines)

2. **Kept only essential dependencies**:
   - `lib-exoplayer` (core functionality)
   - `androidx.annotation:annotation`
   - `androidx.appcompat:appcompat`
   - `androidx.activity:activity-compose`

3. **Added module to settings.gradle**:
   - Properly registered the `doc-samples` module in the project configuration

### Benefits

- Reduced build times
- Fewer dependency conflicts
- Cleaner module structure
- Easier maintenance

## Building

```bash
./gradlew build
```