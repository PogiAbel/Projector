#!/usr/bin/env bash
# Build and install the Arch package with paru or yay (falls back to plain makepkg).
set -euo pipefail
cd "$(dirname "$0")"
if command -v paru >/dev/null; then
  paru -Bi .
elif command -v yay >/dev/null; then
  yay -Bi .
else
  makepkg -si
fi
