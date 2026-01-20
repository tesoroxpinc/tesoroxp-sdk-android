# Tesoro SDK for Android

The official Tesoro SDK for Android enables you to integrate the Tesoro Value Wall into your Android applications.

## Requirements

- Android API 24+ (Android 7.0)
- Kotlin 1.9+

## Installation

### Gradle (Kotlin DSL)

Add Maven Central to your repositories (if not already present):

```kotlin
repositories {
    mavenCentral()
}
```

Add the dependency:

```kotlin
dependencies {
    implementation("com.tesoroxp:sdk:1.0.0")
}
```

### Gradle (Groovy)

```groovy
dependencies {
    implementation 'com.tesoroxp:sdk:1.0.0'
}
```

## Quick Start

```kotlin
import com.tesoroxp.sdk.Tesoro
import com.tesoroxp.sdk.TesoroMode

// Configure the SDK (typically in Application.onCreate or Activity)
Tesoro.configure(
    context = applicationContext,
    mode = TesoroMode.PRODUCTION,
    playerId = "your-player-id"
)

// Show the Value Wall
Tesoro.showValueWall(context)
```

## Configuration Options

```kotlin
// Configure with metadata
Tesoro.configure(
    context = applicationContext,
    mode = TesoroMode.PRODUCTION,
    playerId = "your-player-id",
    metadata = mapOf("campaign" to "summer2024", "source" to "main_menu")
)

// Customize the Value Wall appearance
val options = TesoroOptions.Builder()
    .closeButtonColor("#FFFFFF")
    .build()
Tesoro.showValueWall(context, options)
```

## API Reference

### `Tesoro.configure(context, mode, playerId, metadata)`

Initializes the SDK. Call this once at app startup.

| Parameter | Type | Description |
|-----------|------|-------------|
| `context` | `Context` | Application or Activity context |
| `mode` | `TesoroMode` | `PRODUCTION` or `TEST` |
| `playerId` | `String` | Your unique player identifier |
| `metadata` | `Map<String, String>?` | Optional key-value pairs |

### `Tesoro.showValueWall(context, options)`

Displays the Value Wall in a full-screen web view.

### `Tesoro.warmUp(context)`

Pre-warms the web view for faster initial load (optional optimization).

## ProGuard / R8

The SDK includes consumer ProGuard rules automatically. No additional configuration needed.

## License

MIT License - see [LICENSE](LICENSE) for details.
