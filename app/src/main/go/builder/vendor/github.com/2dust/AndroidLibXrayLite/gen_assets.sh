#!/bin/bash

set -euo pipefail

# Validate the command and locate the data directory
if [[ ${1:-download} != download || $# -gt 1 ]]; then
    printf 'Usage: %s [download]\n' "$0" >&2
    exit 1
fi

output_dir="$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")" && pwd)/data"

# Stage downloads beside the existing files
mkdir -p -- "$output_dir"
staging_dir=$(mktemp -d -- "$output_dir/.download.XXXXXXXX")
trap 'rm -rf -- "$staging_dir"' EXIT

# Download and validate each asset
download_asset() {
    local url=$1
    local name=${url##*/}

    printf 'Downloading %s...\n' "$name"
    curl --fail --silent --show-error --location --retry 3 "$url" \
        --output "$staging_dir/$name"
    if [[ ! -s "$staging_dir/$name" ]]; then
        printf 'Downloaded an empty file: %s\n' "$name" >&2
        return 1
    fi
}

# Replace existing assets after all downloads succeed
rules_url=https://github.com/Loyalsoldier/v2ray-rules-dat/releases/latest/download
download_asset "$rules_url/geoip.dat"
download_asset "$rules_url/geosite.dat"
download_asset https://raw.githubusercontent.com/Loyalsoldier/geoip/release/geoip-only-cn-private.dat
mv -f -- "$staging_dir/"*.dat "$output_dir/"
