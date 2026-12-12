# ASCII Art Generator (Java)

A console-based Java application that renders letters, numbers, special characters, and multi-word strings into 5-line block ASCII art banners.

## Features

- **Alphabetic Rendering:** Converts uppercase and lowercase letters (`A-Z`, `a-z`) into 6-column wide block characters.
- **Numeric Rendering:** Converts digits (`0-9`) into banner format.
- **Special Symbols:** Supports `@`, `!`, `#`, `-`, `_`, `.`, and spaces.
- **Bounded Multi-Word Output:** Prints mixed words, numbers, and symbols up to a 20-character limit on a single banner line.
- **Unbounded Multi-Word Output:** Automatically wraps strings longer than 20 characters across multiple 5-line blocks to prevent terminal line-wrapping distortion.
- **Input Validation:** Validates character types per menu option and exits cleanly on unsupported characters.

## How It Works

The program uses a bitmap-style lookup table stored in `BannerData`:

- **Font Grid:** `fontRows` consists of 5 horizontal strings, where each glyph occupies a fixed width of `6` columns (`5 x 6` grid per character).
- **Offset Mapping:** Each input character's ASCII value is mapped to a zero-based glyph index (`charOffset`), multiplied by `6` to locate its starting column, and printed row by row across all 5 lines.
- **Chunking:** In unbounded mode, `printUnboundedText` slices the input string into 20-character segments (`120` console columns per banner row) so wide outputs remain aligned inside standard command-line windows.

## Supported Characters

- **Uppercase & Lowercase Letters:** `A` to `Z`, `a` to `z`
- **Digits:** `0` to `9`
- **Symbols:** `@`, `!`, `#`, `-`, `_`, `.`, and `Space`

## Project Structure

```text
asciiArtProject/
├── asciiArtProject.java   # Main source file (BannerData, AsciiRenderer, asciiArtProject)
├── asciiOutput.png        # Sample console output screenshot
└── README.md              # Project documentation
