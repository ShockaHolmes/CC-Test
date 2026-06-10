import csv
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
INPUT = ROOT / "resources.csv"
OUTPUT = ROOT / "resources_clean.csv"

REQUIRED = ["name", "category", "description"]


def clean_text(value: str) -> str:
    return " ".join((value or "").strip().split())


def main() -> None:
    with INPUT.open(newline="", encoding="utf-8") as infile:
        reader = csv.DictReader(infile)
        rows = []
        for row in reader:
            cleaned = {key: clean_text(value) for key, value in row.items()}
            cleaned["valid"] = all(cleaned.get(field) for field in REQUIRED)
            rows.append(cleaned)

    with OUTPUT.open("w", newline="", encoding="utf-8") as outfile:
        fieldnames = list(rows[0].keys()) if rows else REQUIRED + ["valid"]
        writer = csv.DictWriter(outfile, fieldnames=fieldnames)
        writer.writeheader()
        writer.writerows(rows)

    print(f"Wrote {len(rows)} cleaned resources to {OUTPUT}")


if __name__ == "__main__":
    main()
