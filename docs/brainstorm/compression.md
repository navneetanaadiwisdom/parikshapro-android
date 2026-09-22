# Compressor — Android Image Compression Library

## Overview

**Compressor** is an open-source Kotlin library for compressing images in Android applications.

It can be integrated into Jetpack Compose applications to reduce image dimensions, quality, and file size before saving or uploading images.

**GitHub:** https://github.com/zetbaitsu/Compressor

## 1. Compatibility

| Property                 | Details                      |
| ------------------------ | ---------------------------- |
| Library                  | Compressor by Zetra          |
| Dependency               | `id.zelory:compressor:3.0.1` |
| Minimum SDK              | API 14                       |
| Required project minimum | API 24 (Android 7.0)         |
| Language                 | Kotlin                       |
| Jetpack Compose          | Compatible                   |
| Coroutine support        | Yes                          |

**Important:** Version 3.0.1 was released in 2021. Its minimum SDK supports Android 7.0, but compatibility with the latest Android SDK, Android Gradle Plugin, and Kotlin versions should be validated before production use.

## 2. Implementation checklist

* [ ] Add the Compressor dependency.
* [ ] Integrate image selection with Jetpack Compose.
* [ ] Convert the selected image URI into a temporary file.
* [ ] Compress images using the required resolution and quality.
* [ ] Run compression outside the main UI thread.
* [ ] Handle compression errors and unsupported image formats.
* [ ] Test compatibility on Android API 24 and the latest target SDK.
* [ ] Validate the compressed image before uploading.

## 3. Installation

Add the following dependency to your application-level `build.gradle.kts`:

```kotlin
dependencies {
    implementation("id.zelory:compressor:3.0.1")
}
```

## 4. Basic compression

```kotlin
import android.graphics.Bitmap
import id.zelory.compressor.Compressor
import id.zelory.compressor.constraint.*

val compressedFile = Compressor.compress(
    context,
    originalFile
) {
    resolution(1920, 1920)
    quality(80)
    format(Bitmap.CompressFormat.JPEG)
    size(1_048_576)
}
```

### Configuration

| Option                   | Purpose                                                           |
| ------------------------ | ----------------------------------------------------------------- |
| `resolution(1920, 1920)` | Restricts maximum image dimensions while preserving aspect ratio. |
| `quality(80)`            | Sets the image compression quality.                               |
| `format(JPEG)`           | Specifies the output image format.                                |
| `size(1_048_576)`        | Specifies a target maximum file size of approximately 1 MB.       |

The final image size depends on its original dimensions, content, format, and compression settings.

A target file size should not be treated as a guaranteed output size. Validate the resulting file before uploading it.

## 5. Integration with Jetpack Compose

Recommended application flow:

1. Select an image using the Android Photo Picker or another image-selection mechanism.
2. Receive the selected image URI.
3. Copy the URI content into an application-managed temporary file.
4. Pass the file to Compressor.
5. Run compression in an appropriate coroutine context without blocking the main thread.
6. Save or upload the resulting compressed file.
7. Remove temporary files when they are no longer required.

The compression operation should be managed through the ViewModel or an image-processing repository rather than directly inside a Composable.

## 6. Image format considerations

**JPEG**

Suitable for camera photos and other photographic images. It provides lossy compression and does not support transparency.

**PNG**

Suitable for images requiring transparency or lossless preservation. Adjusting the quality parameter does not reduce PNG file size in the same way as JPEG.

**WebP**

Can provide smaller files than JPEG or PNG in some cases. Android API compatibility and the selected WebP compression mode should be considered.

Do not automatically convert transparent images to JPEG unless losing transparency is acceptable.

## 7. Production considerations

* Resize large images before compression to reduce unnecessary memory usage.
* Preserve correct image orientation, including when working with EXIF metadata.
* Avoid repeatedly recompressing an already compressed image.
* Handle corrupted files, unsupported formats, and insufficient device storage.
* Validate output dimensions, file size, and image quality.
* Process multiple images without blocking the Compose UI.
* Test image processing on devices with limited available memory.
* Confirm compatibility with the application's current Kotlin, Gradle, and Android SDK configuration.

## 8. Recommendation

Compressor is suitable for applications requiring straightforward image resizing and compression before uploading images.

However, its last published version is relatively old. Before introducing it into a new Android application, verify that it works correctly with the project's current build environment and target SDK.

If the library creates compatibility or maintenance problems, Android's built-in `Bitmap` compression APIs provide an alternative without requiring a third-party dependency.

**Reference:** https://github.com/zetbaitsu/Compressor
