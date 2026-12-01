#!/usr/bin/env python3
"""Writes the apps' strings from shared/strings/strings.json, the one source.

Spanish (Peru) is the default language and English the other. iOS gets a
String Catalog (ios/Aule/Localizable.xcstrings); Android gets
res/values/strings.xml in Spanish and res/values-en/strings.xml in English.
With --check it writes nothing and fails when a generated file differs, as CI
runs it. Keys are snake_case; text has no placeholders yet, since iOS and
Android spell them differently.
"""

import json
import re
import sys
from pathlib import Path
from xml.sax.saxutils import escape

ROOT = Path(__file__).resolve().parent.parent
SOURCE = ROOT / "shared/strings/strings.json"
LANGUAGES = ("es", "en")
KEY = re.compile(r"^[a-z][a-z0-9_]*$")


def load() -> dict[str, dict[str, str]]:
    strings = json.loads(SOURCE.read_text(encoding="utf-8"))
    for key, texts in strings.items():
        if not KEY.match(key):
            sys.exit(f"{key}: keys are snake_case")
        if sorted(texts) != sorted(LANGUAGES) or not all(t.strip() for t in texts.values()):
            sys.exit(f"{key}: needs non-empty es and en")
        if any(re.search(r"%|\{", t) for t in texts.values()):
            sys.exit(f"{key}: no placeholders yet")
    return strings


def xcstrings(strings: dict[str, dict[str, str]]) -> str:
    catalog = {
        "sourceLanguage": "es",
        "strings": {
            key: {
                "localizations": {
                    language: {"stringUnit": {"state": "translated", "value": texts[language]}}
                    for language in LANGUAGES
                }
            }
            for key, texts in sorted(strings.items())
        },
        "version": "1.0",
    }
    return json.dumps(catalog, ensure_ascii=False, indent=2) + "\n"


def android(strings: dict[str, dict[str, str]], language: str) -> str:
    def text(value: str) -> str:
        return escape(value).replace("'", "\\'").replace('"', '\\"')

    lines = ['<?xml version="1.0" encoding="utf-8"?>', "<!-- Written by tool/strings.py from shared/strings/strings.json. -->", "<resources>"]
    lines += [f'    <string name="{key}">{text(texts[language])}</string>' for key, texts in sorted(strings.items())]
    lines.append("</resources>")
    return "\n".join(lines) + "\n"


def outputs() -> dict[Path, str]:
    strings = load()
    res = ROOT / "android/app/src/main/res"
    return {
        ROOT / "ios/Aule/Localizable.xcstrings": xcstrings(strings),
        res / "values/strings.xml": android(strings, "es"),
        res / "values-en/strings.xml": android(strings, "en"),
    }


def main() -> None:
    check = "--check" in sys.argv[1:]
    stale = []
    for path, content in outputs().items():
        current = path.read_text(encoding="utf-8") if path.exists() else None
        if current == content:
            continue
        if check:
            stale.append(path.relative_to(ROOT))
        else:
            path.parent.mkdir(parents=True, exist_ok=True)
            path.write_text(content, encoding="utf-8")
    if stale:
        sys.exit("out of date, run python3 tool/strings.py: " + ", ".join(map(str, stale)))


if __name__ == "__main__":
    main()
