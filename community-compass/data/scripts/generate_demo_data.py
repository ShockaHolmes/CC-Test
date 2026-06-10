import json
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
OUTPUT = ROOT / "generated_demo_residents.json"

CITIES = ["Wilmington", "Newark", "Dover", "Bear"]
NEEDS = ["foodNeed", "transportationNeed", "wellnessNeed", "documentNeed", "youthTransition"]


def main() -> None:
    residents = []
    for index in range(1, 11):
        residents.append({
            "firstName": f"Demo{index}",
            "lastName": "Resident",
            "city": CITIES[index % len(CITIES)],
            "age": 18 + index,
            "housingStatus": "Unstable housing" if index % 2 == 0 else "Seeking affordable housing",
            "incomeRange": "Low income",
            "employmentStatus": "Seeking work" if index % 3 == 0 else "Part-time",
            **{need: (index + offset) % 2 == 0 for offset, need in enumerate(NEEDS)}
        })

    OUTPUT.write_text(json.dumps(residents, indent=2), encoding="utf-8")
    print(f"Created {OUTPUT}")


if __name__ == "__main__":
    main()
